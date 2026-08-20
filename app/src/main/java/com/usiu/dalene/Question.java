package com.usiu.dalene;

/**
 * Represents a single true/false quiz question.
 */
public class Question {

    // Resource ID for the question text (stored in strings.xml)
    private int textResId;

    // Correct answer (true or false)
    private boolean answerTrue;

    public Question(int textResId, boolean answerTrue) {
        this.textResId = textResId;
        this.answerTrue = answerTrue;
    }

    public int getTextResId() {
        return textResId;
    }

    public void setTextResId(int textResId) {
        this.textResId = textResId;
    }

    public boolean isAnswerTrue() {
        return answerTrue;
    }

    public void setAnswerTrue(boolean answerTrue) {
        this.answerTrue = answerTrue;
    }
}
