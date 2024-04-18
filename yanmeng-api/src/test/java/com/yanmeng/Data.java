package com.yanmeng;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.NoArgsConstructor;

import java.util.List;

@NoArgsConstructor
@lombok.Data
public class Data {
    @JsonProperty("uuid")
    private String uuid;
    @JsonProperty("need_to_buy")
    private Boolean needToBuy;
    @JsonProperty("course")
    private CourseDTO course;
    @JsonProperty("delivery")
    private String delivery;
    @JsonProperty("course_no")
    private String courseNo;
    @JsonProperty("outline_number")
    private String outlineNumber;
    @JsonProperty("outline_name")
    private String outlineName;
    @JsonProperty("outlines")
    private List<OutlinesDTO> outlines;

    @NoArgsConstructor
    @lombok.Data
    public static class CourseDTO {
        @JsonProperty("uuid")
        private String uuid;
        @JsonProperty("name")
        private String name;
        @JsonProperty("origin_price")
        private Integer originPrice;
        @JsonProperty("image")
        private String image;
        @JsonProperty("valid_end_time")
        private String validEndTime;
        @JsonProperty("spu")
        private SpuDTO spu;
        @JsonProperty("delivery_id")
        private String deliveryId;
        @JsonProperty("product_category")
        private String productCategory;
        @JsonProperty("product_type")
        private String productType;
        @JsonProperty("delivery_name")
        private String deliveryName;

        @NoArgsConstructor
        @lombok.Data
        public static class SpuDTO {
            @JsonProperty("uuid")
            private String uuid;
            @JsonProperty("product_number")
            private String productNumber;
            @JsonProperty("product_name")
            private String productName;
            @JsonProperty("type")
            private String type;
            @JsonProperty("product_id")
            private String productId;
        }
    }

    @NoArgsConstructor
    @lombok.Data
    public static class OutlinesDTO {
        @JsonProperty("chapter_id")
        private String chapterId;
        @JsonProperty("name")
        private String name;
        @JsonProperty("is_last_answer")
        private Boolean isLastAnswer;
        @JsonProperty("stage_id")
        private String stageId;
        @JsonProperty("stage_name")
        private String stageName;
        @JsonProperty("sections")
        private List<SectionsDTO> sections;

        @NoArgsConstructor
        @lombok.Data
        public static class SectionsDTO {
            @JsonProperty("mold")
            private String mold;
            @JsonProperty("name")
            private String name;
            @JsonProperty("is_plan")
            private Boolean isPlan;
            @JsonProperty("unit_id")
            private String unitId;
            @JsonProperty("add_time")
            private String addTime;
            @JsonProperty("stage_id")
            private String stageId;
            @JsonProperty("plan_time")
            private String planTime;
            @JsonProperty("unit_name")
            private String unitName;
            @JsonProperty("stage_name")
            private String stageName;
            @JsonProperty("class_hours")
            private Integer classHours;
            @JsonProperty("nature_status")
            private String natureStatus;
            @JsonProperty("course_section_id")
            private String courseSectionId;
            @JsonProperty("materials")
            private List<?> materials;
            @JsonProperty("class_test")
            private List<?> classTest;
            @JsonProperty("chapter_test")
            private ChapterTestDTO chapterTest;
            @JsonProperty("is_last_point")
            private Boolean isLastPoint;
            @JsonProperty("learning_state")
            private Integer learningState;
            @JsonProperty("percent")
            private String percent;
            @JsonProperty("question_count")
            private Integer questionCount;
            @JsonProperty("resources")
            private ResourcesDTO resources;
            @JsonProperty("questions")
            private List<String> questions;
            @JsonProperty("study_count")
            private Integer studyCount;
            @JsonProperty("last_answer_question_id")
            private String lastAnswerQuestionId;
            @JsonProperty("is_last_answer")
            private Boolean isLastAnswer;

            @NoArgsConstructor
            @lombok.Data
            public static class ChapterTestDTO {
                @JsonProperty("paper_id")
                private String paperId;
                @JsonProperty("paper_name")
                private String paperName;
                @JsonProperty("paper_intid")
                private Integer paperIntid;
            }

            @NoArgsConstructor
            @lombok.Data
            public static class ResourcesDTO {
                @JsonProperty("questions")
                private List<QuestionsDTO> questions;
                @JsonProperty("videos")
                private List<VideosDTO> videos;

                @NoArgsConstructor
                @lombok.Data
                public static class QuestionsDTO {
                    @JsonProperty("question_num")
                    private Integer questionNum;
                    @JsonProperty("question_uuid")
                    private String questionUuid;
                }

                @NoArgsConstructor
                @lombok.Data
                public static class VideosDTO {
                    @JsonProperty("title")
                    private String title;
                    @JsonProperty("img")
                    private String img;
                    @JsonProperty("video")
                    private String video;
                    @JsonProperty("video_id")
                    private String videoId;
                    @JsonProperty("hasvideo")
                    private Integer hasvideo;
                    @JsonProperty("order_idx")
                    private Integer orderIdx;
                    @JsonProperty("is_last_view")
                    private Boolean isLastView;
                    @JsonProperty("learning_state")
                    private Integer learningState;
                    @JsonProperty("is_collect")
                    private Boolean isCollect;
                }
            }
        }
    }
}
