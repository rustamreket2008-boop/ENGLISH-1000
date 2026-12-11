package com.english1000.app;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class WordCategoryManager {

    public static List<Word> filter(
            List<Word> words, String category) {

        List<Word> result = new ArrayList<>();

        if (words == null || category == null) {
            return result;
        }

        if (category.equals("Ҳамаи калимаҳо")) {
            return new ArrayList<>(words);
        }

        for (Word word : words) {
            String text = (
                    word.getEnglish() + " " + word.getTajik()
            ).toLowerCase(Locale.ROOT);

            if (matches(text, category)) {
                result.add(word);
            }
        }

        return result;
    }

    private static boolean matches(
            String text, String category) {

        switch (category) {
            case "Оила":
                return containsAny(text,
                        "family", "mother", "father",
                        "sister", "brother", "модар",
                        "падар", "оила");

            case "Мактаб":
                return containsAny(text,
                        "school", "teacher", "student",
                        "book", "school", "мактаб",
                        "муаллим", "донишҷӯ");

            case "Хӯрок":
                return containsAny(text,
                        "food", "apple", "bread",
                        "water", "milk", "нон",
                        "об", "хӯрок");

            case "Сафар":
                return containsAny(text,
                        "travel", "car", "train",
                        "plane", "bus", "сафар",
                        "мошин");

            case "Табиат":
                return containsAny(text,
                        "tree", "flower", "river",
                        "sun", "nature", "табиат",
                        "дарахт");

            case "Кор":
                return containsAny(text,
                        "work", "job", "office",
                        "business", "кор");

            case "Ҳаёти рӯзмарра":
                return containsAny(text,
                        "house", "home", "morning",
                        "night", "day", "хона");

            default:
                return false;
        }
    }

    private static boolean containsAny(
            String text, String... words) {

        for (String word : words) {
            if (text.contains(word)) {
                return true;
            }
        }

        return false;
    }
}
