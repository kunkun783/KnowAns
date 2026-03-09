package com.ikun.pojo;

import lombok.Data;

@Data
public class Quiz {
    private Integer id;
    private String questionContent;
    private String optionA;
    private String optionB;
    private String optionC;
    private String optionD;
    private String correctAnswer;
    private String type;
}
