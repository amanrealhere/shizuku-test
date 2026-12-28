package com.samsung.android.app.smartcapture.aiassist.util;

import kotlin.Metadata;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/util/StrokeDrawableCorners;", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class StrokeDrawableCorners {

    /* JADX INFO: renamed from: a */
    public final float f12454a;

    /* JADX INFO: renamed from: b */
    public final float f12455b;

    /* JADX INFO: renamed from: c */
    public final float f12456c;

    /* JADX INFO: renamed from: d */
    public final float f12457d;

    public StrokeDrawableCorners(float f11, float f12, float f13, float f14) {
        this.f12454a = f11;
        this.f12455b = f12;
        this.f12456c = f13;
        this.f12457d = f14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StrokeDrawableCorners)) {
            return false;
        }
        StrokeDrawableCorners strokeDrawableCorners = (StrokeDrawableCorners) obj;
        return Float.compare(this.f12454a, strokeDrawableCorners.f12454a) == 0 && Float.compare(this.f12455b, strokeDrawableCorners.f12455b) == 0 && Float.compare(this.f12456c, strokeDrawableCorners.f12456c) == 0 && Float.compare(this.f12457d, strokeDrawableCorners.f12457d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f12457d) + AbstractC0073a.m149a(this.f12456c, AbstractC0073a.m149a(this.f12455b, Float.hashCode(this.f12454a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbM172x = AbstractC0073a.m172x("StrokeDrawableCorners(topLeft=", ", topRight=", ", bottomLeft=", this.f12454a, this.f12455b);
        sbM172x.append(this.f12456c);
        sbM172x.append(", bottomRight=");
        sbM172x.append(this.f12457d);
        sbM172x.append(")");
        return sbM172x.toString();
    }
}
