package com.samsung.android.app.smartcapture.aiassist.controller;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.lifecycle.AbstractC0522b1;
import androidx.lifecycle.AbstractC0568v0;
import com.samsung.android.app.smartcapture.aiassist.controller.state.ScreenCaptureState;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p021ay.AbstractC0878d0;
import p131ey.AbstractC4374e1;
import p131ey.C4410q1;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/ScreenCaptureViewModel;", "Landroidx/lifecycle/b1;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ScreenCaptureViewModel extends AbstractC0522b1 {

    /* JADX INFO: renamed from: b */
    public final Context f10663b;

    /* JADX INFO: renamed from: c */
    public final LoggerBase f10664c;

    /* JADX INFO: renamed from: d */
    public final C4410q1 f10665d;

    /* JADX INFO: renamed from: e */
    public final C4410q1 f10666e;

    public ScreenCaptureViewModel(Context context) {
        AbstractC6405j.m14278f(context, "context");
        this.f10663b = context;
        Logger.f13199a.getClass();
        this.f10664c = Logger.Companion.m6513b("ScreenCaptureViewModel");
        C4410q1 c4410q1M11836c = AbstractC4374e1.m11836c(ScreenCaptureState.Initialized.f11826a);
        this.f10665d = c4410q1M11836c;
        this.f10666e = c4410q1M11836c;
    }

    /* JADX INFO: renamed from: f */
    public final void m5647f() {
        AbstractC0878d0.m2345C(AbstractC0568v0.m1523h(this), null, null, new ScreenCaptureViewModel$onEntered$1(this, null), 3);
    }

    /* JADX INFO: renamed from: g */
    public final void m5648g(Bitmap screen) {
        AbstractC6405j.m14278f(screen, "screen");
        AbstractC0878d0.m2345C(AbstractC0568v0.m1523h(this), null, null, new ScreenCaptureViewModel$onUpdate$1(this, screen, null), 3);
    }
}
