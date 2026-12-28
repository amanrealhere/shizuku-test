package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.Resources;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.samsung.android.app.smartcapture.R;
import kotlin.jvm.internal.AbstractC6405j;
import p224iv.AbstractC5841f0;

/* JADX INFO: renamed from: androidx.fragment.app.f */
/* JADX INFO: loaded from: classes.dex */
public final class C0439f extends AbstractC0451i {

    /* JADX INFO: renamed from: b */
    public final boolean f1851b;

    /* JADX INFO: renamed from: c */
    public boolean f1852c;

    /* JADX INFO: renamed from: d */
    public C0468m0 f1853d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0439f(C0470m2 operation, boolean z9) {
        super(operation);
        AbstractC6405j.m14278f(operation, "operation");
        this.f1851b = z9;
    }

    /* JADX WARN: Code duplicated, block: B:74:0x00fa A[Catch: RuntimeException -> 0x011a, TryCatch #2 {RuntimeException -> 0x011a, blocks: (B:72:0x00ef, B:74:0x00fa, B:83:0x0113, B:86:0x011c, B:87:0x0127, B:89:0x012d), top: B:100:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:86:0x011c A[Catch: RuntimeException -> 0x011a, TryCatch #2 {RuntimeException -> 0x011a, blocks: (B:72:0x00ef, B:74:0x00fa, B:83:0x0113, B:86:0x011c, B:87:0x0127, B:89:0x012d), top: B:100:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0127 A[Catch: RuntimeException -> 0x011a, TryCatch #2 {RuntimeException -> 0x011a, blocks: (B:72:0x00ef, B:74:0x00fa, B:83:0x0113, B:86:0x011c, B:87:0x0127, B:89:0x012d), top: B:100:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:89:0x012d A[Catch: RuntimeException -> 0x011a, TRY_LEAVE, TryCatch #2 {RuntimeException -> 0x011a, blocks: (B:72:0x00ef, B:74:0x00fa, B:83:0x0113, B:86:0x011c, B:87:0x0127, B:89:0x012d), top: B:100:0x00ef }] */
    /* JADX INFO: renamed from: b */
    public final C0468m0 m1274b(Context context) {
        int enterAnim;
        Animator animatorLoadAnimator;
        Animator animatorOnCreateAnimator;
        int iM13403f;
        if (this.f1852c) {
            return this.f1853d;
        }
        C0470m2 c0470m2 = this.f1916a;
        Fragment fragment = c0470m2.f1987c;
        boolean z9 = c0470m2.f1985a == EnumC0486q2.VISIBLE;
        int nextTransition = fragment.getNextTransition();
        if (this.f1851b) {
            enterAnim = z9 ? fragment.getPopEnterAnim() : fragment.getPopExitAnim();
        } else {
            enterAnim = z9 ? fragment.getEnterAnim() : fragment.getExitAnim();
        }
        fragment.setAnimations(0, 0, 0, 0);
        ViewGroup viewGroup = fragment.mContainer;
        C0468m0 c0468m0 = null;
        if (viewGroup != null && viewGroup.getTag(R.id.visible_removing_fragment_view_tag) != null) {
            fragment.mContainer.setTag(R.id.visible_removing_fragment_view_tag, null);
        }
        ViewGroup viewGroup2 = fragment.mContainer;
        if (viewGroup2 == null || viewGroup2.getLayoutTransition() == null) {
            Animation animationOnCreateAnimation = fragment.onCreateAnimation(nextTransition, z9, enterAnim);
            if (animationOnCreateAnimation != null) {
                c0468m0 = new C0468m0(animationOnCreateAnimation);
            } else {
                Animator animatorOnCreateAnimator2 = fragment.onCreateAnimator(nextTransition, z9, enterAnim);
                if (animatorOnCreateAnimator2 != null) {
                    c0468m0 = new C0468m0(animatorOnCreateAnimator2);
                } else {
                    if (enterAnim == 0 && nextTransition != 0) {
                        if (nextTransition == 4097) {
                            iM13403f = z9 ? R.animator.fragment_open_enter : R.animator.fragment_open_exit;
                        } else if (nextTransition == 8194) {
                            iM13403f = z9 ? R.animator.fragment_close_enter : R.animator.fragment_close_exit;
                        } else if (nextTransition == 8197) {
                            iM13403f = z9 ? AbstractC5841f0.m13403f(context, android.R.attr.activityCloseEnterAnimation) : AbstractC5841f0.m13403f(context, android.R.attr.activityCloseExitAnimation);
                        } else if (nextTransition == 4099) {
                            iM13403f = z9 ? R.animator.fragment_fade_enter : R.animator.fragment_fade_exit;
                        } else if (nextTransition != 4100) {
                            iM13403f = -1;
                        } else {
                            iM13403f = z9 ? AbstractC5841f0.m13403f(context, android.R.attr.activityOpenEnterAnimation) : AbstractC5841f0.m13403f(context, android.R.attr.activityOpenExitAnimation);
                        }
                        enterAnim = iM13403f;
                    }
                    if (enterAnim != 0) {
                        boolean zEquals = "anim".equals(context.getResources().getResourceTypeName(enterAnim));
                        if (zEquals) {
                            try {
                                Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, enterAnim);
                                if (animationLoadAnimation != null) {
                                    c0468m0 = new C0468m0(animationLoadAnimation);
                                }
                            } catch (Resources.NotFoundException e2) {
                                throw e2;
                            } catch (RuntimeException unused) {
                                try {
                                    EnumC0430c2.Companion.getClass();
                                    if (C0426b2.m1265a(enterAnim)) {
                                        animatorOnCreateAnimator = fragment.onCreateAnimator(enterAnim, false, false);
                                        if (enterAnim != R.animator.sesl_fragment_close_enter) {
                                            c0468m0 = new C0468m0(animatorOnCreateAnimator, fragment.onCreateAnimator(enterAnim, true, false));
                                        } else {
                                            c0468m0 = new C0468m0(animatorOnCreateAnimator, fragment.onCreateAnimator(enterAnim, true, false));
                                        }
                                    } else {
                                        animatorLoadAnimator = AnimatorInflater.loadAnimator(context, enterAnim);
                                        if (animatorLoadAnimator != null) {
                                            c0468m0 = new C0468m0(animatorLoadAnimator);
                                        }
                                    }
                                } catch (RuntimeException e11) {
                                    if (zEquals) {
                                        throw e11;
                                    }
                                    Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(context, enterAnim);
                                    if (animationLoadAnimation2 != null) {
                                        c0468m0 = new C0468m0(animationLoadAnimation2);
                                    }
                                }
                            }
                        } else {
                            EnumC0430c2.Companion.getClass();
                            if (C0426b2.m1265a(enterAnim)) {
                                animatorOnCreateAnimator = fragment.onCreateAnimator(enterAnim, false, false);
                                if (enterAnim != R.animator.sesl_fragment_close_enter || enterAnim == R.animator.sesl_fragment_close_exit || enterAnim == R.animator.sesl_fragment_close_enter_rtl || enterAnim == R.animator.sesl_fragment_close_exit_rtl) {
                                    c0468m0 = new C0468m0(animatorOnCreateAnimator, fragment.onCreateAnimator(enterAnim, true, false));
                                } else {
                                    c0468m0 = new C0468m0(animatorOnCreateAnimator, 0);
                                }
                            } else {
                                animatorLoadAnimator = AnimatorInflater.loadAnimator(context, enterAnim);
                                if (animatorLoadAnimator != null) {
                                    c0468m0 = new C0468m0(animatorLoadAnimator);
                                }
                            }
                        }
                    }
                }
            }
        }
        this.f1853d = c0468m0;
        this.f1852c = true;
        return c0468m0;
    }
}
