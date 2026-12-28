package androidx.fragment.app;

import android.transition.Transition;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.fragment.app.t1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0497t1 implements Transition.TransitionListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ View f2073a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ArrayList f2074b;

    public C0497t1(View view, ArrayList arrayList) {
        this.f2073a = view;
        this.f2074b = arrayList;
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionCancel(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionEnd(Transition transition) {
        transition.removeListener(this);
        this.f2073a.setVisibility(8);
        ArrayList arrayList = this.f2074b;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            ((View) arrayList.get(i11)).setVisibility(0);
        }
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionPause(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionResume(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionStart(Transition transition) {
        transition.removeListener(this);
        transition.addListener(this);
    }
}
