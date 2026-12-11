package com.english1000.app;

public class WordCategory {

    private final String name;
    private final String icon;

    public WordCategory(String name, String icon) {
        this.name = name;
        this.icon = icon;
    }

    public String getName() {
        return name;
    }

    public String getIcon() {
        return icon;
    }

    public static WordCategory[] getDefaultCategories() {
        return new WordCategory[]{
                new WordCategory("Ҳамаи калимаҳо", "📚"),
                new WordCategory("Оила", "👨‍👩‍👧"),
                new WordCategory("Мактаб", "🎓"),
                new WordCategory("Хӯрок", "🍎"),
                new WordCategory("Сафар", "✈️"),
                new WordCategory("Табиат", "🌳"),
                new WordCategory("Кор", "💼"),
                new WordCategory("Ҳаёти рӯзмарра", "🏠")
        };
    }
}
