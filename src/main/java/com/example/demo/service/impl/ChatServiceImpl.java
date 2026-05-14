//package com.example.demo.service.impl;
//
//import com.alibaba.cloud.ai.dashscope.chat.DashScopeChatOptions;
//import com.example.demo.service.ChatService;
//import org.springframework.ai.chat.client.ChatClient;
//import org.springframework.stereotype.Service;
//
//@Service
//public class ChatServiceImpl implements ChatService {
//
//    private final ChatClient chatClient;
//
//    public ChatServiceImpl(ChatClient.Builder chatClientBuilder) {
//        this.chatClient = chatClientBuilder
//                .defaultSystem("你是一名专业、友好、简洁的中文智能助手，请根据用户问题回答。")
//                .defaultOptions(
//                        DashScopeChatOptions.builder()
//                                .withTopP(0.7)
//                                .build()
//                )
//                .build();
//    }
//
//    @Override
//    public String chat(String message) {
//        return chatClient.prompt(message)
//                .call()
//                .content();
//    }
//}


package com.example.demo.service.impl;

import com.alibaba.cloud.ai.dashscope.chat.DashScopeChatOptions;
import com.example.demo.model.dto.ChatRequestDTO;
import com.example.demo.model.vo.ChatResponseVO;
import com.example.demo.service.ChatService;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChatServiceImpl implements ChatService {

    private final ChatClient chatClient;
    private final StringRedisTemplate stringRedisTemplate;

    // 构造函数注入
    public ChatServiceImpl(ChatClient.Builder chatClientBuilder,
                           StringRedisTemplate stringRedisTemplate) {
        this.chatClient = chatClientBuilder
                .defaultSystem("你是一名专业、友好、简洁的中文智能助手，请严格根据用户的历史对话内容回答问题。")
                .defaultOptions(
                        DashScopeChatOptions.builder()
                                .topP(0.7)
                                .build()
                )
                .build();
        this.stringRedisTemplate = stringRedisTemplate;
    }

    @Override
    public String chat(String message) {
        return chatClient.prompt(message).call().content();
    }

    @Override
    public ChatResponseVO chat(ChatRequestDTO requestDTO) {
        String sessionId = requestDTO.getSessionId();
        String message = requestDTO.getMessage();
        String redisKey = "chat:session:" + sessionId;

        // 1. 读取 Redis 中的历史对话
        List<String> records = stringRedisTemplate.opsForList().range(redisKey, 0, -1);
        System.out.println("【DEBUG】Redis 读取到的历史对话：" + records);

        // 拼接历史对话（如果有）
        String historyText = "";
        if (records != null && !records.isEmpty()) {
            historyText = String.join("\n", records);
        }
        System.out.println("【DEBUG】拼接后的历史文本：" + historyText);

        // 2. 构造模型能识别的提示词（格式更明确）
        String finalPrompt = """
                以下是你和用户的历史对话记录：
                %s
                
                用户现在的问题：%s
                请你严格根据上面的历史对话内容，回答用户的问题。
                """.formatted(historyText, message);
        System.out.println("【DEBUG】发送给模型的完整 Prompt：\n" + finalPrompt);

        // 3. 调用模型
        String answer = chatClient.prompt(finalPrompt).call().content();

        // 4. 把当前对话写入 Redis（带日志，方便排查）
        String recordText = "用户: " + message + "\n助手: " + answer;
        stringRedisTemplate.opsForList().rightPush(redisKey, recordText);
        System.out.println("【DEBUG】✅ 已成功写入 Redis：" + recordText);

        // 5. 限制只保留最近 3 轮对话（避免过长）
        Long size = stringRedisTemplate.opsForList().size(redisKey);
        if (size != null && size > 3) {
            stringRedisTemplate.opsForList().trim(redisKey, size - 3, -1);
        }

        return new ChatResponseVO(message, answer);
    }
}