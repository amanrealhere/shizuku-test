package com.samsung.android.app.smartcapture.aiassist.controller.state;

import com.samsung.android.app.smartcapture.aiassist.controller.AiAssistSmartSelectActivity;
import com.samsung.android.app.smartcapture.aiassist.controller.AiSelectUiViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.C2265a;
import com.samsung.android.app.smartcapture.aiassist.controller.ObjectCaptureViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.ScreenCaptureViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropHandlerViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.util.LifecycleUtils;
import com.samsung.android.app.smartcapture.aiassist.controller.window.AiSelectWindowManager;
import com.samsung.android.app.smartcapture.aiassist.view.OverlayViewController;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p526wg.C11450b;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/state/AiSelectStateObserver;", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class AiSelectStateObserver {

    /* JADX INFO: renamed from: a */
    public final AiAssistSmartSelectActivity f11774a;

    /* JADX INFO: renamed from: b */
    public final ScreenCaptureViewModel f11775b;

    /* JADX INFO: renamed from: c */
    public final AiSelectWindowManager f11776c;

    /* JADX INFO: renamed from: d */
    public final OverlayViewController f11777d;

    /* JADX INFO: renamed from: e */
    public final CropHandlerViewModel f11778e;

    /* JADX INFO: renamed from: f */
    public final ObjectCaptureViewModel f11779f;

    /* JADX INFO: renamed from: g */
    public final AiSelectUiViewModel f11780g;

    /* JADX INFO: renamed from: h */
    public final C11450b f11781h;

    /* JADX INFO: renamed from: i */
    public final C2265a f11782i;

    /* JADX INFO: renamed from: j */
    public AiSelectStateHandler f11783j;

    public AiSelectStateObserver(AiAssistSmartSelectActivity aiAssistSmartSelectActivity, ScreenCaptureViewModel screenCaptureViewModel, AiSelectWindowManager aiSelectWindowManager, OverlayViewController overlayViewController, CropHandlerViewModel cropHandlerViewModel, ObjectCaptureViewModel objectCaptureViewModel, AiSelectUiViewModel aiSelectUiViewModel, C11450b c11450b, C2265a c2265a) {
        AbstractC6405j.m14278f(screenCaptureViewModel, "screenCaptureViewModel");
        AbstractC6405j.m14278f(aiSelectWindowManager, "aiSelectWindowManager");
        AbstractC6405j.m14278f(cropHandlerViewModel, "cropHandlerViewModel");
        AbstractC6405j.m14278f(objectCaptureViewModel, "objectCaptureViewModel");
        AbstractC6405j.m14278f(aiSelectUiViewModel, "aiSelectUiViewModel");
        this.f11774a = aiAssistSmartSelectActivity;
        this.f11775b = screenCaptureViewModel;
        this.f11776c = aiSelectWindowManager;
        this.f11777d = overlayViewController;
        this.f11778e = cropHandlerViewModel;
        this.f11779f = objectCaptureViewModel;
        this.f11780g = aiSelectUiViewModel;
        this.f11781h = c11450b;
        this.f11782i = c2265a;
    }

    /* JADX INFO: renamed from: a */
    public final void m5926a() {
        LifecycleUtils lifecycleUtils = LifecycleUtils.f11909a;
        AiSelectStateObserver$observeScreenCaptureState$1 aiSelectStateObserver$observeScreenCaptureState$1 = new AiSelectStateObserver$observeScreenCaptureState$1(this, null);
        lifecycleUtils.getClass();
        LifecycleUtils.m5953a(this.f11774a, aiSelectStateObserver$observeScreenCaptureState$1);
    }

    /* JADX INFO: renamed from: b */
    public final void m5927b() {
        LifecycleUtils lifecycleUtils = LifecycleUtils.f11909a;
        AiSelectStateObserver$observeWindowState$1 aiSelectStateObserver$observeWindowState$1 = new AiSelectStateObserver$observeWindowState$1(this, null);
        lifecycleUtils.getClass();
        AiAssistSmartSelectActivity aiAssistSmartSelectActivity = this.f11774a;
        LifecycleUtils.m5954b(aiAssistSmartSelectActivity, aiSelectStateObserver$observeWindowState$1);
        LifecycleUtils.m5954b(aiAssistSmartSelectActivity, new AiSelectStateObserver$observeOverlayEvent$1(this, null));
        LifecycleUtils.m5953a(aiAssistSmartSelectActivity, new AiSelectStateObserver$observeGuideViewEvent$1(this, null));
        LifecycleUtils.m5954b(aiAssistSmartSelectActivity, new AiSelectStateObserver$observeCropHandlerState$1(this, null));
        LifecycleUtils.m5954b(aiAssistSmartSelectActivity, new AiSelectStateObserver$observeObjectCaptureUiState$1(this, null));
    }
}
