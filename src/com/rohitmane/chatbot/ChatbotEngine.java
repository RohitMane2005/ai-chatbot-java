package com.rohitmane.chatbot;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Optional;

/**
 * Orchestrates rule-based checks and NLP similarity matching to produce replies.
 */
public class ChatbotEngine {
    private final KnowledgeBase knowledgeBase;

    public ChatbotEngine() {
        NLPProcessor nlpProcessor = new NLPProcessor();
        this.knowledgeBase = new KnowledgeBase(nlpProcessor);
    }

    public String getResponse(String userMessage) {
        if (userMessage == null || userMessage.isBlank()) {
            return "Please type a message so I can respond.";
        }

        String lower = userMessage.toLowerCase();

        // Rule-based dynamic handlers
        if (lower.contains("time")) {
            return "The current time is " + LocalTime.now().format(DateTimeFormatter.ofPattern("hh:mm a")) + ".";
        }
        if (lower.contains("date") || lower.contains("today")) {
            return "Today's date is " + LocalDate.now().format(DateTimeFormatter.ofPattern("dd MMM yyyy")) + ".";
        }

        // NLP / Similarity FAQ match
        Optional<String> matched = knowledgeBase.findBestResponse(userMessage);
        return matched.orElse(
                "I'm not sure about that yet. Try asking about Java, OOP, the current time/date, or say 'help'!"
        );
    }
}
