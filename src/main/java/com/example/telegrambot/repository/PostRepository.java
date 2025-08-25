package com.example.telegrambot.repository;

import com.example.telegrambot.model.Post;
import com.example.telegrambot.model.PostStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PostRepository extends JpaRepository<Post, String> {
    Optional<Post> findByStatusAndChatId(PostStatus status, Long chatId);
    List<Post> findAllByStatus(PostStatus status);

}