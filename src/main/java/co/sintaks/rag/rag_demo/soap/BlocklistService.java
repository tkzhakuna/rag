package co.sintaks.rag.rag_demo.soap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import jakarta.xml.soap.SOAPBody;
import jakarta.xml.soap.SOAPElement;
import jakarta.xml.soap.SOAPEnvelope;
import jakarta.xml.soap.SOAPMessage;
import java.time.Instant;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

@Service
public class BlocklistService {
    String timeStamp = DateTimeFormatter.ISO_INSTANT.format(Instant.now());
    String conversationId = UUID.randomUUID().toString();

    private static final Logger log = LoggerFactory.getLogger(BlocklistService.class);


   void test(){
       sendRequest("J$B_GOLD","27865432432",LocalDate.parse("2025-10-15"));
   }

    private final BlocklistWsdlClient wsdlClient;

    public BlocklistService(BlocklistWsdlClient wsdlClient) {
        this.wsdlClient = wsdlClient;
    }

    public String sendRequest(String tier, String msisdn, LocalDate tierDate) {
        try {
            //fetch last entry for msisdn

            if(true) {
                //check and cancel current tier
                SOAPMessage checkSoap = buildTierCheckRequest("J4B_GOLD",
                    "+27898765432", LocalDate.parse("2025-10-15"));
                log.info("sending check tier to FMW via WSDL Dispatch");
                String checkResponse = wsdlClient.invokeSanitized(checkSoap);
                BlocklistService.log.info("Check Response: {}", checkResponse);
            }
        } catch (Exception e) {
            log.error(e.getMessage(), e);
        }

        //send updated tier
        SOAPMessage submitRequest = buildSubmitRequest(tier, msisdn, tierDate);
        log.info("sending request to FMW via WSDL Dispatch");
        String response;
        try {
            response = wsdlClient.invokeSanitized(submitRequest);
        } catch (Exception e) {
            log.error("SOAP submission failed", e);
            throw new RuntimeException(e);
        }
        BlocklistService.log.info("SOAP Response: {}", response);
        return  response;
    }


    SOAPMessage buildTierCheckRequest(String tier, String msisdn, LocalDate tierDate) {
        try {
            String ts = DateTimeFormatter.ISO_INSTANT.format(Instant.now());
            String conv = UUID.randomUUID().toString();
            SOAPMessage message = BlocklistWsdlClient.createMessage();
            SOAPEnvelope env = message.getSOAPPart().getEnvelope();
            env.setPrefix("soapenv");
            env.addNamespaceDeclaration("soapenv", "http://schemas.xmlsoap.org/soap/envelope/");
            // v3 and v31 declarations will be placed on body elements to match sample

            // Header
            SOAPElement header = env.getHeader();
            header.setPrefix("soapenv");
            header.addNamespaceDeclaration("v1", "http://group.vodafone.com/contract/vho/header/v1");
            SOAPElement source = BlocklistWsdlClient.addChild(header, "v1", "Source", "http://group.vodafone.com/contract/vho/header/v1", null);
            BlocklistWsdlClient.addChild(source, "v1", "CountryCode", source.getElementName().getURI(), "ZA");
            BlocklistWsdlClient.addChild(source, "v1", "Operator", source.getElementName().getURI(), "VODACOM");
            BlocklistWsdlClient.addChild(source, "v1", "Division", source.getElementName().getURI(), "Consumer");
            BlocklistWsdlClient.addChild(source, "v1", "System", source.getElementName().getURI(), "CVM");
            BlocklistWsdlClient.addChild(source, "v1", "Timestamp", source.getElementName().getURI(), ts);
            SOAPElement identity = BlocklistWsdlClient.addChild(source, "v1", "Identity", source.getElementName().getURI(), null);
            BlocklistWsdlClient.addChild(identity, "v1", "Token", identity.getElementName().getURI(), "CVM_SERVICE");
            BlocklistWsdlClient.addChild(source, "v1", "LanguageCode", source.getElementName().getURI(), "en");

            SOAPElement correlation = BlocklistWsdlClient.addChild(header, "v1", "Correlation", "http://group.vodafone.com/contract/vho/header/v1", null);
            BlocklistWsdlClient.addChild(correlation, "v1", "ConversationID", correlation.getElementName().getURI(), conv);

            // Body
            SOAPBody body = env.getBody();
            body.setPrefix("soapenv");
            SOAPElement updateReq = BlocklistWsdlClient.addChild(body, "v3", "UpdateBlockListVBMRequest", "http://group.vodafone.com/schema/vbm/resource/blockList/v3", null);
            updateReq.addNamespaceDeclaration("v3", "http://group.vodafone.com/schema/vbm/resource/blockList/v3");
            SOAPElement vbo = BlocklistWsdlClient.addChild(updateReq, "v3", "BlockListVBO", "http://group.vodafone.com/schema/vbm/resource/blockList/v3", null);
            vbo.addNamespaceDeclaration("v1", "http://group.vodafone.com/schema/common/v1");
            vbo.addNamespaceDeclaration("v31", "http://group.vodafone.com/schema/vbo/resource/blockList/v3");
            vbo.addNamespaceDeclaration("urn", "urn:un:unece:uncefact:documentation:standard:CoreComponentType:2");

            SOAPElement customerAccounts = BlocklistWsdlClient.addChild(vbo, "v31", "CustomerAccounts", "http://group.vodafone.com/schema/vbo/resource/blockList/v3", null);
            SOAPElement customerAccount = BlocklistWsdlClient.addChild(customerAccounts, "v31", "CustomerAccount", customerAccounts.getElementName().getURI(), null);
            SOAPElement extraIds = BlocklistWsdlClient.addChild(customerAccount, "v1", "ExtraIDs", "http://group.vodafone.com/schema/common/v1", null);
            SOAPElement id1 = BlocklistWsdlClient.addChild(extraIds, "v1", "ID", extraIds.getElementName().getURI(), msisdn);
            id1.addAttribute(new javax.xml.namespace.QName("schemeName"), "SUB_ID");
            SOAPElement id2 = BlocklistWsdlClient.addChild(extraIds, "v1", "ID", extraIds.getElementName().getURI(), "MSISDN");
            id2.addAttribute(new javax.xml.namespace.QName("schemeName"), "SUB_ID_TYPE");

            SOAPElement subscriptions = BlocklistWsdlClient.addChild(vbo, "v31", "Subscriptions", "http://group.vodafone.com/schema/vbo/resource/blockList/v3", null);
            SOAPElement subscription = BlocklistWsdlClient.addChild(subscriptions, "v31", "Subscription", subscriptions.getElementName().getURI(), null);
            SOAPElement extraIds2 = BlocklistWsdlClient.addChild(subscription, "v1", "ExtraIDs", "http://group.vodafone.com/schema/common/v1", null);
            SOAPElement sid = BlocklistWsdlClient.addChild(extraIds2, "v1", "ID", extraIds2.getElementName().getURI(), "COMMUNITY");
            sid.addAttribute(new javax.xml.namespace.QName("schemeName"), "sat_id");
            SOAPElement current = BlocklistWsdlClient.addChild(extraIds2, "v1", "ID", extraIds2.getElementName().getURI(), tier);
            current.addAttribute(new javax.xml.namespace.QName("schemeName"), "current_sac_id");
            SOAPElement dateTo = BlocklistWsdlClient.addChild(extraIds2, "v1", "ID", extraIds2.getElementName().getURI(), String.valueOf(tierDate));
            dateTo.addAttribute(new javax.xml.namespace.QName("schemeName"), "date_to");
            // Add empty entries as in sample
            SOAPElement newSac = BlocklistWsdlClient.addChild(extraIds2, "v1", "ID", extraIds2.getElementName().getURI(), null);
            newSac.addAttribute(new javax.xml.namespace.QName("schemeName"), "new_sac_id");
            SOAPElement dateFrom = BlocklistWsdlClient.addChild(extraIds2, "v1", "ID", extraIds2.getElementName().getURI(), null);
            dateFrom.addAttribute(new javax.xml.namespace.QName("schemeName"), "date_from");
            SOAPElement dateTo2 = BlocklistWsdlClient.addChild(extraIds2, "v1", "ID", extraIds2.getElementName().getURI(), null);
            dateTo2.addAttribute(new javax.xml.namespace.QName("schemeName"), "date_to");

            SOAPElement relatedParties = BlocklistWsdlClient.addChild(vbo, "v31", "RelatedParties", "http://group.vodafone.com/schema/vbo/resource/blockList/v3", null);
            SOAPElement relatedParty = BlocklistWsdlClient.addChild(relatedParties, "v31", "RelatedParty", relatedParties.getElementName().getURI(), null);
            BlocklistWsdlClient.addChild(relatedParty, "v1", "Name", "http://group.vodafone.com/schema/common/v1", "CVM_SERVICE")
                    .addAttribute(new javax.xml.namespace.QName("languageID"), "userId");
            BlocklistWsdlClient.addChild(relatedParty, "v1", "Role", "http://group.vodafone.com/schema/common/v1", "MNGATT")
                    .addAttribute(new javax.xml.namespace.QName("languageLocaleID"), "functionSelector");

            message.saveChanges();
            try { env.removeNamespaceDeclaration("SOAP-ENV"); } catch (Exception ignore) {}
            return message;
        } catch (Exception e) {
            throw new RuntimeException("Failed to build SOAPMessage for tier check request", e);
        }
    }


    SOAPMessage buildSubmitRequest(String tier, String msisdn, LocalDate tierDate) {
        try {
            String ts = DateTimeFormatter.ISO_INSTANT.format(Instant.now());
            String conv = UUID.randomUUID().toString();
            SOAPMessage message = BlocklistWsdlClient.createMessage();
            SOAPEnvelope env = message.getSOAPPart().getEnvelope();
            env.setPrefix("soapenv");
            env.addNamespaceDeclaration("soapenv", "http://schemas.xmlsoap.org/soap/envelope/");
            // v3 and v31 declarations will be placed on body elements to match sample

            // Header
            SOAPElement header = env.getHeader();
            header.setPrefix("soapenv");
            header.addNamespaceDeclaration("v1", "http://group.vodafone.com/contract/vho/header/v1");
            SOAPElement source = BlocklistWsdlClient.addChild(header, "v1", "Source", "http://group.vodafone.com/contract/vho/header/v1", null);
            BlocklistWsdlClient.addChild(source, "v1", "CountryCode", source.getElementName().getURI(), "ZA");
            BlocklistWsdlClient.addChild(source, "v1", "Operator", source.getElementName().getURI(), "VODACOM");
            BlocklistWsdlClient.addChild(source, "v1", "Division", source.getElementName().getURI(), "Consumer");
            BlocklistWsdlClient.addChild(source, "v1", "System", source.getElementName().getURI(), "CVM");
            BlocklistWsdlClient.addChild(source, "v1", "Timestamp", source.getElementName().getURI(), ts);
            SOAPElement identity = BlocklistWsdlClient.addChild(source, "v1", "Identity", source.getElementName().getURI(), null);
            BlocklistWsdlClient.addChild(identity, "v1", "Token", identity.getElementName().getURI(), "CVM_SERVICE");
            BlocklistWsdlClient.addChild(source, "v1", "LanguageCode", source.getElementName().getURI(), "en");

            SOAPElement correlation = BlocklistWsdlClient.addChild(header, "v1", "Correlation", "http://group.vodafone.com/contract/vho/header/v1", null);
            BlocklistWsdlClient.addChild(correlation, "v1", "ConversationID", correlation.getElementName().getURI(), conv);

            // Body
            SOAPBody body = env.getBody();
            body.setPrefix("soapenv");
            SOAPElement updateReq = BlocklistWsdlClient.addChild(body, "v3", "UpdateBlockListVBMRequest", "http://group.vodafone.com/schema/vbm/resource/blockList/v3", null);
            updateReq.addNamespaceDeclaration("v3", "http://group.vodafone.com/schema/vbm/resource/blockList/v3");
            SOAPElement vbo = BlocklistWsdlClient.addChild(updateReq, "v3", "BlockListVBO", "http://group.vodafone.com/schema/vbm/resource/blockList/v3", null);
            vbo.addNamespaceDeclaration("v1", "http://group.vodafone.com/schema/common/v1");
            vbo.addNamespaceDeclaration("v31", "http://group.vodafone.com/schema/vbo/resource/blockList/v3");
            vbo.addNamespaceDeclaration("urn", "urn:un:unece:uncefact:documentation:standard:CoreComponentType:2");

            SOAPElement customerAccounts = BlocklistWsdlClient.addChild(vbo, "v31", "CustomerAccounts", "http://group.vodafone.com/schema/vbo/resource/blockList/v3", null);
            SOAPElement customerAccount = BlocklistWsdlClient.addChild(customerAccounts, "v31", "CustomerAccount", customerAccounts.getElementName().getURI(), null);
            SOAPElement extraIds = BlocklistWsdlClient.addChild(customerAccount, "v1", "ExtraIDs", "http://group.vodafone.com/schema/common/v1", null);
            SOAPElement id1 = BlocklistWsdlClient.addChild(extraIds, "v1", "ID", extraIds.getElementName().getURI(), msisdn);
            id1.addAttribute(new javax.xml.namespace.QName("schemeName"), "SUB_ID");
            SOAPElement id2 = BlocklistWsdlClient.addChild(extraIds, "v1", "ID", extraIds.getElementName().getURI(), "MSISDN");
            id2.addAttribute(new javax.xml.namespace.QName("schemeName"), "SUB_ID_TYPE");

            SOAPElement subscriptions = BlocklistWsdlClient.addChild(vbo, "v31", "Subscriptions", "http://group.vodafone.com/schema/vbo/resource/blockList/v3", null);
            SOAPElement subscription = BlocklistWsdlClient.addChild(subscriptions, "v31", "Subscription", subscriptions.getElementName().getURI(), null);
            SOAPElement extraIds2 = BlocklistWsdlClient.addChild(subscription, "v1", "ExtraIDs", "http://group.vodafone.com/schema/common/v1", null);
            SOAPElement sid = BlocklistWsdlClient.addChild(extraIds2, "v1", "ID", extraIds2.getElementName().getURI(), "COMMUNITY");
            sid.addAttribute(new javax.xml.namespace.QName("schemeName"), "sat_id");
            SOAPElement current = BlocklistWsdlClient.addChild(extraIds2, "v1", "ID", extraIds2.getElementName().getURI(), null);
            current.addAttribute(new javax.xml.namespace.QName("schemeName"), "current_sac_id");
            SOAPElement newsac = BlocklistWsdlClient.addChild(extraIds2, "v1", "ID", extraIds2.getElementName().getURI(), tier);
            newsac.addAttribute(new javax.xml.namespace.QName("schemeName"), "new_sac_id");
            SOAPElement dateFrom = BlocklistWsdlClient.addChild(extraIds2, "v1", "ID", extraIds2.getElementName().getURI(), String.valueOf(tierDate));
            dateFrom.addAttribute(new javax.xml.namespace.QName("schemeName"), "date_from");
            SOAPElement dateTo = BlocklistWsdlClient.addChild(extraIds2, "v1", "ID", extraIds2.getElementName().getURI(), null);
            dateTo.addAttribute(new javax.xml.namespace.QName("schemeName"), "date_to");

            SOAPElement relatedParties = BlocklistWsdlClient.addChild(vbo, "v31", "RelatedParties", "http://group.vodafone.com/schema/vbo/resource/blockList/v3", null);
            SOAPElement relatedParty = BlocklistWsdlClient.addChild(relatedParties, "v31", "RelatedParty", relatedParties.getElementName().getURI(), null);
            BlocklistWsdlClient.addChild(relatedParty, "v1", "Name", "http://group.vodafone.com/schema/common/v1", "CVM_SERVICE")
                    .addAttribute(new javax.xml.namespace.QName("languageID"), "userId");
            BlocklistWsdlClient.addChild(relatedParty, "v1", "Role", "http://group.vodafone.com/schema/common/v1", "MNGATT")
                    .addAttribute(new javax.xml.namespace.QName("languageLocaleID"), "functionSelector");

            message.saveChanges();
            try { env.removeNamespaceDeclaration("SOAP-ENV"); } catch (Exception ignore) {}
            return message;
        } catch (Exception e) {
            throw new RuntimeException("Failed to build SOAPMessage for submit request", e);
        }
    }
}
