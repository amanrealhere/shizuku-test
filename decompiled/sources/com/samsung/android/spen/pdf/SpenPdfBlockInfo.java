package com.samsung.android.spen.pdf;

import android.graphics.Point;
import android.graphics.Rect;
import com.samsung.android.scs.p069ai.sdkcommon.image.ImageConst;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003¢\u0006\u0002\u0010\u0013J\t\u0010\u0019\u001a\u00020\u000bHÆ\u0003JB\u0010\u001a\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u000bHÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0015¨\u0006\""}, m14256d2 = {"Lcom/samsung/android/spen/pdf/SpenPdfBlockInfo;", "", "lineList", "", "Lcom/samsung/android/spen/pdf/SpenPdfLineInfo;", ImageConst.KEY_RECT, "Landroid/graphics/Rect;", "poly", "", "Landroid/graphics/Point;", "isTabular", "", "<init>", "(Ljava/util/List;Landroid/graphics/Rect;[Landroid/graphics/Point;I)V", "getLineList", "()Ljava/util/List;", "getRect", "()Landroid/graphics/Rect;", "getPoly", "()[Landroid/graphics/Point;", "[Landroid/graphics/Point;", "()I", "component1", "component2", "component3", "component4", "copy", "(Ljava/util/List;Landroid/graphics/Rect;[Landroid/graphics/Point;I)Lcom/samsung/android/spen/pdf/SpenPdfBlockInfo;", "equals", "", "other", "hashCode", "toString", "", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class SpenPdfBlockInfo {
    private final int isTabular;
    private final List<SpenPdfLineInfo> lineList;
    private final Point[] poly;
    private final Rect rect;

    public SpenPdfBlockInfo(List<SpenPdfLineInfo> lineList, Rect rect, Point[] poly, int i11) {
        AbstractC6405j.m14278f(lineList, "lineList");
        AbstractC6405j.m14278f(rect, "rect");
        AbstractC6405j.m14278f(poly, "poly");
        this.lineList = lineList;
        this.rect = rect;
        this.poly = poly;
        this.isTabular = i11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SpenPdfBlockInfo copy$default(SpenPdfBlockInfo spenPdfBlockInfo, List list, Rect rect, Point[] pointArr, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            list = spenPdfBlockInfo.lineList;
        }
        if ((i12 & 2) != 0) {
            rect = spenPdfBlockInfo.rect;
        }
        if ((i12 & 4) != 0) {
            pointArr = spenPdfBlockInfo.poly;
        }
        if ((i12 & 8) != 0) {
            i11 = spenPdfBlockInfo.isTabular;
        }
        return spenPdfBlockInfo.copy(list, rect, pointArr, i11);
    }

    public final List<SpenPdfLineInfo> component1() {
        return this.lineList;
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
    public final int getIsTabular() {
        return this.isTabular;
    }

    public final SpenPdfBlockInfo copy(List<SpenPdfLineInfo> lineList, Rect rect, Point[] poly, int isTabular) {
        AbstractC6405j.m14278f(lineList, "lineList");
        AbstractC6405j.m14278f(rect, "rect");
        AbstractC6405j.m14278f(poly, "poly");
        return new SpenPdfBlockInfo(lineList, rect, poly, isTabular);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SpenPdfBlockInfo)) {
            return false;
        }
        SpenPdfBlockInfo spenPdfBlockInfo = (SpenPdfBlockInfo) other;
        return AbstractC6405j.m14274b(this.lineList, spenPdfBlockInfo.lineList) && AbstractC6405j.m14274b(this.rect, spenPdfBlockInfo.rect) && AbstractC6405j.m14274b(this.poly, spenPdfBlockInfo.poly) && this.isTabular == spenPdfBlockInfo.isTabular;
    }

    public final List<SpenPdfLineInfo> getLineList() {
        return this.lineList;
    }

    public final Point[] getPoly() {
        return this.poly;
    }

    public final Rect getRect() {
        return this.rect;
    }

    public int hashCode() {
        return Integer.hashCode(this.isTabular) + ((((this.rect.hashCode() + (this.lineList.hashCode() * 31)) * 31) + Arrays.hashCode(this.poly)) * 31);
    }

    public final int isTabular() {
        return this.isTabular;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("SpenPdfBlockInfo(lineList=");
        sb2.append(this.lineList);
        sb2.append(", rect=");
        sb2.append(this.rect);
        sb2.append(", poly=");
        sb2.append(Arrays.toString(this.poly));
        sb2.append(", isTabular=");
        return AbstractC0073a.m166r(sb2, this.isTabular, ')');
    }
}
