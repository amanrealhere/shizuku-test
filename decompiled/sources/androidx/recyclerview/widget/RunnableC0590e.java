package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: androidx.recyclerview.widget.e */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0590e implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ArrayList f2944a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0610o f2945b;

    public RunnableC0590e(C0610o c0610o, ArrayList arrayList) {
        this.f2945b = c0610o;
        this.f2944a = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.f2944a;
        Iterator it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            C0610o c0610o = this.f2945b;
            if (!zHasNext) {
                arrayList.clear();
                c0610o.f3033j.remove(arrayList);
                return;
            }
            C0608n c0608n = (C0608n) it.next();
            RecyclerView.ViewHolder viewHolder = c0608n.f3019a;
            int i11 = c0608n.f3020b;
            int i12 = c0608n.f3021c;
            int i13 = c0608n.f3022d;
            int i14 = c0608n.f3023e;
            c0610o.getClass();
            View view = viewHolder.f2861a;
            int i15 = i13 - i11;
            int i16 = i14 - i12;
            if (i15 != 0) {
                view.animate().translationX(0.0f);
            }
            if (i16 != 0) {
                view.animate().translationY(0.0f);
            }
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
            viewPropertyAnimatorAnimate.setInterpolator(C0610o.f3027s);
            c0610o.f3036m.add(viewHolder);
            RecyclerView recyclerView = c0610o.f2914c;
            if (recyclerView != null && recyclerView.f2816o4 != -1 && viewHolder.m1866b() == recyclerView.f2830s.m1940e() - 1) {
                viewPropertyAnimatorAnimate.setUpdateListener(new C0598i(recyclerView));
            }
            viewPropertyAnimatorAnimate.setDuration(400L).setListener(new C0600j(c0610o, viewHolder, i15, view, i16, viewPropertyAnimatorAnimate)).start();
        }
    }
}
