package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: androidx.recyclerview.widget.f */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0592f implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ArrayList f2950a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0610o f2951b;

    public RunnableC0592f(C0610o c0610o, ArrayList arrayList) {
        this.f2951b = c0610o;
        this.f2950a = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.f2950a;
        Iterator it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            C0610o c0610o = this.f2951b;
            if (!zHasNext) {
                arrayList.clear();
                c0610o.f3032i.remove(arrayList);
                return;
            }
            RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) it.next();
            c0610o.getClass();
            View view = viewHolder.f2861a;
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
            long j11 = (view.getTag() == null || !view.getTag().equals("preferencecategory")) ? 200L : 0L;
            c0610o.f3035l.add(viewHolder);
            viewPropertyAnimatorAnimate.alpha(1.0f).setDuration(j11).setListener(new C0596h(view, viewPropertyAnimatorAnimate, c0610o, viewHolder)).start();
        }
    }
}
