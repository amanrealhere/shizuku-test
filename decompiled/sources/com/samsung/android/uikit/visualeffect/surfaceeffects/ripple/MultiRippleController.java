package com.samsung.android.uikit.visualeffect.surfaceeffects.ripple;

import android.util.Log;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.WiggleAnimationConfig;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p008a7.RunnableC0127e;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001c\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nH\u0007J\u0010\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\rH\u0007J\u0006\u0010\u000e\u001a\u00020\u0006R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m14256d2 = {"Lcom/samsung/android/uikit/visualeffect/surfaceeffects/ripple/MultiRippleController;", "", "multipleRippleView", "Lcom/samsung/android/uikit/visualeffect/surfaceeffects/ripple/MultiRippleView;", "(Lcom/samsung/android/uikit/visualeffect/surfaceeffects/ripple/MultiRippleView;)V", "play", "", "rippleAnimation", "Lcom/samsung/android/uikit/visualeffect/surfaceeffects/ripple/RippleAnimation;", "onAnimationEnd", "Ljava/lang/Runnable;", "updateColor", WiggleAnimationConfig.KEY_COLORINT, "", "updateConfigs", "Companion", "VisualEffect-0.0.10_release"}, m14257k = 1, m14258mv = {1, 8, 0}, m14260xi = 48)
public final class MultiRippleController {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int MAX_RIPPLE_NUMBER = 20;
    public static final String TAG = "MultiRippleController";
    private final MultiRippleView multipleRippleView;

    @Metadata(m14255d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\u00020\u00048\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u0005\u0010\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/uikit/visualeffect/surfaceeffects/ripple/MultiRippleController$Companion;", "", "()V", "MAX_RIPPLE_NUMBER", "", "getMAX_RIPPLE_NUMBER$annotations", "TAG", "", "VisualEffect-0.0.10_release"}, m14257k = 1, m14258mv = {1, 8, 0}, m14260xi = 48)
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
    public static final void play$lambda$2(MultiRippleController this$0, RippleAnimation rippleAnimation, Runnable runnable) {
        AbstractC6405j.m14278f(this$0, "this$0");
        AbstractC6405j.m14278f(rippleAnimation, "$rippleAnimation");
        this$0.multipleRippleView.getRipples().remove(rippleAnimation);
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
        rippleAnimation.play(new RunnableC0127e(this, rippleAnimation, onAnimationEnd, 9));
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
