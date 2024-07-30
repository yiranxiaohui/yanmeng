package com.yanmeng.controller.chat;

import com.yanmeng.common.domain.Result;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/chat/user")
public class UserChatController {

    public Result<String> sendMessage() {

        return Result.ok();
    }

}
