package com.english1000.app;

import android.content.Context;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class WordRepository {

    public static List<Word> loadWords(Context context) {
        List<Word> list = new ArrayList<>();

        try {
            InputStream input =
                    context.getAssets().open("words.txt");

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(input, "UTF-8")
            );

            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|", 4);

                if (parts.length == 4) {
                    list.add(new Word(
                            parts[0].trim(),
                            parts[1].trim(),
                            parts[2].trim(),
                            parts[3].trim()
                    ));
                }
            }

            reader.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
