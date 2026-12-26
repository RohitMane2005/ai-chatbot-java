# AI Chatbot (Java)

A Java-based Artificial Intelligence Chatbot featuring Natural Language Processing (NLP) preprocessing, TF-IDF cosine-similarity intent matching, rule-based fallback logic, and a real-time **Swing GUI**.

## Project Structure
```text
ai-chatbot-java/
├── README.md
└── src/
    └── com/
        └── rohitmane/
            └── chatbot/
                ├── Main.java               # Entry point (launches Swing GUI)
                ├── NLPProcessor.java       # Tokenization, stopword removal, simple stemming
                ├── Intent.java             # Model representing an FAQ intent, patterns & responses
                ├── KnowledgeBase.java      # FAQ training dataset & TF-IDF similarity matcher
                ├── ChatbotEngine.java      # Orchestrates NLP + ML matching + rule-based fallback
                └── ChatGUI.java            # Real-time Swing desktop chat interface
```

## Features
- **NLP Pipeline:** Lowercasing, punctuation stripping, tokenization, stopword filtering, and lightweight suffix stemming.
- **Smart Matching:** Computes bag-of-words / cosine similarity against trained FAQ intents with confidence thresholding.
- **Rule-Based Fallback:** Handles greetings, time/date queries, and polite fallback messages when confidence is low.
- **Real-Time GUI:** Clean Swing interface with message bubbles, typing feedback, Enter-to-send, and quick-clear history.

## How to Compile & Run
```bash
javac -d out src/com/rohitmane/chatbot/*.java
java -cp out com.rohitmane.chatbot.Main
```
