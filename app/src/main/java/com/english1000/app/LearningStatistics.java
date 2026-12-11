package com.english1000.app;

import android.content.Context;
import android.content.SharedPreferences;

public class LearningStatistics {

    private static final String PREFS = "learning_statistics";

    private final SharedPreferences preferences;

    public LearningStatistics(Context context) {
        preferences = context.getSharedPreferences(
                PREFS, Context.MODE_PRIVATE
        );
    }

    public void saveLearnedWords(int count) {
        preferences.edit()
                .putInt("learned_words", Math.max(0, count))
                .apply();
    }

    public int getLearnedWords() {
        return preferences.getInt("learned_words", 0);
    }

    public void saveCorrectAnswers(int count) {
        preferences.edit()
                .putInt("correct_answers", Math.max(0, count))
                .apply();
    }

    public int getCorrectAnswers() {
        return preferences.getInt("correct_answers", 0);
    }

    public void reset() {
        preferences.edit().clear().apply();
    }
}
