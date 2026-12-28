package com.samsung.android.app.smartcapture.aiassist.controller.window;

import com.samsung.android.app.smartcapture.aiassist.controller.AiAssistSmartSelectActivity;
import com.samsung.android.app.smartcapture.aiassist.controller.state.WindowState;
import com.samsung.android.app.smartcapture.aiassist.controller.util.LifecycleUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p131ey.AbstractC4374e1;
import p131ey.C4410q1;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/window/AiSelectWindowManager;", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class AiSelectWindowManager {

    /* JADX INFO: renamed from: a */
    public final AiAssistSmartSelectActivity f11928a;

    /* JADX INFO: renamed from: b */
    public final C4410q1 f11929b;

    /* JADX INFO: renamed from: c */
    public final C4410q1 f11930c;

    /* JADX INFO: renamed from: d */
    public final AiSelectWindowStateManager f11931d;

    /* JADX INFO: renamed from: e */
    public final AiSelectWindowImageManager f11932e;

    /* JADX INFO: renamed from: f */
    public final AiSelectWindowFlexManager f11933f;

    public AiSelectWindowManager(AiAssistSmartSelectActivity aiAssistSmartSelectActivity, AiAssistSmartSelectActivity aiAssistSmartSelectActivity2) {
        this.f11928a = aiAssistSmartSelectActivity;
        C4410q1 c4410q1M11836c = AbstractC4374e1.m11836c(WindowState.IsWritingAssistInVisible.f11835a);
        this.f11929b = c4410q1M11836c;
        this.f11930c = c4410q1M11836c;
        this.f11931d = new AiSelectWindowStateManager(aiAssistSmartSelectActivity);
        this.f11932e = new AiSelectWindowImageManager(aiAssistSmartSelectActivity);
        this.f11933f = new AiSelectWindowFlexManager(aiAssistSmartSelectActivity, aiAssistSmartSelectActivity2);
    }

    /* JADX INFO: renamed from: a */
    public final void m5955a() {
        AiSelectWindowFlexManager aiSelectWindowFlexManager = this.f11933f;
        aiSelectWindowFlexManager.getClass();
        C4410q1 windowState = this.f11929b;
        AbstractC6405j.m14278f(windowState, "windowState");
        LifecycleUtils lifecycleUtils = LifecycleUtils.f11909a;
        AiAssistSmartSelectActivity aiAssistSmartSelectActivity = aiSelectWindowFlexManager.f11917b;
        AiSelectWindowFlexManager$observeFlexMode$1 aiSelectWindowFlexManager$observeFlexMode$1 = new AiSelectWindowFlexManager$observeFlexMode$1(aiSelectWindowFlexManager, windowState, null);
        lifecycleUtils.getClass();
        LifecycleUtils.m5954b(aiAssistSmartSelectActivity, aiSelectWindowFlexManager$observeFlexMode$1);
    }
}
