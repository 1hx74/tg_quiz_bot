package org.example;

import org.example.service.impl.TelegramIO;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Quiz {

    TelegramIO telegramIO;
    private final UserStatus userStatus = new UserStatus("database.db");

    public Quiz(TelegramIO telegramIO) {
        this.telegramIO = telegramIO;
    }

    public void processing() {
        String chatId = telegramIO.getChatId();
        String button = telegramIO.getButton();

        if (!userStatus.existsById(chatId)) {
            userStatus.add(new UserData(chatId, true, "", "", 0, new long[0]));
        }

        /* кнопки */
        if (!button.isBlank()) {
            switch (button) {
                case "играть":
                    userStatus.getById(chatId).setMenu(false);
                    telegramIO.sendMessage("перехочешь", chatId, List.of("меню"));
                    break;
                case "счёт":
                    userStatus.getById(chatId).setMenu(false);
                    long[] scores = userStatus.getById(chatId).getAllScore();
                    String score = Arrays.toString(scores);
                    telegramIO.sendMessage(score, chatId, List.of("меню"));
                    break;
                case "меню":
                    userStatus.getById(chatId).setMenu(true);
            }
        }

        if (menu()) {
            return;
        }

        String text = telegramIO.getText();
        telegramIO.sendMessage(text, chatId, new ArrayList<>());
    }

    private boolean menu() {
        String text = "это вообщем главное меню";
        String chatId = telegramIO.getChatId();
        if (userStatus.getById(chatId).isMenu()) {
            telegramIO.sendMessage(text, chatId, Arrays.asList("играть", "счёт"));
            return true;
        }
        return false;
    }
}
