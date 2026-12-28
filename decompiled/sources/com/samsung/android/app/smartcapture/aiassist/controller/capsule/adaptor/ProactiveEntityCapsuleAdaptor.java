package com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.EntityCapsule;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p008a7.RunnableC0129f;
import p099dq.C4010a;
import p219ii.RunnableC5677b;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/adaptor/ProactiveEntityCapsuleAdaptor;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/adaptor/EntityCapsuleAdaptor;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/adaptor/ProactiveCapsuleInterface;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public class ProactiveEntityCapsuleAdaptor extends EntityCapsuleAdaptor implements ProactiveCapsuleInterface {

    /* JADX INFO: renamed from: s */
    public final EntityCapsule f10895s;

    /* JADX INFO: renamed from: t */
    public final RunnableC0129f f10896t;

    /* JADX INFO: renamed from: u */
    public boolean f10897u;

    /* JADX INFO: renamed from: v */
    public Rect f10898v;

    public ProactiveEntityCapsuleAdaptor(Context context, EntityCapsule entityCapsule, RunnableC5677b runnableC5677b, C4010a c4010a, C4010a c4010a2, RunnableC0129f runnableC0129f) {
        super(context, entityCapsule, runnableC5677b, c4010a, c4010a2);
        this.f10895s = entityCapsule;
        this.f10896t = runnableC0129f;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.ProactiveCapsuleInterface
    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getF10897u() {
        return this.f10897u;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.ProactiveCapsuleInterface
    /* JADX INFO: renamed from: c */
    public final void mo5735c(FrameLayout capsuleLayout) {
        AbstractC6405j.m14278f(capsuleLayout, "capsuleLayout");
        BasicCapsuleView basicCapsuleView = this.f10868i;
        if (basicCapsuleView != null) {
            capsuleLayout.removeView(basicCapsuleView);
        }
        this.f10897u = false;
        this.f10898v = null;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.AbstractCapsuleAdaptor
    /* JADX INFO: renamed from: f */
    public final void mo5711f(FrameLayout frameLayout, BasicCapsuleView basicCapsuleView, Rect rect) {
        super.mo5711f(frameLayout, basicCapsuleView, rect);
        this.f10897u = true;
        this.f10898v = AbstractCapsuleAdaptor.m5709i(basicCapsuleView, rect);
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.ProactiveCapsuleInterface
    /* JADX INFO: renamed from: getRect, reason: from getter */
    public final Rect getF10898v() {
        return this.f10898v;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.AbstractCapsuleAdaptor
    /* JADX INFO: renamed from: m */
    public final int mo5713m(View capsuleView) {
        AbstractC6405j.m14278f(capsuleView, "capsuleView");
        Context context = this.f10860a;
        return AbstractC6317a.m14160d(context, R.dimen.ai_select_proactive_capsule_margin_end, AbstractC6317a.m14160d(context, R.dimen.ai_select_proactive_capsule_entity_icon_margin_start, AbstractC6317a.m14160d(context, R.dimen.ai_select_proactive_capsule_entity_divider_width, AbstractC6317a.m14160d(context, R.dimen.ai_select_proactive_capsule_entity_divider_margin_start, context.getResources().getDimensionPixelSize(R.dimen.ai_select_proactive_capsule_entity_action_icon_size)))));
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.AbstractCapsuleAdaptor
    /* JADX INFO: renamed from: o */
    public final int mo5714o(View capsuleView) {
        AbstractC6405j.m14278f(capsuleView, "capsuleView");
        Resources resources = this.f10860a.getResources();
        return mo5713m(capsuleView) + resources.getDimensionPixelSize(R.dimen.ai_select_capsule_image_height_width) + resources.getDimensionPixelSize(R.dimen.ai_select_proactive_capsule_margin_start) + (resources.getDimensionPixelSize(R.dimen.ai_select_capsule_margin_for_glow_effect) * 2) + 1;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.AbstractCapsuleAdaptor
    /* JADX INFO: renamed from: q */
    public final int mo5716q() {
        return this.f10860a.getResources().getDimensionPixelSize(R.dimen.ai_select_capsule_proactive_height_width);
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.EntityCapsuleAdaptor
    /* JADX INFO: renamed from: x, reason: from getter */
    public final EntityCapsule getF10880l() {
        return this.f10895s;
    }
}
