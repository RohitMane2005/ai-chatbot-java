package com.rohitmane.chatbot;

import java.util.*;

/**
 * Holds trained FAQ intents and finds the best match using cosine similarity.
 */
public class KnowledgeBase {
    private final List<Intent> intents = new ArrayList<>();
    private final NLPProcessor nlp;
    private final Random random = new Random();
    private static final double CONFIDENCE_THRESHOLD = 0.25;

    public KnowledgeBase(NLPProcessor nlp) {
        this.nlp = nlp;
        loadDefaultIntents();
    }

    private void loadDefaultIntents() {
        intents.add(new Intent(
                "greeting",
                List.of("hello", "hi", "hey", "good morning", "good evening", "greetings"),
                List.of(
                        "Hello! How can I help you today?",
                        "Hi there! Ask me anything about Java, projects, or general FAQs.",
                        "Hey! What's on your mind?"
                )
        ));

        intents.add(new Intent(
                "farewell",
                List.of("bye", "goodbye", "see you", "exit", "quit", "take care"),
                List.of(
                        "Goodbye! Have a great day ahead.",
                        "See you soon! Feel free to come back anytime."
                )
        ));

        intents.add(new Intent(
                "about_java",
                List.of("what is java", "tell me about java", "java programming language", "why learn java"),
                List.of(
                        "Java is a high-level, object-oriented, platform-independent programming language built around 'Write Once, Run Anywhere'.",
                        "Java is widely used for backend APIs, Android apps, enterprise software, and DSA practice."
                )
        ));

        intents.add(new Intent(
                "about_bot",
                List.of("who are you", "what can you do", "help", "your name", "how do you work"),
                List.of(
                        "I'm a Java AI Chatbot powered by NLP tokenization, stemming, and cosine similarity matching.",
                        "I can answer FAQs, explain Java/OOP concepts, tell the current date/time, and chat with you in real time!"
                )
        ));

        intents.add(new Intent(
                "oop",
                List.of("what is oop", "object oriented programming", "pillars of oop", "encapsulation inheritance polymorphism"),
                List.of(
                        "OOP (Object-Oriented Programming) is built on 4 pillars: Encapsulation, Inheritance, Polymorphism, and Abstraction."
                )
        ));

        intents.add(new Intent(
                "thanks",
                List.of("thank you", "thanks", "appreciate it", "helpful"),
                List.of(
                        "You're welcome! Happy to help.",
                        "Anytime! Let me know if you have more questions."
                )
        ));
    }

    public Optional<String> findBestResponse(String userInput) {
        List<String> inputTokens = nlp.preprocess(userInput);
        Map<String, Integer> inputVector = nlp.buildTermFrequency(inputTokens);

        Intent bestIntent = null;
        double bestScore = 0.0;

        for (Intent intent : intents) {
            for (String pattern : intent.getPatterns()) {
                List<String> patternTokens = nlp.preprocess(pattern);
                Map<String, Integer> patternVector = nlp.buildTermFrequency(patternTokens);
                double score = nlp.cosineSimilarity(inputVector, patternVector);
                if (score > bestScore) {
                    bestScore = score;
                    bestIntent = intent;
                }
            }
        }

        if (bestIntent != null && bestScore >= CONFIDENCE_THRESHOLD) {
            List<String> responses = bestIntent.getResponses();
            return Optional.of(responses.get(random.nextInt(responses.size())));
        }
        return Optional.empty();
    }
}
