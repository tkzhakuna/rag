package co.sintaks.rag.rag_demo.soap;

import jakarta.xml.soap.MessageFactory;
import jakarta.xml.soap.SOAPBody;
import jakarta.xml.soap.SOAPElement;
import jakarta.xml.soap.SOAPEnvelope;
import jakarta.xml.soap.SOAPMessage;
import jakarta.xml.ws.BindingProvider;
import jakarta.xml.ws.Dispatch;
import jakarta.xml.ws.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.xml.namespace.QName;
import java.io.ByteArrayOutputStream;
import java.io.ByteArrayInputStream;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import javax.xml.transform.Source;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;

@Component
public class BlocklistWsdlClient {

    private static final Logger log = LoggerFactory.getLogger(BlocklistWsdlClient.class);

    private final String wsdlUrl;
    private final String serviceNamespace;
    private final String serviceName;
    private final String portName;
    private final String endpointOverride;
    private final String soapAction;
    private final String username;
    private final String password;
    private final long connectTimeoutMs;
    private final long readTimeoutMs;

    public BlocklistWsdlClient(
            @Value("${soap.blocklist.wsdl:http://localhost:8080/services/Blocklist?wsdl}") String wsdlUrl,
            @Value("${soap.blocklist.service-namespace:http://tempuri.org/}") String serviceNamespace,
            @Value("${soap.blocklist.service-name:BlocklistService}") String serviceName,
            @Value("${soap.blocklist.port-name:BlocklistPort}") String portName,
            @Value("${soap.blocklist.endpoint:}") String endpointOverride,
            @Value("${soap.blocklist.action:}") String soapAction,
            @Value("${soap.blocklist.username:}") String username,
            @Value("${soap.blocklist.password:}") String password,
            @Value("${soap.blocklist.connect-timeout-ms:10000}") long connectTimeoutMs,
            @Value("${soap.blocklist.read-timeout-ms:30000}") long readTimeoutMs
    ) {
        this.wsdlUrl = wsdlUrl;
        this.serviceNamespace = serviceNamespace;
        this.serviceName = serviceName;
        this.portName = portName;
        if ((endpointOverride == null || endpointOverride.isBlank()) && wsdlUrl != null && wsdlUrl.contains("?wsdl")) {
            this.endpointOverride = wsdlUrl.substring(0, wsdlUrl.indexOf("?wsdl"));
        } else {
            this.endpointOverride = endpointOverride == null ? "" : endpointOverride;
        }
        this.soapAction = soapAction == null ? "" : soapAction;
        this.username = username;
        this.password = password;
        this.connectTimeoutMs = connectTimeoutMs;
        this.readTimeoutMs = readTimeoutMs;
    }

    public String invoke(SOAPMessage requestMessage) throws Exception {
        Service service = Service.create(new URL(wsdlUrl), new QName(serviceNamespace, serviceName));
        Dispatch<SOAPMessage> dispatch = service.createDispatch(new QName(serviceNamespace, portName), SOAPMessage.class, Service.Mode.MESSAGE);

        if (!endpointOverride.isBlank()) {
            ((BindingProvider) dispatch).getRequestContext().put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, endpointOverride);
        }
        if (!soapAction.isBlank()) {
            ((BindingProvider) dispatch).getRequestContext().put(BindingProvider.SOAPACTION_USE_PROPERTY, Boolean.TRUE);
            ((BindingProvider) dispatch).getRequestContext().put(BindingProvider.SOAPACTION_URI_PROPERTY, soapAction);
        }
        if (username != null && !username.isBlank()) {
            ((BindingProvider) dispatch).getRequestContext().put(BindingProvider.USERNAME_PROPERTY, username);
        }
        if (password != null && !password.isBlank()) {
            ((BindingProvider) dispatch).getRequestContext().put(BindingProvider.PASSWORD_PROPERTY, password);
        }
        ((BindingProvider) dispatch).getRequestContext().put("jakarta.xml.ws.client.connectionTimeout", String.valueOf(connectTimeoutMs));
        ((BindingProvider) dispatch).getRequestContext().put("jakarta.xml.ws.client.receiveTimeout", String.valueOf(readTimeoutMs));

        SOAPMessage response = dispatch.invoke(requestMessage);
        return soapToString(response);
    }

    public String invokeSanitized(SOAPMessage requestMessage) throws Exception {
        String xml = soapToString(requestMessage);
        String sanitized = sanitizeXml(xml);
        return invokeXml(sanitized);
    }

    public String invokeXml(String xmlEnvelope) throws Exception {
        Service service = Service.create(new URL(wsdlUrl), new QName(serviceNamespace, serviceName));
        Dispatch<Source> dispatch = service.createDispatch(new QName(serviceNamespace, portName), Source.class, Service.Mode.MESSAGE);

        if (!endpointOverride.isBlank()) {
            ((BindingProvider) dispatch).getRequestContext().put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, endpointOverride);
        }
        if (!soapAction.isBlank()) {
            ((BindingProvider) dispatch).getRequestContext().put(BindingProvider.SOAPACTION_USE_PROPERTY, Boolean.TRUE);
            ((BindingProvider) dispatch).getRequestContext().put(BindingProvider.SOAPACTION_URI_PROPERTY, soapAction);
        }
        if (username != null && !username.isBlank()) {
            ((BindingProvider) dispatch).getRequestContext().put(BindingProvider.USERNAME_PROPERTY, username);
        }
        if (password != null && !password.isBlank()) {
            ((BindingProvider) dispatch).getRequestContext().put(BindingProvider.PASSWORD_PROPERTY, password);
        }
        ((BindingProvider) dispatch).getRequestContext().put("jakarta.xml.ws.client.connectionTimeout", String.valueOf(connectTimeoutMs));
        ((BindingProvider) dispatch).getRequestContext().put("jakarta.xml.ws.client.receiveTimeout", String.valueOf(readTimeoutMs));

        Source req = new StreamSource(new ByteArrayInputStream(xmlEnvelope.getBytes(StandardCharsets.UTF_8)));
        Source resp = dispatch.invoke(req);
        return sourceToString(resp);
    }

    public static String sanitizeXml(String xml) {
        // Remove any SOAP-ENV namespace declaration
        return xml
                .replaceAll("\\s+xmlns:SOAP-ENV=\"http://schemas\\.xmlsoap\\.org/soap/envelope/\"", "")
                .replaceAll("\\s+xmlns:SOAP_ENV=\"http://schemas\\.xmlsoap\\.org/soap/envelope/\"", "");
    }

    public static String sourceToString(Source source) throws Exception {
        TransformerFactory tf = TransformerFactory.newInstance();
        Transformer transformer = tf.newTransformer();
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        transformer.transform(source, new StreamResult(baos));
        return baos.toString(StandardCharsets.UTF_8);
    }

    public static String soapToString(SOAPMessage message) throws Exception {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        message.writeTo(baos);
        return baos.toString(StandardCharsets.UTF_8);
    }

    public static String soapToStringSanitized(SOAPMessage message) throws Exception {
        return sanitizeXml(soapToString(message));
    }

    public static SOAPMessage createMessage() throws Exception {
        MessageFactory factory = MessageFactory.newInstance();
        SOAPMessage message = factory.createMessage();
        message.getMimeHeaders().setHeader("Content-Type", "text/xml; charset=UTF-8");
        return message;
    }

    public static SOAPElement addChild(SOAPElement parent, String prefix, String localName, String namespace, String text) throws Exception {
        SOAPElement el = parent.addChildElement(localName, prefix, namespace);
        if (text != null) {
            el.addTextNode(text);
        }
        return el;
    }

    public static SOAPEnvelope envelope(SOAPMessage message) throws Exception {
        SOAPEnvelope env = message.getSOAPPart().getEnvelope();
        return env;
    }

    public static SOAPBody body(SOAPMessage message) throws Exception {
        return message.getSOAPBody();
    }
}
