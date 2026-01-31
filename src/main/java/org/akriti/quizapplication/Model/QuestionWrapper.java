package org.akriti.quizapplication.Model;

import lombok.Data;

@Data
public class QuestionWrapper
{
    private int id;
    private String difficulty;
    private String option1;
    private String option2;
    private String option3;

    public QuestionWrapper(String questionTitle, int id, String option1, String option2, String option3) {
        this.difficulty = difficulty;
        this.id = id;
        this.option1 = option1;
        this.option2 = option2;
        this.option3 = option3;
    }
}
