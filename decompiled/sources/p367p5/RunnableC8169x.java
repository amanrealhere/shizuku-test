package p367p5;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.AbstractC0585b0;
import androidx.recyclerview.widget.C0594g;
import androidx.recyclerview.widget.C0610o;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RunnableC0590e;
import androidx.recyclerview.widget.RunnableC0592f;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p005a4.RunnableC0089a;
import p083d4.AbstractC3898n0;

/* JADX INFO: renamed from: p5.x */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC8169x implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f34540a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ RecyclerView f34541b;

    public /* synthetic */ RunnableC8169x(RecyclerView recyclerView, int i11) {
        this.f34540a = i11;
        this.f34541b = recyclerView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i11 = this.f34540a;
        RecyclerView recyclerView = this.f34541b;
        switch (i11) {
            case 0:
                View childAt = recyclerView.getChildAt(0);
                if (childAt != null) {
                    childAt.requestFocus();
                }
                break;
            case 1:
                if (recyclerView.f2822q2 && !recyclerView.isLayoutRequested()) {
                    if (!recyclerView.f2814o2) {
                        recyclerView.requestLayout();
                    } else if (recyclerView.f2835t2) {
                        recyclerView.f2831s2 = true;
                    } else {
                        recyclerView.m1835s();
                    }
                    break;
                }
                break;
            default:
                AbstractC0585b0 abstractC0585b0 = recyclerView.f2701I2;
                if (abstractC0585b0 != null) {
                    C0610o c0610o = (C0610o) abstractC0585b0;
                    ArrayList<RecyclerView.ViewHolder> arrayList = c0610o.f3028e;
                    boolean zIsEmpty = arrayList.isEmpty();
                    ArrayList arrayList2 = c0610o.f3030g;
                    boolean zIsEmpty2 = arrayList2.isEmpty();
                    ArrayList arrayList3 = c0610o.f3031h;
                    boolean zIsEmpty3 = arrayList3.isEmpty();
                    ArrayList arrayList4 = c0610o.f3029f;
                    boolean zIsEmpty4 = arrayList4.isEmpty();
                    if (!zIsEmpty || !zIsEmpty2 || !zIsEmpty4 || !zIsEmpty3) {
                        for (RecyclerView.ViewHolder viewHolder : arrayList) {
                            View view = viewHolder.f2861a;
                            ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                            long j11 = (view.getTag() == null || !view.getTag().equals("preferencecategory")) ? 100L : 0L;
                            c0610o.f3037n.add(viewHolder);
                            viewPropertyAnimatorAnimate.setDuration(j11).alpha(0.0f).setListener(new C0594g(view, viewPropertyAnimatorAnimate, c0610o, viewHolder)).start();
                            arrayList = arrayList;
                        }
                        arrayList.clear();
                        if (!zIsEmpty2) {
                            ArrayList arrayList5 = new ArrayList();
                            arrayList5.addAll(arrayList2);
                            c0610o.f3033j.add(arrayList5);
                            arrayList2.clear();
                            new RunnableC0590e(c0610o, arrayList5).run();
                        }
                        if (!zIsEmpty3) {
                            ArrayList arrayList6 = new ArrayList();
                            arrayList6.addAll(arrayList3);
                            c0610o.f3034k.add(arrayList6);
                            arrayList3.clear();
                            new RunnableC0089a(25, c0610o, arrayList6, false).run();
                        }
                        if (!zIsEmpty4) {
                            ArrayList arrayList7 = new ArrayList();
                            arrayList7.addAll(arrayList4);
                            c0610o.f3032i.add(arrayList7);
                            arrayList4.clear();
                            RunnableC0592f runnableC0592f = new RunnableC0592f(c0610o, arrayList7);
                            if (zIsEmpty && zIsEmpty2 && zIsEmpty3) {
                                runnableC0592f.run();
                            } else {
                                View view2 = ((RecyclerView.ViewHolder) arrayList7.get(0)).f2861a;
                                if (view2.getTag() == null || !view2.getTag().equals("preferencecategory")) {
                                    WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
                                    view2.postOnAnimationDelayed(runnableC0592f, 100L);
                                } else {
                                    runnableC0592f.run();
                                }
                            }
                        }
                    }
                }
                recyclerView.f2783g3 = false;
                break;
        }
    }
}
