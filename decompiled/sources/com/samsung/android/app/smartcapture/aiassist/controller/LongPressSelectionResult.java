package com.samsung.android.app.smartcapture.aiassist.controller;

import android.graphics.RectF;
import com.samsung.android.app.sdk.deepsky.textextraction.result.TextData;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/LongPressSelectionResult;", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class LongPressSelectionResult {

    /* JADX INFO: renamed from: a */
    public final RectF f10507a;

    /* JADX INFO: renamed from: b */
    public final RectF f10508b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f10509c;

    /* JADX INFO: renamed from: d */
    public final boolean f10510d;

    /* JADX INFO: renamed from: e */
    public final TextData f10511e;

    public /* synthetic */ LongPressSelectionResult(RectF rectF, RectF rectF2, ArrayList arrayList, int i11) {
        this(rectF, rectF2, arrayList, (i11 & 8) != 0, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LongPressSelectionResult)) {
            return false;
        }
        LongPressSelectionResult longPressSelectionResult = (LongPressSelectionResult) obj;
        return AbstractC6405j.m14274b(this.f10507a, longPressSelectionResult.f10507a) && AbstractC6405j.m14274b(this.f10508b, longPressSelectionResult.f10508b) && AbstractC6405j.m14274b(this.f10509c, longPressSelectionResult.f10509c) && this.f10510d == longPressSelectionResult.f10510d && AbstractC6405j.m14274b(this.f10511e, longPressSelectionResult.f10511e);
    }

    public final int hashCode() {
        int iM151c = AbstractC0073a.m151c((this.f10509c.hashCode() + ((this.f10508b.hashCode() + (this.f10507a.hashCode() * 31)) * 31)) * 31, 31, this.f10510d);
        TextData textData = this.f10511e;
        return iM151c + (textData == null ? 0 : textData.hashCode());
    }

    public final String toString() {
        return "LongPressSelectionResult(validRect=" + this.f10507a + ", drawingRect=" + this.f10508b + ", convertedDataList=" + this.f10509c + ", needRedrawBoundary=" + this.f10510d + ", selectedTextData=" + this.f10511e + ")";
    }

    public LongPressSelectionResult(RectF validRect, RectF drawingRect, ArrayList convertedDataList, boolean z9, TextData textData) {
        AbstractC6405j.m14278f(validRect, "validRect");
        AbstractC6405j.m14278f(drawingRect, "drawingRect");
        AbstractC6405j.m14278f(convertedDataList, "convertedDataList");
        this.f10507a = validRect;
        this.f10508b = drawingRect;
        this.f10509c = convertedDataList;
        this.f10510d = z9;
        this.f10511e = textData;
    }
}
