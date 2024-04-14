package com.yanmeng.common.utils;

import com.yanmeng.common.domain.dto.Question;
import com.yanmeng.common.domain.entity.TQuestion;
import com.yanmeng.common.domain.entity.TQuestionOption;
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
                .content(tQuestionOption.getContent())
                .isCorrect(tQuestionOption.getIsCorrect())
                .build();
    }

}
