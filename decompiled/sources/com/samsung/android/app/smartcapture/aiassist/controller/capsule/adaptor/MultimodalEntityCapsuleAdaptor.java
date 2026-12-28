package com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor;

import android.app.Activity;
import android.content.Context;
import android.view.animation.PathInterpolator;
import androidx.appcompat.widget.SeslProgressBar;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.observer.CapsuleStatusObservable;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.ActionType;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.BasicCapsule;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/adaptor/MultimodalEntityCapsuleAdaptor;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/adaptor/BasicCapsuleAdaptor;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/observer/CapsuleStatusObservable;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class MultimodalEntityCapsuleAdaptor extends BasicCapsuleAdaptor implements CapsuleStatusObservable {

    /* JADX INFO: renamed from: q */
    public final BasicCapsule f10894q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultimodalEntityCapsuleAdaptor(Context context, BasicCapsule basicCapsule, Runnable onServiceCloseCallback, Function1 onCapsuleExecuteCallback) {
        super(context, basicCapsule, onServiceCloseCallback, onCapsuleExecuteCallback);
        AbstractC6405j.m14278f(onServiceCloseCallback, "onServiceCloseCallback");
        AbstractC6405j.m14278f(onCapsuleExecuteCallback, "onCapsuleExecuteCallback");
        this.f10894q = basicCapsule;
        new PathInterpolator(0.17f, 0.17f, 0.4f, 1.0f);
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.observer.CapsuleStatusObservable
    /* JADX INFO: renamed from: b */
    public final void mo5730b() {
        Context context = this.f10860a;
        AbstractC6405j.m14276d(context, "null cannot be cast to non-null type android.app.Activity");
        SeslProgressBar seslProgressBar = (SeslProgressBar) ((Activity) context).findViewById(R.id.progress_default);
        if (seslProgressBar != null) {
            seslProgressBar.setVisibility(8);
        }
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.BasicCapsuleAdaptor, com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.AbstractCapsuleAdaptor
    /* JADX INFO: renamed from: j */
    public final String mo5547j() {
        return AbstractC7332o.m15727O(this.f10894q.f12021g, ",", null, null, null, 62);
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.BasicCapsuleAdaptor, com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.AbstractCapsuleAdaptor
    /* JADX INFO: renamed from: l */
    public final String mo5549l() {
        return this.f10894q.f12020f.name();
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.BasicCapsuleAdaptor, com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.AbstractCapsuleAdaptor
    /* JADX INFO: renamed from: t */
    public final void mo5552t() {
        Context context = this.f10860a;
        AbstractC6405j.m14276d(context, "null cannot be cast to non-null type android.app.Activity");
        SeslProgressBar seslProgressBar = (SeslProgressBar) ((Activity) context).findViewById(R.id.progress_default);
        if (seslProgressBar != null) {
            seslProgressBar.setVisibility(0);
            seslProgressBar.bringToFront();
        }
        BasicCapsule basicCapsule = this.f10894q;
        basicCapsule.f12023i.invoke();
        this.f10862c.invoke(mo5727z());
        if (basicCapsule.f12026c == ActionType.ADD_TO_NOTE) {
            this.f10861b.run();
        }
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.BasicCapsuleAdaptor
    /* JADX INFO: renamed from: x, reason: from getter */
    public final BasicCapsule getF10894q() {
        return this.f10894q;
    }
}
