package com.english1000.app;

public class BookProgress {

    private int totalWords;
    private int readWords;

    public BookProgress(int totalWords) {
        this.totalWords = Math.max(0, totalWords);
        this.readWords = 0;
    }

    public void updatePage(int page, int wordsPerPage) {
        readWords = Math.min(
                totalWords,
                Math.max(0, page * wordsPerPage)
        );
    }

    public int getReadWords() {
        return readWords;
    }

    public int getTotalWords() {
        return totalWords;
    }

    public int getPercent() {
        if (totalWords == 0) return 0;

        return (int) (readWords * 100f / totalWords);
    }
}
