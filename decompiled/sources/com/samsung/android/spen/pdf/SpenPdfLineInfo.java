package com.samsung.android.spen.pdf;

import android.graphics.Point;
import android.graphics.Rect;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.scs.p069ai.sdkcommon.image.ImageConst;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003¢\u0006\u0002\u0010\u0014J\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003¢\u0006\u0002\u0010\u0014J\t\u0010\u001c\u001a\u00020\fHÆ\u0003JR\u0010\u001d\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001¢\u0006\u0002\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020\f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0017¨\u0006%"}, m14256d2 = {"Lcom/samsung/android/spen/pdf/SpenPdfLineInfo;", "", "wordList", "", "Lcom/samsung/android/spen/pdf/SpenPdfWordInfo;", ImageConst.KEY_RECT, "Landroid/graphics/Rect;", "poly", "", "Landroid/graphics/Point;", "curvedPoly", "isCurved", "", "<init>", "(Ljava/util/List;Landroid/graphics/Rect;[Landroid/graphics/Point;[Landroid/graphics/Point;Z)V", "getWordList", "()Ljava/util/List;", "getRect", "()Landroid/graphics/Rect;", "getPoly", "()[Landroid/graphics/Point;", "[Landroid/graphics/Point;", "getCurvedPoly", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/util/List;Landroid/graphics/Rect;[Landroid/graphics/Point;[Landroid/graphics/Point;Z)Lcom/samsung/android/spen/pdf/SpenPdfLineInfo;", "equals", "other", "hashCode", "", "toString", "", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class SpenPdfLineInfo {
    private final Point[] curvedPoly;
    private final boolean isCurved;
    private final Point[] poly;
    private final Rect rect;
    private final List<SpenPdfWordInfo> wordList;

    public SpenPdfLineInfo(List<SpenPdfWordInfo> wordList, Rect rect, Point[] poly, Point[] curvedPoly, boolean z9) {
        AbstractC6405j.m14278f(wordList, "wordList");
        AbstractC6405j.m14278f(rect, "rect");
        AbstractC6405j.m14278f(poly, "poly");
        AbstractC6405j.m14278f(curvedPoly, "curvedPoly");
        this.wordList = wordList;
        this.rect = rect;
        this.poly = poly;
        this.curvedPoly = curvedPoly;
        this.isCurved = z9;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SpenPdfLineInfo copy$default(SpenPdfLineInfo spenPdfLineInfo, List list, Rect rect, Point[] pointArr, Point[] pointArr2, boolean z9, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = spenPdfLineInfo.wordList;
        }
        if ((i11 & 2) != 0) {
            rect = spenPdfLineInfo.rect;
        }
        if ((i11 & 4) != 0) {
            pointArr = spenPdfLineInfo.poly;
        }
        if ((i11 & 8) != 0) {
            pointArr2 = spenPdfLineInfo.curvedPoly;
        }
        if ((i11 & 16) != 0) {
            z9 = spenPdfLineInfo.isCurved;
        }
        boolean z11 = z9;
        Point[] pointArr3 = pointArr;
        return spenPdfLineInfo.copy(list, rect, pointArr3, pointArr2, z11);
    }

    public final List<SpenPdfWordInfo> component1() {
        return this.wordList;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Rect getRect() {
        return this.rect;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Point[] getPoly() {
        return this.poly;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Point[] getCurvedPoly() {
        return this.curvedPoly;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsCurved() {
        return this.isCurved;
    }

    public final SpenPdfLineInfo copy(List<SpenPdfWordInfo> wordList, Rect rect, Point[] poly, Point[] curvedPoly, boolean isCurved) {
        AbstractC6405j.m14278f(wordList, "wordList");
        AbstractC6405j.m14278f(rect, "rect");
        AbstractC6405j.m14278f(poly, "poly");
        AbstractC6405j.m14278f(curvedPoly, "curvedPoly");
        return new SpenPdfLineInfo(wordList, rect, poly, curvedPoly, isCurved);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SpenPdfLineInfo)) {
            return false;
        }
        SpenPdfLineInfo spenPdfLineInfo = (SpenPdfLineInfo) other;
        return AbstractC6405j.m14274b(this.wordList, spenPdfLineInfo.wordList) && AbstractC6405j.m14274b(this.rect, spenPdfLineInfo.rect) && AbstractC6405j.m14274b(this.poly, spenPdfLineInfo.poly) && AbstractC6405j.m14274b(this.curvedPoly, spenPdfLineInfo.curvedPoly) && this.isCurved == spenPdfLineInfo.isCurved;
    }

    public final Point[] getCurvedPoly() {
        return this.curvedPoly;
    }

    public final Point[] getPoly() {
        return this.poly;
    }

    public final Rect getRect() {
        return this.rect;
    }

    public final List<SpenPdfWordInfo> getWordList() {
        return this.wordList;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isCurved) + ((((((this.rect.hashCode() + (this.wordList.hashCode() * 31)) * 31) + Arrays.hashCode(this.poly)) * 31) + Arrays.hashCode(this.curvedPoly)) * 31);
    }

    public final boolean isCurved() {
        return this.isCurved;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("SpenPdfLineInfo(wordList=");
        sb2.append(this.wordList);
        sb2.append(", rect=");
        sb2.append(this.rect);
        sb2.append(", poly=");
        sb2.append(Arrays.toString(this.poly));
        sb2.append(", curvedPoly=");
        sb2.append(Arrays.toString(this.curvedPoly));
        sb2.append(", isCurved=");
        return AbstractC2834b.m8497n(sb2, this.isCurved, ')');
    }
}
