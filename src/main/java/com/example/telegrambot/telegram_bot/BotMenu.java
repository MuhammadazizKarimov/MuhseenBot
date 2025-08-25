package com.example.telegrambot.telegram_bot;

import io.github.natanimn.BotContext;
import io.github.natanimn.types.keyboard.InlineKeyboardButton;
import io.github.natanimn.types.keyboard.InlineKeyboardMarkup;
import jakarta.persistence.criteria.CriteriaBuilder;

public class BotMenu {
    public static void startMenu(BotContext context,long chatId){
        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        inlineKeyboardMarkup.addKeyboard(
                new InlineKeyboardButton("Admin sifatida kirish","password"),
                new InlineKeyboardButton("Mahsulotlarni ko'rish", "products"),
                new InlineKeyboardButton("Men haqimda ", "profile"),
                new InlineKeyboardButton("Bot Sozlamalari","setting"),
                new InlineKeyboardButton("Biz haqimizda " ,"aboutus"),
                new InlineKeyboardButton("Oqaga ","back")
        );
        context.sendMessage(chatId,"Asosiy  Menyu   ").replyMarkup(inlineKeyboardMarkup).exec();
    }
    public static void viewProduct(BotContext botContext, Long chatId){
        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        inlineKeyboardMarkup.addKeyboard(
                new InlineKeyboardButton("Futbolkalar","t-shirt"),
                new InlineKeyboardButton("Shimlar","jeans"),
                new InlineKeyboardButton("Poyabzallar","shoes"),
                new InlineKeyboardButton("Aksesuarlar","other"),
                new InlineKeyboardButton("Orqaga","back")
        );
        botContext.sendMessage(chatId,"Mahsulotlar Bo'limi").replyMarkup(inlineKeyboardMarkup).exec();

    }



    public static void engMenu(BotContext context, long chatId) {
        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        inlineKeyboardMarkup.addKeyboard(
                new InlineKeyboardButton("Login as Admin", "password"),
                new InlineKeyboardButton("View Products", "products"),
                new InlineKeyboardButton("About Me", "profile"),
                new InlineKeyboardButton("Bot Settings", "setting"),
                new InlineKeyboardButton("About Us", "aboutus"),
                new InlineKeyboardButton("Back", "back")
        );
        context.sendMessage(chatId, "Main Menu").replyMarkup(inlineKeyboardMarkup).exec();
    }
    public static void rusMenu(BotContext context, long chatId) {
        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        inlineKeyboardMarkup.addKeyboard(
                new InlineKeyboardButton("Войти как Админ", "password"),
                new InlineKeyboardButton("Посмотреть продукты", "products"),
                new InlineKeyboardButton("Обо мне", "profile"),
                new InlineKeyboardButton("Настройки бота", "setting"),
                new InlineKeyboardButton("О нас", "aboutUs"),
                new InlineKeyboardButton("Назад", "back")
        );
        context.sendMessage(chatId, "Главное меню").replyMarkup(inlineKeyboardMarkup).exec();
    }


    public static void settingMenu(BotContext context, Long chatId){
        InlineKeyboardMarkup inlineKeyboardMarkup =  new InlineKeyboardMarkup();
        inlineKeyboardMarkup.addKeyboard(
                new InlineKeyboardButton("Tilni o'zgartirish","language"),
                new InlineKeyboardButton("Orqaga","back")
        );
        context.sendMessage(chatId,"Sozlamalar Menyusi").replyMarkup(inlineKeyboardMarkup).exec();
    }
}
