package com.english1000.app;

import android.content.Context;
import android.content.SharedPreferences;

public class FontSettings {

    private static final String PREFS = "font_settings";

    private final SharedPreferences preferences;

    public FontSettings(Context context) {
        preferences = context.getSharedPreferences(
                PREFS,
                Context.MODE_PRIVATE
        );
    }

    public void saveSize(int size) {
        int safeSize = Math.max(12, Math.min(size, 30));

        preferences.edit()
                .putInt("font_size", safeSize)
                .apply();
    }

    public int getSize() {
        return preferences.getInt("font_size", 18);
    }

    public void increase() {
        saveSize(getSize() + 1);
    }

    public void decrease() {
        saveSize(getSize() - 1);
    }
}
