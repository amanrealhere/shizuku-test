package com.samsung.android.app.smartcapture.aiassist.controller.selection;

import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import com.samsung.android.app.sdk.deepsky.objectcapture.ObjectCaptureProvider;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropBoundaryHolder;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.TouchedHandlerView;
import com.samsung.android.app.smartcapture.aiassist.util.CommonUtil;
import com.samsung.android.app.smartcapture.aiassist.util.TouchEventUtils;
import com.samsung.android.app.smartcapture.aiassist.view.OverlayViewController;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.solution.model.ClippedImageEntity;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p021ay.AbstractC0878d0;
import p021ay.C0915p1;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/selection/ObjectLongPressProcessor;", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ObjectLongPressProcessor {

    /* JADX INFO: renamed from: a */
    public final ObjectLongPressProcessorDependencies f11593a;

    /* JADX INFO: renamed from: b */
    public final ObjectLongPressProcessorCallback f11594b;

    /* JADX INFO: renamed from: c */
    public final SelectionHandler f11595c;

    /* JADX INFO: renamed from: d */
    public final LoggerBase f11596d;

    /* JADX INFO: renamed from: e */
    public final CropBoundaryHolder f11597e;

    /* JADX INFO: renamed from: f */
    public C0915p1 f11598f;

    public ObjectLongPressProcessor(ObjectLongPressProcessorDependencies objectLongPressProcessorDependencies, ObjectLongPressProcessorCallback objectLongPressProcessorCallback, SelectionHandler selectionHandler) {
        AbstractC6405j.m14278f(selectionHandler, "selectionHandler");
        this.f11593a = objectLongPressProcessorDependencies;
        this.f11594b = objectLongPressProcessorCallback;
        this.f11595c = selectionHandler;
        Logger.f13199a.getClass();
        this.f11596d = Logger.Companion.m6513b("ObjectLongPressProcessor");
        this.f11597e = CropBoundaryHolder.f11650c.m5889a();
    }

    /* JADX INFO: renamed from: a */
    public final void m5880a(MotionEvent motionEvent) {
        if (m5881b(motionEvent, "long press operation about object capture")) {
            return;
        }
        ObjectLongPressProcessorDependencies objectLongPressProcessorDependencies = this.f11593a;
        boolean zIsObjectCaptureSupported = ObjectCaptureProvider.getInstance(objectLongPressProcessorDependencies.f11606a).isObjectCaptureSupported();
        LoggerBase loggerBase = this.f11596d;
        if (!zIsObjectCaptureSupported) {
            loggerBase.mo6510b("ObjectCapture is not supported in this model", new Object[0]);
            return;
        }
        boolean z9 = objectLongPressProcessorDependencies.f11607b.m5890a(motionEvent) != TouchedHandlerView.NONE;
        loggerBase.m6514d(AbstractC0073a.m164p("processObjectLongPress ", z9), new Object[0]);
        if (z9) {
            return;
        }
        ArrayList arrayListM5990b = objectLongPressProcessorDependencies.f11608c.m5990b(new Rect((int) motionEvent.getX(), (int) motionEvent.getY(), (int) motionEvent.getX(), (int) motionEvent.getY()));
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListM5990b) {
            if (obj instanceof ClippedImageEntity) {
                arrayList.add(obj);
            }
        }
        ObjectLongPressProcessorCallback objectLongPressProcessorCallback = this.f11594b;
        OverlayViewController overlayViewController = objectLongPressProcessorCallback.f11603a.f44365b.f10391k3;
        if (overlayViewController != null) {
            overlayViewController.m6152i();
        }
        if (m5882c(arrayList)) {
            CommonUtil commonUtil = CommonUtil.f12429a;
            Bitmap bitmap = (Bitmap) objectLongPressProcessorCallback.f11604b.invoke();
            RectF rectF = this.f11597e.f11653b;
            commonUtil.getClass();
            Bitmap bitmapM6082c = CommonUtil.m6082c(bitmap, rectF);
            if (bitmapM6082c != null) {
                if (this.f11598f != null) {
                    objectLongPressProcessorDependencies.f11610e.m5638l();
                    C0915p1 c0915p1 = this.f11598f;
                    if (c0915p1 != null) {
                        c0915p1.mo2419e(null);
                    }
                    this.f11598f = null;
                }
                this.f11595c.f11632t = 1;
                this.f11598f = AbstractC0878d0.m2345C(objectLongPressProcessorDependencies.f11611f, null, null, new ObjectLongPressProcessor$runObjectCaptureWithLongPress$1(this, bitmapM6082c, motionEvent, null), 3);
            }
        }
        objectLongPressProcessorCallback.f11605c.invoke();
    }

    /* JADX INFO: renamed from: b */
    public final boolean m5881b(MotionEvent motionEvent, String str) {
        TouchEventUtils.f12474a.getClass();
        if (!TouchEventUtils.m6107a(motionEvent)) {
            return false;
        }
        this.f11596d.mo6510b(AbstractC2834b.m8493j("We don't handle ", str, " when touch was palm touch"), new Object[0]);
        return true;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m5882c(ArrayList arrayList) {
        Rune.f13043a.getClass();
        if (!((Boolean) Rune.f13017N.getValue()).booleanValue()) {
            return !arrayList.isEmpty();
        }
        RectF rectF = this.f11597e.f11653b;
        PointF pointF = this.f11595c.f11631s;
        return rectF.contains(pointF.x, pointF.y);
    }
}
