package com.english1000.app;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class QuizManager {

    private final List<Word> words;
    private final Random random = new Random();

    private int score = 0;
    private int totalQuestions = 0;

    public QuizManager(List<Word> words) {
        this.words = new ArrayList<>(words);
    }

    public QuizQuestion createQuestion() {
        if (words.size() < 4) return null;

        Word correct = words.get(
                random.nextInt(words.size())
        );

        List<String> options = new ArrayList<>();
        options.add(correct.getTajik());

        while (options.size() < 4) {
            String option = words.get(
                    random.nextInt(words.size())
            ).getTajik();

            if (!options.contains(option)) {
                options.add(option);
            }
        }

        Collections.shuffle(options);

        int correctIndex = options.indexOf(correct.getTajik());

        return new QuizQuestion(
                correct.getEnglish(),
                options.toArray(new String[0]),
                correctIndex
        );
    }

    public boolean checkAnswer(
            QuizQuestion question, int answer) {

        totalQuestions++;

        boolean correct = question.isCorrect(answer);

        if (correct) score++;

        return correct;
    }

    public int getScore() {
        return score;
    }

    public int getTotalQuestions() {
        return totalQuestions;
    }

    public void reset() {
        score = 0;
        totalQuestions = 0;
    }
}
