package com.samsung.android.app.smartcapture.screenshot.toolbar;

import android.graphics.PointF;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/screenshot/toolbar/ColorConfig;", "", "screenshot_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class ColorConfig {

    /* JADX INFO: renamed from: a */
    public final PointF f15198a;

    /* JADX INFO: renamed from: b */
    public final float f15199b;

    /* JADX INFO: renamed from: c */
    public final PointF f15200c;

    /* JADX INFO: renamed from: d */
    public final float f15201d;

    /* JADX INFO: renamed from: e */
    public final PointF f15202e;

    /* JADX INFO: renamed from: f */
    public final float f15203f;

    public ColorConfig(PointF pointF, float f11, PointF pointF2, float f12, PointF pointF3, float f13) {
        this.f15198a = pointF;
        this.f15199b = f11;
        this.f15200c = pointF2;
        this.f15201d = f12;
        this.f15202e = pointF3;
        this.f15203f = f13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ColorConfig)) {
            return false;
        }
        ColorConfig colorConfig = (ColorConfig) obj;
        return AbstractC6405j.m14274b(this.f15198a, colorConfig.f15198a) && Float.compare(this.f15199b, colorConfig.f15199b) == 0 && AbstractC6405j.m14274b(this.f15200c, colorConfig.f15200c) && Float.compare(this.f15201d, colorConfig.f15201d) == 0 && AbstractC6405j.m14274b(this.f15202e, colorConfig.f15202e) && Float.compare(this.f15203f, colorConfig.f15203f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f15203f) + ((this.f15202e.hashCode() + AbstractC0073a.m149a(this.f15201d, (this.f15200c.hashCode() + AbstractC0073a.m149a(this.f15199b, this.f15198a.hashCode() * 31, 31)) * 31, 31)) * 31);
    }

    public final String toString() {
        return "ColorConfig(topPosition=" + this.f15198a + ", topScale=" + this.f15199b + ", leftPosition=" + this.f15200c + ", leftScale=" + this.f15201d + ", rightPosition=" + this.f15202e + ", rightScale=" + this.f15203f + ")";
    }
}
