package com.samsung.android.app.smartcapture.aiassist.util;

import com.samsung.android.ocr.AbstractC2834b;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/util/StrokeGeometryData;", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class StrokeGeometryData {

    /* JADX INFO: renamed from: a */
    public final int f12458a;

    /* JADX INFO: renamed from: b */
    public final int f12459b;

    /* JADX INFO: renamed from: c */
    public final int f12460c;

    /* JADX INFO: renamed from: d */
    public final int f12461d;

    /* JADX INFO: renamed from: e */
    public final StrokeDrawableCorners f12462e;

    public StrokeGeometryData(int i11, int i12, int i13, int i14, StrokeDrawableCorners strokeDrawableCorners) {
        this.f12458a = i11;
        this.f12459b = i12;
        this.f12460c = i13;
        this.f12461d = i14;
        this.f12462e = strokeDrawableCorners;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StrokeGeometryData)) {
            return false;
        }
        StrokeGeometryData strokeGeometryData = (StrokeGeometryData) obj;
        return this.f12458a == strokeGeometryData.f12458a && this.f12459b == strokeGeometryData.f12459b && this.f12460c == strokeGeometryData.f12460c && this.f12461d == strokeGeometryData.f12461d && AbstractC6405j.m14274b(this.f12462e, strokeGeometryData.f12462e);
    }

    public final int hashCode() {
        return this.f12462e.hashCode() + AbstractC2834b.m8485b(this.f12461d, AbstractC2834b.m8485b(this.f12460c, AbstractC2834b.m8485b(this.f12459b, Integer.hashCode(this.f12458a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbM8502s = AbstractC2834b.m8502s("StrokeGeometryData(insetLeft=", ", insetTop=", ", insetRight=", this.f12458a, this.f12459b);
        AbstractC6317a.m14178v(sbM8502s, this.f12460c, ", insetBottom=", this.f12461d, ", corners=");
        sbM8502s.append(this.f12462e);
        sbM8502s.append(")");
        return sbM8502s.toString();
    }
}
