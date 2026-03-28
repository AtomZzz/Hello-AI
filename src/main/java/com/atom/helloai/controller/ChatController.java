package com.atom.helloai.controller;

import org.springframework.ai.chat.ChatClient;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping
public class ChatController {

    private final ChatClient chatClient;

    public ChatController(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @GetMapping("/chat")
    public String chat(@RequestParam String message) {
        // 方式1：直接调用（最简单）
        return chatClient.call(message);
    }

    // 使用Prompt对象（更灵活）
    @PostMapping("/chat2")
    public String chatWithPrompt(@RequestBody String message) {
        Prompt prompt = new Prompt(new UserMessage(message));
        return chatClient.call(prompt).getResult().getOutput().toString();
    }

    // 健康检查接口
    @GetMapping("/health")
    public String health() {
        try {
            String response = chatClient.call("你好");
            return "✅ AI服务正常！模型响应：" + response.substring(0, Math.min(50, response.length()));
        } catch (Exception e) {
            return "❌ AI服务异常：" + e.getMessage();
        }
    }



}