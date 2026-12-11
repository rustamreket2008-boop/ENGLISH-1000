package com.english1000.app;

public class Word {

    private final String number;
    private final String english;
    private final String pronunciation;
    private final String tajik;

    public Word(String number, String english,
                String pronunciation, String tajik) {
        this.number = number;
        this.english = english;
        this.pronunciation = pronunciation;
        this.tajik = tajik;
    }

    public String getNumber() {
        return number;
    }

    public String getEnglish() {
        return english;
    }

    public String getPronunciation() {
        return pronunciation;
    }

    public String getTajik() {
        return tajik;
    }
}
