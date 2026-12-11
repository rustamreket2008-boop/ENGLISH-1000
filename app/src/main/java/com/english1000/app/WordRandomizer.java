package com.english1000.app;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class WordRandomizer {

    private WordRandomizer() {
    }

    public static List<Word> getRandomWords(
            List<Word> words, int count) {

        List<Word> result = new ArrayList<>();

        if (words == null || words.isEmpty() || count <= 0) {
            return result;
        }

        List<Word> shuffled = new ArrayList<>(words);

        Collections.shuffle(shuffled);

        int limit = Math.min(count, shuffled.size());

        for (int i = 0; i < limit; i++) {
            result.add(shuffled.get(i));
        }

        return result;
    }
}
