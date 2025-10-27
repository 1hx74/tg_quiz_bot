package org.example;

import org.example.service.impl.TelegramIO;

public class Main {

    public static void main(String[] args) {
        Token token = new Token();

        TelegramIO telegramIO = new TelegramIO();
        Quiz quiz = new Quiz(telegramIO);
        telegramIO.setQuiz(quiz);

        Bot bot = new Bot(token.get());
        bot.setTelegramIO(telegramIO);
        bot.start();
    }

}