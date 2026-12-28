package com.samsung.android.app.smartcapture.aiassist.controller.screenentity;

import androidx.lifecycle.C0561s;
import com.samsung.android.app.smartcapture.aiassist.controller.ScreenAiViewModel;
import com.samsung.android.app.smartcapture.aiassist.logging.AiCraftLoggingManager;
import com.samsung.android.app.smartcapture.aiassist.model.datacollector.DataCollector;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p021ay.AbstractC0878d0;
import p526wg.C11449a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/screenentity/ScreenEntityProcessor;", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ScreenEntityProcessor {

    /* JADX INFO: renamed from: a */
    public final ScreenEntityHandlerFactory f11563a;

    /* JADX INFO: renamed from: b */
    public AiCraftLoggingManager f11564b;

    public ScreenEntityProcessor(ScreenEntityHandlerFactory screenEntityHandlerFactory) {
        AbstractC6405j.m14278f(screenEntityHandlerFactory, "screenEntityHandlerFactory");
        this.f11563a = screenEntityHandlerFactory;
    }

    /* JADX INFO: renamed from: a */
    public final void m5878a(C0561s c0561s, ScreenAiViewModel screenAiViewModel, DataCollector dataCollector, C11449a c11449a) {
        AbstractC6405j.m14278f(screenAiViewModel, "screenAiViewModel");
        AbstractC0878d0.m2345C(c0561s, null, null, new ScreenEntityProcessor$collectScreenEntityList$1(screenAiViewModel, this, dataCollector, c11449a, null), 3);
    }
}
