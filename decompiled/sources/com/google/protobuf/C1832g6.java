package com.google.protobuf;

import android.content.Context;
import android.content.Intent;
import aq.C0726b0;
import bw.C1219i;
import java.lang.reflect.Method;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import kotlin.Lazy;
import kotlin.jvm.internal.AbstractC6405j;
import lu.EnumC6861j;
import mh.RunnableC7272e;
import mw.C7373a;
import mw.C7374b;
import mw.C7381i;
import mw.EnumC7380h;
import mx.AbstractC7399g;
import no.InterfaceC7572c;
import p099dq.AbstractC4012c;
import p106dy.C4075x;
import p129ew.C4309b;
import p129ew.C4333t;
import p129ew.EnumC4307a;
import p201hw.C5480a;
import p225iw.C5874f0;
import p295lx.AbstractC6977b0;
import p295lx.AbstractC7010r;
import p295lx.AbstractC7022x;
import p295lx.AbstractC7027z0;
import p329nx.C7691i;
import p360ox.InterfaceC8062d;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9203i;
import p432rv.InterfaceC9224s0;
import p474u9.AbstractC10217o7;
import p489uw.C10471d;
import p522w9.AbstractC11248pe;
import p565xw.AbstractC12138e;
import sv.InterfaceC9535a;
import zm.ServiceConnectionC13144a;

/* JADX INFO: renamed from: com.google.protobuf.g6 */
/* JADX INFO: loaded from: classes.dex */
public class C1832g6 implements InterfaceC1759a6 {

    /* JADX INFO: renamed from: a */
    public boolean f7589a;

    /* JADX INFO: renamed from: b */
    public boolean f7590b;

    /* JADX INFO: renamed from: c */
    public Object f7591c;

    /* JADX INFO: renamed from: d */
    public Object f7592d;

    /* JADX INFO: renamed from: e */
    public Object f7593e;

    public C1832g6(InterfaceC9535a interfaceC9535a, boolean z9, C0726b0 containerContext, EnumC4307a containerApplicabilityType, boolean z11) {
        AbstractC6405j.m14278f(containerContext, "containerContext");
        AbstractC6405j.m14278f(containerApplicabilityType, "containerApplicabilityType");
        this.f7591c = interfaceC9535a;
        this.f7589a = z9;
        this.f7592d = containerContext;
        this.f7593e = containerApplicabilityType;
        this.f7590b = z11;
    }

    /* JADX INFO: renamed from: l */
    public static void m4042l(Object obj, ArrayList arrayList, C4075x c4075x) {
        arrayList.add(obj);
        Iterable iterable = (Iterable) c4075x.invoke(obj);
        if (iterable != null) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                m4042l(it.next(), arrayList, c4075x);
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public static C10471d m4043o(AbstractC6977b0 abstractC6977b0) {
        C7691i c7691i = AbstractC7027z0.f30127a;
        InterfaceC9203i interfaceC9203iMo13435f = abstractC6977b0.mo15168i0().mo13435f();
        InterfaceC9196f interfaceC9196f = interfaceC9203iMo13435f instanceof InterfaceC9196f ? (InterfaceC9196f) interfaceC9203iMo13435f : null;
        if (interfaceC9196f != null) {
            return AbstractC12138e.m21572g(interfaceC9196f);
        }
        return null;
    }

    /* JADX INFO: renamed from: p */
    public static EnumC7380h m4044p(InterfaceC8062d interfaceC8062d) {
        AbstractC6977b0 abstractC6977b0M15916h;
        AbstractC6977b0 abstractC6977b0M15916h2;
        AbstractC6405j.m14278f(interfaceC8062d, "<this>");
        AbstractC7010r abstractC7010rM15915g = AbstractC7399g.m15915g(interfaceC8062d);
        if (abstractC7010rM15915g == null || (abstractC6977b0M15916h = AbstractC7399g.m15895Q(abstractC7010rM15915g)) == null) {
            abstractC6977b0M15916h = AbstractC7399g.m15916h(interfaceC8062d);
            AbstractC6405j.m14275c(abstractC6977b0M15916h);
        }
        if (AbstractC7399g.m15887I(abstractC6977b0M15916h)) {
            return EnumC7380h.NULLABLE;
        }
        AbstractC7010r abstractC7010rM15915g2 = AbstractC7399g.m15915g(interfaceC8062d);
        if (abstractC7010rM15915g2 == null || (abstractC6977b0M15916h2 = AbstractC7399g.m15908b0(abstractC7010rM15915g2)) == null) {
            abstractC6977b0M15916h2 = AbstractC7399g.m15916h(interfaceC8062d);
            AbstractC6405j.m14275c(abstractC6977b0M15916h2);
        }
        if (AbstractC7399g.m15887I(abstractC6977b0M15916h2)) {
            return null;
        }
        return EnumC7380h.NOT_NULL;
    }

    /* JADX INFO: renamed from: a */
    public void m4045a() {
        Runnable runnable;
        while (true) {
            synchronized (this.f7592d) {
                if (((ArrayDeque) this.f7593e).isEmpty()) {
                    this.f7589a = false;
                    return;
                }
                runnable = (Runnable) ((ArrayDeque) this.f7593e).removeFirst();
            }
            runnable.run();
        }
    }

    @Override // com.google.protobuf.InterfaceC1759a6
    /* JADX INFO: renamed from: b */
    public Object mo268b(AbstractC1880k6 abstractC1880k6) {
        return AbstractC1880k6.m4216E(abstractC1880k6, (Method) ((C1219i) this.f7593e).f5119b, new Object[0]);
    }

    @Override // com.google.protobuf.InterfaceC1759a6
    /* JADX INFO: renamed from: c */
    public boolean mo269c(AbstractC1880k6 abstractC1880k6) {
        C1878k4 c1878k4 = (C1878k4) this.f7592d;
        C1219i c1219i = (C1219i) this.f7593e;
        if (this.f7590b) {
            return ((Boolean) AbstractC1880k6.m4216E(abstractC1880k6, (Method) c1219i.f5122e, new Object[0])).booleanValue();
        }
        if (this.f7589a) {
            return ((InterfaceC1988t6) AbstractC1880k6.m4216E(abstractC1880k6, (Method) c1219i.f5124s, new Object[0])).mo3888a() == c1878k4.f7734d.f8154e;
        }
        return !mo268b(abstractC1880k6).equals(c1878k4.m4200l());
    }

    @Override // com.google.protobuf.InterfaceC1759a6
    /* JADX INFO: renamed from: d */
    public Object mo270d(AbstractC1987t5 abstractC1987t5) {
        return AbstractC1880k6.m4216E(abstractC1987t5, (Method) ((C1219i) this.f7593e).f5120c, new Object[0]);
    }

    @Override // com.google.protobuf.InterfaceC1759a6
    /* JADX INFO: renamed from: e */
    public boolean mo271e(AbstractC1987t5 abstractC1987t5) {
        C1878k4 c1878k4 = (C1878k4) this.f7592d;
        C1219i c1219i = (C1219i) this.f7593e;
        if (this.f7590b) {
            return ((Boolean) AbstractC1880k6.m4216E(abstractC1987t5, (Method) c1219i.f5123f, new Object[0])).booleanValue();
        }
        if (this.f7589a) {
            return ((InterfaceC1988t6) AbstractC1880k6.m4216E(abstractC1987t5, (Method) c1219i.f5117H, new Object[0])).mo3888a() == c1878k4.f7734d.f8154e;
        }
        return !mo270d(abstractC1987t5).equals(c1878k4.m4200l());
    }

    @Override // com.google.protobuf.InterfaceC1759a6
    /* JADX INFO: renamed from: f */
    public AbstractC1752a mo272f() {
        throw new UnsupportedOperationException("newBuilderForField() called on a non-Message type.");
    }

    @Override // com.google.protobuf.InterfaceC1759a6
    /* JADX INFO: renamed from: g */
    public Object mo273g(AbstractC1880k6 abstractC1880k6) {
        return mo268b(abstractC1880k6);
    }

    /* JADX INFO: renamed from: h */
    public boolean m4046h(boolean z9, Runnable runnable) {
        synchronized (this.f7592d) {
            try {
                if (this.f7590b) {
                    return false;
                }
                if (z9) {
                    this.f7590b = true;
                }
                ((ArrayDeque) this.f7593e).addLast(runnable);
                boolean z11 = this.f7589a;
                if (!z11) {
                    this.f7589a = true;
                }
                if (!z11) {
                    try {
                        Executor executor = (Executor) this.f7591c;
                        if (executor != null) {
                            executor.execute(new RunnableC7272e(2, this));
                            return true;
                        }
                        m4045a();
                        return true;
                    } catch (RejectedExecutionException e2) {
                        AbstractC4012c.m11454f("OhttpClientCall", "Response executor rejected callback; running inline", e2);
                        m4045a();
                    }
                }
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.protobuf.InterfaceC1759a6
    /* JADX INFO: renamed from: i */
    public void mo275i(AbstractC1987t5 abstractC1987t5, Object obj) {
        AbstractC1880k6.m4216E(abstractC1987t5, (Method) ((C1219i) this.f7593e).f5121d, new Object[]{obj});
    }

    /* JADX INFO: renamed from: j */
    public void m4047j() {
        if (this.f7590b || this.f7589a) {
            return;
        }
        try {
            Intent intent = new Intent();
            intent.setClassName("com.sec.android.diagmonagent", "com.sec.android.diagmonagent.sa.receiver.SALogReceiverService");
            this.f7590b = ((Context) this.f7591c).bindService(intent, (ServiceConnectionC13144a) this.f7593e, 1);
            AbstractC10217o7.m19476b("DMABinder", "bind " + this.f7590b);
        } catch (Exception e2) {
            AbstractC10217o7.m19482h("failed to bind" + e2.getMessage());
        }
    }

    @Override // com.google.protobuf.InterfaceC1759a6
    /* JADX INFO: renamed from: k */
    public void mo277k(AbstractC1987t5 abstractC1987t5, Object obj) {
        throw new UnsupportedOperationException("addRepeatedField() called on a singular field.");
    }

    /* JADX INFO: renamed from: m */
    public C7381i m4048m(InterfaceC9224s0 interfaceC9224s0) {
        List list;
        EnumC7380h enumC7380h;
        AbstractC6405j.m14278f(interfaceC9224s0, "<this>");
        if (!(interfaceC9224s0 instanceof C5874f0)) {
            return null;
        }
        List upperBounds = interfaceC9224s0.getUpperBounds();
        AbstractC6405j.m14277e(upperBounds, "getUpperBounds(...)");
        if (upperBounds.isEmpty()) {
            return null;
        }
        Iterator it = upperBounds.iterator();
        while (it.hasNext()) {
            if (!AbstractC7399g.m15883E((InterfaceC8062d) it.next())) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : upperBounds) {
                    if (m4044p((InterfaceC8062d) obj) != null) {
                        arrayList.add(obj);
                    }
                }
                Lazy lazyM20528a = AbstractC11248pe.m20528a(EnumC6861j.NONE, new C7373a(upperBounds, this));
                if (!arrayList.isEmpty()) {
                    if (!arrayList.isEmpty()) {
                        Iterator it2 = arrayList.iterator();
                        if (it2.hasNext()) {
                            AbstractC6405j.m14278f((InterfaceC8062d) it2.next(), "<this>");
                            list = upperBounds;
                        }
                    }
                    return new C7381i(EnumC7380h.FORCE_FLEXIBILITY, false);
                }
                if (((List) lazyM20528a.getValue()).isEmpty()) {
                    return null;
                }
                List list2 = (List) lazyM20528a.getValue();
                if (list2 == null || !list2.isEmpty()) {
                    Iterator it3 = list2.iterator();
                    if (it3.hasNext()) {
                        AbstractC6405j.m14278f((InterfaceC8062d) it3.next(), "<this>");
                        list = (List) lazyM20528a.getValue();
                    }
                }
                return new C7381i(EnumC7380h.FORCE_FLEXIBILITY, true);
                if (list != null && list.isEmpty()) {
                    enumC7380h = EnumC7380h.NULLABLE;
                    break;
                }
                Iterator it4 = list.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        enumC7380h = EnumC7380h.NULLABLE;
                        break;
                    }
                    if (!AbstractC7399g.m15889K((InterfaceC8062d) it4.next())) {
                        enumC7380h = EnumC7380h.NOT_NULL;
                        break;
                    }
                }
                return new C7381i(enumC7380h, list != upperBounds);
            }
        }
        return null;
    }

    @Override // com.google.protobuf.InterfaceC1759a6
    /* JADX INFO: renamed from: n */
    public AbstractC1752a mo279n(AbstractC1987t5 abstractC1987t5) {
        throw new UnsupportedOperationException("getFieldBuilder() called on a non-Message type.");
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX INFO: renamed from: q */
    public ArrayList m4049q(InterfaceC8062d interfaceC8062d) {
        C0726b0 c0726b0 = (C0726b0) this.f7592d;
        C4333t c4333t = (C4333t) c0726b0.f3521d.getValue();
        C4309b c4309b = ((C5480a) c0726b0.f3519b).f25246q;
        AbstractC6405j.m14278f(interfaceC8062d, "<this>");
        C7374b c7374b = new C7374b(interfaceC8062d, c4309b.m11775b(c4333t, ((AbstractC7022x) interfaceC8062d).getAnnotations()), null);
        C4075x c4075x = new C4075x(17, this);
        ArrayList arrayList = new ArrayList(1);
        m4042l(c7374b, arrayList, c4075x);
        return arrayList;
    }

    /* JADX INFO: renamed from: r */
    public void m4050r() {
        if (((InterfaceC7572c) this.f7592d) == null || !this.f7590b) {
            return;
        }
        try {
            ((Context) this.f7591c).unbindService((ServiceConnectionC13144a) this.f7593e);
            this.f7590b = false;
            AbstractC10217o7.m19476b("DMABinder", "unbind");
        } catch (Exception e2) {
            AbstractC10217o7.m19482h("failed to unbind" + e2.getMessage());
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public C1832g6(C1878k4 c1878k4, String str, Class cls, Class cls2, String str2) {
        C1926o4 c1926o4 = c1878k4.f7730X;
        if (c1926o4 != null) {
            C1878k4[] c1878k4Arr = c1926o4.f7893L;
            if (c1878k4Arr.length == 1 && c1878k4Arr[0].f7726H) {
                c1926o4 = null;
            }
        } else {
            c1926o4 = null;
        }
        boolean z9 = c1926o4 != null;
        this.f7589a = z9;
        boolean zM4208t = c1878k4.m4208t();
        this.f7590b = zM4208t;
        C1219i c1219i = new C1219i(str, cls, cls2, str2, z9, zM4208t);
        this.f7592d = c1878k4;
        this.f7591c = ((Method) c1219i.f5119b).getReturnType();
        this.f7593e = c1219i;
    }
}
