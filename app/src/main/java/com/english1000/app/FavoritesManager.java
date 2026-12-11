package com.english1000.app;

import android.content.Context;
import android.content.SharedPreferences;

import java.util.HashSet;
import java.util.Set;

public class FavoritesManager {

    private static final String PREFS = "english_favorites";
    private static final String KEY = "favorite_words";

    private final SharedPreferences preferences;

    public FavoritesManager(Context context) {
        preferences = context.getSharedPreferences(
                PREFS, Context.MODE_PRIVATE
        );
    }

    public void add(String number) {
        Set<String> favorites = getAll();
        favorites.add(number);
        save(favorites);
    }

    public void remove(String number) {
        Set<String> favorites = getAll();
        favorites.remove(number);
        save(favorites);
    }

    public boolean isFavorite(String number) {
        return getAll().contains(number);
    }

    public Set<String> getAll() {
        return new HashSet<>(
                preferences.getStringSet(KEY, new HashSet<>())
        );
    }

    private void save(Set<String> favorites) {
        preferences.edit()
                .putStringSet(KEY, new HashSet<>(favorites))
                .apply();
    }
}
