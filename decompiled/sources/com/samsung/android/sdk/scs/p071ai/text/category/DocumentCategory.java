package com.samsung.android.sdk.scs.p071ai.text.category;

/* JADX INFO: loaded from: classes2.dex */
public class DocumentCategory {
    private long categoryId;
    private String categoryName;
    private double categoryScore;

    public static DocumentCategory create() {
        return new DocumentCategory();
    }

    public long getId() {
        return this.categoryId;
    }

    public String getName() {
        return this.categoryName;
    }

    public double getScore() {
        return this.categoryScore;
    }

    public void setId(Long l11) {
        this.categoryId = l11.longValue();
    }

    public void setName(String str) {
        this.categoryName = str;
    }

    public void setScore(double d11) {
        this.categoryScore = d11;
    }
}
