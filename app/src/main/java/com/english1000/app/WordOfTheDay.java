package com.english1000.app;

import java.util.List;
import java.util.Calendar;

public class WordOfTheDay {

    private WordOfTheDay() {
    }

    public static Word getToday(List<Word> words) {
        if (words == null || words.isEmpty()) {
            return null;
        }

        int day = Calendar.getInstance()
                .get(Calendar.DAY_OF_YEAR);

        int index = day % words.size();

        return words.get(index);
    }
}
