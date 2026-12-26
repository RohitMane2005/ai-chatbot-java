package com.rohitmane.chatbot;

import javax.swing.*;
import java.awt.*;

/**
 * Real-time Swing desktop GUI for interacting with the Java AI Chatbot.
 */
public class ChatGUI extends JFrame {
    private final ChatbotEngine engine;
    private final JTextArea chatArea;
    private final JTextField inputField;

    public ChatGUI() {
        this.engine = new ChatbotEngine();

        setTitle("AI Chatbot - Java NLP Assistant");
        setSize(520, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setLineWrap(true);
        chatArea.setWrapStyleWord(true);
        chatArea.setFont(new Font("SansSerif", Font.PLAIN, 14));
        chatArea.setMargin(new Insets(10, 10, 10, 10));

        JScrollPane scrollPane = new JScrollPane(chatArea);
        add(scrollPane, BorderLayout.CENTER);

        JPanel inputPanel = new JPanel(new BorderLayout(8, 8));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));

        inputField = new JTextField();
        inputField.setFont(new Font("SansSerif", Font.PLAIN, 14));
        JButton sendButton = new JButton("Send");
        JButton clearButton = new JButton("Clear");

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 5, 0));
        buttonPanel.add(sendButton);
        buttonPanel.add(clearButton);

        inputPanel.add(inputField, BorderLayout.CENTER);
        inputPanel.add(buttonPanel, BorderLayout.EAST);
        add(inputPanel, BorderLayout.SOUTH);

        sendButton.addActionListener(e -> sendMessage());
        inputField.addActionListener(e -> sendMessage());
        clearButton.addActionListener(e -> chatArea.setText(""));

        appendMessage("Bot", "Hello! I'm your Java AI Chatbot. Ask me about Java, OOP, time, date, or type 'help'.");
    }

    private void sendMessage() {
        String text = inputField.getText().trim();
        if (text.isEmpty()) return;

        appendMessage("You", text);
        inputField.setText("");

        String reply = engine.getResponse(text);
        appendMessage("Bot", reply);
    }

    private void appendMessage(String sender, String message) {
        chatArea.append(sender + ": " + message + "\n\n");
        chatArea.setCaretPosition(chatArea.getDocument().getLength());
    }
}
