package org.example;


import org.example.service.impl.TelegramIO;
import org.telegram.telegrambots.client.okhttp.OkHttpTelegramClient;
import org.telegram.telegrambots.longpolling.TelegramBotsLongPollingApplication;
import org.telegram.telegrambots.longpolling.util.LongPollingSingleThreadUpdateConsumer;
import org.telegram.telegrambots.meta.api.methods.commands.SetMyCommands;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.api.objects.commands.BotCommand;
import org.telegram.telegrambots.meta.api.objects.commands.scope.BotCommandScopeDefault;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.meta.generics.TelegramClient;

import java.util.Arrays;

public class Bot implements LongPollingSingleThreadUpdateConsumer {
    private final TelegramClient telegramClient;
    private TelegramIO telegramIO;
    private final String botToken;

    /*      публичный конструктор, который инициализирует телеграм-клиента с токеном   */
    public Bot(String botToken) {
        this.botToken = botToken;
        telegramClient = new OkHttpTelegramClient(botToken);
    }

    public void setTelegramIO(TelegramIO telegramIO) {
        this.telegramIO = telegramIO;
    }

    /*      регистрируем команды бота в меню Telegram        */
    private void registerBotCommands() {
        try {
            boolean success = telegramClient.execute(
                    SetMyCommands.builder()
                            .commands(Arrays.asList(
                                    new BotCommand("start", "start_message"),
                                    new BotCommand("help", "help_message")
                            ))
                            .scope(new BotCommandScopeDefault())
                            .build()
            );

            System.out.println(success
                    ? "commands registration already success"
                    : "failed commands registration!"
            );

        } catch (Exception e) {
            System.err.println("[ERROR REG COMMAND]");
            e.printStackTrace(System.err);
        }
    }

    public void sendMessage(SendMessage message) {
        try {
            telegramClient.execute(message);
        } catch (TelegramApiException e) {
            System.err.println("[ERROR SEND]");
            e.printStackTrace(System.err);
        }
    }

    /*      метод, в котором обрабатываются входящие сообщения      */
    public void consume(Update update) {
        if (update.hasCallbackQuery()) {
            telegramIO.produce(update, this);
            return;
        }

        String answer, messageText = update.getMessage().getText();

        if (messageText.startsWith("/")) {
            switch (messageText) {
                case "/start":
                    telegramIO.produce(update, this);
                    break;
                case "/help":
                    answer = "COMMAND_HELP";
                    sendMessage(new SendMessage(String.valueOf(update.getMessage().getChatId()), answer));
                    break;
                default:
                    answer = "COMMAND_UNKNOWN";
                    sendMessage(new SendMessage(String.valueOf(update.getMessage().getChatId()), answer));
            }

        } else {
            telegramIO.produce(update, this);
        }
    }

    public void start() {
        try (TelegramBotsLongPollingApplication botsApplication = new TelegramBotsLongPollingApplication()) {

            botsApplication.registerBot(botToken, this);
            registerBotCommands();
            System.out.println("bot started");

            Thread.currentThread().join();

        } catch (Exception e) {
            System.err.println("[ERROR BOT]");
            e.printStackTrace(System.err);
        }
    }
}