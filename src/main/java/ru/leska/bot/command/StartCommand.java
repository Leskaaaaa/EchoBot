package ru.leska.bot.command;

import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import ru.leska.bot.EchoBot;

public class StartCommand implements Command {

    @Override
    public void execute(Update update, EchoBot bot) {
        String startCommand = """
                Этот бот позволяет узнать свой ID в мессенджере Telegram.
                Для этого используйте команду /myid
                """;

        SendMessage message = SendMessage.builder()
                .chatId(update.getMessage().getChatId())
                .text(startCommand)
                .build();

        try {
            bot.execute(message);
        } catch (TelegramApiException e) {
            throw new RuntimeException(e);
        }
    }
}
