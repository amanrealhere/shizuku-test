package com.samsung.android.app.sdk.deepsky.textextraction.translate.data.p058ui;

import com.samsung.android.ocr.AbstractC2834b;
import kotlin.Metadata;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0080\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0017\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0018\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0019\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u001a\u0010\u0010R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u001b\u0010\u0010R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u001c\u0010\u0010¨\u0006\u001d"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/data/ui/TranslateDialogTheme;", "", "", "codeBackground", "textColor", "dialogBackground", "closeButtonBackground", "closeButtonTintColor", "itemBackground", "translationAutoDetectingAnimation", "<init>", "(IIIIIII)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getCodeBackground", "getTextColor", "getDialogBackground", "getCloseButtonBackground", "getCloseButtonTintColor", "getItemBackground", "getTranslationAutoDetectingAnimation", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final /* data */ class TranslateDialogTheme {
    private final int closeButtonBackground;
    private final int closeButtonTintColor;
    private final int codeBackground;
    private final int dialogBackground;
    private final int itemBackground;
    private final int textColor;
    private final int translationAutoDetectingAnimation;

    public TranslateDialogTheme(int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        this.codeBackground = i11;
        this.textColor = i12;
        this.dialogBackground = i13;
        this.closeButtonBackground = i14;
        this.closeButtonTintColor = i15;
        this.itemBackground = i16;
        this.translationAutoDetectingAnimation = i17;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TranslateDialogTheme)) {
            return false;
        }
        TranslateDialogTheme translateDialogTheme = (TranslateDialogTheme) other;
        return this.codeBackground == translateDialogTheme.codeBackground && this.textColor == translateDialogTheme.textColor && this.dialogBackground == translateDialogTheme.dialogBackground && this.closeButtonBackground == translateDialogTheme.closeButtonBackground && this.closeButtonTintColor == translateDialogTheme.closeButtonTintColor && this.itemBackground == translateDialogTheme.itemBackground && this.translationAutoDetectingAnimation == translateDialogTheme.translationAutoDetectingAnimation;
    }

    public final int getCloseButtonBackground() {
        return this.closeButtonBackground;
    }

    public final int getCodeBackground() {
        return this.codeBackground;
    }

    public final int getDialogBackground() {
        return this.dialogBackground;
    }

    public final int getItemBackground() {
        return this.itemBackground;
    }

    public final int getTextColor() {
        return this.textColor;
    }

    public final int getTranslationAutoDetectingAnimation() {
        return this.translationAutoDetectingAnimation;
    }

    public int hashCode() {
        return Integer.hashCode(this.translationAutoDetectingAnimation) + AbstractC2834b.m8485b(this.itemBackground, AbstractC2834b.m8485b(this.closeButtonTintColor, AbstractC2834b.m8485b(this.closeButtonBackground, AbstractC2834b.m8485b(this.dialogBackground, AbstractC2834b.m8485b(this.textColor, Integer.hashCode(this.codeBackground) * 31, 31), 31), 31), 31), 31);
    }

    public String toString() {
        int i11 = this.codeBackground;
        int i12 = this.textColor;
        int i13 = this.dialogBackground;
        int i14 = this.closeButtonBackground;
        int i15 = this.closeButtonTintColor;
        int i16 = this.itemBackground;
        int i17 = this.translationAutoDetectingAnimation;
        StringBuilder sbM8502s = AbstractC2834b.m8502s("TranslateDialogTheme(codeBackground=", ", textColor=", ", dialogBackground=", i11, i12);
        AbstractC6317a.m14178v(sbM8502s, i13, ", closeButtonBackground=", i14, ", closeButtonTintColor=");
        AbstractC6317a.m14178v(sbM8502s, i15, ", itemBackground=", i16, ", translationAutoDetectingAnimation=");
        return AbstractC6317a.m14169m(sbM8502s, i17, ")");
    }
}
