package com.samsung.android.app.smartcapture.aiassist.controller.capsule;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import android.widget.TextView;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.BasicCapsuleView;
import gi.C5136a;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import tj.C9808m;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/CapsuleAnimationHandler;", "", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class CapsuleAnimationHandler {

    /* JADX INFO: renamed from: h */
    public static final PathInterpolator f10729h;

    /* JADX INFO: renamed from: a */
    public final View f10730a;

    /* JADX INFO: renamed from: b */
    public final int f10731b;

    /* JADX INFO: renamed from: c */
    public final TextView f10732c;

    /* JADX INFO: renamed from: d */
    public AnimatorSet f10733d;

    /* JADX INFO: renamed from: e */
    public int f10734e;

    /* JADX INFO: renamed from: f */
    public int f10735f;

    /* JADX INFO: renamed from: g */
    public final C9808m f10736g;

    @Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/CapsuleAnimationHandler$Companion;", "", "<init>", "()V", "", "FADE_IN_ANIMATION_DURATION", "J", "VIEW_SHOWING_ANIMATION_DURATION", "VIEW_GRAVITY_CHANGE_ANIMATION_DURATION", "", "PIXEL_CORRECTION", "I", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
        f10729h = new PathInterpolator(0.22f, 0.25f, 0.0f, 1.0f);
    }

    public CapsuleAnimationHandler(Context context, BasicCapsuleView capsuleView, int i11) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(capsuleView, "capsuleView");
        this.f10730a = capsuleView;
        this.f10731b = i11;
        this.f10732c = (TextView) capsuleView.findViewById(R.id.capture_ai_bottom_action_text);
        this.f10736g = new C9808m(14);
    }

    /* JADX INFO: renamed from: a */
    public static ValueAnimator m5665a(final View view) {
        final ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.addUpdateListener(new C5136a(view, 4));
        valueAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleAnimationHandler$fadeIn$lambda$0$$inlined$doOnCancel$1
            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                view.setAlpha(0.0f);
                valueAnimatorOfFloat.removeAllListeners();
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }
        });
        valueAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleAnimationHandler$fadeIn$lambda$0$$inlined$doOnEnd$1
            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                valueAnimatorOfFloat.removeAllListeners();
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }
        });
        return valueAnimatorOfFloat;
    }
}
