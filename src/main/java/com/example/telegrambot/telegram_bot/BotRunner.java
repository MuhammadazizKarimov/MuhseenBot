package com.example.telegrambot.telegram_bot;


import io.github.natanimn.BotClient;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class BotRunner implements CommandLineRunner {
    private final BotListener botListener;

    @Override
    public void run(String... args) throws Exception {
        BotClient  bot  = MuhseenBot.getBot();

        bot.onMessage(filter -> filter.commands("start"),(context,message) -> {
            botListener.onStart(context,message);
        });


        bot.onCallback(filter -> filter.commands("password"),(context, callbackQuery)-> {
            botListener.onPassword(context,callbackQuery);
        });
        bot.onCallback(filter -> filter.commands("products"),(context,callbackQuery)->{
            botListener.viewProduct(context,callbackQuery);
        });
        bot.onCallback(filter -> filter.commands("profile"),(context,callbackQuery)->{
            botListener.onViewProfile(context,callbackQuery);
        });
        bot.onCallback(filter -> filter.commands("setting"),(context,callbackQuery)->{
            botListener.onSetting(context,callbackQuery);
        });
        bot.onMessage(filter -> filter.commands("aboutUs"),(context,message)->{
            botListener.onAboutUs(context,message);
        });
        bot.onCallback(filter -> filter.commands("setting"),(context,callbackQuery)->{
            botListener.onSetting(context,callbackQuery);
        });
        bot.onMessage(filter -> filter.commands("aboutUs"),(context,message)->{
            botListener.onAboutUs(context,message);
        });

        bot.startPolling();

    }
}
