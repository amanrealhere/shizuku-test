package com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.BasicCapsule;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p008a7.RunnableC0129f;
import p099dq.C4010a;
import p219ii.RunnableC5677b;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/adaptor/ProactiveQrCapsuleAdaptor;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/adaptor/BasicCapsuleAdaptor;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/adaptor/ProactiveCapsuleInterface;", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public class ProactiveQrCapsuleAdaptor extends BasicCapsuleAdaptor implements ProactiveCapsuleInterface {

    /* JADX INFO: renamed from: v */
    public static final /* synthetic */ int f10899v = 0;

    /* JADX INFO: renamed from: q */
    public final BasicCapsule f10900q;

    /* JADX INFO: renamed from: r */
    public final RunnableC0129f f10901r;

    /* JADX INFO: renamed from: s */
    public boolean f10902s;

    /* JADX INFO: renamed from: t */
    public Rect f10903t;

    /* JADX INFO: renamed from: u */
    public long f10904u;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/adaptor/ProactiveQrCapsuleAdaptor$Companion;", "", "<init>", "()V", "MULTI_TAP_GUARD_INTERVAL_MS", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
    }

    public ProactiveQrCapsuleAdaptor(Context context, BasicCapsule basicCapsule, RunnableC5677b runnableC5677b, C4010a c4010a, RunnableC0129f runnableC0129f) {
        super(context, basicCapsule, runnableC5677b, c4010a);
        this.f10900q = basicCapsule;
        this.f10901r = runnableC0129f;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.BasicCapsuleAdaptor
    /* JADX INFO: renamed from: C */
    public final void mo5723C() {
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.BasicCapsuleAdaptor
    /* JADX INFO: renamed from: D */
    public final void mo5724D() {
        ImageView imageView = this.f10875o;
        if (imageView != null) {
            imageView.setImageTintList(ColorStateList.valueOf(this.f10860a.getColor(R.color.capture_ai_icon_color)));
        } else {
            AbstractC6405j.m14283k("imageView");
            throw null;
        }
    }

    /* JADX INFO: renamed from: E */
    public final boolean m5736E() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - this.f10904u < 500) {
            return true;
        }
        this.f10904u = jElapsedRealtime;
        return false;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.ProactiveCapsuleInterface
    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getF10902s() {
        return this.f10902s;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.ProactiveCapsuleInterface
    /* JADX INFO: renamed from: c */
    public final void mo5735c(FrameLayout capsuleLayout) {
        AbstractC6405j.m14278f(capsuleLayout, "capsuleLayout");
        BasicCapsuleView basicCapsuleView = this.f10868i;
        if (basicCapsuleView != null) {
            capsuleLayout.removeView(basicCapsuleView);
        }
        this.f10902s = false;
        this.f10903t = null;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.ProactiveCapsuleInterface
    /* JADX INFO: renamed from: getRect, reason: from getter */
    public final Rect getF10903t() {
        return this.f10903t;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.AbstractCapsuleAdaptor
    /* JADX INFO: renamed from: m */
    public final int mo5713m(View capsuleView) {
        AbstractC6405j.m14278f(capsuleView, "capsuleView");
        Context context = this.f10860a;
        return AbstractC6317a.m14160d(context, R.dimen.ai_select_proactive_capsule_margin_end, AbstractC6317a.m14160d(context, R.dimen.ai_select_capsule_qr_action_icon_size, context.getResources().getDimensionPixelSize(R.dimen.ai_select_proactive_capsule_qr_action_icon_margin_start)));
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

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.BasicCapsuleAdaptor, com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.AbstractCapsuleAdaptor
    /* JADX INFO: renamed from: t */
    public final void mo5552t() {
        BasicCapsule basicCapsule = this.f10900q;
        basicCapsule.f12023i.invoke();
        this.f10865f.m5808a(basicCapsule.f12020f, basicCapsule.f12026c);
        this.f10862c.invoke(mo5727z());
        this.f10861b.run();
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.BasicCapsuleAdaptor
    /* JADX INFO: renamed from: x, reason: from getter */
    public final BasicCapsule getF10900q() {
        return this.f10900q;
    }
}
