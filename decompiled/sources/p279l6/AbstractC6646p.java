package p279l6;

import android.animation.Animator;
import android.animation.AnimatorSet;

/* JADX INFO: renamed from: l6.p */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6646p {
    /* JADX INFO: renamed from: a */
    public static long m14723a(Animator animator) {
        return animator.getTotalDuration();
    }

    /* JADX INFO: renamed from: b */
    public static void m14724b(Animator animator, long j11) {
        ((AnimatorSet) animator).setCurrentPlayTime(j11);
    }
}
