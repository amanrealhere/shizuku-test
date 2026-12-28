package com.samsung.android.app.smartcapture.pinscreen.model;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/pinscreen/model/FloatingWindowData;", "", "pinscreen_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class FloatingWindowData {

    /* JADX INFO: renamed from: a */
    public Rect f13749a;

    /* JADX INFO: renamed from: b */
    public final int f13750b;

    /* JADX INFO: renamed from: c */
    public final int f13751c;

    /* JADX INFO: renamed from: d */
    public final int f13752d;

    /* JADX INFO: renamed from: q */
    public boolean f13765q;

    /* JADX INFO: renamed from: r */
    public boolean f13766r;

    /* JADX INFO: renamed from: e */
    public final PointF f13753e = new PointF();

    /* JADX INFO: renamed from: m */
    public Bitmap f13761m = null;

    /* JADX INFO: renamed from: f */
    public long f13754f = System.currentTimeMillis();

    /* JADX INFO: renamed from: g */
    public Point f13755g = new Point();

    /* JADX INFO: renamed from: h */
    public PointF f13756h = new PointF();

    /* JADX INFO: renamed from: i */
    public PinWindowState f13757i = PinWindowState.EXPANDED;

    /* JADX INFO: renamed from: j */
    public PinWindowResizeMode f13758j = PinWindowResizeMode.TAP;

    /* JADX INFO: renamed from: k */
    public boolean f13759k = false;

    /* JADX INFO: renamed from: l */
    public boolean f13760l = true;

    /* JADX INFO: renamed from: n */
    public Bitmap f13762n = null;

    /* JADX INFO: renamed from: o */
    public Point f13763o = new Point();

    /* JADX INFO: renamed from: p */
    public Point f13764p = new Point();

    public FloatingWindowData(Rect rect, int i11, int i12) {
        this.f13749a = rect;
        this.f13750b = i11;
        this.f13751c = i12;
        this.f13752d = i12 / 2;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m6986a() {
        return this.f13757i == PinWindowState.MINIMIZED;
    }

    /* JADX INFO: renamed from: b */
    public final void m6987b(Point position) {
        AbstractC6405j.m14278f(position, "position");
        float f11 = position.x;
        PointF pointF = this.f13753e;
        pointF.x = f11;
        pointF.y = position.y;
    }
}
