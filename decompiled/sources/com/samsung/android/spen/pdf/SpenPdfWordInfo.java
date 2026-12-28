package com.samsung.android.spen.pdf;

import android.graphics.Point;
import android.graphics.Rect;
import com.samsung.android.scs.p069ai.sdkcommon.image.ImageConst;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003¢\u0006\u0002\u0010\u0012J\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003¢\u0006\u0002\u0010\u0012JH\u0010\u0019\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0014\u0010\u0012¨\u0006\""}, m14256d2 = {"Lcom/samsung/android/spen/pdf/SpenPdfWordInfo;", "", "charList", "", "Lcom/samsung/android/spen/pdf/SpenPdfCharInfo;", ImageConst.KEY_RECT, "Landroid/graphics/Rect;", "poly", "", "Landroid/graphics/Point;", "curvedPoly", "<init>", "(Ljava/util/List;Landroid/graphics/Rect;[Landroid/graphics/Point;[Landroid/graphics/Point;)V", "getCharList", "()Ljava/util/List;", "getRect", "()Landroid/graphics/Rect;", "getPoly", "()[Landroid/graphics/Point;", "[Landroid/graphics/Point;", "getCurvedPoly", "component1", "component2", "component3", "component4", "copy", "(Ljava/util/List;Landroid/graphics/Rect;[Landroid/graphics/Point;[Landroid/graphics/Point;)Lcom/samsung/android/spen/pdf/SpenPdfWordInfo;", "equals", "", "other", "hashCode", "", "toString", "", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class SpenPdfWordInfo {
    private final List<SpenPdfCharInfo> charList;
    private final Point[] curvedPoly;
    private final Point[] poly;
    private final Rect rect;

    public SpenPdfWordInfo(List<SpenPdfCharInfo> charList, Rect rect, Point[] poly, Point[] curvedPoly) {
        AbstractC6405j.m14278f(charList, "charList");
        AbstractC6405j.m14278f(rect, "rect");
        AbstractC6405j.m14278f(poly, "poly");
        AbstractC6405j.m14278f(curvedPoly, "curvedPoly");
        this.charList = charList;
        this.rect = rect;
        this.poly = poly;
        this.curvedPoly = curvedPoly;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SpenPdfWordInfo copy$default(SpenPdfWordInfo spenPdfWordInfo, List list, Rect rect, Point[] pointArr, Point[] pointArr2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = spenPdfWordInfo.charList;
        }
        if ((i11 & 2) != 0) {
            rect = spenPdfWordInfo.rect;
        }
        if ((i11 & 4) != 0) {
            pointArr = spenPdfWordInfo.poly;
        }
        if ((i11 & 8) != 0) {
            pointArr2 = spenPdfWordInfo.curvedPoly;
        }
        return spenPdfWordInfo.copy(list, rect, pointArr, pointArr2);
    }

    public final List<SpenPdfCharInfo> component1() {
        return this.charList;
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

    public final SpenPdfWordInfo copy(List<SpenPdfCharInfo> charList, Rect rect, Point[] poly, Point[] curvedPoly) {
        AbstractC6405j.m14278f(charList, "charList");
        AbstractC6405j.m14278f(rect, "rect");
        AbstractC6405j.m14278f(poly, "poly");
        AbstractC6405j.m14278f(curvedPoly, "curvedPoly");
        return new SpenPdfWordInfo(charList, rect, poly, curvedPoly);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SpenPdfWordInfo)) {
            return false;
        }
        SpenPdfWordInfo spenPdfWordInfo = (SpenPdfWordInfo) other;
        return AbstractC6405j.m14274b(this.charList, spenPdfWordInfo.charList) && AbstractC6405j.m14274b(this.rect, spenPdfWordInfo.rect) && AbstractC6405j.m14274b(this.poly, spenPdfWordInfo.poly) && AbstractC6405j.m14274b(this.curvedPoly, spenPdfWordInfo.curvedPoly);
    }

    public final List<SpenPdfCharInfo> getCharList() {
        return this.charList;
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

    public int hashCode() {
        return ((((this.rect.hashCode() + (this.charList.hashCode() * 31)) * 31) + Arrays.hashCode(this.poly)) * 31) + Arrays.hashCode(this.curvedPoly);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("SpenPdfWordInfo(charList=");
        sb2.append(this.charList);
        sb2.append(", rect=");
        sb2.append(this.rect);
        sb2.append(", poly=");
        sb2.append(Arrays.toString(this.poly));
        sb2.append(", curvedPoly=");
        return AbstractC8471a.m17550k(sb2, Arrays.toString(this.curvedPoly), ')');
    }
}
