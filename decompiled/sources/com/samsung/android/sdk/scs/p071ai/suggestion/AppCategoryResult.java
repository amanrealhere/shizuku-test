package com.samsung.android.sdk.scs.p071ai.suggestion;

/* JADX INFO: loaded from: classes2.dex */
public class AppCategoryResult {
    private int mCategoryId;
    private String mCategoryString;
    private String mPackageName;

    private AppCategoryResult() {
    }

    public static AppCategoryResult create() {
        return new AppCategoryResult();
    }

    public int getCategoryId() {
        return this.mCategoryId;
    }

    public String getCategoryString() {
        return this.mCategoryString;
    }

    public String getPackageName() {
        return this.mPackageName;
    }

    public void setCategoryId(int i11) {
        this.mCategoryId = i11;
    }

    public void setCategoryString(String str) {
        this.mCategoryString = str;
    }

    public void setPackageName(String str) {
        this.mPackageName = str;
    }
}
