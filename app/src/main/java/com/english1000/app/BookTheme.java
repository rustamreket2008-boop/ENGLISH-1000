package com.english1000.app;

import android.graphics.Color;

public class BookTheme {

    public static final int BACKGROUND =
            Color.rgb(24, 20, 16);

    public static final int PAPER =
            Color.rgb(244, 231, 202);

    public static final int INK =
            Color.rgb(48, 37, 27);

    public static final int GOLD =
            Color.rgb(174, 126, 48);

    public static final int MUTED =
            Color.rgb(112, 91, 66);

    public static final int NIGHT_BACKGROUND =
            Color.rgb(12, 15, 22);

    public static final int NIGHT_PAPER =
            Color.rgb(35, 39, 48);

    public static final int NIGHT_TEXT =
            Color.rgb(235, 235, 235);

    private BookTheme() {
    }

    public static int getPaper(boolean nightMode) {
        return nightMode ? NIGHT_PAPER : PAPER;
    }

    public static int getText(boolean nightMode) {
        return nightMode ? NIGHT_TEXT : INK;
    }

    public static int getBackground(boolean nightMode) {
        return nightMode ? NIGHT_BACKGROUND : BACKGROUND;
    }
}
