package com.example.ticket.ai;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

record ItineraryRequest(String passengerName, String fromCity, String toCity, String departureTime, String seat, String question) {}
record AiResponse(String answer) {}

@RestController
@RequestMapping("/ai/itinerary")
public class ItineraryAiController {

    private final ChatClient chat;
    private final String apiKey;

    public ItineraryAiController(ChatClient chat, @Value("${spring.ai.openai.api-key:}") String apiKey) {
        this.chat = chat;
        this.apiKey = apiKey;
    }

    @PostMapping("/summarize")
    public ResponseEntity<AiResponse> summarize(@RequestBody ItineraryRequest req) {
        if (apiKey == null || apiKey.isBlank()) {
            return ResponseEntity.status(503).body(new AiResponse("AI disabled: set OPENAI_API_KEY to enable."));
        }
        String user = String.format(
                "Summarize the ticket and answer FAQs.\nPassenger: %s\nFrom: %s\nTo: %s\nDeparture: %s\nSeat: %s\nQuestion: %s",
                req.passengerName(), req.fromCity(), req.toCity(), req.departureTime(), req.seat(), req.question());
        String content = chat
                .prompt()
                .system("You are a helpful travel assistant. Be concise.")
                .user(user)
                .call()
                .content();
        return ResponseEntity.ok(new AiResponse(content));
    }
}
