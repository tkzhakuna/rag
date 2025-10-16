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
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;

@Component
public class BlocklistWsdlClient {

    private static final Logger log = LoggerFactory.getLogger(BlocklistWsdlClient.class);

    private static final String SERVICE_NAMESPACE = "http://tempuri.org/";
    private static final String SERVICE_NAME = "BlocklistService";
    private static final String PORT_NAME = "BlocklistPort";
    private static final String SOAP_ACTION = ""; // none
    private static final long CONNECT_TIMEOUT_MS = 10_000L;
    private static final long READ_TIMEOUT_MS = 30_000L;

    private final String wsdlUrl;
    private final String endpointOverride;
    private final String username;
    private final String password;
    private final boolean insecureSsl;

    public BlocklistWsdlClient(
            @org.springframework.beans.factory.annotation.Value("${soap.blocklist.wsdl:http://localhost:8080/services/Blocklist?wsdl}") String wsdlUrl,
            @org.springframework.beans.factory.annotation.Value("${soap.blocklist.username:}") String username,
            @org.springframework.beans.factory.annotation.Value("${soap.blocklist.password:}") String password,
            @org.springframework.beans.factory.annotation.Value("${soap.blocklist.insecure-ssl:false}") boolean insecureSsl
    ) {
        this.wsdlUrl = wsdlUrl;
        if (wsdlUrl != null && wsdlUrl.contains("?wsdl")) {
            this.endpointOverride = wsdlUrl.substring(0, wsdlUrl.indexOf("?wsdl"));
        } else {
            this.endpointOverride = "";
        }
        this.username = username;
        this.password = password;
        this.insecureSsl = insecureSsl;

        if (this.insecureSsl) {
            try {
                installInsecureSsl();
                log.warn("SSL certificate and hostname verification are DISABLED for Blocklist SOAP client.");
            } catch (Exception e) {
                log.warn("Failed to install insecure SSL context; proceeding with default SSL.", e);
            }
        }
    }

    public String invoke(SOAPMessage requestMessage) throws Exception {
        Service service = Service.create(new URL(wsdlUrl), new QName(SERVICE_NAMESPACE, SERVICE_NAME));
        Dispatch<SOAPMessage> dispatch = service.createDispatch(new QName(SERVICE_NAMESPACE, PORT_NAME), SOAPMessage.class, Service.Mode.MESSAGE);

        if (!endpointOverride.isBlank()) {
            ((BindingProvider) dispatch).getRequestContext().put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, endpointOverride);
        }
        if (!SOAP_ACTION.isBlank()) {
            ((BindingProvider) dispatch).getRequestContext().put(BindingProvider.SOAPACTION_USE_PROPERTY, Boolean.TRUE);
            ((BindingProvider) dispatch).getRequestContext().put(BindingProvider.SOAPACTION_URI_PROPERTY, SOAP_ACTION);
        }
        if (username != null && !username.isBlank()) {
            ((BindingProvider) dispatch).getRequestContext().put(BindingProvider.USERNAME_PROPERTY, username);
        }
        if (password != null && !password.isBlank()) {
            ((BindingProvider) dispatch).getRequestContext().put(BindingProvider.PASSWORD_PROPERTY, password);
        }
        ((BindingProvider) dispatch).getRequestContext().put("jakarta.xml.ws.client.connectionTimeout", String.valueOf(CONNECT_TIMEOUT_MS));
        ((BindingProvider) dispatch).getRequestContext().put("jakarta.xml.ws.client.receiveTimeout", String.valueOf(READ_TIMEOUT_MS));

        SOAPMessage response = dispatch.invoke(requestMessage);
        return soapToString(response);
    }

    public String invokeSanitized(SOAPMessage requestMessage) throws Exception {
        String xml = soapToString(requestMessage);
        String sanitized = sanitizeXml(xml);
        return invokeXml(sanitized);
    }

    public String invokeXml(String xmlEnvelope) throws Exception {
        Service service = Service.create(new URL(wsdlUrl), new QName(SERVICE_NAMESPACE, SERVICE_NAME));
        Dispatch<Source> dispatch = service.createDispatch(new QName(SERVICE_NAMESPACE, PORT_NAME), Source.class, Service.Mode.MESSAGE);

        if (!endpointOverride.isBlank()) {
            ((BindingProvider) dispatch).getRequestContext().put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, endpointOverride);
        }
        if (!SOAP_ACTION.isBlank()) {
            ((BindingProvider) dispatch).getRequestContext().put(BindingProvider.SOAPACTION_USE_PROPERTY, Boolean.TRUE);
            ((BindingProvider) dispatch).getRequestContext().put(BindingProvider.SOAPACTION_URI_PROPERTY, SOAP_ACTION);
        }
        if (username != null && !username.isBlank()) {
            ((BindingProvider) dispatch).getRequestContext().put(BindingProvider.USERNAME_PROPERTY, username);
        }
        if (password != null && !password.isBlank()) {
            ((BindingProvider) dispatch).getRequestContext().put(BindingProvider.PASSWORD_PROPERTY, password);
        }
        ((BindingProvider) dispatch).getRequestContext().put("jakarta.xml.ws.client.connectionTimeout", String.valueOf(CONNECT_TIMEOUT_MS));
        ((BindingProvider) dispatch).getRequestContext().put("jakarta.xml.ws.client.receiveTimeout", String.valueOf(READ_TIMEOUT_MS));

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

    private static void installInsecureSsl() throws Exception {
        TrustManager[] trustAllCerts = new TrustManager[]{
                new X509TrustManager() {
                    public X509Certificate[] getAcceptedIssuers() { return new X509Certificate[0]; }
                    public void checkClientTrusted(X509Certificate[] certs, String authType) { }
                    public void checkServerTrusted(X509Certificate[] certs, String authType) { }
                }
        };
        SSLContext sc = SSLContext.getInstance("TLS");
        sc.init(null, trustAllCerts, new SecureRandom());
        HttpsURLConnection.setDefaultSSLSocketFactory(sc.getSocketFactory());
        HttpsURLConnection.setDefaultHostnameVerifier((hostname, session) -> true);
    }
}
