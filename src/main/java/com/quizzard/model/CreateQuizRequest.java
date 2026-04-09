package com.quizzard.model;

import java.util.List;

public class CreateQuizRequest {
    private List<Question> questions;

    public List<Question> getQuestions() { return questions; }
    public void setQuestions(List<Question> questions) { this.questions = questions; }
}
