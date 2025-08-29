package ru.leska;

import org.telegram.telegrambots.meta.TelegramBotsApi;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.updatesreceivers.DefaultBotSession;
import ru.leska.bot.EchoBot;
import ru.leska.bot.command.CommandDispatcher;
import ru.leska.config.ConfigBot;

public class Main {
    public static void main(String[] args) throws TelegramApiException {
        TelegramBotsApi botsApi = new TelegramBotsApi(DefaultBotSession.class);

        EchoBot bot = new EchoBot(new ConfigBot(), new CommandDispatcher());
        botsApi.registerBot(bot);
    }
}