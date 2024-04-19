package com.yanmeng.common.utils;

import com.yanmeng.common.domain.dto.Question;
import com.yanmeng.common.domain.dto.Subject;
import com.yanmeng.common.domain.dto.UserInfo;
import com.yanmeng.common.domain.entity.TQuestion;
import com.yanmeng.common.domain.entity.TQuestionOption;
import com.yanmeng.common.domain.entity.TSubject;
import com.yanmeng.common.domain.entity.TUser;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class ObjectUtils {

    public static Question toQuestion(TQuestion tQuestion, List<TQuestionOption> tQuestionOptionList){
        List<Question.Option> optionList = new ArrayList<>();
        tQuestionOptionList.forEach(i -> {
            optionList.add(toQuestionOption(i));
        });
        return Question.builder()
                .id(tQuestion.getId())
                .content(tQuestion.getContent())
                .optionList(optionList)
                .build();
    }

    public static Question.Option toQuestionOption(TQuestionOption tQuestionOption){
        return Question.Option.builder()
                .id(tQuestionOption.getId())
                .content(tQuestionOption.getContent())
                .isCorrect(tQuestionOption.getIsCorrect())
                .build();
    }

    public static UserInfo toUserInfo(TUser tUser, String school){
        UserInfo userInfo = toUserInfo(tUser);
        userInfo.setSchool(school);
        return userInfo;
    }

    public static UserInfo toUserInfo(TUser tUser){
        return UserInfo.builder()
                .userId(tUser.getId())
                .username(tUser.getUsername())
                .nickname(tUser.getNickname())
                .avatar(tUser.getAvatar())
                .sex(tUser.getSex())
                .email(tUser.getEmail())
                .phone(tUser.getPhone())
                .build();
    }

    public static TUser toTUser(UserInfo userInfo){
        return TUser.builder()
                .id(userInfo.getUserId())
                .avatar(userInfo.getAvatar())
                .sex(userInfo.getSex())
                .phone(userInfo.getPhone())
                .email(userInfo.getEmail())
                .nickname(userInfo.getNickname())
                .username(userInfo.getUsername())
                .build();
    }

    public static Subject toSubject(TSubject i) {
        return Subject.builder()
                .id(i.getId())
                .name(i.getName())
                .build();
    }
}
