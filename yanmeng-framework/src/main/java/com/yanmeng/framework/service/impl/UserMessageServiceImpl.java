package com.yanmeng.framework.service.impl;

import com.yanmeng.common.base.service.UserMessageBaseService;
import com.yanmeng.common.domain.entity.TUserMessage;
import com.yanmeng.framework.service.UserMessageService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserMessageServiceImpl implements UserMessageService {
    private final UserMessageBaseService userMessageBaseService;
    @Override
    public void sendMessage(TUserMessage tUserMessage) {

    }
}
