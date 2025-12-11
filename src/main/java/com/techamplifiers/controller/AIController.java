package com.techamplifiers.controller;

import com.techamplifiers.service.ChatService;
import com.techamplifiers.service.ImageService;
import com.techamplifiers.service.SpeechService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ai")
public class AIController {

    private final ChatService chatService;
    private final ImageService imageService;
    private final SpeechService speechService;

    public AIController(ChatService chatService, ImageService imageService, SpeechService speechService) {
        this.chatService = chatService;
        this.imageService = imageService;
        this.speechService = speechService;
    }

    @GetMapping("/chat")
    public ResponseEntity<String> chat(@RequestParam String prompt) {
        String response = chatService.chat(prompt);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/image")
    public ResponseEntity<String> generateImage(@RequestParam String prompt) {
        String imageUrl = imageService.generateImage(prompt);
        return ResponseEntity.ok(imageUrl);
    }

    @GetMapping("/speech")
    public ResponseEntity<byte[]> generateSpeech(@RequestParam String text) {
        byte[] audio = speechService.generateSpeech(text);
        return ResponseEntity.ok()
                .header("Content-Type", "audio/mpeg")
                .body(audio);
    }
}
