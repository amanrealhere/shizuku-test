package com.samsung.android.spen.view.search;

import android.graphics.RectF;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005HÆ\u0003J7\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\rR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u0018"}, m14256d2 = {"Lcom/samsung/android/spen/view/search/SpenSearchData;", "", "pageIndex", "", "isFills", "", "", "rects", "Landroid/graphics/RectF;", "<init>", "(ILjava/util/List;Ljava/util/List;)V", "getPageIndex", "()I", "()Ljava/util/List;", "getRects", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class SpenSearchData {
    private final List<Boolean> isFills;
    private final int pageIndex;
    private final List<RectF> rects;

    /* JADX WARN: Multi-variable type inference failed */
    public SpenSearchData(int i11, List<Boolean> list, List<? extends RectF> list2) {
        this.pageIndex = i11;
        this.isFills = list;
        this.rects = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SpenSearchData copy$default(SpenSearchData spenSearchData, int i11, List list, List list2, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = spenSearchData.pageIndex;
        }
        if ((i12 & 2) != 0) {
            list = spenSearchData.isFills;
        }
        if ((i12 & 4) != 0) {
            list2 = spenSearchData.rects;
        }
        return spenSearchData.copy(i11, list, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getPageIndex() {
        return this.pageIndex;
    }

    public final List<Boolean> component2() {
        return this.isFills;
    }

    public final List<RectF> component3() {
        return this.rects;
    }

    public final SpenSearchData copy(int pageIndex, List<Boolean> isFills, List<? extends RectF> rects) {
        return new SpenSearchData(pageIndex, isFills, rects);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SpenSearchData)) {
            return false;
        }
        SpenSearchData spenSearchData = (SpenSearchData) other;
        return this.pageIndex == spenSearchData.pageIndex && AbstractC6405j.m14274b(this.isFills, spenSearchData.isFills) && AbstractC6405j.m14274b(this.rects, spenSearchData.rects);
    }

    public final int getPageIndex() {
        return this.pageIndex;
    }

    public final List<RectF> getRects() {
        return this.rects;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.pageIndex) * 31;
        List<Boolean> list = this.isFills;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<RectF> list2 = this.rects;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    public final List<Boolean> isFills() {
        return this.isFills;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("SpenSearchData(pageIndex=");
        sb2.append(this.pageIndex);
        sb2.append(", isFills=");
        sb2.append(this.isFills);
        sb2.append(", rects=");
        return AbstractC8471a.m17551l(sb2, this.rects, ')');
    }
}
