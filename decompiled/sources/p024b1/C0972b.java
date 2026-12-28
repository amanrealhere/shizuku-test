package p024b1;

import java.util.ArrayList;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6419x;
import p003a2.C0012a1;
import p020av.InterfaceC0785a;
import p020av.InterfaceC0786b;
import p020av.InterfaceC0787c;
import p020av.InterfaceC0788d;
import p020av.InterfaceC0789e;
import p020av.InterfaceC0790f;
import p020av.InterfaceC0791g;
import p020av.InterfaceC0792h;
import p020av.InterfaceC0793i;
import p020av.InterfaceC0794j;
import p020av.InterfaceC0795k;
import p020av.InterfaceC0796l;
import p020av.InterfaceC0797m;
import p020av.InterfaceC0798n;
import p020av.InterfaceC0799o;
import p020av.InterfaceC0800p;
import p020av.InterfaceC0801q;
import p450t0.C9641g1;
import p450t0.C9663o;

/* JADX INFO: renamed from: b1.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0972b implements Function2, Function3, InterfaceC0796l, InterfaceC0797m, InterfaceC0798n, InterfaceC0799o, InterfaceC0800p, InterfaceC0801q, InterfaceC0785a, InterfaceC0786b, InterfaceC0787c, InterfaceC0788d, InterfaceC0789e, InterfaceC0790f, InterfaceC0791g, InterfaceC0792h, InterfaceC0793i, InterfaceC0794j, InterfaceC0795k {

    /* JADX INFO: renamed from: a */
    public final int f4096a;

    /* JADX INFO: renamed from: b */
    public final boolean f4097b;

    /* JADX INFO: renamed from: c */
    public Object f4098c;

    /* JADX INFO: renamed from: d */
    public C9641g1 f4099d;

    /* JADX INFO: renamed from: e */
    public ArrayList f4100e;

    public C0972b(Object obj, int i11, boolean z9) {
        this.f4096a = i11;
        this.f4097b = z9;
        this.f4098c = obj;
    }

    /* JADX INFO: renamed from: a */
    public final Object m2509a(Object obj, Object obj2, C9663o c9663o, int i11) throws Throwable {
        c9663o.m18844R(this.f4096a);
        m2511e(c9663o);
        int iM2519a = c9663o.m18861f(this) ? AbstractC0977g.m2519a(2, 2) : AbstractC0977g.m2519a(1, 2);
        Object obj3 = this.f4098c;
        AbstractC6405j.m14276d(obj3, "null cannot be cast to non-null type kotlin.Function4<@[ParameterName(name = 'p1')] kotlin.Any?, @[ParameterName(name = 'p2')] kotlin.Any?, @[ParameterName(name = 'c')] androidx.compose.runtime.Composer, @[ParameterName(name = 'changed')] kotlin.Int, kotlin.Any?>");
        AbstractC6419x.m14300e(4, obj3);
        Object objMo373f = ((InterfaceC0796l) obj3).mo373f(obj, obj2, c9663o, Integer.valueOf(iM2519a | i11));
        C9641g1 c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C0012a1(this, obj, obj2, i11, 1);
        }
        return objMo373f;
    }

    /* JADX INFO: renamed from: d */
    public final Object m2510d(Object obj, C9663o c9663o, int i11) throws Throwable {
        c9663o.m18844R(this.f4096a);
        m2511e(c9663o);
        int iM2519a = c9663o.m18861f(this) ? AbstractC0977g.m2519a(2, 1) : AbstractC0977g.m2519a(1, 1);
        Object obj2 = this.f4098c;
        AbstractC6405j.m14276d(obj2, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'p1')] kotlin.Any?, @[ParameterName(name = 'c')] androidx.compose.runtime.Composer, @[ParameterName(name = 'changed')] kotlin.Int, kotlin.Any?>");
        AbstractC6419x.m14300e(3, obj2);
        Object objInvoke = ((Function3) obj2).invoke(obj, c9663o, Integer.valueOf(iM2519a | i11));
        C9641g1 c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C0971a(this, obj, i11, 0);
        }
        return objInvoke;
    }

    /* JADX INFO: renamed from: e */
    public final void m2511e(C9663o c9663o) {
        C9641g1 c9641g1M18877v;
        if (!this.f4097b || (c9641g1M18877v = c9663o.m18877v()) == null) {
            return;
        }
        c9641g1M18877v.f39796a |= 1;
        if (AbstractC0977g.m2521c(this.f4099d, c9641g1M18877v)) {
            this.f4099d = c9641g1M18877v;
            return;
        }
        ArrayList arrayList = this.f4100e;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList();
            this.f4100e = arrayList2;
            arrayList2.add(c9641g1M18877v);
            return;
        }
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (AbstractC0977g.m2521c((C9641g1) arrayList.get(i11), c9641g1M18877v)) {
                arrayList.set(i11, c9641g1M18877v);
                return;
            }
        }
        arrayList.add(c9641g1M18877v);
    }

    @Override // p020av.InterfaceC0796l
    /* JADX INFO: renamed from: f */
    public final /* bridge */ /* synthetic */ Object mo373f(Object obj, Object obj2, Object obj3, Object obj4) {
        return m2509a(obj, obj2, (C9663o) obj3, ((Number) obj4).intValue());
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C9663o c9663o = (C9663o) obj;
        int iIntValue = ((Number) obj2).intValue();
        c9663o.m18844R(this.f4096a);
        m2511e(c9663o);
        int iM2519a = iIntValue | (c9663o.m18861f(this) ? AbstractC0977g.m2519a(2, 0) : AbstractC0977g.m2519a(1, 0));
        Object obj3 = this.f4098c;
        AbstractC6405j.m14276d(obj3, "null cannot be cast to non-null type kotlin.Function2<@[ParameterName(name = 'c')] androidx.compose.runtime.Composer, @[ParameterName(name = 'changed')] kotlin.Int, kotlin.Any?>");
        AbstractC6419x.m14300e(2, obj3);
        Object objInvoke = ((Function2) obj3).invoke(c9663o, Integer.valueOf(iM2519a));
        C9641g1 c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            AbstractC6419x.m14300e(2, this);
            c9641g1M18873r.f39799d = this;
        }
        return objInvoke;
    }

    @Override // kotlin.jvm.functions.Function3
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return m2510d(obj, (C9663o) obj2, ((Number) obj3).intValue());
    }
}
