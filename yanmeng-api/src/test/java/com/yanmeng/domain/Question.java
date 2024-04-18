package com.yanmeng.domain;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@NoArgsConstructor
@Data
public class Question {

    @JsonProperty("code")
    private Integer code;
    @JsonProperty("msg")
    private String msg;
    @JsonProperty("data")
    private DataDTO data;

    @NoArgsConstructor
    @Data
    public static class DataDTO {
        @JsonProperty("uuid")
        private String uuid;
        @JsonProperty("id")
        private Integer id;
        @JsonProperty("difficulty")
        private String difficulty;
        @JsonProperty("get_difficulty_display")
        private String getDifficultyDisplay;
        @JsonProperty("selected_count")
        private Integer selectedCount;
        @JsonProperty("title")
        private String title;
        @JsonProperty("old_exam")
        private Integer oldExam;
        @JsonProperty("suit_user")
        private String suitUser;
        @JsonProperty("getsources")
        private String getsources;
        @JsonProperty("label")
        private List<?> label;
        @JsonProperty("classification")
        private ClassificationDTO classification;
        @JsonProperty("question")
        private QuestionDTO question;
        @JsonProperty("library")
        private LibraryDTO library;
        @JsonProperty("chapter")
        private List<ChapterDTO> chapter;
        @JsonProperty("get_old_exam_display")
        private String getOldExamDisplay;
        @JsonProperty("source")
        private String source;
        @JsonProperty("has_sub")
        private Boolean hasSub;
        @JsonProperty("modified_time")
        private String modifiedTime;
        @JsonProperty("colleges")
        private List<?> colleges;
        @JsonProperty("years")
        private String years;
        @JsonProperty("points")
        private List<?> points;
        @JsonProperty("sources")
        private List<SourcesDTO> sources;
        @JsonProperty("user_answer")
        private List<?> userAnswer;
        @JsonProperty("collected")
        private Boolean collected;
        @JsonProperty("in_mistake_collection")
        private Boolean inMistakeCollection;
        @JsonProperty("in_collection")
        private Integer inCollection;
        @JsonProperty("is_mistake")
        private Boolean isMistake;
        @JsonProperty("stem")
        private String stem;
        @JsonProperty("option")
        private List<OptionDTO> option;
        @JsonProperty("typeid")
        private Integer typeid;
        @JsonProperty("analysis")
        private String analysis;
        @JsonProperty("rich_analysis")
        private String richAnalysis;
        @JsonProperty("knowledge")
        private List<String> knowledge;
        @JsonProperty("answer")
        private List<Integer> answer;
        @JsonProperty("has_video")
        private Integer hasVideo;
        @JsonProperty("video")
        private VideoDTO video;
        @JsonProperty("audio")
        private AudioDTO audio;
        @JsonProperty("source_exam")
        private String sourceExam;

        @NoArgsConstructor
        @Data
        public static class ClassificationDTO {
            @JsonProperty("uuid")
            private String uuid;
            @JsonProperty("name")
            private String name;
            @JsonProperty("template")
            private Integer template;
            @JsonProperty("get_template_display")
            private String getTemplateDisplay;
        }

        @NoArgsConstructor
        @Data
        public static class QuestionDTO {
            @JsonProperty("id")
            private Integer id;
            @JsonProperty("uuid")
            private String uuid;
            @JsonProperty("title")
            private String title;
            @JsonProperty("analysis")
            private String analysis;
            @JsonProperty("hasaudio")
            private Integer hasaudio;
            @JsonProperty("hasvideo")
            private Integer hasvideo;
            @JsonProperty("hasurl")
            private Integer hasurl;
            @JsonProperty("audio")
            private String audio;
            @JsonProperty("video")
            private String video;
            @JsonProperty("url")
            private String url;
            @JsonProperty("modified_time")
            private String modifiedTime;
            @JsonProperty("rich_analysis")
            private String richAnalysis;
            @JsonProperty("transverse")
            private Integer transverse;
            @JsonProperty("choices_set")
            private List<ChoicesSetDTO> choicesSet;
            @JsonProperty("right_answer")
            private List<String> rightAnswer;
            @JsonProperty("qtype")
            private Integer qtype;
            @JsonProperty("get_qtype_display")
            private String getQtypeDisplay;

            @NoArgsConstructor
            @Data
            public static class ChoicesSetDTO {
                @JsonProperty("uuid")
                private String uuid;
                @JsonProperty("body")
                private String body;
                @JsonProperty("add_time")
                private String addTime;
                @JsonProperty("modified_time")
                private String modifiedTime;
                @JsonProperty("is_answer")
                private Integer isAnswer;
                @JsonProperty("get_is_answer_display")
                private String getIsAnswerDisplay;
            }
        }

        @NoArgsConstructor
        @Data
        public static class LibraryDTO {
            @JsonProperty("uuid")
            private String uuid;
            @JsonProperty("name")
            private String name;
        }

        @NoArgsConstructor
        @Data
        public static class VideoDTO {
            @JsonProperty("title")
            private String title;
            @JsonProperty("img")
            private String img;
            @JsonProperty("video")
            private String video;
        }

        @NoArgsConstructor
        @Data
        public static class AudioDTO {
        }

        @NoArgsConstructor
        @Data
        public static class ChapterDTO {
            @JsonProperty("uuid")
            private String uuid;
            @JsonProperty("name")
            private String name;
            @JsonProperty("level")
            private Integer level;
            @JsonProperty("importance")
            private Integer importance;
            @JsonProperty("get_importance")
            private String getImportance;
        }

        @NoArgsConstructor
        @Data
        public static class SourcesDTO {
            @JsonProperty("id")
            private Integer id;
            @JsonProperty("source")
            private SourceDTO source;
            @JsonProperty("year")
            private String year;
            @JsonProperty("nu")
            private String nu;

            @NoArgsConstructor
            @Data
            public static class SourceDTO {
                @JsonProperty("id")
                private Integer id;
                @JsonProperty("name")
                private String name;
                @JsonProperty("kind")
                private Integer kind;
                @JsonProperty("exam_type")
                private Object examType;
                @JsonProperty("school_code")
                private String schoolCode;
                @JsonProperty("school")
                private String school;
                @JsonProperty("direction")
                private String direction;
            }
        }

        @NoArgsConstructor
        @Data
        public static class OptionDTO {
            @JsonProperty("uuid")
            private String uuid;
            @JsonProperty("abc")
            private String abc;
            @JsonProperty("content")
            private String content;
        }
    }
}
