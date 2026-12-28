package com.samsung.android.aidrawing.common.flow.share;

import com.samsung.android.aidrawing.common.logging.Logger;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.app.smartcapture.baseutil.kotlin.CoroutineSwitcher;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/flow/share/SharedFlowDelegate;", "", "<init>", "()V", "Emitter", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class SharedFlowDelegate {

    /* JADX INFO: renamed from: a */
    public final LoggerBase f8549a;

    /* JADX INFO: renamed from: b */
    public final AdSharedFlow.EventFlow f8550b;

    /* JADX INFO: renamed from: c */
    public final AdSharedFlow.ViewEventFlow f8551c;

    /* JADX INFO: renamed from: d */
    public final Emitter f8552d;

    /* JADX INFO: renamed from: e */
    public final SharedFlow f8553e;

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/flow/share/SharedFlowDelegate$Emitter;", "", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public final class Emitter {
        public Emitter() {
        }

        /* JADX INFO: renamed from: c */
        public static void m4807c(Emitter emitter, ViewEvent viewEvent) {
            emitter.getClass();
            CoroutineSwitcher.Chain.m6489e(CoroutineSwitcher.m6487a(CoroutineSwitcher.f13150a).m6492d(new SharedFlowDelegate$Emitter$emitViewEventFlow$1(SharedFlowDelegate.this, viewEvent, "", null)), null, null, 15);
        }

        /* JADX INFO: renamed from: d */
        public static void m4808d(Emitter emitter, ViewEvent.ResetViewEvent resetViewEvent) {
            emitter.getClass();
            CoroutineSwitcher.Chain.m6489e(CoroutineSwitcher.m6487a(CoroutineSwitcher.f13150a).m6490b(new SharedFlowDelegate$Emitter$emitViewEventFlowDelayed$1(2, null)).m6492d(new SharedFlowDelegate$Emitter$emitViewEventFlowDelayed$2(SharedFlowDelegate.this, resetViewEvent, "", null)), null, null, 15);
        }

        /* JADX INFO: renamed from: a */
        public final void m4809a(FlowEvent event, String str) {
            AbstractC6405j.m14278f(event, "event");
            CoroutineSwitcher.Chain.m6489e(CoroutineSwitcher.m6487a(CoroutineSwitcher.f13150a).m6492d(new SharedFlowDelegate$Emitter$emitEventFlow$1(SharedFlowDelegate.this, event, str, null)), null, null, 15);
        }
    }

    public SharedFlowDelegate() {
        Logger.f8663a.getClass();
        this.f8549a = Logger.Companion.m4849a("SharedFlow");
        AdSharedFlow.EventFlow eventFlow = new AdSharedFlow.EventFlow();
        this.f8550b = eventFlow;
        AdSharedFlow.ViewEventFlow viewEventFlow = new AdSharedFlow.ViewEventFlow();
        this.f8551c = viewEventFlow;
        this.f8552d = new Emitter();
        this.f8553e = new SharedFlow(eventFlow, viewEventFlow);
    }
}
