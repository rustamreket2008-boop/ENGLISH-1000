package com.english1000.app;

public class QuizQuestion {

    private final String question;
    private final String[] options;
    private final int correctAnswer;

    public QuizQuestion(
            String question,
            String[] options,
            int correctAnswer) {

        this.question = question;
        this.options = options.clone();
        this.correctAnswer = correctAnswer;
    }

    public String getQuestion() {
        return question;
    }

    public String[] getOptions() {
        return options.clone();
    }

    public boolean isCorrect(int answer) {
        return answer == correctAnswer;
    }

    public int getCorrectAnswer() {
        return correctAnswer;
    }
}
