package com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor;

import android.content.Context;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.BasicCapsule;
import com.samsung.android.app.smartcapture.baseutil.analytics.intelligentanalytics.UserInteractionIAManager;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/adaptor/GifCapsuleAdaptor;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/adaptor/BasicCapsuleAdaptor;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class GifCapsuleAdaptor extends BasicCapsuleAdaptor {

    /* JADX INFO: renamed from: q */
    public final BasicCapsule f10889q;

    /* JADX INFO: renamed from: r */
    public boolean f10890r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GifCapsuleAdaptor(Context context, BasicCapsule basicCapsule, Runnable onServiceCloseCallback, Function1 onCapsuleExecuteCallback) {
        super(context, basicCapsule, onServiceCloseCallback, onCapsuleExecuteCallback);
        AbstractC6405j.m14278f(onServiceCloseCallback, "onServiceCloseCallback");
        AbstractC6405j.m14278f(onCapsuleExecuteCallback, "onCapsuleExecuteCallback");
        this.f10889q = basicCapsule;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.AbstractCapsuleAdaptor
    /* JADX INFO: renamed from: u */
    public final void mo5718u() {
        if (this.f10890r) {
            return;
        }
        UserInteractionIAManager.f12865g.getClass();
        Context context = this.f10860a;
        UserInteractionIAManager.Companion.m6210a(context).m6208c(mo5549l());
        UserInteractionIAManager.Companion.m6210a(context).m6209d(mo5547j());
        this.f10890r = true;
        BasicCapsuleView basicCapsuleView = this.f10868i;
        if (basicCapsuleView != null) {
            basicCapsuleView.setClickable(false);
        }
        mo5552t();
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.BasicCapsuleAdaptor
    /* JADX INFO: renamed from: x, reason: from getter */
    public final BasicCapsule getF10889q() {
        return this.f10889q;
    }
}
