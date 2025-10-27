package org.example;

import org.example.service.impl.TelegramIO;
import org.junit.Test;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Chat;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.api.objects.message.Message;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardRow;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class TestTelegramIO {

    static class TestableTelegramIO extends TelegramIO {
        public SendMessage exposeGenMessage(String text, String chatId, List<String> options) {
            return genMessage(text, chatId, options);
        }
    }

    @Test
    public void testSimpleMessage() {
        // тест без опций
        TestableTelegramIO testableTelegramIO = new TestableTelegramIO();

        String text = "test question?";

        SendMessage message1 = testableTelegramIO.exposeGenMessage(text, "123", new ArrayList<>());

        assert message1.getText().equals(text);
        assert message1.getChatId().equals("123");
        assert message1.getReplyMarkup() == null;

    }

    @Test
    public void testWithOptions() {
        TestableTelegramIO testableTelegramIO = new TestableTelegramIO();

        String text = "test question?";

        List<String> expectedLetters = List.of("A", "B", "C", "D");
        List<String> options = new ArrayList<>();
        options.add("first");
        options.add("second");
        options.add("third");
        options.add("fourth");

        // тест с опциями
        SendMessage message2 = testableTelegramIO.exposeGenMessage(text, "123", options);

        InlineKeyboardMarkup markup = (InlineKeyboardMarkup) message2.getReplyMarkup();
        List<InlineKeyboardRow> rows = markup.getKeyboard();

        List<String> buttonLetters = new ArrayList<>();
        for (InlineKeyboardRow row : rows) {
            for (InlineKeyboardButton btn : row) {
                buttonLetters.add(btn.getText());
            }
        }
        System.out.println(message2.getReplyMarkup());
        assert buttonLetters.size() == expectedLetters.size();
        for (int i = 0; i < expectedLetters.size(); i++) {
            assert buttonLetters.get(i).equals(expectedLetters.get(i));
        }

        for (int i = 0; i < expectedLetters.size(); i++) {
            assert buttonLetters.get(i).equals(expectedLetters.get(i));
        }
        assert message2.getChatId().equals("123");

    }

    @Test
    public void testProduce() {
        Update update = new Update();

        Chat chat = new Chat(123L, "");

        Message message = new Message();
        message.setText("Test update");
        message.setChat(chat);

        update.setMessage(message);

        Token token = new Token();
        Bot bot = new Bot(token.get());
        TelegramIO telegramIO = new TelegramIO();
        telegramIO.produce(update, bot);

        assert telegramIO.getText().equals("Test update");
        assert Objects.equals(telegramIO.getChatId(), "123");
    }
}
