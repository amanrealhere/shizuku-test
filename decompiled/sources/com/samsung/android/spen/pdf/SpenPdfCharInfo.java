package com.samsung.android.spen.pdf;

import android.graphics.Point;
import android.graphics.Rect;
import com.samsung.android.scs.p069ai.sdkcommon.image.ImageConst;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003¢\u0006\u0002\u0010\u0010J2\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, m14256d2 = {"Lcom/samsung/android/spen/pdf/SpenPdfCharInfo;", "", "text", "", ImageConst.KEY_RECT, "Landroid/graphics/Rect;", "poly", "", "Landroid/graphics/Point;", "<init>", "(Ljava/lang/String;Landroid/graphics/Rect;[Landroid/graphics/Point;)V", "getText", "()Ljava/lang/String;", "getRect", "()Landroid/graphics/Rect;", "getPoly", "()[Landroid/graphics/Point;", "[Landroid/graphics/Point;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Landroid/graphics/Rect;[Landroid/graphics/Point;)Lcom/samsung/android/spen/pdf/SpenPdfCharInfo;", "equals", "", "other", "hashCode", "", "toString", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class SpenPdfCharInfo {
    private final Point[] poly;
    private final Rect rect;
    private final String text;

    public SpenPdfCharInfo(String text, Rect rect, Point[] poly) {
        AbstractC6405j.m14278f(text, "text");
        AbstractC6405j.m14278f(rect, "rect");
        AbstractC6405j.m14278f(poly, "poly");
        this.text = text;
        this.rect = rect;
        this.poly = poly;
    }

    public static /* synthetic */ SpenPdfCharInfo copy$default(SpenPdfCharInfo spenPdfCharInfo, String str, Rect rect, Point[] pointArr, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = spenPdfCharInfo.text;
        }
        if ((i11 & 2) != 0) {
            rect = spenPdfCharInfo.rect;
        }
        if ((i11 & 4) != 0) {
            pointArr = spenPdfCharInfo.poly;
        }
        return spenPdfCharInfo.copy(str, rect, pointArr);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Rect getRect() {
        return this.rect;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Point[] getPoly() {
        return this.poly;
    }

    public final SpenPdfCharInfo copy(String text, Rect rect, Point[] poly) {
        AbstractC6405j.m14278f(text, "text");
        AbstractC6405j.m14278f(rect, "rect");
        AbstractC6405j.m14278f(poly, "poly");
        return new SpenPdfCharInfo(text, rect, poly);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SpenPdfCharInfo)) {
            return false;
        }
        SpenPdfCharInfo spenPdfCharInfo = (SpenPdfCharInfo) other;
        return AbstractC6405j.m14274b(this.text, spenPdfCharInfo.text) && AbstractC6405j.m14274b(this.rect, spenPdfCharInfo.rect) && AbstractC6405j.m14274b(this.poly, spenPdfCharInfo.poly);
    }

    public final Point[] getPoly() {
        return this.poly;
    }

    public final Rect getRect() {
        return this.rect;
    }

    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        return ((this.rect.hashCode() + (this.text.hashCode() * 31)) * 31) + Arrays.hashCode(this.poly);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("SpenPdfCharInfo(text=");
        sb2.append(this.text);
        sb2.append(", rect=");
        sb2.append(this.rect);
        sb2.append(", poly=");
        return AbstractC8471a.m17550k(sb2, Arrays.toString(this.poly), ')');
    }
}
