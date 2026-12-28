package com.samsung.android.sdk.scs.p071ai.text.category;

/* JADX INFO: loaded from: classes2.dex */
public class DocumentSimilarity {
    private boolean isSimilar;
    private double similarityScore;

    public static DocumentSimilarity create() {
        return new DocumentSimilarity();
    }

    public double getScore() {
        return this.similarityScore;
    }

    public boolean isSimilar() {
        return this.isSimilar;
    }

    public void setScore(double d11) {
        this.similarityScore = d11;
    }

    public void setSimilarity(boolean z9) {
        this.isSimilar = z9;
    }
}
