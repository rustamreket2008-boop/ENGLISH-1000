package com.english1000.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends Activity {

    private final int BACKGROUND = Color.rgb(24, 20, 16);
    private final int PAPER = Color.rgb(244, 231, 202);
    private final int INK = Color.rgb(48, 37, 27);
    private final int GOLD = Color.rgb(174, 126, 48);
    private final int MUTED = Color.rgb(112, 91, 66);

    private final List<Word> words = new ArrayList<>();

    private LinearLayout pageContent;
    private FrameLayout pageFrame;
    private TextView pageNumber;
    private TextView progressText;

    private int currentPage = 0;
    private int pageCount = 1;
    private float startX;

    private static class Word {
        String number, english, pronunciation, tajik;

        Word(String n, String e, String p, String t) {
            number = n;
            english = e;
            pronunciation = p;
            tajik = t;
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().setStatusBarColor(BACKGROUND);
        getWindow().setNavigationBarColor(BACKGROUND);

        loadWords();
        pageCount = Math.max(1, (words.size() + 9) / 10);

        buildScreen();
        showPage(false);
    }

    private void loadWords() {
        try {
            InputStream input = getAssets().open("words.txt");
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(input, "UTF-8")
            );

            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|", 4);

                if (parts.length == 4) {
                    words.add(new Word(
                            parts[0].trim(),
                            parts[1].trim(),
                            parts[2].trim(),
                            parts[3].trim()
                    ));
                }
            }

            reader.close();

        } catch (Exception e) {
            Toast.makeText(this,
                    "Хатогӣ дар words.txt",
                    Toast.LENGTH_LONG).show();
        }
    }

    private void buildScreen() {
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER_HORIZONTAL);
        root.setPadding(dp(14), dp(12), dp(14), dp(12));
        root.setBackgroundColor(BACKGROUND);

        setContentView(root);

        LinearLayout header = new LinearLayout(this);
        header.setGravity(Gravity.CENTER);
        header.setOrientation(LinearLayout.HORIZONTAL);

        ImageView logo = new ImageView(this);
        logo.setImageResource(R.drawable.logo);
        logo.setScaleType(ImageView.ScaleType.FIT_CENTER);

        header.addView(logo, new LinearLayout.LayoutParams(
                dp(55), dp(55)));

        LinearLayout titles = new LinearLayout(this);
        titles.setOrientation(LinearLayout.VERTICAL);
        titles.setPadding(dp(10), 0, 0, 0);

        TextView title = new TextView(this);
        title.setText("ENGLISH-1000");
        title.setTextColor(PAPER);
        title.setTextSize(21);
        title.setTypeface(null, Typeface.BOLD);

        TextView subtitle = new TextView(this);
        subtitle.setText("YOUR ENGLISH WORD BOOK");
        subtitle.setTextColor(GOLD);
        subtitle.setTextSize(10);
        subtitle.setLetterSpacing(0.12f);

        titles.addView(title);
        titles.addView(subtitle);

        header.addView(titles);
        root.addView(header);

        TextView hint = new TextView(this);
        hint.setText("←  ВАРАҚРО БО АНГУШТ ГУЗАРОНЕД  →");
        hint.setTextColor(GOLD);
        hint.setTextSize(10);
        hint.setGravity(Gravity.CENTER);
        hint.setPadding(0, dp(12), 0, dp(12));

        root.addView(hint);

        LinearLayout book = new LinearLayout(this);
        book.setOrientation(LinearLayout.VERTICAL);
        book.setPadding(dp(14), dp(16), dp(14), dp(16));
        book.setBackground(paperBackground());

        LinearLayout.LayoutParams bookParams =
                new LinearLayout.LayoutParams(-1, 0, 1);

        root.addView(book, bookParams);

        TextView bookTitle = new TextView(this);
        bookTitle.setText("ENGLISH VOCABULARY");
        bookTitle.setTextColor(GOLD);
        bookTitle.setTextSize(13);
        bookTitle.setTypeface(null, Typeface.BOLD);
        bookTitle.setGravity(Gravity.CENTER);
        book.addView(bookTitle);

        View line = new View(this);
        line.setBackgroundColor(GOLD);

        LinearLayout.LayoutParams lineParams =
                new LinearLayout.LayoutParams(-1, dp(1));

        lineParams.setMargins(0, dp(10), 0, dp(10));
        book.addView(line, lineParams);

        pageNumber = new TextView(this);
        pageNumber.setTextColor(MUTED);
        pageNumber.setTextSize(11);
        pageNumber.setGravity(Gravity.CENTER);
        pageNumber.setPadding(0, 0, 0, dp(8));

        book.addView(pageNumber);

        pageFrame = new FrameLayout(this);

        book.addView(pageFrame,
                new LinearLayout.LayoutParams(-1, 0, 1));

        pageContent = new LinearLayout(this);
        pageContent.setOrientation(LinearLayout.VERTICAL);

        pageFrame.addView(pageContent,
                new FrameLayout.LayoutParams(-1, -1));

        progressText = new TextView(this);
        progressText.setTextColor(MUTED);
        progressText.setTextSize(10);
        progressText.setGravity(Gravity.CENTER);
        progressText.setPadding(0, dp(8), 0, 0);

        book.addView(progressText);

        View bottomLine = new View(this);
        bottomLine.setBackgroundColor(GOLD);

        LinearLayout.LayoutParams bottomParams =
                new LinearLayout.LayoutParams(-1, dp(1));

        bottomParams.setMargins(0, dp(10), 0, dp(8));
        book.addView(bottomLine, bottomParams);

        TextView footer = new TextView(this);
        footer.setText("✦  LEARN • READ • REMEMBER  ✦");
        footer.setTextColor(GOLD);
        footer.setTextSize(10);
        footer.setGravity(Gravity.CENTER);

        root.addView(footer,
                new LinearLayout.LayoutParams(-1, dp(38)));

        View.OnTouchListener swipeListener = (v, event) -> {
            switch (event.getAction()) {
                case MotionEvent.ACTION_DOWN:
                    startX = event.getX();
                    return true;

                case MotionEvent.ACTION_UP:
                    float difference = event.getX() - startX;

                    if (difference < -70) {
                        nextPage();
                    } else if (difference > 70) {
                        previousPage();
                    }

                    return true;
            }

            return true;
        };

        pageFrame.setOnTouchListener(swipeListener);
        pageContent.setOnTouchListener(swipeListener);
    }

    private void showPage(boolean animate) {
        pageContent.removeAllViews();

        int start = currentPage * 10;
        int end = Math.min(start + 10, words.size());

        if (words.isEmpty()) {
            TextView empty = makeText(
                    "Калимаҳо ёфт нашуданд.",
                    16, INK, true
            );
            pageContent.addView(empty);
        } else {
            for (int i = start; i < end; i++) {
                addWord(words.get(i));
            }
        }

        pageNumber.setText(
                "САҲИФА  " + (currentPage + 1) +
                "  /  " + pageCount
        );

        int percent = words.isEmpty() ? 0 :
                (int) ((end * 100f) / words.size());

        progressText.setText(
                "ПЕШРАФТ: " + percent + "%"
        );

        if (animate) {
            TranslateAnimation animation =
                    new TranslateAnimation(
                            dp(35), 0, 0, 0
                    );
            animation.setDuration(280);
            pageContent.startAnimation(animation);
        }
    }

    private void addWord(Word word) {
        LinearLayout item = new LinearLayout(this);
        item.setOrientation(LinearLayout.VERTICAL);
        item.setPadding(dp(8), dp(5), dp(8), dp(5));

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(-1, -2);

        params.setMargins(0, dp(2), 0, dp(2));
        pageContent.addView(item, params);

        LinearLayout top = new LinearLayout(this);
        top.setOrientation(LinearLayout.HORIZONTAL);
        top.setGravity(Gravity.CENTER_VERTICAL);

        TextView number = makeText(
                word.number + ".", 13, GOLD, true
        );

        TextView english = makeText(
                word.english, 17, INK, true
        );

        english.setPadding(dp(8), 0, 0, 0);

        top.addView(number);
        top.addView(english);

        item.addView(top);

        TextView pronunciation = makeText(
                word.pronunciation, 11, MUTED, false
        );
        pronunciation.setPadding(dp(25), 0, 0, 0);
        item.addView(pronunciation);

        TextView tajik = makeText(
                word.tajik, 13, INK, false
        );
        tajik.setPadding(dp(25), 0, 0, 0);
        item.addView(tajik);

        View separator = new View(this);
        separator.setBackgroundColor(
                Color.rgb(218, 203, 174)
        );

        LinearLayout.LayoutParams sepParams =
                new LinearLayout.LayoutParams(-1, dp(1));

        sepParams.setMargins(0, dp(3), 0, 0);
        item.addView(separator, sepParams);

        item.setOnTouchListener((v, event) -> {
            switch (event.getAction()) {
                case MotionEvent.ACTION_DOWN:
                    startX = event.getRawX();
                    return true;

                case MotionEvent.ACTION_UP:
                    float diff = event.getRawX() - startX;

                    if (diff < -70) nextPage();
                    else if (diff > 70) previousPage();

                    return true;
            }
            return true;
        });
    }

    private TextView makeText(
            String value, float size, int color, boolean bold) {

        TextView text = new TextView(this);
        text.setText(value);
        text.setTextSize(size);
        text.setTextColor(color);

        if (bold) {
            text.setTypeface(null, Typeface.BOLD);
        }

        return text;
    }

    private void nextPage() {
        if (currentPage < pageCount - 1) {
            currentPage++;
            showPage(true);
        }
    }

    private void previousPage() {
        if (currentPage > 0) {
            currentPage--;
            showPage(true);
        }
    }

    private GradientDrawable paperBackground() {
        GradientDrawable bg = new GradientDrawable();
        bg.setColor(PAPER);
        bg.setCornerRadius(dp(5));
        bg.setStroke(dp(3), GOLD);
        return bg;
    }

    private int dp(float value) {
        return (int) (value * getResources()
                .getDisplayMetrics().density + 0.5f);
    }
}
