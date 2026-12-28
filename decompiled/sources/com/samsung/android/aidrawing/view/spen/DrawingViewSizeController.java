package com.samsung.android.aidrawing.view.spen;

import android.content.Context;
import android.graphics.Bitmap;
import com.samsung.android.aidrawing.common.flow.FlowFactory;
import com.samsung.android.aidrawing.common.flow.share.FlowEvent;
import com.samsung.android.aidrawing.common.flow.state.StateFlowDelegate;
import com.samsung.android.aidrawing.common.logging.Logger;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.common.state.ModeStateManager;
import com.samsung.android.aidrawing.common.utils.DeviceUtils;
import com.samsung.android.aidrawing.common.utils.MathUtils;
import com.samsung.android.aidrawing.view.SpenNoteDocSizeInfo;
import com.samsung.android.aidrawing.view.size.PageImageParams;
import com.samsung.android.aidrawing.view.size.PageImageParamsFactory;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.spen.pen.document.SpenNoteDoc;
import kotlin.Metadata;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/view/spen/DrawingViewSizeController;", "", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class DrawingViewSizeController {

    /* JADX INFO: renamed from: a */
    public final SpenDrawingView f9799a;

    /* JADX INFO: renamed from: b */
    public final LoggerBase f9800b;

    /* JADX INFO: renamed from: c */
    public final PageImageParams f9801c;

    /* JADX INFO: renamed from: d */
    public float f9802d;

    public DrawingViewSizeController(Context context, SpenDrawingView spenDrawingView) {
        this.f9799a = spenDrawingView;
        Logger.f8663a.getClass();
        this.f9800b = Logger.Companion.m4849a("DrawingViewSizeController");
        PageImageParamsFactory.f9791a.getClass();
        this.f9801c = PageImageParamsFactory.m5121a(context);
        this.f9802d = 1.0f;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m5126c() {
        FlowFactory.f8474a.getClass();
        return ((Number) FlowFactory.f8475b.f8632Q.f8611v.f21943a.getValue()).intValue() == 2;
    }

    /* JADX INFO: renamed from: a */
    public final SpenNoteDocSizeInfo m5127a(int i11, int i12, int i13, int i14) {
        boolean zM5126c = m5126c();
        LoggerBase loggerBase = this.f9800b;
        if (zM5126c) {
            MathUtils.f8737a.getClass();
            int iM4899a = MathUtils.m4899a(i14 * i11, i12);
            if (SpenDrawingView.m5131i()) {
                FlowFactory.f8474a.getClass();
                SpenNoteDoc spenNoteDoc = (SpenNoteDoc) FlowFactory.f8475b.f8632Q.f8600k.f21943a.getValue();
                iM4899a = Math.min(iM4899a, spenNoteDoc != null ? spenNoteDoc.getWidth() : 0);
            }
            if (i13 > iM4899a) {
                i13 = iM4899a;
            }
            int iM4899a2 = MathUtils.m4899a(i12 * i13, i11);
            StringBuilder sbM8502s = AbstractC2834b.m8502s("adjustNoteDocSizeInfo ", ":", " maxNoteDocWidth=", i11, i12);
            AbstractC6317a.m14178v(sbM8502s, iM4899a, ", newNoteDocWidth=", i13, ", newNoteDocHeight=");
            sbM8502s.append(iM4899a2);
            loggerBase.m4853d(sbM8502s.toString(), new Object[0]);
            return new SpenNoteDocSizeInfo(i13, iM4899a2);
        }
        MathUtils.f8737a.getClass();
        int iM4899a3 = MathUtils.m4899a(i13 * i11, i12);
        if (SpenDrawingView.m5131i()) {
            FlowFactory.f8474a.getClass();
            SpenNoteDoc spenNoteDoc2 = (SpenNoteDoc) FlowFactory.f8475b.f8632Q.f8600k.f21943a.getValue();
            iM4899a3 = Math.min(iM4899a3, spenNoteDoc2 != null ? spenNoteDoc2.getHeight() : 0);
        }
        if (i14 > iM4899a3) {
            i14 = iM4899a3;
        }
        int iM4899a4 = MathUtils.m4899a(i12 * i14, i11);
        StringBuilder sbM8502s2 = AbstractC2834b.m8502s("adjustBarTypeNoteDocSizeInfo ", ":", " newNoteDocHeight=", i12, i11);
        AbstractC6317a.m14178v(sbM8502s2, i14, ", newNoteDocWidth=", iM4899a4, ", newNoteDocHeight=");
        sbM8502s2.append(i14);
        loggerBase.m4853d(sbM8502s2.toString(), new Object[0]);
        return new SpenNoteDocSizeInfo(iM4899a4, i14);
    }

    /* JADX INFO: renamed from: b */
    public final SpenNoteDocSizeInfo m5128b(Context context) {
        int i11;
        int iMo5114c;
        int iMo5113b;
        SpenNoteDocSizeInfo spenNoteDocSizeInfo;
        SpenNoteDocSizeInfo spenNoteDocSizeInfo2 = new SpenNoteDocSizeInfo(0, 0);
        ModeStateManager.f8683a.getClass();
        boolean zM4865e = ModeStateManager.m4865e();
        PageImageParams pageImageParams = this.f9801c;
        LoggerBase loggerBase = this.f9800b;
        SpenDrawingView spenDrawingView = this.f9799a;
        if (zM4865e) {
            int width = spenDrawingView.getWidth();
            int height = spenDrawingView.getHeight();
            if (SpenDrawingView.m5131i()) {
                loggerBase.m4853d(AbstractC6317a.m14163g(width, height, "initNoteDocSizeInfo saved noteDocWidth=", ", noteDocHeight="), new Object[0]);
                spenNoteDocSizeInfo = new SpenNoteDocSizeInfo(width, height);
            } else {
                loggerBase.m4853d(AbstractC6317a.m14163g(pageImageParams.mo5114c(), pageImageParams.mo5113b(), "initNoteDocSizeInfo pageImageSize.maxDrawingViewWidth=", " pageImageSize.maxDrawingViewHeight="), new Object[0]);
                if (m5126c()) {
                    if (pageImageParams.mo5114c() < pageImageParams.mo5113b()) {
                        iMo5114c = pageImageParams.mo5113b();
                        iMo5113b = pageImageParams.mo5114c();
                    } else {
                        iMo5114c = pageImageParams.mo5114c();
                        iMo5113b = pageImageParams.mo5113b();
                    }
                } else if (pageImageParams.mo5114c() > pageImageParams.mo5113b()) {
                    iMo5114c = pageImageParams.mo5113b();
                    iMo5113b = pageImageParams.mo5114c();
                } else {
                    iMo5114c = pageImageParams.mo5114c();
                    iMo5113b = pageImageParams.mo5113b();
                }
                loggerBase.m4853d(AbstractC6317a.m14163g(iMo5114c, iMo5113b, "initNoteDocSizeInfo noteDocWidth=", ", noteDocHeight="), new Object[0]);
                spenNoteDocSizeInfo = new SpenNoteDocSizeInfo(iMo5114c, iMo5113b);
            }
            DeviceUtils.f8709a.getClass();
            boolean zM4882a = DeviceUtils.m4882a();
            int iMin = spenNoteDocSizeInfo.f9530a;
            int iMin2 = spenNoteDocSizeInfo.f9531b;
            if (!zM4882a || DeviceUtils.m4884c()) {
                spenNoteDocSizeInfo2 = DeviceUtils.m4887f() ? m5127a(4, 3, iMin, iMin2) : m5127a(16, 9, iMin, iMin2);
            } else {
                loggerBase.m4853d("adjustSymmetricTypeNoteDocSizeInfo 1:1", new Object[0]);
                if (SpenDrawingView.m5131i()) {
                    FlowFactory.f8474a.getClass();
                    StateFlowDelegate stateFlowDelegate = FlowFactory.f8475b;
                    SpenNoteDoc spenNoteDoc = (SpenNoteDoc) stateFlowDelegate.f8632Q.f8600k.f21943a.getValue();
                    iMin = Math.min(iMin, spenNoteDoc != null ? spenNoteDoc.getWidth() : 0);
                    SpenNoteDoc spenNoteDoc2 = (SpenNoteDoc) stateFlowDelegate.f8632Q.f8600k.f21943a.getValue();
                    iMin2 = Math.min(iMin2, spenNoteDoc2 != null ? spenNoteDoc2.getHeight() : 0);
                }
                int iMin3 = Math.min(iMin, iMin2);
                spenNoteDocSizeInfo2 = new SpenNoteDocSizeInfo(iMin3, iMin3);
            }
        }
        if (ModeStateManager.m4863c()) {
            FlowFactory.f8474a.getClass();
            StateFlowDelegate stateFlowDelegate2 = FlowFactory.f8475b;
            Bitmap bitmap = (Bitmap) stateFlowDelegate2.f8632Q.f8593d.f21943a.getValue();
            int width2 = bitmap != null ? bitmap.getWidth() : spenDrawingView.getWidth();
            Bitmap bitmap2 = (Bitmap) stateFlowDelegate2.f8632Q.f8593d.f21943a.getValue();
            int height2 = bitmap2 != null ? bitmap2.getHeight() : spenDrawingView.getHeight();
            int iMo5115d = pageImageParams.mo5115d();
            int iMo5117f = pageImageParams.mo5117f();
            if (!SpenDrawingView.m5131i()) {
                iMo5115d = pageImageParams.mo5116e();
                iMo5117f = pageImageParams.mo5118g();
            }
            if (iMo5117f > iMo5115d) {
                iMo5117f = iMo5115d;
            }
            loggerBase.m4853d(AbstractC0073a.m156h(iMo5115d, iMo5117f, ", minSize=", AbstractC2834b.m8502s("adjustSgeNoteDocSizeInfo noteDocWidth=", ", noteDocHeight=", ", maxSize=", width2, height2)), new Object[0]);
            if (width2 > iMo5117f || height2 > iMo5117f) {
                if (width2 > height2) {
                    i11 = (height2 * iMo5115d) / width2;
                } else {
                    int i12 = (width2 * iMo5115d) / height2;
                    i11 = iMo5115d;
                    iMo5115d = i12;
                }
            } else if (width2 > height2) {
                i11 = (height2 * iMo5117f) / width2;
                iMo5115d = iMo5117f;
            } else {
                iMo5115d = (width2 * iMo5117f) / height2;
                i11 = iMo5117f;
            }
            spenNoteDocSizeInfo2 = new SpenNoteDocSizeInfo(iMo5115d, i11);
        }
        int i13 = spenNoteDocSizeInfo2.f9530a;
        int i14 = spenNoteDocSizeInfo2.f9531b;
        loggerBase.m4853d(AbstractC0073a.m156h(i13, i14, ", noteDocHeight=", AbstractC2834b.m8502s("getNoteDocSizeInfo FINAL ViewW=", ", ViewH=", ", noteDocWidth=", spenDrawingView.getWidth(), spenDrawingView.getHeight())), new Object[0]);
        SpenNoteDocSizeInfo spenNoteDocSizeInfo3 = new SpenNoteDocSizeInfo(i13, i14);
        FlowFactory.f8474a.getClass();
        FlowFactory.f8475b.f8631P.m4840u(spenNoteDocSizeInfo3);
        FlowFactory.f8476c.f8552d.m4809a(FlowEvent.UpdateDrawableArea.f8538a, "");
        return spenNoteDocSizeInfo3;
    }
}
