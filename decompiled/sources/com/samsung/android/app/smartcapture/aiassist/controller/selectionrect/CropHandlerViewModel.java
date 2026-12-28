package com.samsung.android.app.smartcapture.aiassist.controller.selectionrect;

import android.content.Context;
import android.graphics.Point;
import android.graphics.RectF;
import androidx.lifecycle.AbstractC0522b1;
import androidx.lifecycle.AbstractC0568v0;
import com.samsung.android.app.smartcapture.aiassist.model.ScreenBoundaryInfo;
import com.samsung.android.app.smartcapture.aiassist.model.selectionrect.CropBoundaryRectData;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p021ay.AbstractC0878d0;
import p131ey.AbstractC4374e1;
import p131ey.C4410q1;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/selectionrect/CropHandlerViewModel;", "Landroidx/lifecycle/b1;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class CropHandlerViewModel extends AbstractC0522b1 {

    /* JADX INFO: renamed from: H */
    public float f11699H;

    /* JADX INFO: renamed from: L */
    public float f11700L;

    /* JADX INFO: renamed from: M */
    public float f11701M;

    /* JADX INFO: renamed from: Q */
    public float f11702Q;

    /* JADX INFO: renamed from: b */
    public final C4410q1 f11703b;

    /* JADX INFO: renamed from: c */
    public final C4410q1 f11704c;

    /* JADX INFO: renamed from: d */
    public final CropBoundaryRectData f11705d;

    /* JADX INFO: renamed from: e */
    public final ScreenBoundaryInfo f11706e;

    /* JADX INFO: renamed from: f */
    public final Point f11707f;

    /* JADX INFO: renamed from: s */
    public boolean f11708s;

    public CropHandlerViewModel(Context context) {
        AbstractC6405j.m14278f(context, "context");
        Logger.f13199a.getClass();
        LoggerBase loggerBaseM6513b = Logger.Companion.m6513b("CropHandlerViewModel");
        C4410q1 c4410q1M11836c = AbstractC4374e1.m11836c(CropHandlerState.Init.f11662a);
        this.f11703b = c4410q1M11836c;
        this.f11704c = c4410q1M11836c;
        this.f11705d = new CropBoundaryRectData();
        this.f11706e = ScreenBoundaryInfo.Companion.m5981a(ScreenBoundaryInfo.f11993o, context);
        this.f11707f = DeviceUtils.m6332p(context, null);
        this.f11699H = -1.0f;
        this.f11700L = -1.0f;
        this.f11701M = -1.0f;
        this.f11702Q = -1.0f;
        loggerBaseM6513b.m6514d("viewmodel init", new Object[0]);
    }

    /* JADX INFO: renamed from: f */
    public final void m5907f() {
        AbstractC0878d0.m2345C(AbstractC0568v0.m1523h(this), null, null, new CropHandlerViewModel$hideCropHandlerView$1(this, null), 3);
    }

    /* JADX INFO: renamed from: g */
    public final void m5908g(RectF validRect, RectF drawingRect) {
        AbstractC6405j.m14278f(validRect, "validRect");
        AbstractC6405j.m14278f(drawingRect, "drawingRect");
        this.f11705d.m5995a(validRect, drawingRect, this.f11706e);
        AbstractC0878d0.m2345C(AbstractC0568v0.m1523h(this), null, null, new CropHandlerViewModel$setCropBoundaryArea$1(this, null), 3);
    }

    /* JADX INFO: renamed from: h */
    public final void m5909h() {
        AbstractC0878d0.m2345C(AbstractC0568v0.m1523h(this), null, null, new CropHandlerViewModel$setCropStateAsNone$1(this, null), 3);
    }

    /* JADX INFO: renamed from: i */
    public final void m5910i() {
        AbstractC0878d0.m2345C(AbstractC0568v0.m1523h(this), null, null, new CropHandlerViewModel$showCropHandlerView$1(this, null), 3);
    }
}
