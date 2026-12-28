package p081d2;

import android.view.View;
import android.view.ViewGroup;
import com.samsung.android.app.smartcapture.R;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import p004a3.C0076d;
import p008a7.C0154r0;
import p021ay.AbstractC0878d0;
import p023b0.C0960d;
import p024b1.C0972b;
import p080d1.AbstractC3709o;
import p106dy.C4061j;
import p450t0.AbstractC9669q;
import p450t0.C9675s;
import p474u9.AbstractC10326z6;

/* JADX INFO: renamed from: d2.u2 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3805u2 {

    /* JADX INFO: renamed from: a */
    public static final ViewGroup.LayoutParams f20289a = new ViewGroup.LayoutParams(-2, -2);

    /* JADX WARN: Code duplicated, block: B:20:0x0059  */
    /* JADX WARN: Code duplicated, block: B:23:0x008c  */
    /* JADX WARN: Code duplicated, block: B:25:0x0091  */
    /* JADX WARN: Code duplicated, block: B:28:0x00ae  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Object, java.util.Collection] */
    /* JADX INFO: renamed from: a */
    public static final C3797s2 m11160a(AbstractC3722a abstractC3722a, AbstractC9669q abstractC9669q, C0972b c0972b) {
        C3790r c3790r;
        C9675s c9675s;
        C3797s2 c3797s2;
        Object[] objArr = 0;
        if (AbstractC3760j1.f20045a.compareAndSet(false, true)) {
            C4061j c4061jM19579a = AbstractC10326z6.m19579a(1, 6, null);
            AbstractC0878d0.m2345C(AbstractC0878d0.m2361c((CoroutineContext) C3799t0.f20267Y.getValue()), null, null, new C0154r0((Object) c4061jM19579a, (Continuation) (objArr == true ? 1 : 0), 7), 3);
            C0960d c0960d = new C0960d(12, c4061jM19579a);
            synchronized (AbstractC3709o.f19855b) {
                AbstractC3709o.f19861h = AbstractC7332o.m15745g0(AbstractC3709o.f19861h, c0960d);
            }
            AbstractC3709o.m10960a();
        }
        if (abstractC3722a.getChildCount() > 0) {
            View childAt = abstractC3722a.getChildAt(0);
            if (childAt instanceof C3790r) {
                c3790r = (C3790r) childAt;
            }
            if (c3790r == null) {
                c3790r = new C3790r(abstractC3722a.getContext(), abstractC9669q.mo18809h());
                abstractC3722a.addView(c3790r.getView(), f20289a);
            }
            c9675s = new C9675s(abstractC9669q, new C0076d(c3790r.getRoot()));
            Object tag = c3790r.getView().getTag(R.id.wrapped_composition_tag);
            c3797s2 = tag instanceof C3797s2 ? (C3797s2) tag : null;
            if (c3797s2 == null) {
                c3797s2 = new C3797s2(c3790r, c9675s);
                c3790r.getView().setTag(R.id.wrapped_composition_tag, c3797s2);
            }
            c3797s2.m11151b(c0972b);
            if (!AbstractC6405j.m14274b(c3790r.getCoroutineContext(), abstractC9669q.mo18809h())) {
                c3790r.setCoroutineContext(abstractC9669q.mo18809h());
            }
            return c3797s2;
        }
        abstractC3722a.removeAllViews();
        c3790r = null;
        if (c3790r == null) {
            c3790r = new C3790r(abstractC3722a.getContext(), abstractC9669q.mo18809h());
            abstractC3722a.addView(c3790r.getView(), f20289a);
        }
        c9675s = new C9675s(abstractC9669q, new C0076d(c3790r.getRoot()));
        Object tag2 = c3790r.getView().getTag(R.id.wrapped_composition_tag);
        if (tag2 instanceof C3797s2) {
        }
        if (c3797s2 == null) {
            c3797s2 = new C3797s2(c3790r, c9675s);
            c3790r.getView().setTag(R.id.wrapped_composition_tag, c3797s2);
        }
        c3797s2.m11151b(c0972b);
        if (!AbstractC6405j.m14274b(c3790r.getCoroutineContext(), abstractC9669q.mo18809h())) {
            c3790r.setCoroutineContext(abstractC9669q.mo18809h());
        }
        return c3797s2;
    }
}
