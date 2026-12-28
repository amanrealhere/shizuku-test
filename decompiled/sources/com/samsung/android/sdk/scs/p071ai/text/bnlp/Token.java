package com.samsung.android.sdk.scs.p071ai.text.bnlp;

/* JADX INFO: loaded from: classes2.dex */
public class Token extends AbstractRawTextHolder {
    protected String lemma;
    protected String mpTags;
    protected String posTag;
    protected String stem;

    public Token() {
    }

    public String getLemma() {
        return this.lemma;
    }

    public String getMpTags() {
        return this.mpTags;
    }

    public String getPosTag() {
        return this.posTag;
    }

    public String getStem() {
        return this.stem;
    }

    public void setLemma(String str) {
        this.lemma = str;
    }

    public void setMpTags(String str) {
        this.mpTags = str;
    }

    public void setPosTag(String str) {
        this.posTag = str;
    }

    public void setStem(String str) {
        this.stem = str;
    }

    public String toString() {
        return this.rawText + "/" + this.posTag;
    }

    public Token(String str) {
        super(str);
    }

    public Token(String str, int i11) {
        super(str, i11);
    }

    public Token(String str, int i11, String str2) {
        super(str, i11);
        this.posTag = str2;
    }

    public Token(String str, int i11, String str2, String str3, String str4) {
        super(str, i11);
        this.posTag = str2;
        this.stem = str3;
        this.lemma = str4;
    }

    public Token(String str, int i11, String str2, String str3, String str4, String str5) {
        super(str, i11);
        this.posTag = str2;
        this.stem = str3;
        this.lemma = str4;
        this.mpTags = str5;
    }
}
