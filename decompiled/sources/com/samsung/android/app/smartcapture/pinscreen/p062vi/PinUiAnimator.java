package com.samsung.android.app.smartcapture.pinscreen.p062vi;

import android.animation.Animator;
import android.content.Context;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.smartclip.SmartClipAnimator;
import com.samsung.android.app.smartcapture.pinscreen.util.PinLogger;
import com.samsung.android.app.smartcapture.pinscreen.util.PinLoggerImpl;
import com.samsung.android.app.smartcapture.pinscreen.view.ThumbnailView;
import fj.C4745c;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/pinscreen/vi/PinUiAnimator;", "", "pinscreen_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class PinUiAnimator {

    /* JADX INFO: renamed from: a */
    public final Context f13833a;

    /* JADX INFO: renamed from: b */
    public final ThumbnailView f13834b;

    /* JADX INFO: renamed from: c */
    public final PinLoggerImpl f13835c;

    /* JADX INFO: renamed from: d */
    public final float f13836d;

    /* JADX INFO: renamed from: e */
    public final int f13837e;

    /* JADX INFO: renamed from: f */
    public final PathInterpolator f13838f;

    /* JADX INFO: renamed from: g */
    public SmartClipAnimator f13839g;

    /* JADX INFO: renamed from: h */
    public boolean f13840h;

    public PinUiAnimator(Context context, ThumbnailView thumbnailView) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(thumbnailView, "thumbnailView");
        this.f13833a = context;
        this.f13834b = thumbnailView;
        PinLogger.f13827a.getClass();
        this.f13835c = PinLogger.Companion.m6994a("PinUiAnimator");
        this.f13836d = 0.8f;
        this.f13837e = 200;
        this.f13838f = new PathInterpolator(0.4f, 0.0f, 1.0f, 1.0f);
    }

    /* JADX INFO: renamed from: a */
    public final void m7001a(SmartClipAnimator smartClipAnimator, boolean z9, final C4745c c4745c, final Function0 function0) {
        int i11 = DeviceUtils.m6311e0(this.f13833a) ? -1 : 1;
        ThumbnailView thumbnailView = this.f13834b;
        FrameLayout thumbFrameView = thumbnailView.getThumbFrameView();
        FrameLayout thumbImageContainerView = thumbnailView.getThumbImageContainerView();
        if (z9) {
            ViewGroup.LayoutParams layoutParams = thumbFrameView.getLayoutParams();
            AbstractC6405j.m14276d(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.width = thumbImageContainerView.getWidth();
            layoutParams2.height = thumbImageContainerView.getHeight();
            thumbFrameView.setLayoutParams(layoutParams2);
            thumbFrameView.setX((thumbImageContainerView.getX() * i11) + thumbFrameView.getX());
            thumbFrameView.setY(thumbImageContainerView.getY() + thumbFrameView.getY());
        }
        smartClipAnimator.m6701e(new Animator.AnimatorListener() { // from class: com.samsung.android.app.smartcapture.pinscreen.vi.PinUiAnimator$startAnimation$1
            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                AbstractC6405j.m14278f(animation, "animation");
                this.f13841a.f13840h = false;
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                AbstractC6405j.m14278f(animation, "animation");
                this.f13841a.f13840h = false;
                function0.invoke();
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                AbstractC6405j.m14278f(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                AbstractC6405j.m14278f(animation, "animation");
                this.f13841a.f13840h = true;
                c4745c.invoke();
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public final void m7002b(int i11, int i12, final C4745c c4745c) {
        FrameLayout thumbFrameView = this.f13834b.getThumbFrameView();
        Context context = this.f13833a;
        SmartClipAnimator smartClipAnimator = new SmartClipAnimator(context);
        smartClipAnimator.f13415d.setInterpolator(new PathInterpolator(0.5f, 0.0f, 0.1f, 1.0f));
        smartClipAnimator.m6699c(context.getResources().getInteger(R.integer.animation_starting_move_time));
        smartClipAnimator.m6700d(thumbFrameView, i11, i12);
        if (DeviceUtils.m6325l0(context) && c4745c != null) {
            c4745c.invoke();
        }
        smartClipAnimator.m6701e(new Animator.AnimatorListener() { // from class: com.samsung.android.app.smartcapture.pinscreen.vi.PinUiAnimator$startMoveAnimation$1
            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                AbstractC6405j.m14278f(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                AbstractC6405j.m14278f(animation, "animation");
                Function0 function0 = c4745c;
                if (function0 != null) {
                    function0.invoke();
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                AbstractC6405j.m14278f(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                AbstractC6405j.m14278f(animation, "animation");
            }
        });
    }
}
