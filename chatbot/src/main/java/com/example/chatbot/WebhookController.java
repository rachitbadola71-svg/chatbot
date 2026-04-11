package com.example.chatbot;

import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
public class WebhookController {

    @PostMapping("/webhook")
    public Map<String, String> receiveMessage(@RequestBody Message message) {

        System.out.println("--- New Message ---");
        System.out.println("From: " + message.getSender());
        System.out.println("Body: " + message.getBody());

        String reply = getReply(message.getBody());

        Map<String, String> response = new HashMap<>();
        response.put("to", message.getSender());
        response.put("reply", reply);
        return response;
    }

    private String getReply(String body) {
        if (body == null) return "Please send a message.";
        switch (body.toLowerCase().trim()) {
            case "hi":
            case "hello":   return "Hello!";
            case "bye":
            case "goodbye": return "Goodbye! ";
            
            default:        return "Sorry, I don't understand: " + body;
        }
    }
}