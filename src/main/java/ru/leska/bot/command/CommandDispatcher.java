package ru.leska.bot.command;

import org.telegram.telegrambots.meta.api.objects.Update;
import ru.leska.bot.EchoBot;

import java.util.HashMap;
import java.util.Map;

public class CommandDispatcher {
    private final Map<String, Command> commands = new HashMap<>();

    public CommandDispatcher() {
        commands.put("/start", new StartCommand());
        commands.put("/myid", new MyIdCommand());
    }

    public void dispatch(String commandName, Update update, EchoBot bot) {
        Command command = commands.get(commandName.split("\\s")[0].toLowerCase());
        System.out.printf("Обработка команды %s", command);

        if (command != null) {
            command.execute(update, bot);
        } else {
            System.out.printf("Команда %s не была найдена!", commandName);
        }
    }
}
