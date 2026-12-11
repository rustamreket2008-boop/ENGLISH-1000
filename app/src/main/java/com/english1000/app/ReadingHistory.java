package com.english1000.app;

import android.content.Context;
import android.content.SharedPreferences;

import java.util.ArrayList;
import java.util.List;

public class ReadingHistory {

    private static final String PREFS = "reading_history";
    private static final String KEY = "pages";

    private final SharedPreferences preferences;

    public ReadingHistory(Context context) {
        preferences = context.getSharedPreferences(
                PREFS, Context.MODE_PRIVATE
        );
    }

    public void addPage(int page) {
        List<String> pages = getHistory();

        String value = String.valueOf(page);

        pages.remove(value);
        pages.add(0, value);

        if (pages.size() > 50) {
            pages.remove(pages.size() - 1);
        }

        preferences.edit()
                .putString(KEY, String.join(",", pages))
                .apply();
    }

    public List<String> getHistory() {
        String data = preferences.getString(KEY, "");

        List<String> result = new ArrayList<>();

        if (!data.isEmpty()) {
            for (String item : data.split(",")) {
                result.add(item);
            }
        }

        return result;
    }

    public void clear() {
        preferences.edit().remove(KEY).apply();
    }
}
