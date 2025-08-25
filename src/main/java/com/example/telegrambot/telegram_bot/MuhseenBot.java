package com.example.telegrambot.telegram_bot;

import io.github.natanimn.BotClient;


public class MuhseenBot {
    private static BotClient botClient;

    private MuhseenBot() {
    }

    public static BotClient getBot() {
        if (botClient == null) {
            String TOKEN = "7419175869:AAHkgG26ZZhrqK-D_Svp62xwANhAr2AGaCE";
            botClient = new BotClient(TOKEN);
            return botClient;

        }
        return botClient;
    }
}
