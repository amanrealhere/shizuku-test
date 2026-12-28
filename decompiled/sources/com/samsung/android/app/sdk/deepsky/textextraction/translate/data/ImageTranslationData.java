package com.samsung.android.app.sdk.deepsky.textextraction.translate.data;

import android.graphics.Point;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0080\b\u0018\u00002\u00020\u0001BA\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\u000fR\"\u0010\u0007\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001c\u0010\u000f\"\u0004\b\u001d\u0010\u001eR\"\u0010\b\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u001a\u001a\u0004\b\u001f\u0010\u000f\"\u0004\b \u0010\u001eR\"\u0010\t\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u001a\u001a\u0004\b!\u0010\u000f\"\u0004\b\"\u0010\u001eR$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u0006("}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/data/ImageTranslationData;", "", "", "Landroid/graphics/Point;", "poly", "", "sourceText", "sourceLang", "targetText", "targetLang", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/data/ImageTranslationResult$Error;", "error", "<init>", "([Landroid/graphics/Point;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/data/ImageTranslationResult$Error;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "[Landroid/graphics/Point;", "getPoly", "()[Landroid/graphics/Point;", "Ljava/lang/String;", "getSourceText", "getSourceLang", "setSourceLang", "(Ljava/lang/String;)V", "getTargetText", "setTargetText", "getTargetLang", "setTargetLang", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/data/ImageTranslationResult$Error;", "getError", "()Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/data/ImageTranslationResult$Error;", "setError", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/data/ImageTranslationResult$Error;)V", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final /* data */ class ImageTranslationData {
    private ImageTranslationResult.Error error;
    private final Point[] poly;
    private String sourceLang;
    private final String sourceText;
    private String targetLang;
    private String targetText;

    public ImageTranslationData(Point[] poly, String sourceText, String sourceLang, String targetText, String targetLang, ImageTranslationResult.Error error) {
        AbstractC6405j.m14278f(poly, "poly");
        AbstractC6405j.m14278f(sourceText, "sourceText");
        AbstractC6405j.m14278f(sourceLang, "sourceLang");
        AbstractC6405j.m14278f(targetText, "targetText");
        AbstractC6405j.m14278f(targetLang, "targetLang");
        this.poly = poly;
        this.sourceText = sourceText;
        this.sourceLang = sourceLang;
        this.targetText = targetText;
        this.targetLang = targetLang;
        this.error = error;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageTranslationData)) {
            return false;
        }
        ImageTranslationData imageTranslationData = (ImageTranslationData) other;
        return AbstractC6405j.m14274b(this.poly, imageTranslationData.poly) && AbstractC6405j.m14274b(this.sourceText, imageTranslationData.sourceText) && AbstractC6405j.m14274b(this.sourceLang, imageTranslationData.sourceLang) && AbstractC6405j.m14274b(this.targetText, imageTranslationData.targetText) && AbstractC6405j.m14274b(this.targetLang, imageTranslationData.targetLang) && AbstractC6405j.m14274b(this.error, imageTranslationData.error);
    }

    public final ImageTranslationResult.Error getError() {
        return this.error;
    }

    public final String getSourceLang() {
        return this.sourceLang;
    }

    public final String getSourceText() {
        return this.sourceText;
    }

    public final String getTargetLang() {
        return this.targetLang;
    }

    public final String getTargetText() {
        return this.targetText;
    }

    public int hashCode() {
        int iM14159c = AbstractC6317a.m14159c(AbstractC6317a.m14159c(AbstractC6317a.m14159c(AbstractC6317a.m14159c(Arrays.hashCode(this.poly) * 31, 31, this.sourceText), 31, this.sourceLang), 31, this.targetText), 31, this.targetLang);
        ImageTranslationResult.Error error = this.error;
        return iM14159c + (error == null ? 0 : error.hashCode());
    }

    public final void setError(ImageTranslationResult.Error error) {
        this.error = error;
    }

    public final void setSourceLang(String str) {
        AbstractC6405j.m14278f(str, "<set-?>");
        this.sourceLang = str;
    }

    public final void setTargetLang(String str) {
        AbstractC6405j.m14278f(str, "<set-?>");
        this.targetLang = str;
    }

    public final void setTargetText(String str) {
        AbstractC6405j.m14278f(str, "<set-?>");
        this.targetText = str;
    }

    public String toString() {
        String string = Arrays.toString(this.poly);
        String str = this.sourceText;
        String str2 = this.sourceLang;
        String str3 = this.targetText;
        String str4 = this.targetLang;
        ImageTranslationResult.Error error = this.error;
        StringBuilder sbM17555p = AbstractC8471a.m17555p("ImageTranslationData(poly=", string, ", sourceText=", str, ", sourceLang=");
        AbstractC0073a.m146B(sbM17555p, str2, ", targetText=", str3, ", targetLang=");
        sbM17555p.append(str4);
        sbM17555p.append(", error=");
        sbM17555p.append(error);
        sbM17555p.append(")");
        return sbM17555p.toString();
    }

    public /* synthetic */ ImageTranslationData(Point[] pointArr, String str, String str2, String str3, String str4, ImageTranslationResult.Error error, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(pointArr, str, str2, str3, str4, (i11 & 32) != 0 ? null : error);
    }
}
