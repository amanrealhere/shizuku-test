package com.samsung.android.app.smartcapture.aiassist.controller.gesture;

import android.os.Handler;
import com.samsung.android.app.smartcapture.aiassist.controller.ObjectCaptureViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.ScreenAiViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleUiViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.selection.ObjectLongPressProcessor;
import com.samsung.android.app.smartcapture.aiassist.controller.selection.SelectionHandler;
import com.samsung.android.app.smartcapture.aiassist.controller.selection.TextLongPressProcessor;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropHandlerViewModel;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import p021ay.C0915p1;
import p127eq.C4291c;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/gesture/LongPressGestureHandler;", "", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class LongPressGestureHandler {

    /* JADX INFO: renamed from: p */
    public static final /* synthetic */ int f11342p = 0;

    /* JADX INFO: renamed from: a */
    public final SelectionHandler f11343a;

    /* JADX INFO: renamed from: b */
    public final LoggerBase f11344b;

    /* JADX INFO: renamed from: c */
    public final Handler f11345c;

    /* JADX INFO: renamed from: d */
    public final Handler f11346d;

    /* JADX INFO: renamed from: e */
    public final Handler f11347e;

    /* JADX INFO: renamed from: f */
    public CropHandlerViewModel f11348f;

    /* JADX INFO: renamed from: g */
    public CapsuleUiViewModel f11349g;

    /* JADX INFO: renamed from: h */
    public TextLongPressProcessor f11350h;

    /* JADX INFO: renamed from: i */
    public ObjectLongPressProcessor f11351i;

    /* JADX INFO: renamed from: j */
    public ObjectCaptureViewModel f11352j;

    /* JADX INFO: renamed from: k */
    public ScreenAiViewModel f11353k;

    /* JADX INFO: renamed from: l */
    public Function0 f11354l;

    /* JADX INFO: renamed from: m */
    public Function0 f11355m;

    /* JADX INFO: renamed from: n */
    public Function0 f11356n;

    /* JADX INFO: renamed from: o */
    public boolean f11357o;

    @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/gesture/LongPressGestureHandler$Companion;", "", "<init>", "()V", "INDICATOR_DELAY", "", "LONGPRESS_DELAY", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
    }

    public LongPressGestureHandler(SelectionHandler selectionHandler) {
        AbstractC6405j.m14278f(selectionHandler, "selectionHandler");
        this.f11343a = selectionHandler;
        Logger.f13199a.getClass();
        this.f11344b = Logger.Companion.m6513b("LongPressGestureHandler");
        this.f11345c = new Handler();
        this.f11346d = new Handler();
        this.f11347e = new Handler();
        this.f11354l = new C4291c(19);
        this.f11355m = new C4291c(19);
        this.f11356n = new C4291c(19);
    }

    /* JADX INFO: renamed from: a */
    public final void m5822a() {
        this.f11344b.m6514d("cancelLongPress", new Object[0]);
        ObjectLongPressProcessor objectLongPressProcessor = this.f11351i;
        if (objectLongPressProcessor != null) {
            objectLongPressProcessor.f11593a.f11610e.m5638l();
            C0915p1 c0915p1 = objectLongPressProcessor.f11598f;
            if (c0915p1 != null) {
                c0915p1.mo2419e(null);
            }
            objectLongPressProcessor.f11598f = null;
        } else {
            ScreenAiViewModel screenAiViewModel = this.f11353k;
            if (screenAiViewModel != null) {
                screenAiViewModel.m5638l();
            }
        }
        this.f11346d.removeCallbacksAndMessages(null);
        this.f11345c.removeCallbacksAndMessages(null);
        this.f11347e.removeCallbacksAndMessages(null);
        ObjectCaptureViewModel objectCaptureViewModel = this.f11352j;
        if (objectCaptureViewModel != null) {
            objectCaptureViewModel.m5624g();
        }
        this.f11343a.f11632t = 0;
    }
}
