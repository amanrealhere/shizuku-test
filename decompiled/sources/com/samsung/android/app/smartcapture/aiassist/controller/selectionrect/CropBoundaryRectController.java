package com.samsung.android.app.smartcapture.aiassist.controller.selectionrect;

import android.graphics.RectF;
import android.view.MotionEvent;
import com.samsung.android.app.smartcapture.aiassist.model.selectionrect.CropBoundaryRectData;
import com.samsung.android.app.smartcapture.aiassist.view.OverlayViewController;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/selectionrect/CropBoundaryRectController;", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class CropBoundaryRectController {

    /* JADX INFO: renamed from: a */
    public final OverlayViewController f11656a;

    /* JADX INFO: renamed from: b */
    public final CropHandlerViewController f11657b;

    /* JADX INFO: renamed from: c */
    public final CropHandlerViewModel f11658c;

    /* JADX INFO: renamed from: d */
    public final LoggerBase f11659d;

    public CropBoundaryRectController(OverlayViewController overlayViewController, CropHandlerViewController cropHandlerViewController, CropHandlerViewModel cropHandlerViewModel) {
        AbstractC6405j.m14278f(cropHandlerViewModel, "cropHandlerViewModel");
        this.f11656a = overlayViewController;
        this.f11657b = cropHandlerViewController;
        this.f11658c = cropHandlerViewModel;
        Logger.f13199a.getClass();
        this.f11659d = Logger.Companion.m6513b("CropBoundaryRectController");
    }

    /* JADX INFO: renamed from: a */
    public final TouchedHandlerView m5890a(MotionEvent motionEvent) {
        int i11 = CropHandlerViewController.f11673x;
        TouchedHandlerView touchedHandlerViewM5900b = this.f11657b.m5900b(motionEvent, false);
        if (touchedHandlerViewM5900b != TouchedHandlerView.NONE) {
            float x2 = motionEvent.getX();
            CropHandlerViewModel cropHandlerViewModel = this.f11658c;
            cropHandlerViewModel.f11699H = x2;
            cropHandlerViewModel.f11700L = motionEvent.getY();
        }
        return touchedHandlerViewM5900b;
    }

    /* JADX INFO: renamed from: b */
    public final void m5891b(RectF validRect, RectF drawingRect, boolean z9) {
        AbstractC6405j.m14278f(validRect, "validRect");
        AbstractC6405j.m14278f(drawingRect, "drawingRect");
        boolean zEquals = validRect.equals(new RectF());
        CropHandlerViewController cropHandlerViewController = this.f11657b;
        CropHandlerViewModel cropHandlerViewModel = this.f11658c;
        if (!zEquals) {
            cropHandlerViewController.m5902f(validRect, cropHandlerViewModel.f11705d);
        }
        cropHandlerViewModel.m5908g(validRect, drawingRect);
        CropBoundaryRectData cropBoundaryRectData = cropHandlerViewModel.f11705d;
        OverlayViewController overlayViewController = this.f11656a;
        if (overlayViewController != null) {
            overlayViewController.m6145a(cropBoundaryRectData);
        }
        cropHandlerViewController.m5903g(cropBoundaryRectData, false);
        if (z9) {
            cropHandlerViewController.m5904h();
        }
    }
}
