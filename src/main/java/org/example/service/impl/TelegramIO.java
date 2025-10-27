package org.example.service.impl;

import org.example.Bot;
import org.example.Quiz;
import org.example.service.InputReceiver;
import org.example.service.OutputSender;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardRow;

import java.util.ArrayList;
import java.util.List;

public class TelegramIO implements InputReceiver, OutputSender {
    private final static String[] alphabet = {"A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L"};
    private final static int buttonsPerRow = 4;
    private String text;
    private String chatId;
    private String button;
    private Bot bot;
    private Quiz quiz;

    public TelegramIO() {

    }

    public void setQuiz(Quiz quiz) {
        this.quiz = quiz;
    }

    public void produce(Update update, Bot bot) {
        if (update.hasCallbackQuery()) {
            chatId = String.valueOf(update.getCallbackQuery().getMessage().getChatId());
            text = "";
            button = update.getCallbackQuery().getData();
        }

        else {
            chatId = String.valueOf(update.getMessage().getChatId());
            text = update.getMessage().getText();
            button = "";
        }
        this.bot = bot;
        quiz.processing();
    }

    public String getText() {
        return text;
    }

    public String getChatId() {
        return chatId;
    }

    public String getButton() {
        return button;
    }

    public Bot getBot() {
        return bot;
    }

    public void sendMessage(String text, String chatId, List<String> options) {
        bot.sendMessage(genMessage(text, chatId, options, false));
    }

    public void sendMessageQuiz(String text, String chatId, List<String> options) {
        bot.sendMessage(genMessage(text, chatId, options, true));
    }

    protected SendMessage genMessage(String text, String chatId, List<String> options, boolean isQuiz) {
        if (options == null || options.isEmpty()) {
            return new SendMessage(chatId, text);
        }
        StringBuilder textBuilder = new StringBuilder(text);

        if (isQuiz) {
            textBuilder.append("\n\n");
        }

        List<InlineKeyboardRow> rows = new ArrayList<>();
        InlineKeyboardRow currentRow = new InlineKeyboardRow();

        for (int i = 0; i < options.size(); i++) {
            if (i >= alphabet.length) break;
            if (isQuiz) {
                textBuilder.append(alphabet[i])
                        .append(") ")
                        .append(options.get(i))
                        .append("\n");
            }

            InlineKeyboardButton button = new InlineKeyboardButton(isQuiz ? alphabet[i] :options.get(i));
            button.setCallbackData(isQuiz ? alphabet[i] :options.get(i));
            currentRow.add(button);

            if ((i + 1) % buttonsPerRow == 0 || i == options.size() - 1) {
                rows.add(currentRow);
                currentRow = new InlineKeyboardRow();
            }
        }
        InlineKeyboardMarkup markup = new InlineKeyboardMarkup(rows);

        SendMessage message = new SendMessage(String.valueOf(chatId), textBuilder.toString());
        message.setReplyMarkup(markup);

        return message;
    }
}
