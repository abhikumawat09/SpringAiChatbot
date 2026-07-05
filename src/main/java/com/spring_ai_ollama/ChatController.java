package com.spring_ai_ollama;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import org.springframework.ai.chat.client.ChatClient;
import com.spring_ai_ollama.ChatService;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.ollama.api.OllamaApi;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(originPatterns = "*")
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService){

        this.chatService=chatService;
    }
    @GetMapping("/chat")
    public ResponseEntity<String> chatGet(

            @RequestParam(value = "q") String query) {
             String response = chatService.chat(query);
             return ResponseEntity.ok(response);
    }

    @PostMapping("/chat")
    public ResponseEntity<ChatResponse> chatPost(
            @RequestBody OllamaApi.ChatRequest chatRequest){
            String response = chatService.chat(chatRequest.messages().toString());
            return ResponseEntity.ok(new ChatResponse(response));
    }
    public record ChatRequest(String message){}
    public record ChatResponse(String reply){}

    }

