package com.samsung.android.aidrawing.debug;

import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.base.Component;
import com.samsung.android.aidrawing.common.flow.FlowFactory;
import com.samsung.android.aidrawing.common.flow.state.StateFlowDelegate;
import com.samsung.android.aidrawing.common.logging.Logger;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.databinding.AiDrawingDebugCapsuleLayoutBinding;
import com.samsung.android.app.smartcapture.baseutil.kotlin.CoroutineSwitcher;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p021ay.C0915p1;
import p195hi.C5422b;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/debug/DebugCapsuleComponent;", "Lcom/samsung/android/aidrawing/base/Component;", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class DebugCapsuleComponent extends Component {

    /* JADX INFO: renamed from: d */
    public final AiDrawingDebugCapsuleLayoutBinding f8910d;

    /* JADX INFO: renamed from: e */
    public final LoggerBase f8911e;

    /* JADX INFO: renamed from: f */
    public final DebugCapsuleViewModel f8912f;

    /* JADX INFO: renamed from: g */
    public C0915p1 f8913g;

    /* JADX INFO: renamed from: h */
    public final DebugCapsuleView f8914h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DebugCapsuleComponent(DrawingActivity drawingActivity, AiDrawingDebugCapsuleLayoutBinding binding) {
        super(drawingActivity);
        AbstractC6405j.m14278f(binding, "binding");
        this.f8910d = binding;
        Logger.f8663a.getClass();
        this.f8911e = Logger.Companion.m4849a("DebugCapsuleComponent");
        this.f8912f = new DebugCapsuleViewModel();
        DebugCapsuleView debugTextCapsule = binding.f8819l2;
        AbstractC6405j.m14277e(debugTextCapsule, "debugTextCapsule");
        this.f8914h = debugTextCapsule;
    }

    @Override // com.samsung.android.aidrawing.base.Component
    /* JADX INFO: renamed from: a */
    public final void mo4789a() {
        C0915p1 c0915p1 = this.f8913g;
        if (c0915p1 != null) {
            c0915p1.mo2419e(null);
        }
        this.f8913g = null;
        FlowFactory.f8474a.getClass();
        StateFlowDelegate stateFlowDelegate = FlowFactory.f8475b;
        StateFlowDelegate.Emitter emitter = stateFlowDelegate.f8631P;
        StateFlowDelegate.Emitter emitter2 = stateFlowDelegate.f8631P;
        emitter.m4826g(false);
        emitter2.m4816F("");
        emitter2.m4839t("");
    }

    @Override // com.samsung.android.aidrawing.base.Component
    /* JADX INFO: renamed from: b */
    public final void mo4790b() {
        this.f8913g = CoroutineSwitcher.Chain.m6489e(CoroutineSwitcher.m6487a(CoroutineSwitcher.f13150a).m6492d(new DebugCapsuleComponent$loadEventFlow$1(this, null)), null, new C5422b(15, this), 7);
    }
}
