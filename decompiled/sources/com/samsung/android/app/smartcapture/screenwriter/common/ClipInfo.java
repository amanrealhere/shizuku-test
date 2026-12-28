package com.samsung.android.app.smartcapture.screenwriter.common;

import android.graphics.RectF;

/* JADX INFO: loaded from: classes.dex */
public class ClipInfo {

    /* JADX INFO: renamed from: a */
    public final float f15444a;

    /* JADX INFO: renamed from: b */
    public final float f15445b;

    /* JADX INFO: renamed from: c */
    public final float f15446c;

    /* JADX INFO: renamed from: d */
    public final float f15447d;

    public ClipInfo(float f11, float f12, float f13, float f14, RectF rectF) {
        this.f15444a = f13 / f11;
        this.f15445b = f14 / f12;
        this.f15446c = rectF.centerX() / f11;
        this.f15447d = rectF.centerY() / f12;
    }
}
