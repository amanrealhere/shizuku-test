package com.samsung.android.app.smartcapture.screenrecorder.view;

import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.screenrecorder.ScreenRecorderController;
import com.samsung.android.app.smartcapture.screenrecorder.util.ContextUtil;
import com.samsung.android.app.smartcapture.screenrecorder.util.Log;
import com.samsung.android.app.smartcapture.screenrecorder.util.ScreenRecorderUtils;
import com.samsung.android.spen.pen.SpenSettingPenInfo;
import com.samsung.android.spen.pen.document.SpenNoteDoc;
import com.samsung.android.spen.pen.document.SpenPageDoc;
import com.samsung.android.spen.pen.engine.writingview.SpenWritingView;

/* JADX INFO: loaded from: classes.dex */
public class AnnotationView {

    /* JADX INFO: renamed from: a */
    public final Context f14449a;

    /* JADX INFO: renamed from: b */
    public SpenWritingView f14450b;

    /* JADX INFO: renamed from: c */
    public SpenNoteDoc f14451c;

    /* JADX INFO: renamed from: d */
    public SpenPageDoc f14452d;

    /* JADX INFO: renamed from: e */
    public WindowManager f14453e;

    /* JADX INFO: renamed from: f */
    public WindowManager.LayoutParams f14454f;

    /* JADX INFO: renamed from: g */
    public ViewGroup f14455g;

    /* JADX INFO: renamed from: h */
    public AnnotationViewListener f14456h;

    /* JADX INFO: renamed from: j */
    public boolean f14458j;

    /* JADX INFO: renamed from: i */
    public int f14457i = -11710555;

    /* JADX INFO: renamed from: k */
    public boolean f14459k = false;

    /* JADX INFO: renamed from: l */
    public boolean f14460l = false;

    /* JADX INFO: renamed from: m */
    public boolean f14461m = false;

    /* JADX INFO: renamed from: n */
    public final SpenPageDoc.HistoryListener f14462n = new SpenPageDoc.HistoryListener() { // from class: com.samsung.android.app.smartcapture.screenrecorder.view.AnnotationView.1
        @Override // com.samsung.android.spen.pen.document.SpenPageDoc.HistoryListener
        public final void onCommit(SpenPageDoc spenPageDoc) {
            AnnotationView annotationView = AnnotationView.this;
            AnnotationViewListener annotationViewListener = annotationView.f14456h;
            boolean zIsUndoable = annotationView.f14452d.isUndoable();
            ScreenRecorderController screenRecorderController = (ScreenRecorderController) annotationViewListener;
            screenRecorderController.getClass();
            Log.m7178d("ScreenRecorderController", "onUndoable() : " + zIsUndoable);
            screenRecorderController.f13928f.m7262z(zIsUndoable);
            AnnotationViewListener annotationViewListener2 = annotationView.f14456h;
            boolean zIsRedoable = annotationView.f14452d.isRedoable();
            ScreenRecorderController screenRecorderController2 = (ScreenRecorderController) annotationViewListener2;
            screenRecorderController2.getClass();
            Log.m7178d("ScreenRecorderController", "onRedoable() : " + zIsRedoable);
            screenRecorderController2.f13928f.m7261y(zIsRedoable);
        }

        @Override // com.samsung.android.spen.pen.document.SpenPageDoc.HistoryListener
        public final void onRedoable(SpenPageDoc spenPageDoc, boolean z9) {
            ScreenRecorderController screenRecorderController = (ScreenRecorderController) AnnotationView.this.f14456h;
            screenRecorderController.getClass();
            Log.m7178d("ScreenRecorderController", "onRedoable() : " + z9);
            screenRecorderController.f13928f.m7261y(z9);
        }

        @Override // com.samsung.android.spen.pen.document.SpenPageDoc.HistoryListener
        public final void onUndoable(SpenPageDoc spenPageDoc, boolean z9) {
            AnnotationView annotationView = AnnotationView.this;
            ScreenRecorderController screenRecorderController = (ScreenRecorderController) annotationView.f14456h;
            screenRecorderController.getClass();
            Log.m7178d("ScreenRecorderController", "onUndoable() : " + z9);
            screenRecorderController.f13928f.m7262z(z9);
            if (annotationView.f14460l) {
                return;
            }
            annotationView.f14460l = true;
        }
    };

    /* JADX INFO: renamed from: o */
    public final View.OnHoverListener f14463o = new View.OnHoverListener() { // from class: com.samsung.android.app.smartcapture.screenrecorder.view.AnnotationView.2
        @Override // android.view.View.OnHoverListener
        public final boolean onHover(View view, MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            if (action == 7 || action == 9) {
                boolean zIsButtonPressed = motionEvent.isButtonPressed(32);
                AnnotationView annotationView = AnnotationView.this;
                if (zIsButtonPressed) {
                    if (!annotationView.f14459k) {
                        annotationView.f14459k = true;
                        AnnotationView.m7213a(annotationView, 2);
                        Log.m7175a("AnnotationView", "updateTooltypeAction to MODE_ERASER...");
                        Log.m7175a("AnnotationView", "action is : " + motionEvent.getAction());
                        return false;
                    }
                } else if (!motionEvent.isButtonPressed(32) && annotationView.f14459k) {
                    annotationView.f14459k = false;
                    AnnotationView.m7213a(annotationView, 1);
                    Log.m7175a("AnnotationView", "updateTooltypeAction to MODE_PEN...");
                    Log.m7175a("AnnotationView", "action is : " + motionEvent.getAction());
                }
            }
            return false;
        }
    };

    public AnnotationView(ContextThemeWrapper contextThemeWrapper) {
        if (ScreenRecorderUtils.m7200f()) {
            this.f14449a = new ContextThemeWrapper(ContextUtil.m7172a(contextThemeWrapper, DeviceUtils.m6286K("TYPE_UNDER_APPLICATION_OVERLAY")), R.style.AppTheme);
        } else {
            this.f14449a = contextThemeWrapper;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m7213a(AnnotationView annotationView, int i11) {
        SpenWritingView spenWritingView = annotationView.f14450b;
        if (spenWritingView == null) {
            return;
        }
        if (i11 == 2) {
            spenWritingView.setToolTypeAction(1, 8);
            annotationView.f14450b.setToolTypeAction(2, 8);
            annotationView.f14450b.setToolTypeAction(3, 8);
            annotationView.f14450b.setToolTypeAction(6, 8);
            return;
        }
        if (i11 == 1) {
            spenWritingView.setToolTypeAction(1, 2);
            annotationView.f14450b.setToolTypeAction(2, 2);
            annotationView.f14450b.setToolTypeAction(3, 2);
            annotationView.f14450b.setToolTypeAction(6, 2);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m7214b() {
        ViewGroup viewGroup;
        WindowManager windowManager = this.f14453e;
        if (windowManager != null && (viewGroup = this.f14455g) != null) {
            try {
                windowManager.removeViewImmediate(viewGroup);
            } catch (IllegalArgumentException unused) {
                Log.m7176b("AnnotationView", "removeAnnotationView() : Annotation view was already removed");
            }
        }
        SpenWritingView spenWritingView = this.f14450b;
        if (spenWritingView != null) {
            spenWritingView.setOnHoverListener(null);
            this.f14450b.close();
            this.f14450b = null;
        }
        SpenNoteDoc spenNoteDoc = this.f14451c;
        if (spenNoteDoc != null) {
            try {
                spenNoteDoc.close();
            } catch (Exception e2) {
                Log.m7176b("AnnotationView", "removeAnnotationView, Exception occurred while closing noteDoc : " + e2);
            }
            this.f14451c = null;
            this.f14452d = null;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m7215c(int i11) {
        SpenWritingView spenWritingView = this.f14450b;
        if (spenWritingView == null) {
            this.f14457i = i11;
            return;
        }
        SpenSettingPenInfo penSettingInfo = spenWritingView.getPenSettingInfo();
        if (penSettingInfo != null) {
            penSettingInfo.setColor(i11);
        }
        this.f14450b.setPenSettingInfo(penSettingInfo);
    }

    /* JADX INFO: renamed from: d */
    public final void m7216d(int i11) {
        SpenWritingView spenWritingView = this.f14450b;
        if (spenWritingView != null) {
            SpenSettingPenInfo penSettingInfo = spenWritingView.getPenSettingInfo();
            if (penSettingInfo != null) {
                penSettingInfo.setSize(((i11 * 34.554375f) / 100.0f) + 3.211875f);
            }
            this.f14450b.setPenSettingInfo(penSettingInfo);
        }
    }
}
