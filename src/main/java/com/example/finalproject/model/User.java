package com.example.finalproject.model;

import java.util.ArrayList;

public class User {
    private int id;
    private String questionText;
    private ArrayList<String> options;
    private String correctAnswer;

    public User() {
    }

    public User(int id, String questionText, ArrayList<String> options, String correctAnswer) {
        this.id = id;
        this.questionText = questionText;
        this.options = options;
        this.correctAnswer = correctAnswer;
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getQuestionText() {
        return questionText;
    }
    public void setQuestionText(String questionText) {
        this.questionText = questionText;
    }
    public ArrayList<String> getOptions() {
        return options;
    }
    public void setOptions(ArrayList<String> options) {
        this.options = options;
    }
    public String getCorrectAnswer() {
        return correctAnswer;
    }
    public void setCorrectAnswer(String correctAnswer) {
        this.correctAnswer = correctAnswer;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("User{");
        sb.append("id=").append(id);
        sb.append(", questionText=").append(questionText);
        sb.append(", options=").append(options);
        sb.append(", correctAnswer=").append(correctAnswer);
        sb.append('}');
        return sb.toString();
    }


}
