package p208i2;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.C7339v;
import p003a2.AbstractC0015b1;
import p023b0.C0960d;
import p042c2.AbstractC1426f;
import p042c2.AbstractC1440j1;
import p042c2.C1433h0;
import p042c2.InterfaceC1447m;
import p135f1.AbstractC4518k;
import p274l1.C6519d;
import p492v0.C10629d;
import p522w9.AbstractC11149ka;

/* JADX INFO: renamed from: i2.m */
/* JADX INFO: loaded from: classes.dex */
public final class C5616m {

    /* JADX INFO: renamed from: a */
    public final AbstractC4518k f25622a;

    /* JADX INFO: renamed from: b */
    public final boolean f25623b;

    /* JADX INFO: renamed from: c */
    public final C1433h0 f25624c;

    /* JADX INFO: renamed from: d */
    public final C5612i f25625d;

    /* JADX INFO: renamed from: e */
    public boolean f25626e;

    /* JADX INFO: renamed from: f */
    public C5616m f25627f;

    /* JADX INFO: renamed from: g */
    public final int f25628g;

    public C5616m(AbstractC4518k abstractC4518k, boolean z9, C1433h0 c1433h0, C5612i c5612i) {
        this.f25622a = abstractC4518k;
        this.f25623b = z9;
        this.f25624c = c1433h0;
        this.f25625d = c5612i;
        this.f25628g = c1433h0.f5750b;
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ List m13124h(C5616m c5616m, int i11) {
        return c5616m.m13131g((i11 & 1) != 0 ? !c5616m.f25623b : false, (i11 & 2) == 0);
    }

    /* JADX INFO: renamed from: a */
    public final C5616m m13125a(C5609f c5609f, Function1 function1) {
        C5612i c5612i = new C5612i();
        c5612i.f25616b = false;
        c5612i.f25617c = false;
        function1.invoke(c5612i);
        C5616m c5616m = new C5616m(new C5615l(function1), false, new C1433h0(this.f25628g + (c5609f != null ? 1000000000 : 2000000000), true), c5612i);
        c5616m.f25626e = true;
        c5616m.f25627f = this;
        return c5616m;
    }

    /* JADX INFO: renamed from: b */
    public final void m13126b(C1433h0 c1433h0, ArrayList arrayList) {
        C10629d c10629dM3186v = c1433h0.m3186v();
        int i11 = c10629dM3186v.f42457c;
        if (i11 > 0) {
            Object[] objArr = c10629dM3186v.f42455a;
            int i12 = 0;
            do {
                C1433h0 c1433h1 = (C1433h0) objArr[i12];
                if (c1433h1.m3150E() && !c1433h1.f5772x2) {
                    if (c1433h1.f5763p2.m365g(8)) {
                        arrayList.add(AbstractC11149ka.m20439a(c1433h1, this.f25623b));
                    } else {
                        m13126b(c1433h1, arrayList);
                    }
                }
                i12++;
            } while (i12 < i11);
        }
    }

    /* JADX INFO: renamed from: c */
    public final AbstractC1440j1 m13127c() {
        if (this.f25626e) {
            C5616m c5616mM13133j = m13133j();
            if (c5616mM13133j != null) {
                return c5616mM13133j.m13127c();
            }
            return null;
        }
        InterfaceC1447m interfaceC1447mM20440b = AbstractC11149ka.m20440b(this.f25624c);
        if (interfaceC1447mM20440b == null) {
            interfaceC1447mM20440b = this.f25622a;
        }
        return AbstractC1426f.m3135t(interfaceC1447mM20440b, 8);
    }

    /* JADX INFO: renamed from: d */
    public final void m13128d(ArrayList arrayList) {
        List listM13138o = m13138o(false);
        int size = listM13138o.size();
        for (int i11 = 0; i11 < size; i11++) {
            C5616m c5616m = (C5616m) listM13138o.get(i11);
            if (c5616m.m13135l()) {
                arrayList.add(c5616m);
            } else if (!c5616m.f25625d.f25617c) {
                c5616m.m13128d(arrayList);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final C6519d m13129e() {
        AbstractC1440j1 abstractC1440j1M13127c = m13127c();
        if (abstractC1440j1M13127c != null) {
            if (!abstractC1440j1M13127c.mo3073B0().f22173Y) {
                abstractC1440j1M13127c = null;
            }
            if (abstractC1440j1M13127c != null) {
                return AbstractC0015b1.m62f(abstractC1440j1M13127c).mo86f(abstractC1440j1M13127c, true);
            }
        }
        return C6519d.f28597e;
    }

    /* JADX INFO: renamed from: f */
    public final C6519d m13130f() {
        AbstractC1440j1 abstractC1440j1M13127c = m13127c();
        if (abstractC1440j1M13127c != null) {
            if (!abstractC1440j1M13127c.mo3073B0().f22173Y) {
                abstractC1440j1M13127c = null;
            }
            if (abstractC1440j1M13127c != null) {
                return AbstractC0015b1.m61e(abstractC1440j1M13127c);
            }
        }
        return C6519d.f28597e;
    }

    /* JADX INFO: renamed from: g */
    public final List m13131g(boolean z9, boolean z11) {
        if (!z9 && this.f25625d.f25617c) {
            return C7339v.f30921a;
        }
        if (!m13135l()) {
            return m13138o(z11);
        }
        ArrayList arrayList = new ArrayList();
        m13128d(arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: i */
    public final C5612i m13132i() {
        boolean zM13135l = m13135l();
        C5612i c5612i = this.f25625d;
        if (!zM13135l) {
            return c5612i;
        }
        C5612i c5612i2 = new C5612i();
        c5612i2.f25616b = c5612i.f25616b;
        c5612i2.f25617c = c5612i.f25617c;
        c5612i2.f25615a.putAll(c5612i.f25615a);
        m13137n(c5612i2);
        return c5612i2;
    }

    /* JADX INFO: renamed from: j */
    public final C5616m m13133j() {
        C1433h0 c1433h0M3184t;
        C5616m c5616m = this.f25627f;
        if (c5616m != null) {
            return c5616m;
        }
        C1433h0 c1433h0 = this.f25624c;
        boolean z9 = this.f25623b;
        if (!z9) {
            c1433h0M3184t = null;
            break;
        }
        c1433h0M3184t = c1433h0.m3184t();
        while (true) {
            if (c1433h0M3184t == null) {
                c1433h0M3184t = null;
                break;
            }
            C5612i c5612iM3180p = c1433h0M3184t.m3180p();
            if (c5612iM3180p != null && c5612iM3180p.f25616b) {
                break;
            }
            c1433h0M3184t = c1433h0M3184t.m3184t();
        }
        if (c1433h0M3184t == null) {
            for (C1433h0 c1433h0M3184t2 = c1433h0.m3184t(); c1433h0M3184t2 != null; c1433h0M3184t2 = c1433h0M3184t2.m3184t()) {
                if (c1433h0M3184t2.f5763p2.m365g(8)) {
                    c1433h0M3184t = c1433h0M3184t2;
                }
            }
            c1433h0M3184t = null;
        }
        if (c1433h0M3184t == null) {
            return null;
        }
        return AbstractC11149ka.m20439a(c1433h0M3184t, z9);
    }

    /* JADX INFO: renamed from: k */
    public final C5612i m13134k() {
        return this.f25625d;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m13135l() {
        return this.f25623b && this.f25625d.f25616b;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: m */
    public final boolean m13136m() {
        if (this.f25626e || !m13124h(this, 4).isEmpty()) {
            return false;
        }
        C1433h0 c1433h0M3184t = this.f25624c.m3184t();
        while (c1433h0M3184t != null) {
            C5612i c5612iM3180p = c1433h0M3184t.m3180p();
            if (c5612iM3180p != null && c5612iM3180p.f25616b) {
                if (c1433h0M3184t == null) {
                    return true;
                }
                return false;
            }
            c1433h0M3184t = c1433h0M3184t.m3184t();
        }
        c1433h0M3184t = null;
        if (c1433h0M3184t == null) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: n */
    public final void m13137n(C5612i c5612i) {
        if (this.f25625d.f25617c) {
            return;
        }
        List listM13138o = m13138o(false);
        int size = listM13138o.size();
        for (int i11 = 0; i11 < size; i11++) {
            C5616m c5616m = (C5616m) listM13138o.get(i11);
            if (!c5616m.m13135l()) {
                C5612i c5612i2 = c5616m.f25625d;
                LinkedHashMap linkedHashMap = c5612i.f25615a;
                for (Map.Entry entry : c5612i2.f25615a.entrySet()) {
                    C5622s c5622s = (C5622s) entry.getKey();
                    Object value = entry.getValue();
                    Object obj = linkedHashMap.get(c5622s);
                    AbstractC6405j.m14276d(c5622s, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsPropertyKey<kotlin.Any?>");
                    Object objInvoke = c5622s.f25677b.invoke(obj, value);
                    if (objInvoke != null) {
                        linkedHashMap.put(c5622s, objInvoke);
                    }
                }
                c5616m.m13137n(c5612i);
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final List m13138o(boolean z9) {
        if (this.f25626e) {
            return C7339v.f30921a;
        }
        ArrayList arrayList = new ArrayList();
        m13126b(this.f25624c, arrayList);
        if (z9) {
            C5612i c5612i = this.f25625d;
            LinkedHashMap linkedHashMap = c5612i.f25615a;
            Object obj = linkedHashMap.get(C5619p.f25665r);
            if (obj == null) {
                obj = null;
            }
            C5609f c5609f = (C5609f) obj;
            if (c5609f != null && c5612i.f25616b && !arrayList.isEmpty()) {
                arrayList.add(m13125a(c5609f, new C0960d(25, c5609f)));
            }
            C5622s c5622s = C5619p.f25648a;
            if (linkedHashMap.containsKey(c5622s) && !arrayList.isEmpty() && c5612i.f25616b) {
                Object obj2 = linkedHashMap.get(c5622s);
                if (obj2 == null) {
                    obj2 = null;
                }
                List list = (List) obj2;
                String str = list != null ? (String) AbstractC7332o.m15722J(list) : null;
                if (str != null) {
                    arrayList.add(0, m13125a(null, new C5614k(str, 0)));
                }
            }
        }
        return arrayList;
    }
}
