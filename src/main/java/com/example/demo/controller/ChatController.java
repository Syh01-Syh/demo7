//package com.example.demo.controller;
//
//import com.example.demo.model.dto.ChatRequestDTO;
//import com.example.demo.model.vo.ChatResponseVO;
//import com.example.demo.service.ChatService;
//import org.springframework.web.bind.annotation.*;
//import com.example.demo.common.Result;
//@RestController
//@RequestMapping("/api/chat")
//public class ChatController {
//
//    private final ChatService chatService;
//
//    public ChatController(ChatService chatService) {
//        this.chatService = chatService;
//    }
//
//    @PostMapping
//    public Result<ChatResponseVO> chat(@RequestBody ChatRequestDTO requestDTO) {
//        String answer = chatService.chat(requestDTO.getMessage());
//        ChatResponseVO responseVO = new ChatResponseVO(requestDTO.getMessage(), answer);
//        return Result.success(responseVO);
//    }
//}


package com.example.demo.controller;

import com.example.demo.model.dto.ChatRequestDTO;
import com.example.demo.model.vo.ChatResponseVO;
import com.example.demo.service.ChatService;
import com.example.demo.common.Result;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @PostMapping
    public Result<ChatResponseVO> chat(@RequestBody ChatRequestDTO requestDTO) {
        // ✅ 这一行才是正确的！！！
        ChatResponseVO responseVO = chatService.chat(requestDTO);
        return Result.success(responseVO);
    }
}