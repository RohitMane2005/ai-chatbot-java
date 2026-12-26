package com.rohitmane.chatbot;

import java.util.*;

/**
 * Lightweight NLP processor: normalization, tokenization, stopword removal, and stemming.
 */
public class NLPProcessor {
    private static final Set<String> STOP_WORDS = new HashSet<>(Arrays.asList(
            "a", "an", "the", "is", "are", "was", "were", "in", "on", "at", "to",
            "for", "of", "and", "or", "but", "with", "be", "this", "that", "it",
            "i", "me", "my", "you", "your", "can", "could", "would", "should", "do", "does"
    ));

    /**
     * Converts raw text into a list of cleaned, stemmed tokens.
     */
    public List<String> preprocess(String text) {
        if (text == null || text.isBlank()) {
            return Collections.emptyList();
        }
        String cleaned = text.toLowerCase(Locale.ROOT)
                .replaceAll("[^a-z0-9\\s]", " ")
                .trim();

        String[] rawTokens = cleaned.split("\\s+");
        List<String> processed = new ArrayList<>();
        for (String token : rawTokens) {
            if (!token.isEmpty() && !STOP_WORDS.contains(token)) {
                processed.add(stem(token));
            }
        }
        return processed;
    }

    /**
     * Builds a term-frequency map from processed tokens.
     */
    public Map<String, Integer> buildTermFrequency(List<String> tokens) {
        Map<String, Integer> freq = new HashMap<>();
        for (String token : tokens) {
            freq.put(token, freq.getOrDefault(token, 0) + 1);
        }
        return freq;
    }

    /**
     * Computes cosine similarity between two term-frequency vectors.
     */
    public double cosineSimilarity(Map<String, Integer> v1, Map<String, Integer> v2) {
        if (v1.isEmpty() || v2.isEmpty()) {
            return 0.0;
        }
        double dotProduct = 0.0;
        for (Map.Entry<String, Integer> entry : v1.entrySet()) {
            dotProduct += entry.getValue() * v2.getOrDefault(entry.getKey(), 0);
        }
        double norm1 = 0.0;
        for (int count : v1.values()) {
            norm1 += count * count;
        }
        double norm2 = 0.0;
        for (int count : v2.values()) {
            norm2 += count * count;
        }
        return dotProduct / (Math.sqrt(norm1) * Math.sqrt(norm2));
    }

    private String stem(String word) {
        if (word.length() > 4) {
            if (word.endsWith("ing")) return word.substring(0, word.length() - 3);
            if (word.endsWith("tion")) return word.substring(0, word.length() - 4);
            if (word.endsWith("ed")) return word.substring(0, word.length() - 2);
            if (word.endsWith("es")) return word.substring(0, word.length() - 2);
            if (word.endsWith("s") && !word.endsWith("ss")) return word.substring(0, word.length() - 1);
        }
        return word;
    }
}
