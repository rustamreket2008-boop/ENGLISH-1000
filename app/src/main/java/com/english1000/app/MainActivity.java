package com.english1000.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends Activity {

    private final int BLACK = Color.rgb(8, 9, 13);
    private final int PAGE_COLOR = Color.rgb(20, 21, 27);
    private final int GOLD = Color.rgb(214, 174, 85);
    private final int WHITE = Color.rgb(245, 242, 232);
    private final int GRAY = Color.rgb(165, 165, 165);

    private final List<Word> words = new ArrayList<>();

    private LinearLayout mainLayout;
    private LinearLayout pageContent;
    private FrameLayout pageFrame;
    private TextView pageNumber;
    private TextView progressText;
    private ProgressBar progressBar;
    private Button previousButton;
    private Button nextButton;

    private int currentPage = 0;
    private int pageCount = 1;

    private static class Word {
        String number;
        String english;
        String pronunciation;
        String tajik;

        Word(String number, String english,
             String pronunciation, String tajik) {
            this.number = number;
            this.english = english;
            this.pronunciation = pronunciation;
            this.tajik = tajik;
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().setStatusBarColor(BLACK);
        getWindow().setNavigationBarColor(BLACK);

        loadWords();
        pageCount = Math.max(1, (words.size() + 19) / 20);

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
            Toast.makeText(
                    this,
                    "Хатогӣ дар кушодани words.txt",
                    Toast.LENGTH_LONG
            ).show();
        }
    }

    private void buildScreen() {
        mainLayout = new LinearLayout(this);
        mainLayout.setOrientation(LinearLayout.VERTICAL);
        mainLayout.setBackgroundColor(BLACK);
        mainLayout.setPadding(dp(16), dp(12), dp(16), dp(12));

        setContentView(mainLayout);

        createHeader();

        TextView sectionTitle = new TextView(this);
        sectionTitle.setText("THE ENGLISH BOOK");
        sectionTitle.setTextColor(GOLD);
        sectionTitle.setTextSize(12);
        sectionTitle.setTypeface(null, Typeface.BOLD);
        sectionTitle.setGravity(Gravity.CENTER);
        sectionTitle.setLetterSpacing(0.18f);

        mainLayout.addView(sectionTitle,
                new LinearLayout.LayoutParams(
                        -1, dp(32)
                ));

        createBook();
        createNavigation();
    }

    private void createHeader() {
        LinearLayout header = new LinearLayout(this);
        header.setOrientation(LinearLayout.HORIZONTAL);
        header.setGravity(Gravity.CENTER_VERTICAL);
        header.setPadding(0, dp(4), 0, dp(10));

        ImageView logo = new ImageView(this);

        try {
            logo.setImageResource(R.drawable.logo);
        } catch (Exception ignored) {
        }

        logo.setScaleType(ImageView.ScaleType.FIT_CENTER);

        header.addView(logo,
                new LinearLayout.LayoutParams(
                        dp(54), dp(54)
                ));

        LinearLayout titleBox = new LinearLayout(this);
        titleBox.setOrientation(LinearLayout.VERTICAL);
        titleBox.setPadding(dp(12), 0, 0, 0);

        TextView title = new TextView(this);
        title.setText("ENGLISH-1000");
        title.setTextColor(WHITE);
        title.setTextSize(21);
        title.setTypeface(null, Typeface.BOLD);

        TextView subtitle = new TextView(this);
        subtitle.setText("YOUR ENGLISH WORD BOOK");
        subtitle.setTextColor(GOLD);
        subtitle.setTextSize(9);
        subtitle.setLetterSpacing(0.12f);

        titleBox.addView(title);
        titleBox.addView(subtitle);

        header.addView(titleBox,
                new LinearLayout.LayoutParams(
                        0, -2, 1
                ));

        mainLayout.addView(header);
    }

    private void createBook() {
        LinearLayout book = new LinearLayout(this);
        book.setOrientation(LinearLayout.VERTICAL);
        book.setPadding(dp(12), dp(12), dp(12), dp(12));
        book.setBackground(createBackground(
                PAGE_COLOR, GOLD, 2, 18
        ));

        LinearLayout.LayoutParams bookParams =
                new LinearLayout.LayoutParams(-1, 0, 1);

        bookParams.setMargins(0, dp(8), 0, dp(8));
        mainLayout.addView(book, bookParams);

        LinearLayout pageHeader = new LinearLayout(this);
        pageHeader.setOrientation(LinearLayout.HORIZONTAL);
        pageHeader.setGravity(Gravity.CENTER_VERTICAL);

        TextView bookLabel = new TextView(this);
        bookLabel.setText("VOCABULARY");
        bookLabel.setTextColor(GOLD);
        bookLabel.setTextSize(12);
        bookLabel.setTypeface(null, Typeface.BOLD);

        pageNumber = new TextView(this);
        pageNumber.setTextColor(WHITE);
        pageNumber.setTextSize(12);
        pageNumber.setGravity(Gravity.END);

        pageHeader.addView(bookLabel,
                new LinearLayout.LayoutParams(0, -2, 1));
        pageHeader.addView(pageNumber);

        book.addView(pageHeader);

        View line = new View(this);
        line.setBackgroundColor(GOLD);

        LinearLayout.LayoutParams lineParams =
                new LinearLayout.LayoutParams(-1, dp(1));

        lineParams.setMargins(0, dp(10), 0, dp(8));
        book.addView(line, lineParams);

        pageFrame = new FrameLayout(this);

        LinearLayout.LayoutParams frameParams =
                new LinearLayout.LayoutParams(-1, 0, 1);

        book.addView(pageFrame, frameParams);

        pageContent = new LinearLayout(this);
        pageContent.setOrientation(LinearLayout.VERTICAL);
        pageContent.setPadding(0, dp(4), 0, dp(4));

        pageFrame.addView(pageContent,
                new FrameLayout.LayoutParams(-1, -1));

        progressBar = new ProgressBar(
                this, null,
                android.R.attr.progressBarStyleHorizontal
        );

        progressBar.setMax(100);
        progressBar.setProgressTintList(
                android.content.res.ColorStateList.valueOf(GOLD)
        );

        LinearLayout.LayoutParams progressParams =
                new LinearLayout.LayoutParams(-1, dp(4));

        progressParams.setMargins(0, dp(8), 0, dp(4));
        book.addView(progressBar, progressParams);

        progressText = new TextView(this);
        progressText.setTextColor(GRAY);
        progressText.setTextSize(10);
        progressText.setGravity(Gravity.CENTER);

        book.addView(progressText);
    }

    private void createNavigation() {
        LinearLayout navigation = new LinearLayout(this);
        navigation.setOrientation(LinearLayout.HORIZONTAL);
        navigation.setGravity(Gravity.CENTER);
        navigation.setPadding(0, dp(8), 0, dp(4));

        previousButton = createButton("‹  PREVIOUS");
        nextButton = createButton("NEXT  ›");

        navigation.addView(previousButton,
                new LinearLayout.LayoutParams(0, dp(48), 1));

        View space = new View(this);
        navigation.addView(space,
                new LinearLayout.LayoutParams(dp(12), 1));

        navigation.addView(nextButton,
                new LinearLayout.LayoutParams(0, dp(48), 1));

        previousButton.setOnClickListener(v -> previousPage());
        nextButton.setOnClickListener(v -> nextPage());

        mainLayout.addView(navigation);
    }

    private Button createButton(String text) {
        Button button = new Button(this);
        button.setText(text);
        button.setTextColor(BLACK);
        button.setTextSize(12);
        button.setTypeface(null, Typeface.BOLD);
        button.setAllCaps(false);
        button.setBackground(createBackground(
                GOLD, GOLD, 1, 12
        ));
        return button;
    }

    private void showPage(boolean animate) {
        pageContent.removeAllViews();

        int start = currentPage * 20;
        int end = Math.min(start + 20, words.size());

        if (words.isEmpty()) {
            TextView empty = new TextView(this);
            empty.setText("Калимаҳо ёфт нашуданд.\nФайли words.txt-ро санҷед.");
            empty.setTextColor(WHITE);
            empty.setGravity(Gravity.CENTER);
            pageContent.addView(empty);
        } else {
            for (int i = start; i < end; i++) {
                addWordRow(words.get(i));
            }
        }

        pageNumber.setText(
                "PAGE " + (currentPage + 1) + " / " + pageCount
        );

        int percent = words.isEmpty()
                ? 0
                : (int) (((float) end / words.size()) * 100);

        progressBar.setProgress(percent);

        progressText.setText(
                "YOUR PROGRESS  •  " + percent + "%"
        );

        previousButton.setEnabled(currentPage > 0);
        nextButton.setEnabled(currentPage < pageCount - 1);

        previousButton.setAlpha(currentPage > 0 ? 1f : 0.4f);
        nextButton.setAlpha(
                currentPage < pageCount - 1 ? 1f : 0.4f
        );

        if (animate) {
            TranslateAnimation animation =
                    new TranslateAnimation(
                            0, 0, dp(20), 0
                    );

            animation.setDuration(250);
            pageContent.startAnimation(animation);

            AlphaAnimation fade = new AlphaAnimation(0f, 1f);
            fade.setDuration(250);
            pageContent.startAnimation(fade);
        }
    }

    private void addWordRow(Word word) {
        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.VERTICAL);
        row.setPadding(dp(10), dp(5), dp(10), dp(5));
        row.setBackground(createBackground(
                Color.rgb(27, 28, 35),
                Color.rgb(65, 57, 42),
                1, 10
        ));

        LinearLayout.LayoutParams rowParams =
                new LinearLayout.LayoutParams(-1, -2);

        rowParams.setMargins(0, dp(3), 0, dp(3));
        pageContent.addView(row, rowParams);

        LinearLayout top = new LinearLayout(this);
        top.setOrientation(LinearLayout.HORIZONTAL);
        top.setGravity(Gravity.CENTER_VERTICAL);

        TextView number = new TextView(this);
        number.setText(word.number + ".");
        number.setTextColor(GOLD);
        number.setTextSize(11);
        number.setTypeface(null, Typeface.BOLD);

        TextView english = new TextView(this);
        english.setText(word.english);
        english.setTextColor(WHITE);
        english.setTextSize(16);
        english.setTypeface(null, Typeface.BOLD);
        english.setPadding(dp(8), 0, 0, 0);

        top.addView(number);
        top.addView(english);

        row.addView(top);

        TextView pronunciation = new TextView(this);
        pronunciation.setText(word.pronunciation);
        pronunciation.setTextColor(GOLD);
        pronunciation.setTextSize(11);
        pronunciation.setPadding(dp(20), 0, 0, 0);

        row.addView(pronunciation);

        TextView tajik = new TextView(this);
        tajik.setText(word.tajik);
        tajik.setTextColor(GRAY);
        tajik.setTextSize(12);
        tajik.setPadding(dp(20), 0, 0, 0);

        row.addView(tajik);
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

    private GradientDrawable createBackground(
            int color, int strokeColor,
            int strokeWidth, int radius) {

        GradientDrawable drawable = new GradientDrawable();
        drawable.setColor(color);
        drawable.setCornerRadius(dp(radius));
        drawable.setStroke(dp(strokeWidth), strokeColor);

        return drawable;
    }

    private int dp(float value) {
        return (int) (value * getResources()
                .getDisplayMetrics().density + 0.5f);
    }
}
