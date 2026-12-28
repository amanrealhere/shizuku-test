package com.samsung.android.app.smartcapture.aiassist;

import android.graphics.RectF;
import com.samsung.android.app.sdk.deepsky.textextraction.result.TextData;
import com.samsung.android.app.smartcapture.aiassist.model.selectiontype.SelectedDataType;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/SelectionInfoData;", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class SelectionInfoData {

    /* JADX INFO: renamed from: a */
    public final RectF f10199a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f10200b;

    /* JADX INFO: renamed from: c */
    public final RectF f10201c;

    /* JADX INFO: renamed from: d */
    public SelectedDataType f10202d;

    /* JADX INFO: renamed from: e */
    public TextData f10203e;

    /* JADX INFO: renamed from: f */
    public boolean f10204f;

    /* JADX INFO: renamed from: g */
    public final RectF f10205g;

    /* JADX INFO: renamed from: h */
    public final ArrayList f10206h;

    public SelectionInfoData(RectF boundaryRect, ArrayList includedDataList, RectF modifiedBoundaryRect, SelectedDataType selectedDataType, RectF ocrRectForAiCraft, ArrayList arrayList, int i11) {
        boundaryRect = (i11 & 1) != 0 ? new RectF() : boundaryRect;
        includedDataList = (i11 & 2) != 0 ? new ArrayList() : includedDataList;
        modifiedBoundaryRect = (i11 & 4) != 0 ? new RectF() : modifiedBoundaryRect;
        selectedDataType = (i11 & 8) != 0 ? SelectedDataType.UNDEFINED : selectedDataType;
        ocrRectForAiCraft = (i11 & 64) != 0 ? new RectF() : ocrRectForAiCraft;
        arrayList = (i11 & 128) != 0 ? null : arrayList;
        AbstractC6405j.m14278f(boundaryRect, "boundaryRect");
        AbstractC6405j.m14278f(includedDataList, "includedDataList");
        AbstractC6405j.m14278f(modifiedBoundaryRect, "modifiedBoundaryRect");
        AbstractC6405j.m14278f(selectedDataType, "selectedDataType");
        AbstractC6405j.m14278f(ocrRectForAiCraft, "ocrRectForAiCraft");
        this.f10199a = boundaryRect;
        this.f10200b = includedDataList;
        this.f10201c = modifiedBoundaryRect;
        this.f10202d = selectedDataType;
        this.f10203e = null;
        this.f10204f = false;
        this.f10205g = ocrRectForAiCraft;
        this.f10206h = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SelectionInfoData)) {
            return false;
        }
        SelectionInfoData selectionInfoData = (SelectionInfoData) obj;
        return AbstractC6405j.m14274b(this.f10199a, selectionInfoData.f10199a) && AbstractC6405j.m14274b(this.f10200b, selectionInfoData.f10200b) && AbstractC6405j.m14274b(this.f10201c, selectionInfoData.f10201c) && this.f10202d == selectionInfoData.f10202d && AbstractC6405j.m14274b(this.f10203e, selectionInfoData.f10203e) && this.f10204f == selectionInfoData.f10204f && AbstractC6405j.m14274b(this.f10205g, selectionInfoData.f10205g) && AbstractC6405j.m14274b(this.f10206h, selectionInfoData.f10206h);
    }

    public final int hashCode() {
        int iHashCode = (this.f10202d.hashCode() + ((this.f10201c.hashCode() + ((this.f10200b.hashCode() + (this.f10199a.hashCode() * 31)) * 31)) * 31)) * 31;
        TextData textData = this.f10203e;
        int iHashCode2 = (this.f10205g.hashCode() + AbstractC0073a.m151c((iHashCode + (textData == null ? 0 : textData.hashCode())) * 31, 31, this.f10204f)) * 31;
        ArrayList arrayList = this.f10206h;
        return iHashCode2 + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public final String toString() {
        return "SelectionInfoData(boundaryRect=" + this.f10199a + ", includedDataList=" + this.f10200b + ", modifiedBoundaryRect=" + this.f10201c + ", selectedDataType=" + this.f10202d + ", selectedTextData=" + this.f10203e + ", isInvalid=" + this.f10204f + ", ocrRectForAiCraft=" + this.f10205g + ", touchCoordinationList=" + this.f10206h + ")";
    }
}
