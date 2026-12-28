package com.samsung.android.app.smartcapture.aiassist.controller.window;

import com.samsung.android.app.smartcapture.aiassist.controller.AiAssistSmartSelectActivity;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import kotlin.Metadata;
import p471u6.C10037b;
import p471u6.C10042g;
import p471u6.InterfaceC10043h;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/window/AiSelectWindowFlexManager;", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class AiSelectWindowFlexManager {

    /* JADX INFO: renamed from: a */
    public final AiAssistSmartSelectActivity f11916a;

    /* JADX INFO: renamed from: b */
    public final AiAssistSmartSelectActivity f11917b;

    /* JADX INFO: renamed from: c */
    public final LoggerBase f11918c;

    /* JADX INFO: renamed from: d */
    public final C10037b f11919d;

    public AiSelectWindowFlexManager(AiAssistSmartSelectActivity aiAssistSmartSelectActivity, AiAssistSmartSelectActivity aiAssistSmartSelectActivity2) {
        this.f11916a = aiAssistSmartSelectActivity;
        this.f11917b = aiAssistSmartSelectActivity2;
        Logger.f13199a.getClass();
        this.f11918c = Logger.Companion.m6513b("AiSelectWindowFlexManager");
        InterfaceC10043h.f41083a.getClass();
        this.f11919d = C10042g.m19309a(aiAssistSmartSelectActivity);
    }
}
