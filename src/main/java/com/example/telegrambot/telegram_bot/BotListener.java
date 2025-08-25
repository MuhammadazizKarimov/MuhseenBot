package com.example.telegrambot.telegram_bot;

import com.example.telegrambot.model.Post;
import com.example.telegrambot.model.PostStatus;
import com.example.telegrambot.repository.PostRepository;
import io.github.natanimn.BotContext;
import io.github.natanimn.enums.ParseMode;
import io.github.natanimn.types.keyboard.InlineKeyboardButton;
import io.github.natanimn.types.keyboard.InlineKeyboardMarkup;
import io.github.natanimn.types.updates.CallbackQuery;
import io.github.natanimn.types.updates.Message;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class BotListener {
    private final PostRepository postRepository;


    public void onStart(BotContext context, Message message)
    {

        BotMenu.startMenu(context,message.chat.id);
    }
    public void viewProduct(BotContext context, CallbackQuery callbackQuery){
        BotMenu.viewProduct(context,callbackQuery.message.chat.id);
    }

    public void onCreatePost(BotContext context, CallbackQuery callbackQuery){
        if(postRepository.findByStatusAndChatId(PostStatus.NEW,callbackQuery.message.chat.id).isEmpty()){
            Post post =  new Post();
            post.setId(UUID.randomUUID().toString());
            post.setChatId(callbackQuery.message.chat.id);
            post.setStatus(PostStatus.NEW);
            post.setFirstName(callbackQuery.from.first_name);
            post.setLastName(callbackQuery.from.last_name);
            post.setUsername(callbackQuery.from.username);
            postRepository.save(post);
        }
        context.sendMessage(callbackQuery.message.chat.id,"Created a ...\n Enter Title: ").exec();
    }
    public void onEnterPostDate(BotContext context, Message message){
        Optional<Post> postOptional = postRepository.findByStatusAndChatId(PostStatus.NEW,message.chat.id);
        if (postOptional.isPresent()){
            Post post = postOptional.get();
            if (post.getTitle() == null){
                post.setTitle(message.text);
                postRepository.save(post);
                context.sendMessage(message.chat.id, "Enter context:").exec();
            } else if (post.getContent() == null){
                post.setContent(message.text);
                post.setStatus(PostStatus.PUBLISHED);
                postRepository.save(post);
                StringBuilder text =new StringBuilder("Post created successfully");
                text.append("\n Title:").append(post.getTitle());
                text.append("\n Content:").append(post.getContent());
                context.sendMessage(message.chat.id,text.toString()).exec();
                BotMenu.startMenu(context,message.chat.id);
            }
        }
    }



    public void onPassword(BotContext context, CallbackQuery callbackQuery) {
        String userInput = callbackQuery.message.text; // Foydalanuvchi kiritgan parol
        String correctPassword = "1234"; // Hozircha qattiq kodlangan

        if (userInput.equals(correctPassword)) {
            List<Post> posts = postRepository.findAllByStatus(PostStatus.PUBLISHED);
            StringBuilder text = new StringBuilder();
            for(Post post: posts){
                text.append("<b>Title:</b>").append("<i>").append(post.getTitle()).append("</i>");
                text.append("\n <b>Content:</b>").append("</i>").append(post.getContent()).append("</i>");
                text.append("\n <b>Author:</b>").append(post.getFirstName()).append(" ").append(post.getLastName());
                if(post.getUsername() != null ){
                    text.append(" @").append(post.getUsername()).append(")");
                }
                text.append("\n\n");
            }
            context.sendMessage(callbackQuery.message.chat.id, text.toString())
                    .parseMode(ParseMode.HTML)
                    .exec();
            BotMenu.startMenu(context,callbackQuery.message.chat.id);

        } else {
            context.sendMessage(callbackQuery.message.chat.id,"Qayta urinib ko'ring");
        }
    }
    public void onCreatedPost(BotContext context, CallbackQuery callbackQuery){
        if(postRepository.findByStatusAndChatId(PostStatus.NEW,callbackQuery.message.chat.id).isEmpty()){
            Post post = new Post();
            post.setId(UUID.randomUUID().toString());
            post.setChatId(callbackQuery.message.chat.id);
            post.setStatus(PostStatus.NEW);
            post.setFirstName(callbackQuery.from.first_name);
            post.setLastName(callbackQuery.from.last_name);
            post.setUsername(callbackQuery.from.username);
            postRepository.save(post);
        }
        context.sendMessage(callbackQuery.message.chat.id,"Creating a Post ...\n Enter  a title:").exec();

    }

    public void onSetting(BotContext context, CallbackQuery callbackQuery) {
        long chatId = callbackQuery.message.chat.id;
        int messageId = (int) callbackQuery.message.message_id; // message_id bu Integer turida bo'ladi

        InlineKeyboardMarkup markup = new InlineKeyboardMarkup();
        markup.addKeyboard(
                new InlineKeyboardButton("🌐 Tilni o‘zgartirish", "change_language"),
                new InlineKeyboardButton("🔔 Bildirishnomalar", "notifications"),
                new InlineKeyboardButton("⬅️ Ortga", "back_to_main")
        );

        context.editMessageText("⚙️ <b>Bot Sozlamalari:</b>", chatId, messageId)
                .parseMode(ParseMode.HTML)
                .replyMarkup(markup)
                .exec();
    }

    public void onViewProfile(BotContext context, CallbackQuery callbackQuery) {
        long chatId = callbackQuery.message.chat.id;
        String firstName = callbackQuery.message.from.first_name != null ? callbackQuery.message.from.first_name : "Yo‘q";
        String lastName = callbackQuery.message.from.last_name != null ? callbackQuery.message.from.last_name : "Yo‘q";
        String username = callbackQuery.message.from.username != null ? "@" + callbackQuery.message.from.username : "Yo‘q";
        long userId = callbackQuery.message.from.id;

        String profileText = String.format("""
        👤 <b>Foydalanuvchi ma'lumotlari</b>

        ▫️ Ism: <b>%s</b>
        ▫️ Familiya: <b>%s</b>
        ▫️ Username: <b>%s</b>
        ▫️ Telegram ID: <code>%d</code>
        """, firstName, lastName, username, userId);

        context.sendMessage(chatId, profileText)
                .exec();
    }




    public void onViewPost(BotContext context,CallbackQuery callbackQuery){
        List<Post> posts = postRepository.findAllByStatus(PostStatus.PUBLISHED);
        StringBuilder text = new StringBuilder();
        for(Post post: posts){
            text.append("<b>Title:</b>").append("<i>").append(post.getTitle()).append("</i>");
            text.append("\n <b>Content:</b>").append("</i>").append(post.getContent()).append("</i>");
            text.append("\n <b>Author:</b>").append(post.getFirstName()).append(" ").append(post.getLastName());
            if(post.getUsername() != null ){
                text.append(" @").append(post.getUsername()).append(")");
            }
            text.append("\n\n");
        }
        context.sendMessage(callbackQuery.message.chat.id, text.toString())
                .parseMode(ParseMode.HTML)
                .exec();
        BotMenu.startMenu(context,callbackQuery.message.chat.id);
    }

    public void onAboutUs(BotContext context, Message message) {
        context.sendMessage(message.chat.id, "Bu bot KRUZ Bootcamp uchun ishlab chiqilgan.").exec();
    }





}
