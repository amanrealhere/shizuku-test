package p083d4;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.View;
import java.util.WeakHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import p279l6.AbstractC6651u;
import p600z.C12935e;
import ua.C10336h;

/* JADX INFO: renamed from: d4.s */
/* JADX INFO: loaded from: classes.dex */
public final class C3908s extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20484a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f20485b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f20486c;

    public /* synthetic */ C3908s(int i11, Object obj, Object obj2) {
        this.f20484a = i11;
        this.f20485b = obj;
        this.f20486c = obj2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f20484a) {
            case 1:
                ((InterfaceC3911t0) this.f20486c).onAnimationCancel();
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        switch (this.f20484a) {
            case 0:
                WeakHashMap weakHashMap = AbstractC3910t.f20490c;
                View view = (View) this.f20485b;
                if (weakHashMap.get(view) == ((AnimatorSet) this.f20486c)) {
                    weakHashMap.remove(view);
                }
                break;
            case 1:
                ((InterfaceC3911t0) this.f20486c).onAnimationEnd();
                break;
            case 2:
                ((C12935e) this.f20485b).remove(animation);
                ((AbstractC6651u) this.f20486c).f29011Z.remove(animation);
                break;
            default:
                AbstractC6405j.m14278f(animation, "animation");
                C10336h c10336h = (C10336h) this.f20485b;
                if (c10336h.f41472d == animation) {
                    c10336h.f41472d = null;
                }
                Function0 function0 = (Function0) this.f20486c;
                if (function0 != null) {
                    function0.invoke();
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f20484a) {
            case 1:
                ((InterfaceC3911t0) this.f20486c).onAnimationStart();
                break;
            case 2:
                ((AbstractC6651u) this.f20486c).f29011Z.add(animator);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public /* synthetic */ C3908s(int i11, Object obj, Object obj2, boolean z9) {
        this.f20484a = i11;
        this.f20486c = obj;
        this.f20485b = obj2;
    }
}
