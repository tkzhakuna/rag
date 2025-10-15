package co.sintaks.rag.rag_demo;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/chat")
public class RAGController {

    private final RAGResource ragResource;

    public RAGController(RAGResource raggResource) {
        this.ragResource = raggResource;
    }

    @GetMapping("/ask")
    public ResponseEntity<String> askQuestion(@RequestParam String question) {
        System.out.println("Question:"+question);
        String htmlResponse = ragResource.processQuestion(question);
        return ResponseEntity.ok().contentType(MediaType.TEXT_HTML).body(htmlResponse);
    }
}