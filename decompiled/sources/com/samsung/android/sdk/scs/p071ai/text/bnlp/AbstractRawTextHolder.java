package com.samsung.android.sdk.scs.p071ai.text.bnlp;

/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractRawTextHolder {
    protected int position;
    protected String rawText;

    public AbstractRawTextHolder() {
    }

    public int endPosition() {
        return length() + this.position;
    }

    public int getPosition() {
        return this.position;
    }

    public String getRawText() {
        return this.rawText;
    }

    public int length() {
        String str = this.rawText;
        if (str == null) {
            return 0;
        }
        return str.length();
    }

    public void setPosition(int i11) {
        this.position = i11;
    }

    public void setRawText(String str) {
        this.rawText = str;
    }

    public String subRawText(int i11) {
        String str = this.rawText;
        if (str == null) {
            return null;
        }
        return str.substring(i11);
    }

    public AbstractRawTextHolder(String str) {
        this.rawText = str;
    }

    public String subRawText(int i11, int i12) {
        String str = this.rawText;
        if (str == null) {
            return null;
        }
        return str.substring(i11, i12);
    }

    public AbstractRawTextHolder(String str, int i11) {
        this.rawText = str;
        this.position = i11;
    }
}
