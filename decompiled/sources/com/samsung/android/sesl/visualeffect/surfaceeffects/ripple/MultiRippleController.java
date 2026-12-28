package com.samsung.android.sesl.visualeffect.surfaceeffects.ripple;

import android.util.Log;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.WiggleAnimationConfig;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p008a7.RunnableC0127e;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH\u0007J\u001c\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m14256d2 = {"Lcom/samsung/android/sesl/visualeffect/surfaceeffects/ripple/MultiRippleController;", "", "multipleRippleView", "Lcom/samsung/android/sesl/visualeffect/surfaceeffects/ripple/MultiRippleView;", "<init>", "(Lcom/samsung/android/sesl/visualeffect/surfaceeffects/ripple/MultiRippleView;)V", "updateConfigs", "", "updateColor", WiggleAnimationConfig.KEY_COLORINT, "", "play", "rippleAnimation", "Lcom/samsung/android/sesl/visualeffect/surfaceeffects/ripple/RippleAnimation;", "onAnimationEnd", "Ljava/lang/Runnable;", "Companion", "sesl-visualeffect-INTERNAL-2.1.10_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class MultiRippleController {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int MAX_RIPPLE_NUMBER = 20;
    public static final String TAG = "MultiRippleController";
    private final MultiRippleView multipleRippleView;

    @Metadata(m14255d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\b\u0010\u0003¨\u0006\t"}, m14256d2 = {"Lcom/samsung/android/sesl/visualeffect/surfaceeffects/ripple/MultiRippleController$Companion;", "", "<init>", "()V", "TAG", "", "MAX_RIPPLE_NUMBER", "", "getMAX_RIPPLE_NUMBER$annotations", "sesl-visualeffect-INTERNAL-2.1.10_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getMAX_RIPPLE_NUMBER$annotations() {
        }

        private Companion() {
        }
    }

    public MultiRippleController(MultiRippleView multipleRippleView) {
        AbstractC6405j.m14278f(multipleRippleView, "multipleRippleView");
        this.multipleRippleView = multipleRippleView;
    }

    public static /* synthetic */ void play$default(MultiRippleController multiRippleController, RippleAnimation rippleAnimation, Runnable runnable, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            runnable = null;
        }
        multiRippleController.play(rippleAnimation, runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void play$lambda$2(MultiRippleController multiRippleController, RippleAnimation rippleAnimation, Runnable runnable) {
        multiRippleController.multipleRippleView.getRipples().remove(rippleAnimation);
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void play(RippleAnimation rippleAnimation, Runnable onAnimationEnd) {
        AbstractC6405j.m14278f(rippleAnimation, "rippleAnimation");
        if (this.multipleRippleView.getRipples().size() >= 20) {
            Log.w("MultiRippleController", "Too many ripple animations. (20)");
            return;
        }
        this.multipleRippleView.getRipples().add(rippleAnimation);
        RippleAnimation.play$default(rippleAnimation, new RunnableC0127e(this, rippleAnimation, onAnimationEnd, 8), null, 2, null);
        this.multipleRippleView.invalidate();
    }

    public final void updateColor(int color) {
        Iterator<T> it = this.multipleRippleView.getRipples().iterator();
        while (it.hasNext()) {
            ((RippleAnimation) it.next()).updateColor(color);
        }
    }

    public final void updateConfigs() {
        Iterator<T> it = this.multipleRippleView.getRipples().iterator();
        while (it.hasNext()) {
            ((RippleAnimation) it.next()).updateConfigs();
        }
    }
}
