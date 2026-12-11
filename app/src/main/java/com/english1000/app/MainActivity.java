
package com.english1000.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.widget.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class MainActivity extends Activity {

    private final List<Word> words = new ArrayList<>();
    private List<Word> displayedWords = new ArrayList<>();

    private BookSettings settings;
    private FavoritesManager favorites;
    private ReadingHistory history;
    private BookProgress progress;
    private LearningStatistics statistics;
    private FontSettings fontSettings;

    private LinearLayout root;
    private LinearLayout pageContent;
    private TextView pageNumber;
    private TextView progressText;
    private FrameLayout pageFrame;

    private int currentPage = 0;
    private int pageCount = 1;
    private float startX;

    private boolean nightMode;
    private boolean showingFavorites = false;
    private boolean showingSearch = false;

    private static final int WORDS_PER_PAGE = 10;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        settings = new BookSettings(this);
        favorites = new FavoritesManager(this);
        history = new ReadingHistory(this);
        statistics = new LearningStatistics(this);
        fontSettings = new FontSettings(this);

        nightMode = settings.isNightMode();

        words.addAll(WordRepository.loadWords(this));

        currentPage = settings.getLastPage();

        progress = new BookProgress(words.size());
        displayedWords.addAll(words);

        updatePageCount();

        currentPage = Math.max(
                0, Math.min(currentPage, pageCount - 1)
        );

        buildScreen();
        showPage(false);
    }

    private void updatePageCount() {
        pageCount = Math.max(
                1,
                (displayedWords.size() + WORDS_PER_PAGE - 1)
                        / WORDS_PER_PAGE
        );
    }

    private int backgroundColor() {
        return BookTheme.getBackground(nightMode);
    }

    private int paperColor() {
        return BookTheme.getPaper(nightMode);
    }

    private int textColor() {
        return BookTheme.getText(nightMode);
    }

    private void buildScreen() {

        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(16), dp(15), dp(16), dp(15));
        root.setBackgroundColor(backgroundColor());

        setContentView(root);

        TextView title = new TextView(this);
        title.setText("📚 ENGLISH-1000");
        title.setTextColor(Color.rgb(220, 175, 85));
        title.setTextSize(27);
        title.setTypeface(Typeface.DEFAULT_BOLD);
        title.setGravity(Gravity.CENTER);
        root.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("1000 калима • 100 саҳифа");
        subtitle.setTextColor(Color.LTGRAY);
        subtitle.setGravity(Gravity.CENTER);
        subtitle.setTextSize(13);
        root.addView(subtitle);

        LinearLayout tools = new LinearLayout(this);
        tools.setGravity(Gravity.CENTER);
        tools.setOrientation(LinearLayout.HORIZONTAL);

        addToolButton(tools, "🔎", this::openSearch);
        addToolButton(tools, "⭐", this::showFavorites);
        addToolButton(tools, "📝", this::startQuiz);
        addToolButton(tools, "📊", this::showStatistics);
        addToolButton(tools, "⚙", this::showSettings);

        root.addView(tools);

        TextView hint = new TextView(this);
        hint.setText("← Барои варақгардонӣ ангушт занед →");
        hint.setTextColor(Color.LTGRAY);
        hint.setTextSize(12);
        hint.setGravity(Gravity.CENTER);
        hint.setPadding(0, dp(10), 0, dp(10));
        root.addView(hint);

        pageFrame = new FrameLayout(this);
        pageFrame.setBackground(createBackground(
                paperColor(), 16, Color.rgb(174, 126, 48)
        ));

        LinearLayout book = new LinearLayout(this);
        book.setOrientation(LinearLayout.VERTICAL);
        book.setPadding(dp(18), dp(18), dp(18), dp(18));

        TextView bookTitle = new TextView(this);
        bookTitle.setText("ENGLISH • ТОҶИКӢ");
        bookTitle.setTextColor(textColor());
        bookTitle.setTextSize(19);
        bookTitle.setTypeface(Typeface.DEFAULT_BOLD);
        bookTitle.setGravity(Gravity.CENTER);
        book.addView(bookTitle);

        pageNumber = new TextView(this);
        pageNumber.setTextColor(Color.rgb(174, 126, 48));
        pageNumber.setGravity(Gravity.CENTER);
        pageNumber.setTextSize(13);
        pageNumber.setPadding(0, dp(8), 0, dp(12));
        book.addView(pageNumber);

        ScrollView scroll = new ScrollView(this);

        pageContent = new LinearLayout(this);
        pageContent.setOrientation(LinearLayout.VERTICAL);

        scroll.addView(pageContent);

        book.addView(scroll, new LinearLayout.LayoutParams(
                -1, 0, 1
        ));

        progressText = new TextView(this);
        progressText.setTextColor(textColor());
        progressText.setGravity(Gravity.CENTER);
        progressText.setPadding(0, dp(12), 0, 0);
        book.addView(progressText);

        pageFrame.addView(book);

        root.addView(pageFrame, new LinearLayout.LayoutParams(
                -1, 0, 1
        ));

        pageFrame.setOnTouchListener((v, event) -> {
            switch (event.getAction()) {
                case MotionEvent.ACTION_DOWN:
                    startX = event.getX();
                    return true;

                case MotionEvent.ACTION_UP:
                    float difference = event.getX() - startX;

                    if (Math.abs(difference) > dp(45)) {
                        if (difference < 0) {
                            nextPage();
                        } else {
                            previousPage();
                        }
                    }
                    return true;
            }
            return true;
        });

        TextView footer = new TextView(this);
        footer.setText("ENGLISH-1000  •  Омӯзиши ҳаррӯза");
        footer.setTextColor(Color.rgb(174, 126, 48));
        footer.setGravity(Gravity.CENTER);
        footer.setPadding(0, dp(12), 0, 0);
        root.addView(footer);
    }

    private void addToolButton(
            LinearLayout parent, String text, Runnable action) {

        Button button = new Button(this);
        button.setText(text);
        button.setTextSize(17);
        button.setPadding(dp(3), 0, dp(3), 0);
        button.setOnClickListener(v -> action.run());

        parent.addView(button, new LinearLayout.LayoutParams(
                0, dp(48), 1
        ));
    }

    private void showPage(boolean animate) {

        updatePageCount();

        currentPage = Math.max(
                0, Math.min(currentPage, pageCount - 1)
        );

        Runnable update = () -> {
            pageContent.removeAllViews();

            int start = currentPage * WORDS_PER_PAGE;
            int end = Math.min(
                    start + WORDS_PER_PAGE,
                    displayedWords.size()
            );

            for (int i = start; i < end; i++) {
                addWord(displayedWords.get(i));
            }

            pageNumber.setText(
                    "САҲИФА " + (currentPage + 1)
                            + " / " + pageCount
            );

            progress.updatePage(currentPage, WORDS_PER_PAGE);

            progressText.setText(
                    "Пешрафт: " + progress.getPercent() + "%"
            );

            settings.savePage(currentPage);
            history.addPage(currentPage + 1);

            if (!showingFavorites && !showingSearch) {
                statistics.saveLearnedWords(
                        Math.min(
                                words.size(),
                                (currentPage + 1) * WORDS_PER_PAGE
                        )
                );
            }
        };

        if (animate) {
            PageTurnAnimator.animate(pageFrame, update);
        } else {
            update.run();
        }
    }

    private void addWord(Word word) {

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(dp(12), dp(9), dp(12), dp(9));

        GradientDrawable background = createBackground(
                nightMode
                        ? Color.rgb(45, 48, 57)
                        : Color.rgb(250, 243, 224),
                10,
                Color.rgb(210, 190, 150)
        );

        card.setBackground(background);

        TextView english = new TextView(this);
        english.setText(
                word.getNumber() + ".  " + word.getEnglish()
        );
        english.setTextColor(textColor());
        english.setTextSize(fontSettings.getSize());
        english.setTypeface(Typeface.DEFAULT_BOLD);

        card.addView(english);

        TextView pronunciation = new TextView(this);
        pronunciation.setText(
                "🔊  " + word.getPronunciation()
        );
        pronunciation.setTextColor(
                Color.rgb(174, 126, 48)
        );
        pronunciation.setTextSize(13);
        card.addView(pronunciation);

        TextView tajik = new TextView(this);
        tajik.setText(word.getTajik());
        tajik.setTextColor(textColor());
        tajik.setTextSize(fontSettings.getSize() - 1);
        card.addView(tajik);

        Button favoriteButton = new Button(this);

        favoriteButton.setText(
                favorites.isFavorite(word.getNumber())
                        ? "★ Дар дӯстдоштаҳо"
                        : "☆ Ба дӯстдоштаҳо"
        );

        favoriteButton.setTextSize(10);

        favoriteButton.setOnClickListener(v -> {
            if (favorites.isFavorite(word.getNumber())) {
                favorites.remove(word.getNumber());
                favoriteButton.setText("☆ Ба дӯстдоштаҳо");
            } else {
                favorites.add(word.getNumber());
                favoriteButton.setText("★ Дар дӯстдоштаҳо");
            }
        });

        card.addView(favoriteButton);

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                        -1, -2
                );

        params.bottomMargin = dp(9);

        pageContent.addView(card, params);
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

    private void openSearch() {

        EditText input = new EditText(this);
        input.setSingleLine(true);
        input.setHint("Калимаи англисӣ ё тоҷикӣ...");

        new AlertDialogBuilder(this)
                .showSearch(input);
    }

    private class AlertDialogBuilder {

        private final Activity activity;

        AlertDialogBuilder(Activity activity) {
            this.activity = activity;
        }

        void showSearch(EditText input) {
            new android.app.AlertDialog.Builder(activity)
                    .setTitle("Ҷустуҷӯи калима")
                    .setView(input)
                    .setPositiveButton("Ҷустуҷӯ", (d, w) -> {
                        List<Word> result =
                                WordSearch.search(
                                        words,
                                        input.getText().toString()
                                );

                        displayedWords.clear();
                        displayedWords.addAll(result);

                        showingSearch = true;
                        showingFavorites = false;
                        currentPage = 0;

                        showPage(false);
                    })
                    .setNegativeButton("Бекор", null)
                    .show();
        }
    }

    private void showFavorites() {

        Set<String> saved = favorites.getAll();

        displayedWords.clear();

        for (Word word : words) {
            if (saved.contains(word.getNumber())) {
                displayedWords.add(word);
            }
        }

        showingFavorites = true;
        showingSearch = false;
        currentPage = 0;

        showPage(false);

        Toast.makeText(
                this,
                "Дӯстдоштаҳо: " + displayedWords.size(),
                Toast.LENGTH_SHORT
        ).show();
    }

    private void startQuiz() {

        QuizManager quiz = new QuizManager(words);

        if (words.size() < 4) {
            Toast.makeText(
                    this, "Калимаҳо кофӣ нестанд",
                    Toast.LENGTH_SHORT
            ).show();
            return;
        }

        quiz.reset();

        showQuizQuestion(quiz, 0, 5);
    }

    private void showQuizQuestion(
            QuizManager quiz, int questionNumber, int total) {

        if (questionNumber >= total) {
            statistics.saveCorrectAnswers(
                    statistics.getCorrectAnswers()
                            + quiz.getScore()
            );

            new android.app.AlertDialog.Builder(this)
                    .setTitle("Натиҷаи тест")
                    .setMessage(
                            "Ҷавобҳои дуруст: "
                                    + quiz.getScore()
                                    + " аз " + total
                    )
                    .setPositiveButton("Хуб", null)
                    .show();

            return;
        }

        QuizQuestion question = quiz.createQuestion();

        if (question == null) return;

        String[] options = question.getOptions();

        new android.app.AlertDialog.Builder(this)
                .setTitle(
                        "Тест " + (questionNumber + 1)
                                + " / " + total
                )
                .setMessage(
                        "Тарҷумаи ин калима чист?\n\n"
                                + question.getQuestion()
                )
                .setSingleChoiceItems(
                        options, -1,
                        (dialog, selected) -> {
                            boolean correct =
                                    quiz.checkAnswer(
                                            question, selected
                                    );

                            dialog.dismiss();

                            Toast.makeText(
                                    this,
                                    correct
                                            ? "Офарин! Ҷавоби дуруст!"
                                            : "Ҷавоби нодуруст",
                                    Toast.LENGTH_SHORT
                            ).show();

                            showQuizQuestion(
                                    quiz,
                                    questionNumber + 1,
                                    total
                            );
                        }
                )
                .setCancelable(false)
                .show();
    }

    private void showStatistics() {

        String message =
                "Калимаҳои омӯхташуда: "
                        + statistics.getLearnedWords()
                        + "\nҶавобҳои дуруст: "
                        + statistics.getCorrectAnswers()
                        + "\nТаърихи хондан: "
                        + history.getHistory().size()
                        + " саҳифа";

        new android.app.AlertDialog.Builder(this)
                .setTitle("📊 Омори омӯзиш")
                .setMessage(message)
                .setPositiveButton("Хуб", null)
                .show();
    }

    private void showSettings() {

        String[] options = {
                "Ҳолати шабона",
                "Калон кардани ҳарф",
                "Хурд кардани ҳарф",
                "Калимаи рӯз",
                "Ҳамаи калимаҳо"
        };

        new android.app.AlertDialog.Builder(this)
                .setTitle("⚙ Танзимот")
                .setItems(options, (dialog, which) -> {

                    switch (which) {

                        case 0:
                            nightMode = !nightMode;
                            settings.saveNightMode(nightMode);
                            buildScreen();
                            showPage(false);
                            break;

                        case 1:
                            fontSettings.increase();
                            showPage(false);
                            break;

                        case 2:
                            fontSettings.decrease();
                            showPage(false);
                            break;

                        case 3:
                            Word today =
                                    WordOfTheDay.getToday(words);

                            if (today != null) {
                                new android.app.AlertDialog.Builder(this)
                                        .setTitle("Калимаи рӯз")
                                        .setMessage(
                                                today.getEnglish()
                                                        + "\n"
                                                        + today.getPronunciation()
                                                        + "\n"
                                                        + today.getTajik()
                                        )
                                        .setPositiveButton("Хуб", null)
                                        .show();
                            }
                            break;

                        case 4:
                            displayedWords.clear();
                            displayedWords.addAll(words);

                            showingFavorites = false;
                            showingSearch = false;
                            currentPage = 0;

                            showPage(false);
                            break;
                    }
                })
                .show();
    }

    private GradientDrawable createBackground(
            int color, int radius, int strokeColor) {

        GradientDrawable drawable =
                new GradientDrawable();

        drawable.setColor(color);
        drawable.setCornerRadius(dp(radius));
        drawable.setStroke(dp(1), strokeColor);

        return drawable;
    }

    private int dp(float value) {
        return (int) (
                value * getResources()
                        .getDisplayMetrics().density
        );
    }

    @Override
    public void onBackPressed() {

        if (showingFavorites || showingSearch) {

            displayedWords.clear();
            displayedWords.addAll(words);

            showingFavorites = false;
            showingSearch = false;
            currentPage = 0;

            showPage(false);

        } else {
            super.onBackPressed();
        }
    }
}
