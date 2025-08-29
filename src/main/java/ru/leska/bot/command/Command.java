package ru.leska.bot.command;

import org.telegram.telegrambots.meta.api.objects.Update;
import ru.leska.bot.EchoBot;

public interface Command {
    void execute(Update update, EchoBot bot);
}
