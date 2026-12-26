package com.rohitmane.chatbot;

import javax.swing.SwingUtilities;

/**
 * Application entry point for the AI Chatbot.
 */
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ChatGUI gui = new ChatGUI();
            gui.setVisible(true);
        });
    }
}
