package com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar;

import android.graphics.PointF;
import kotlin.Metadata;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/toolbar/ColorConfig;", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class ColorConfig {

    /* JADX INFO: renamed from: a */
    public final PointF f11094a;

    /* JADX INFO: renamed from: b */
    public final PointF f11095b;

    /* JADX INFO: renamed from: c */
    public final PointF f11096c;

    public ColorConfig(PointF pointF, PointF pointF2, PointF pointF3) {
        this.f11094a = pointF;
        this.f11095b = pointF2;
        this.f11096c = pointF3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ColorConfig)) {
            return false;
        }
        ColorConfig colorConfig = (ColorConfig) obj;
        return this.f11094a.equals(colorConfig.f11094a) && Float.compare(1.5f, 1.5f) == 0 && this.f11095b.equals(colorConfig.f11095b) && Float.compare(1.4f, 1.4f) == 0 && this.f11096c.equals(colorConfig.f11096c) && Float.compare(1.0f, 1.0f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(1.0f) + ((this.f11096c.hashCode() + AbstractC0073a.m149a(1.4f, (this.f11095b.hashCode() + AbstractC0073a.m149a(1.5f, this.f11094a.hashCode() * 31, 31)) * 31, 31)) * 31);
    }

    public final String toString() {
        return "ColorConfig(topPosition=" + this.f11094a + ", topScale=1.5, leftPosition=" + this.f11095b + ", leftScale=1.4, rightPosition=" + this.f11096c + ", rightScale=1.0)";
    }
}
