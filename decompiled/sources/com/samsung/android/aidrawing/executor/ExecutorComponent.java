package com.samsung.android.aidrawing.executor;

import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.base.Component;
import com.samsung.android.aidrawing.common.logging.Logger;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.settings.AiDrawingSettingsProvider;
import com.samsung.android.app.smartcapture.baseutil.kotlin.CoroutineSwitcher;
import kotlin.Metadata;
import p021ay.C0915p1;
import p195hi.C5422b;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/executor/ExecutorComponent;", "Lcom/samsung/android/aidrawing/base/Component;", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ExecutorComponent extends Component {

    /* JADX INFO: renamed from: d */
    public final LoggerBase f8927d;

    /* JADX INFO: renamed from: e */
    public C0915p1 f8928e;

    /* JADX INFO: renamed from: f */
    public final AiDrawingSettingsProvider f8929f;

    public ExecutorComponent(DrawingActivity drawingActivity) {
        super(drawingActivity);
        Logger.f8663a.getClass();
        this.f8927d = Logger.Companion.m4849a("ExecutorComponent");
        this.f8929f = new AiDrawingSettingsProvider(drawingActivity);
    }

    @Override // com.samsung.android.aidrawing.base.Component
    /* JADX INFO: renamed from: a */
    public final void mo4789a() {
        C0915p1 c0915p1 = this.f8928e;
        if (c0915p1 != null) {
            c0915p1.mo2419e(null);
        }
        this.f8928e = null;
    }

    @Override // com.samsung.android.aidrawing.base.Component
    /* JADX INFO: renamed from: b */
    public final void mo4790b() {
        this.f8928e = CoroutineSwitcher.Chain.m6489e(CoroutineSwitcher.m6487a(CoroutineSwitcher.f13150a).m6492d(new ExecutorComponent$startEventFlow$1(this, null)), null, new C5422b(16, this), 7);
    }
}
