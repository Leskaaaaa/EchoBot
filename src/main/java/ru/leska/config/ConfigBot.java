package ru.leska.config;

import lombok.Getter;

@Getter
public class ConfigBot {
    private final String username;
    private final String token;

    public ConfigBot() {
        this.token = System.getenv("BOT_TOKEN");
        this.username = System.getenv("BOT_USERNAME");
    }
}
