package ru.leska.bot.command;

import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import ru.leska.bot.EchoBot;

public class MyIdCommand implements Command {

    @Override
    public void execute(Update update, EchoBot bot) {
        long id = update.getMessage().getChatId();
        String answerCommand = "Ваш id: %s";

        SendMessage message = SendMessage.builder()
                .chatId(id)
                .text(answerCommand.formatted(id))
                .build();

        try {
            bot.execute(message);
        } catch (TelegramApiException e) {
            throw new RuntimeException(e);
        }
    }
}
