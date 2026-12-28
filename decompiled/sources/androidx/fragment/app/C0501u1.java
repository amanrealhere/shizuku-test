package androidx.fragment.app;

import android.transition.Transition;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.fragment.app.u1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0501u1 implements Transition.TransitionListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f2077a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ArrayList f2078b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f2079c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ ArrayList f2080d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C0507w1 f2081e;

    public C0501u1(C0507w1 c0507w1, Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2) {
        this.f2081e = c0507w1;
        this.f2077a = obj;
        this.f2078b = arrayList;
        this.f2079c = obj2;
        this.f2080d = arrayList2;
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionCancel(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionEnd(Transition transition) {
        transition.removeListener(this);
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionPause(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionResume(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionStart(Transition transition) {
        C0507w1 c0507w1 = this.f2081e;
        Object obj = this.f2077a;
        if (obj != null) {
            c0507w1.m1451A(obj, this.f2078b, null);
        }
        Object obj2 = this.f2079c;
        if (obj2 != null) {
            c0507w1.m1451A(obj2, this.f2080d, null);
        }
    }
}
