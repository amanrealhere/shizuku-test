package com.samsung.android.aidrawing.imagen.data.param.gemini;

import ad.InterfaceC0241b;
import androidx.annotation.Keep;
import com.samsung.android.ocr.AbstractC2834b;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Keep
@Metadata(m14255d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m14256d2 = {"Lcom/samsung/android/aidrawing/imagen/data/param/gemini/GeminiInlineImage;", "", "mimeType", "", "image", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getMimeType", "()Ljava/lang/String;", "getImage", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class GeminiInlineImage {

    @InterfaceC0241b("data")
    private final String image;

    @InterfaceC0241b("mimeType")
    private final String mimeType;

    public GeminiInlineImage(String mimeType, String image) {
        AbstractC6405j.m14278f(mimeType, "mimeType");
        AbstractC6405j.m14278f(image, "image");
        this.mimeType = mimeType;
        this.image = image;
    }

    public static /* synthetic */ GeminiInlineImage copy$default(GeminiInlineImage geminiInlineImage, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = geminiInlineImage.mimeType;
        }
        if ((i11 & 2) != 0) {
            str2 = geminiInlineImage.image;
        }
        return geminiInlineImage.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMimeType() {
        return this.mimeType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    public final GeminiInlineImage copy(String mimeType, String image) {
        AbstractC6405j.m14278f(mimeType, "mimeType");
        AbstractC6405j.m14278f(image, "image");
        return new GeminiInlineImage(mimeType, image);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GeminiInlineImage)) {
            return false;
        }
        GeminiInlineImage geminiInlineImage = (GeminiInlineImage) other;
        return AbstractC6405j.m14274b(this.mimeType, geminiInlineImage.mimeType) && AbstractC6405j.m14274b(this.image, geminiInlineImage.image);
    }

    public final String getImage() {
        return this.image;
    }

    public final String getMimeType() {
        return this.mimeType;
    }

    public int hashCode() {
        return this.image.hashCode() + (this.mimeType.hashCode() * 31);
    }

    public String toString() {
        return AbstractC2834b.m8494k("GeminiInlineImage(mimeType=", this.mimeType, ", image=", this.image, ")");
    }
}
