package com.example.demo.service;

import com.example.demo.model.dto.ChatRequestDTO;
import com.example.demo.model.vo.ChatResponseVO;

public interface ChatService {
    String chat(String message);
    ChatResponseVO chat(ChatRequestDTO requestDTO);
}