package com.english1000.app;

import android.content.Context;
import android.content.SharedPreferences;

public class BookSettings {

    private static final String PREFS = "english_book_settings";

    private final SharedPreferences preferences;

    public BookSettings(Context context) {
        preferences = context.getSharedPreferences(
                PREFS, Context.MODE_PRIVATE
        );
    }

    public void savePage(int page) {
        preferences.edit()
                .putInt("last_page", page)
                .apply();
    }

    public int getLastPage() {
        return preferences.getInt("last_page", 0);
    }

    public void saveNightMode(boolean enabled) {
        preferences.edit()
                .putBoolean("night_mode", enabled)
                .apply();
    }

    public boolean isNightMode() {
        return preferences.getBoolean("night_mode", false);
    }

    public void saveFontSize(int size) {
        preferences.edit()
                .putInt("font_size", size)
                .apply();
    }

    public int getFontSize() {
        return preferences.getInt("font_size", 17);
    }
}
