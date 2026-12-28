package p552xg;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.PathInterpolator;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleAnimationHandler;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.EntityCapsuleView;
import com.samsung.android.app.smartcapture.aiassist.util.CapsuleAnimator;
import com.samsung.android.ocr.AbstractC2834b;
import kotlin.jvm.internal.AbstractC6405j;
import p012ab.C0201m;

/* JADX INFO: renamed from: xg.b */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC12025b implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ CapsuleAnimationHandler f45815a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f45816b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f45817c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ LinearLayout f45818d;

    public /* synthetic */ RunnableC12025b(CapsuleAnimationHandler capsuleAnimationHandler, boolean z9, int i11, LinearLayout linearLayout) {
        this.f45815a = capsuleAnimationHandler;
        this.f45816b = z9;
        this.f45817c = i11;
        this.f45818d = linearLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PathInterpolator pathInterpolator = CapsuleAnimationHandler.f10729h;
        AnimatorSet animatorSet = new AnimatorSet();
        final CapsuleAnimationHandler capsuleAnimationHandler = this.f45815a;
        capsuleAnimationHandler.f10733d = animatorSet;
        if (this.f45816b) {
            animatorSet.cancel();
        } else {
            capsuleAnimationHandler.f10734e = capsuleAnimationHandler.f10731b;
        }
        capsuleAnimationHandler.f10735f = this.f45817c;
        AnimatorSet animatorSet2 = capsuleAnimationHandler.f10733d;
        if (animatorSet2 == null) {
            AbstractC6405j.m14283k("animationSet");
            throw null;
        }
        LinearLayout linearLayout = this.f45818d;
        animatorSet2.play(CapsuleAnimationHandler.m5665a(linearLayout));
        final ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(capsuleAnimationHandler.f10734e, capsuleAnimationHandler.f10735f);
        valueAnimatorOfInt.setDuration(400L);
        valueAnimatorOfInt.addUpdateListener(new C0201m(9, capsuleAnimationHandler, linearLayout));
        valueAnimatorOfInt.setInterpolator(CapsuleAnimationHandler.f10729h);
        valueAnimatorOfInt.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleAnimationHandler$doChangeWidthAnimation$lambda$1$0$$inlined$doOnCancel$1
            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                TextView textView = capsuleAnimationHandler.f10732c;
                if (textView != null) {
                    textView.setAlpha(0.0f);
                }
                valueAnimatorOfInt.removeAllListeners();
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
        valueAnimatorOfInt.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleAnimationHandler$doChangeWidthAnimation$lambda$1$0$$inlined$doOnEnd$1
            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                TextView textView = capsuleAnimationHandler.f10732c;
                if (textView != null) {
                    CapsuleAnimationHandler.m5665a(textView).start();
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }
        });
        AnimatorSet animatorSet3 = capsuleAnimationHandler.f10733d;
        if (animatorSet3 == null) {
            AbstractC6405j.m14283k("animationSet");
            throw null;
        }
        animatorSet3.play(valueAnimatorOfInt);
        AnimatorSet animatorSet4 = capsuleAnimationHandler.f10733d;
        if (animatorSet4 == null) {
            AbstractC6405j.m14283k("animationSet");
            throw null;
        }
        animatorSet4.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleAnimationHandler$doChangeWidthAnimation$lambda$1$$inlined$doOnCancel$1
            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                CapsuleAnimationHandler capsuleAnimationHandler2 = capsuleAnimationHandler;
                TextView textView = capsuleAnimationHandler2.f10732c;
                if (textView != null) {
                    textView.setAlpha(0.0f);
                }
                AnimatorSet animatorSet5 = capsuleAnimationHandler2.f10733d;
                if (animatorSet5 != null) {
                    animatorSet5.removeAllListeners();
                } else {
                    AbstractC6405j.m14283k("animationSet");
                    throw null;
                }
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
        AnimatorSet animatorSet5 = capsuleAnimationHandler.f10733d;
        if (animatorSet5 == null) {
            AbstractC6405j.m14283k("animationSet");
            throw null;
        }
        animatorSet5.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleAnimationHandler$doChangeWidthAnimation$lambda$1$$inlined$doOnEnd$1
            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                CapsuleAnimationHandler capsuleAnimationHandler2 = capsuleAnimationHandler;
                View view = capsuleAnimationHandler2.f10730a;
                if (capsuleAnimationHandler2.f10736g != null) {
                    PathInterpolator pathInterpolator2 = CapsuleAnimationHandler.f10729h;
                }
                if (view instanceof EntityCapsuleView) {
                    CapsuleAnimator.f12423a.getClass();
                    CapsuleAnimator.f12424b.m6514d(AbstractC2834b.m8492i("finish show animation, entity's content title = ", ((EntityCapsuleView) view).getContentTitle()), new Object[0]);
                    return;
                }
                TextView textView = capsuleAnimationHandler2.f10732c;
                if (textView == null) {
                    int i11 = CapsuleAnimationHandler$doChangeWidthAnimation$2$3$2.f10737a;
                    return;
                }
                CapsuleAnimator.f12423a.getClass();
                CapsuleAnimator.f12424b.m6514d("finish show animation, title = " + ((Object) textView.getText()), new Object[0]);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }
        });
        AnimatorSet animatorSet6 = capsuleAnimationHandler.f10733d;
        if (animatorSet6 != null) {
            animatorSet6.start();
        } else {
            AbstractC6405j.m14283k("animationSet");
            throw null;
        }
    }
}
