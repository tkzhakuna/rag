package co.sintaks.rag.rag_demo.soap;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;

@RestController
@RequestMapping("/soap/preview")
public class SoapPreviewController {

    private final BlocklistService blocklistService;

    public SoapPreviewController(BlocklistService blocklistService) {
        this.blocklistService = blocklistService;
    }

    @GetMapping(produces = MediaType.TEXT_PLAIN_VALUE)
    public ResponseEntity<String> preview(@RequestParam String tier,
                                          @RequestParam String msisdn,
                                          @RequestParam("date") String dateIso) {
        LocalDate date = LocalDate.parse(dateIso);
        try {
            var checkMsg = blocklistService.buildTierCheckRequest(tier, msisdn, date);
            var submitMsg = blocklistService.buildSubmitRequest(tier, msisdn, date);
            String checkXml = BlocklistWsdlClient.soapToStringSanitized(checkMsg);
            String submitXml = BlocklistWsdlClient.soapToStringSanitized(submitMsg);
            String body = "=== CHECK REQUEST ===\n" + checkXml + "\n\n=== SUBMIT REQUEST ===\n" + submitXml + "\n";
            return ResponseEntity.ok().contentType(MediaType.TEXT_PLAIN).body(body);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().contentType(MediaType.TEXT_PLAIN)
                    .body("Failed to build SOAP preview: " + e.getMessage());
        }
    }
}
