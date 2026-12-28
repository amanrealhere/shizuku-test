package com.samsung.android.sesl.visualeffect.lighteffects.processinglight;

import android.animation.Animator;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p015ak.RunnableC0272g;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\t"}, m14256d2 = {"com/samsung/android/sesl/visualeffect/lighteffects/processinglight/ProcessingLightConfig$makeConfigWithAnimator$1$1", "Landroid/animation/Animator$AnimatorListener;", "onAnimationStart", "", "animation", "Landroid/animation/Animator;", "onAnimationEnd", "onAnimationCancel", "onAnimationRepeat", "sesl-visualeffect-INTERNAL-2.1.10_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class ProcessingLightConfig$makeConfigWithAnimator$1$1 implements Animator.AnimatorListener {
    final /* synthetic */ ProcessingLightConfig $this_apply;

    public ProcessingLightConfig$makeConfigWithAnimator$1$1(ProcessingLightConfig processingLightConfig) {
        this.$this_apply = processingLightConfig;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        AbstractC6405j.m14278f(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        AbstractC6405j.m14278f(animation, "animation");
        Log.i(ProcessingLightConfig.TAG, "Processing - onAnimationEnd");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        AbstractC6405j.m14278f(animation, "animation");
        if (this.$this_apply.getRepeatDelay() > 0) {
            animation.pause();
            new Handler(Looper.getMainLooper()).postDelayed(new RunnableC0272g(11, animation), this.$this_apply.getRepeatDelay());
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        AbstractC6405j.m14278f(animation, "animation");
        long durationInMillis = this.$this_apply.getDurationInMillis();
        long repeatDelay = this.$this_apply.getRepeatDelay();
        StringBuilder sbM169u = AbstractC0073a.m169u(durationInMillis, "Processing - onAnimationStart duration:", "L repeatDelay:");
        sbM169u.append(repeatDelay);
        sbM169u.append("L");
        Log.i(ProcessingLightConfig.TAG, sbM169u.toString());
    }
}
