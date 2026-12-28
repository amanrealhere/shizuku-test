package com.samsung.android.aidrawing.view.anim;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.view.View;
import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/aidrawing/view/anim/ToolbarItemAnimator;", "Lcom/samsung/android/aidrawing/view/anim/AiDrawingAnimator;", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ToolbarItemAnimator extends AiDrawingAnimator {
    /* JADX INFO: renamed from: f */
    public final void m5062f(final View... viewArr) {
        ArrayList arrayList = new ArrayList();
        ArrayList<View> arrayList2 = new ArrayList();
        for (View view : viewArr) {
            if (view.getVisibility() == 0) {
                arrayList2.add(view);
            }
        }
        for (View view2 : arrayList2) {
            view2.setAlpha(0.0f);
            view2.setVisibility(0);
            ToolbarItemAnimator toolbarItemAnimator = this;
            arrayList.add(AiDrawingAnimator.m5051b(toolbarItemAnimator, view2, 1.0f, 0.0f, 0, this.f9562b, 100L));
            this = toolbarItemAnimator;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        animatorSet.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.aidrawing.view.anim.ToolbarItemAnimator$hideButtons$lambda$1$$inlined$doOnEnd$1
            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                for (View view3 : viewArr) {
                    view3.setVisibility(8);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }
        });
        animatorSet.start();
    }

    /* JADX INFO: renamed from: g */
    public final void m5063g(View... viewArr) {
        ArrayList arrayList = new ArrayList();
        ArrayList<View> arrayList2 = new ArrayList();
        for (View view : viewArr) {
            if (view.getVisibility() == 8) {
                arrayList2.add(view);
            }
        }
        for (View view2 : arrayList2) {
            view2.setAlpha(0.0f);
            view2.setVisibility(0);
            ToolbarItemAnimator toolbarItemAnimator = this;
            arrayList.add(AiDrawingAnimator.m5051b(toolbarItemAnimator, view2, 0.0f, 1.0f, 0, this.f9562b, 200L));
            this = toolbarItemAnimator;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        animatorSet.start();
    }
}
