package com.samsung.android.app.smartcapture.solution.scheduling;

import android.content.Context;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import kotlin.Metadata;
import su.AbstractC9529c;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.solution.scheduling.ScreenshotCheckWorker$Companion", m18691f = "ScreenshotCheckWorker.kt", m18692l = {Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULE_FIELD_NUMBER}, m18693m = "registerScreenshotWorker", m18694v = 1)
final class ScreenshotCheckWorker$Companion$registerScreenshotWorker$1 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f16953H;

    /* JADX INFO: renamed from: e */
    public Context f16954e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f16955f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ ScreenshotCheckWorker.Companion f16956s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenshotCheckWorker$Companion$registerScreenshotWorker$1(ScreenshotCheckWorker.Companion companion, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f16956s = companion;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f16955f = obj;
        this.f16953H |= Integer.MIN_VALUE;
        return this.f16956s.m8034a(null, this);
    }
}
