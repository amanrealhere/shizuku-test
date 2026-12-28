package p003a2;

import android.view.ViewGroup;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.C0076d;
import p024b1.C0972b;
import p042c2.C1433h0;
import p042c2.C1454o0;
import p042c2.C1460q0;
import p042c2.C1466s0;
import p042c2.EnumC1427f0;
import p080d1.AbstractC3702h;
import p080d1.AbstractC3709o;
import p080d1.AbstractC3715u;
import p080d1.C3693c;
import p081d2.AbstractC3805u2;
import p450t0.AbstractC9669q;
import p450t0.C9629d;
import p450t0.C9663o;
import p450t0.C9664o0;
import p450t0.C9675s;
import p450t0.InterfaceC9648j;
import p474u9.AbstractC10177l0;
import p492v0.C10626a;
import p492v0.C10629d;
import p600z.C12957x;
import p600z.C12958y;

/* JADX INFO: renamed from: a2.e0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0023e0 implements InterfaceC9648j {

    /* JADX INFO: renamed from: V1 */
    public int f60V1;

    /* JADX INFO: renamed from: Z */
    public int f63Z;

    /* JADX INFO: renamed from: a */
    public final C1433h0 f64a;

    /* JADX INFO: renamed from: b */
    public AbstractC9669q f65b;

    /* JADX INFO: renamed from: c */
    public InterfaceC0033h1 f66c;

    /* JADX INFO: renamed from: d */
    public int f67d;

    /* JADX INFO: renamed from: e */
    public int f68e;

    /* JADX INFO: renamed from: f */
    public final HashMap f69f = new HashMap();

    /* JADX INFO: renamed from: s */
    public final HashMap f71s = new HashMap();

    /* JADX INFO: renamed from: H */
    public final C0066y f56H = new C0066y(this);

    /* JADX INFO: renamed from: L */
    public final C0062w f57L = new C0062w(this);

    /* JADX INFO: renamed from: M */
    public final HashMap f58M = new HashMap();

    /* JADX INFO: renamed from: Q */
    public final C0030g1 f59Q = new C0030g1();

    /* JADX INFO: renamed from: X */
    public final LinkedHashMap f61X = new LinkedHashMap();

    /* JADX INFO: renamed from: Y */
    public final C10629d f62Y = new C10629d(new Object[16]);

    /* JADX INFO: renamed from: h2 */
    public final String f70h2 = "Asking for intrinsic measurements of SubcomposeLayout layouts is not supported. This includes components that are built on top of SubcomposeLayout, such as lazy lists, BoxWithConstraints, TabRow, etc. To mitigate this:\n- if intrinsic measurements are used to achieve 'match parent' sizing, consider replacing the parent of the component with a custom layout which controls the order in which children are measured, making intrinsic measurement not needed\n- adding a size modifier to the component, in order to fast return the queried intrinsic measurement.";

    public C0023e0(C1433h0 c1433h0, InterfaceC0033h1 interfaceC0033h1) {
        this.f64a = c1433h0;
        this.f66c = interfaceC0033h1;
    }

    /* JADX INFO: renamed from: i */
    public static C9675s m69i(C9675s c9675s, C1433h0 c1433h0, boolean z9, AbstractC9669q abstractC9669q, C0972b c0972b) {
        if (c9675s == null || c9675s.f39994j2) {
            ViewGroup.LayoutParams layoutParams = AbstractC3805u2.f20289a;
            c9675s = new C9675s(abstractC9669q, new C0076d(c1433h0));
        }
        if (!z9) {
            c9675s.m18949j(c0972b);
            return c9675s;
        }
        C9663o c9663o = c9675s.f39993i2;
        c9663o.f39918y = 100;
        c9663o.f39917x = true;
        c9675s.m18949j(c0972b);
        if (c9663o.f39882E || c9663o.f39918y != 100) {
            C9629d.m18756N("Cannot disable reuse from root if it was caused by other groups");
            throw null;
        }
        c9663o.f39918y = -1;
        c9663o.f39917x = false;
        return c9675s;
    }

    @Override // p450t0.InterfaceC9648j
    /* JADX INFO: renamed from: a */
    public final void mo70a() {
        C1433h0 c1433h0 = this.f64a;
        c1433h0.f5744Q = true;
        HashMap map = this.f69f;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            C9675s c9675s = ((C0060v) it.next()).f119c;
            if (c9675s != null) {
                c9675s.m18951l();
            }
        }
        c1433h0.m3158N();
        c1433h0.f5744Q = false;
        map.clear();
        this.f71s.clear();
        this.f60V1 = 0;
        this.f63Z = 0;
        this.f58M.clear();
        m74e();
    }

    @Override // p450t0.InterfaceC9648j
    /* JADX INFO: renamed from: b */
    public final void mo71b() {
        m75f(true);
    }

    @Override // p450t0.InterfaceC9648j
    /* JADX INFO: renamed from: c */
    public final void mo72c() {
        m75f(false);
    }

    /* JADX INFO: renamed from: d */
    public final void m73d(int i11) {
        boolean z9;
        boolean z11 = false;
        this.f63Z = 0;
        int i12 = (((C10626a) this.f64a.m3181q()).f42449a.f42457c - this.f60V1) - 1;
        if (i11 <= i12) {
            this.f59Q.clear();
            if (i11 <= i12) {
                int i13 = i11;
                while (true) {
                    Object obj = this.f69f.get((C1433h0) ((C10626a) this.f64a.m3181q()).get(i13));
                    AbstractC6405j.m14275c(obj);
                    this.f59Q.f82a.add(((C0060v) obj).f117a);
                    if (i13 == i12) {
                        break;
                    } else {
                        i13++;
                    }
                }
            }
            this.f66c.mo96p(this.f59Q);
            AbstractC3702h abstractC3702hM10991c = AbstractC3715u.m10991c();
            Function1 function1Mo10929f = abstractC3702hM10991c != null ? abstractC3702hM10991c.mo10929f() : null;
            AbstractC3702h abstractC3702hM10992d = AbstractC3715u.m10992d(abstractC3702hM10991c);
            z9 = false;
            while (i12 >= i11) {
                try {
                    C1433h0 c1433h0 = (C1433h0) ((C10626a) this.f64a.m3181q()).get(i12);
                    Object obj2 = this.f69f.get(c1433h0);
                    AbstractC6405j.m14275c(obj2);
                    C0060v c0060v = (C0060v) obj2;
                    Object obj3 = c0060v.f117a;
                    if (this.f59Q.f82a.contains(obj3)) {
                        this.f63Z++;
                        if (((Boolean) c0060v.f122f.getValue()).booleanValue()) {
                            C1466s0 c1466s0 = c1433h0.f5764q2;
                            C1460q0 c1460q0 = c1466s0.f5926r;
                            EnumC1427f0 enumC1427f0 = EnumC1427f0.NotUsed;
                            c1460q0.f5875Q = enumC1427f0;
                            C1454o0 c1454o0 = c1466s0.f5927s;
                            if (c1454o0 != null) {
                                c1454o0.f5845L = enumC1427f0;
                            }
                            c0060v.f122f.setValue(Boolean.FALSE);
                            z9 = true;
                        }
                    } else {
                        C1433h0 c1433h1 = this.f64a;
                        c1433h1.f5744Q = true;
                        this.f69f.remove(c1433h0);
                        C9675s c9675s = c0060v.f119c;
                        if (c9675s != null) {
                            c9675s.m18951l();
                        }
                        this.f64a.m3159O(i12, 1);
                        c1433h1.f5744Q = false;
                    }
                    this.f71s.remove(obj3);
                    i12--;
                } catch (Throwable th2) {
                    AbstractC3715u.m10994f(abstractC3702hM10991c, abstractC3702hM10992d, function1Mo10929f);
                    throw th2;
                }
            }
            AbstractC3715u.m10994f(abstractC3702hM10991c, abstractC3702hM10992d, function1Mo10929f);
        } else {
            z9 = false;
        }
        if (z9) {
            synchronized (AbstractC3709o.f19855b) {
                C12958y c12958y = ((C3693c) AbstractC3709o.f19862i.get()).f19804h;
                if (c12958y != null && c12958y.m22502h()) {
                    z11 = true;
                }
            }
            if (z11) {
                AbstractC3709o.m10960a();
            }
        }
        m74e();
    }

    /* JADX INFO: renamed from: e */
    public final void m74e() {
        int i11 = ((C10626a) this.f64a.m3181q()).f42449a.f42457c;
        HashMap map = this.f69f;
        if (map.size() != i11) {
            throw new IllegalArgumentException(("Inconsistency between the count of nodes tracked by the state (" + map.size() + ") and the children count on the SubcomposeLayout (" + i11 + "). Are you trying to use the state of the disposed SubcomposeLayout?").toString());
        }
        if ((i11 - this.f63Z) - this.f60V1 < 0) {
            StringBuilder sbM19444j = AbstractC10177l0.m19444j(i11, "Incorrect state. Total children ", ". Reusable children ");
            sbM19444j.append(this.f63Z);
            sbM19444j.append(". Precomposed children ");
            sbM19444j.append(this.f60V1);
            throw new IllegalArgumentException(sbM19444j.toString().toString());
        }
        HashMap map2 = this.f58M;
        if (map2.size() == this.f60V1) {
            return;
        }
        throw new IllegalArgumentException(("Incorrect state. Precomposed children " + this.f60V1 + ". Map size " + map2.size()).toString());
    }

    /* JADX INFO: renamed from: f */
    public final void m75f(boolean z9) {
        this.f60V1 = 0;
        this.f58M.clear();
        C1433h0 c1433h0 = this.f64a;
        int i11 = ((C10626a) c1433h0.m3181q()).f42449a.f42457c;
        if (this.f63Z != i11) {
            this.f63Z = i11;
            AbstractC3702h abstractC3702hM10991c = AbstractC3715u.m10991c();
            Function1 function1Mo10929f = abstractC3702hM10991c != null ? abstractC3702hM10991c.mo10929f() : null;
            AbstractC3702h abstractC3702hM10992d = AbstractC3715u.m10992d(abstractC3702hM10991c);
            for (int i12 = 0; i12 < i11; i12++) {
                try {
                    C1433h0 c1433h1 = (C1433h0) ((C10626a) c1433h0.m3181q()).get(i12);
                    C0060v c0060v = (C0060v) this.f69f.get(c1433h1);
                    if (c0060v != null && ((Boolean) c0060v.f122f.getValue()).booleanValue()) {
                        C1466s0 c1466s0 = c1433h1.f5764q2;
                        C1460q0 c1460q0 = c1466s0.f5926r;
                        EnumC1427f0 enumC1427f0 = EnumC1427f0.NotUsed;
                        c1460q0.f5875Q = enumC1427f0;
                        C1454o0 c1454o0 = c1466s0.f5927s;
                        if (c1454o0 != null) {
                            c1454o0.f5845L = enumC1427f0;
                        }
                        if (z9) {
                            C9675s c9675s = c0060v.f119c;
                            if (c9675s != null) {
                                c9675s.m18950k();
                            }
                            c0060v.f122f = C9629d.m18748F(Boolean.FALSE, C9664o0.f39924f);
                        } else {
                            c0060v.f122f.setValue(Boolean.FALSE);
                        }
                        c0060v.f117a = AbstractC0015b1.f43a;
                    }
                } catch (Throwable th2) {
                    AbstractC3715u.m10994f(abstractC3702hM10991c, abstractC3702hM10992d, function1Mo10929f);
                    throw th2;
                }
            }
            AbstractC3715u.m10994f(abstractC3702hM10991c, abstractC3702hM10992d, function1Mo10929f);
            this.f71s.clear();
        }
        m74e();
    }

    /* JADX INFO: renamed from: g */
    public final InterfaceC0018c1 m76g(Object obj, Function2 function2) throws NoSuchMethodException, ClassNotFoundException {
        C1433h0 c1433h0 = this.f64a;
        if (!c1433h0.m3150E()) {
            return new C0014b0();
        }
        m74e();
        if (!this.f71s.containsKey(obj)) {
            this.f61X.remove(obj);
            HashMap map = this.f58M;
            Object objM78j = map.get(obj);
            if (objM78j == null) {
                objM78j = m78j(obj);
                if (objM78j != null) {
                    int iM19938k = ((C10626a) c1433h0.m3181q()).f42449a.m19938k(objM78j);
                    int i11 = ((C10626a) c1433h0.m3181q()).f42449a.f42457c;
                    c1433h0.f5744Q = true;
                    c1433h0.m3154I(iM19938k, i11, 1);
                    c1433h0.f5744Q = false;
                    this.f60V1++;
                } else {
                    int i12 = ((C10626a) c1433h0.m3181q()).f42449a.f42457c;
                    C1433h0 c1433h1 = new C1433h0(2);
                    c1433h0.f5744Q = true;
                    c1433h0.m3189y(i12, c1433h1);
                    c1433h0.f5744Q = false;
                    this.f60V1++;
                    objM78j = c1433h1;
                }
                map.put(obj, objM78j);
            }
            m77h((C1433h0) objM78j, obj, function2);
        }
        return new C0017c0(this, obj);
    }

    /* JADX INFO: renamed from: h */
    public final void m77h(C1433h0 c1433h0, Object obj, Function2 function2) {
        boolean z9;
        HashMap map = this.f69f;
        Object obj2 = map.get(c1433h0);
        Object obj3 = obj2;
        if (obj2 == null) {
            C0972b c0972b = AbstractC0031h.f83a;
            C0060v c0060v = new C0060v();
            c0060v.f117a = obj;
            c0060v.f118b = c0972b;
            c0060v.f119c = null;
            c0060v.f122f = C9629d.m18748F(Boolean.TRUE, C9664o0.f39924f);
            map.put(c1433h0, c0060v);
            obj3 = c0060v;
        }
        C0060v c0060v2 = (C0060v) obj3;
        C9675s c9675s = c0060v2.f119c;
        if (c9675s != null) {
            synchronized (c9675s.f39989d) {
                z9 = ((C12957x) c9675s.f39985Z.f34309b).f47925e > 0;
            }
        } else {
            z9 = true;
        }
        if (c0060v2.f118b != function2 || z9 || c0060v2.f120d) {
            c0060v2.f118b = function2;
            AbstractC3702h abstractC3702hM10991c = AbstractC3715u.m10991c();
            Function1 function1Mo10929f = abstractC3702hM10991c != null ? abstractC3702hM10991c.mo10929f() : null;
            AbstractC3702h abstractC3702hM10992d = AbstractC3715u.m10992d(abstractC3702hM10991c);
            try {
                C1433h0 c1433h1 = this.f64a;
                c1433h1.f5744Q = true;
                Function2 function3 = c0060v2.f118b;
                C9675s c9675s2 = c0060v2.f119c;
                AbstractC9669q abstractC9669q = this.f65b;
                if (abstractC9669q == null) {
                    throw new IllegalStateException("parent composition reference not set");
                }
                c0060v2.f119c = m69i(c9675s2, c1433h0, c0060v2.f121e, abstractC9669q, new C0972b(new C0020d0(0, c0060v2, function3), -1750409193, true));
                c0060v2.f121e = false;
                c1433h1.f5744Q = false;
                AbstractC3715u.m10994f(abstractC3702hM10991c, abstractC3702hM10992d, function1Mo10929f);
                c0060v2.f120d = false;
            } catch (Throwable th2) {
                AbstractC3715u.m10994f(abstractC3702hM10991c, abstractC3702hM10992d, function1Mo10929f);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final C1433h0 m78j(Object obj) throws NoSuchMethodException, ClassNotFoundException {
        HashMap map;
        int i11;
        if (this.f63Z == 0) {
            return null;
        }
        C1433h0 c1433h0 = this.f64a;
        int i12 = ((C10626a) c1433h0.m3181q()).f42449a.f42457c - this.f60V1;
        int i13 = i12 - this.f63Z;
        int i14 = i12 - 1;
        int i15 = i14;
        while (true) {
            map = this.f69f;
            if (i15 < i13) {
                i11 = -1;
                break;
            }
            Object obj2 = map.get((C1433h0) ((C10626a) c1433h0.m3181q()).get(i15));
            AbstractC6405j.m14275c(obj2);
            if (AbstractC6405j.m14274b(((C0060v) obj2).f117a, obj)) {
                i11 = i15;
                break;
            }
            i15--;
        }
        if (i11 == -1) {
            while (true) {
                if (i14 < i13) {
                    i15 = i14;
                    break;
                }
                Object obj3 = map.get((C1433h0) ((C10626a) c1433h0.m3181q()).get(i14));
                AbstractC6405j.m14275c(obj3);
                C0060v c0060v = (C0060v) obj3;
                Object obj4 = c0060v.f117a;
                if (obj4 == AbstractC0015b1.f43a || this.f66c.mo95l(obj, obj4)) {
                    c0060v.f117a = obj;
                    i15 = i14;
                    i11 = i15;
                    break;
                }
                i14--;
            }
        }
        if (i11 == -1) {
            return null;
        }
        if (i15 != i13) {
            c1433h0.f5744Q = true;
            c1433h0.m3154I(i15, i13, 1);
            c1433h0.f5744Q = false;
        }
        this.f63Z--;
        C1433h0 c1433h1 = (C1433h0) ((C10626a) c1433h0.m3181q()).get(i13);
        Object obj5 = map.get(c1433h1);
        AbstractC6405j.m14275c(obj5);
        C0060v c0060v2 = (C0060v) obj5;
        c0060v2.f122f = C9629d.m18748F(Boolean.TRUE, C9664o0.f39924f);
        c0060v2.f121e = true;
        c0060v2.f120d = true;
        return c1433h1;
    }
}
