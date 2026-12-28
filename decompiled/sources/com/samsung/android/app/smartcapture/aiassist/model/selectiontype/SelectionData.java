package com.samsung.android.app.smartcapture.aiassist.model.selectiontype;

import android.graphics.RectF;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/model/selectiontype/SelectionData;", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class SelectionData {

    /* JADX INFO: renamed from: a */
    public final List f12087a;

    /* JADX INFO: renamed from: b */
    public final RectF f12088b;

    /* JADX INFO: renamed from: c */
    public final int f12089c;

    /* JADX INFO: renamed from: d */
    public final boolean f12090d;

    public SelectionData(List dataList, RectF boundaryRect, int i11, boolean z9) {
        AbstractC6405j.m14278f(dataList, "dataList");
        AbstractC6405j.m14278f(boundaryRect, "boundaryRect");
        this.f12087a = dataList;
        this.f12088b = boundaryRect;
        this.f12089c = i11;
        this.f12090d = z9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SelectionData)) {
            return false;
        }
        SelectionData selectionData = (SelectionData) obj;
        return AbstractC6405j.m14274b(this.f12087a, selectionData.f12087a) && AbstractC6405j.m14274b(this.f12088b, selectionData.f12088b) && this.f12089c == selectionData.f12089c && this.f12090d == selectionData.f12090d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f12090d) + AbstractC2834b.m8485b(this.f12089c, (this.f12088b.hashCode() + (this.f12087a.hashCode() * 31)) * 31, 31);
    }

    public final String toString() {
        return "SelectionData(dataList=" + this.f12087a + ", boundaryRect=" + this.f12088b + ", longPressState=" + this.f12089c + ", isLazyTextDetected=" + this.f12090d + ")";
    }
}
