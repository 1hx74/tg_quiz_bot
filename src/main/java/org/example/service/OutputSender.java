package org.example.service;


import java.util.List;

public interface OutputSender {
    void sendMessage(String text, String chatId, List<String> options);
    void sendMessageQuiz(String text, String chatId, List<String> options);
}
