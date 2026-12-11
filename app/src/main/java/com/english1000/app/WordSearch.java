package com.english1000.app;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class WordSearch {

    public static List<Word> search(
            List<Word> words, String query) {

        List<Word> result = new ArrayList<>();

        if (words == null || query == null) {
            return result;
        }

        String text = query.trim().toLowerCase(Locale.ROOT);

        if (text.isEmpty()) {
            return result;
        }

        for (Word word : words) {
            if (word.getEnglish().toLowerCase(Locale.ROOT)
                    .contains(text)
                    || word.getTajik().toLowerCase(Locale.ROOT)
                    .contains(text)
                    || word.getPronunciation().toLowerCase(Locale.ROOT)
                    .contains(text)) {

                result.add(word);
            }
        }

        return result;
    }
}
