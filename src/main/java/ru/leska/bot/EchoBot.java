package ru.leska.bot;

import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.objects.Update;
import ru.leska.bot.command.CommandDispatcher;
import ru.leska.config.ConfigBot;

public class EchoBot extends TelegramLongPollingBot {

    private final ConfigBot bot;
    private final CommandDispatcher commandDispatcher;

    public EchoBot(ConfigBot bot, CommandDispatcher commandDispatcher) {
        super(bot.getToken());
        this.bot = bot;
        this.commandDispatcher = commandDispatcher;
    }

    @Override
    public void onUpdateReceived(Update update) {
        if (!update.hasMessage() && !update.getMessage().hasText()) {
            System.out.println("В обновлении нет никакого текста!" + update.getUpdateId());
            return;
        }

        String message = update.getMessage().getText();

        commandDispatcher.dispatch(message, update, this);
    }

    @Override
    public String getBotUsername() {
        return bot.getUsername();
    }
}
