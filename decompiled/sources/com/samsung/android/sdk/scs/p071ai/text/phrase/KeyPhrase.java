package com.samsung.android.sdk.scs.p071ai.text.phrase;

/* JADX INFO: loaded from: classes2.dex */
public class KeyPhrase {
    private double phraseScore;
    private String phraseText;

    public static KeyPhrase create() {
        return new KeyPhrase();
    }

    public double getScore() {
        return this.phraseScore;
    }

    public String getString() {
        return this.phraseText;
    }

    public void setScore(double d11) {
        this.phraseScore = d11;
    }

    public void setString(String str) {
        this.phraseText = str;
    }
}
