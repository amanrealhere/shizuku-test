package p538x0;

import bv.InterfaceC1206b;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7322g;
import mu.AbstractC7329l;
import p000a.AbstractC0000a;
import p002a1.C0007b;
import p080d1.C3713s;
import p083d4.C3905q0;
import p111e4.C4178d;
import p450t0.C9629d;
import p578y9.AbstractC12613rc;

/* JADX INFO: renamed from: x0.e */
/* JADX INFO: loaded from: classes.dex */
public final class C11586e extends AbstractC7322g implements Collection, InterfaceC1206b {

    /* JADX INFO: renamed from: H */
    public int f44826H;

    /* JADX INFO: renamed from: a */
    public AbstractC11583b f44827a;

    /* JADX INFO: renamed from: b */
    public Object[] f44828b;

    /* JADX INFO: renamed from: c */
    public Object[] f44829c;

    /* JADX INFO: renamed from: d */
    public int f44830d;

    /* JADX INFO: renamed from: e */
    public C0007b f44831e = new C0007b();

    /* JADX INFO: renamed from: f */
    public Object[] f44832f;

    /* JADX INFO: renamed from: s */
    public Object[] f44833s;

    public C11586e(AbstractC11583b abstractC11583b, Object[] objArr, Object[] objArr2, int i11) {
        this.f44827a = abstractC11583b;
        this.f44828b = objArr;
        this.f44829c = objArr2;
        this.f44830d = i11;
        this.f44832f = objArr;
        this.f44833s = objArr2;
        this.f44826H = abstractC11583b.mo13558e();
    }

    /* JADX INFO: renamed from: j */
    public static void m20869j(Object[] objArr, int i11, Iterator it) {
        while (i11 < 32 && it.hasNext()) {
            objArr[i11] = it.next();
            i11++;
        }
    }

    /* JADX INFO: renamed from: A */
    public final Object[] m20870A(Object[] objArr, int i11, int i12, C4178d c4178d) {
        Object[] objArrM20870A;
        int iM22142a = AbstractC12613rc.m22142a(i12 - 1, i11);
        if (i11 == 5) {
            c4178d.f21293b = objArr[iM22142a];
            objArrM20870A = null;
        } else {
            Object obj = objArr[iM22142a];
            AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrM20870A = m20870A((Object[]) obj, i11 - 5, i12, c4178d);
        }
        if (objArrM20870A == null && iM22142a == 0) {
            return null;
        }
        Object[] objArrM20893v = m20893v(objArr);
        objArrM20893v[iM22142a] = objArrM20870A;
        return objArrM20893v;
    }

    /* JADX INFO: renamed from: B */
    public final void m20871B(int i11, int i12, Object[] objArr) {
        if (i12 == 0) {
            this.f44832f = null;
            if (objArr == null) {
                objArr = new Object[0];
            }
            this.f44833s = objArr;
            this.f44826H = i11;
            this.f44830d = i12;
            return;
        }
        C4178d c4178d = new C4178d(2, null);
        AbstractC6405j.m14275c(objArr);
        Object[] objArrM20870A = m20870A(objArr, i12, i11, c4178d);
        AbstractC6405j.m14275c(objArrM20870A);
        Object obj = c4178d.f21293b;
        AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        this.f44833s = (Object[]) obj;
        this.f44826H = i11;
        if (objArrM20870A[1] == null) {
            this.f44832f = (Object[]) objArrM20870A[0];
            this.f44830d = i12 - 5;
        } else {
            this.f44832f = objArrM20870A;
            this.f44830d = i12;
        }
    }

    /* JADX INFO: renamed from: C */
    public final Object[] m20872C(Object[] objArr, int i11, int i12, Iterator it) {
        if (!it.hasNext()) {
            C9629d.m18756N("invalid buffersIterator");
            throw null;
        }
        if (!(i12 >= 0)) {
            C9629d.m18756N("negative shift");
            throw null;
        }
        if (i12 == 0) {
            return (Object[]) it.next();
        }
        Object[] objArrM20893v = m20893v(objArr);
        int iM22142a = AbstractC12613rc.m22142a(i11, i12);
        int i13 = i12 - 5;
        objArrM20893v[iM22142a] = m20872C((Object[]) objArrM20893v[iM22142a], i11, i13, it);
        while (true) {
            iM22142a++;
            if (iM22142a >= 32 || !it.hasNext()) {
                break;
            }
            objArrM20893v[iM22142a] = m20872C((Object[]) objArrM20893v[iM22142a], 0, i13, it);
        }
        return objArrM20893v;
    }

    /* JADX INFO: renamed from: D */
    public final Object[] m20873D(Object[] objArr, int i11, Object[][] objArr2) {
        C3905q0 c3905q0M14280h = AbstractC6405j.m14280h(objArr2);
        int i12 = i11 >> 5;
        int i13 = this.f44830d;
        Object[] objArrM20872C = i12 < (1 << i13) ? m20872C(objArr, i11, i13, c3905q0M14280h) : m20893v(objArr);
        while (c3905q0M14280h.hasNext()) {
            this.f44830d += 5;
            objArrM20872C = m20896y(objArrM20872C);
            int i14 = this.f44830d;
            m20872C(objArrM20872C, 1 << i14, i14, c3905q0M14280h);
        }
        return objArrM20872C;
    }

    /* JADX INFO: renamed from: E */
    public final void m20874E(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int i11 = this.f44826H;
        int i12 = i11 >> 5;
        int i13 = this.f44830d;
        if (i12 > (1 << i13)) {
            this.f44832f = m20875F(this.f44830d + 5, m20896y(objArr), objArr2);
            this.f44833s = objArr3;
            this.f44830d += 5;
            this.f44826H++;
            return;
        }
        if (objArr == null) {
            this.f44832f = objArr2;
            this.f44833s = objArr3;
            this.f44826H = i11 + 1;
        } else {
            this.f44832f = m20875F(i13, objArr, objArr2);
            this.f44833s = objArr3;
            this.f44826H++;
        }
    }

    /* JADX INFO: renamed from: F */
    public final Object[] m20875F(int i11, Object[] objArr, Object[] objArr2) {
        int iM22142a = AbstractC12613rc.m22142a(mo15650e() - 1, i11);
        Object[] objArrM20893v = m20893v(objArr);
        if (i11 == 5) {
            objArrM20893v[iM22142a] = objArr2;
            return objArrM20893v;
        }
        objArrM20893v[iM22142a] = m20875F(i11 - 5, (Object[]) objArrM20893v[iM22142a], objArr2);
        return objArrM20893v;
    }

    /* JADX INFO: renamed from: G */
    public final int m20876G(Function1 function1, Object[] objArr, int i11, int i12, C4178d c4178d, ArrayList arrayList, ArrayList arrayList2) {
        if (m20891s(objArr)) {
            arrayList.add(objArr);
        }
        Object obj = c4178d.f21293b;
        AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr2 = (Object[]) obj;
        Object[] objArrM20895x = objArr2;
        for (int i13 = 0; i13 < i11; i13++) {
            Object obj2 = objArr[i13];
            if (!((Boolean) function1.invoke(obj2)).booleanValue()) {
                if (i12 == 32) {
                    objArrM20895x = !arrayList.isEmpty() ? (Object[]) arrayList.remove(arrayList.size() - 1) : m20895x();
                    i12 = 0;
                }
                objArrM20895x[i12] = obj2;
                i12++;
            }
        }
        c4178d.f21293b = objArrM20895x;
        if (objArr2 != objArrM20895x) {
            arrayList2.add(objArr2);
        }
        return i12;
    }

    /* JADX INFO: renamed from: H */
    public final int m20877H(Function1 function1, Object[] objArr, int i11, C4178d c4178d) {
        Object[] objArrM20893v = objArr;
        int i12 = i11;
        boolean z9 = false;
        for (int i13 = 0; i13 < i11; i13++) {
            Object obj = objArr[i13];
            if (((Boolean) function1.invoke(obj)).booleanValue()) {
                if (!z9) {
                    objArrM20893v = m20893v(objArr);
                    z9 = true;
                    i12 = i13;
                }
            } else if (z9) {
                objArrM20893v[i12] = obj;
                i12++;
            }
        }
        c4178d.f21293b = objArrM20893v;
        return i12;
    }

    /* JADX INFO: renamed from: I */
    public final int m20878I(Function1 function1, int i11, C4178d c4178d) {
        int iM20877H = m20877H(function1, this.f44833s, i11, c4178d);
        if (iM20877H == i11) {
            return i11;
        }
        Object obj = c4178d.f21293b;
        AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr = (Object[]) obj;
        Arrays.fill(objArr, iM20877H, i11, (Object) null);
        this.f44833s = objArr;
        this.f44826H -= i11 - iM20877H;
        return iM20877H;
    }

    /* JADX INFO: renamed from: J */
    public final boolean m20879J(Function1 function1) {
        Object[] objArrM20872C;
        int i11;
        Function1 function2 = function1;
        int iM20885P = m20885P();
        Object[] objArrM20897z = null;
        C4178d c4178d = new C4178d(2, null);
        boolean z9 = false;
        if (this.f44832f != null) {
            AbstractC11582a abstractC11582aM20892t = m20892t(0);
            int iM20877H = 32;
            while (iM20877H == 32 && abstractC11582aM20892t.hasNext()) {
                iM20877H = m20877H(function2, (Object[]) abstractC11582aM20892t.next(), 32, c4178d);
            }
            if (iM20877H == 32) {
                int iM20878I = m20878I(function2, iM20885P, c4178d);
                if (iM20878I == 0) {
                    m20871B(this.f44826H, this.f44830d, this.f44832f);
                }
                if (iM20878I != iM20885P) {
                }
            } else {
                int i12 = (abstractC11582aM20892t.f44818a - 1) << 5;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                int iM20876G = iM20877H;
                while (abstractC11582aM20892t.hasNext()) {
                    iM20876G = m20876G(function2, (Object[]) abstractC11582aM20892t.next(), 32, iM20876G, c4178d, arrayList2, arrayList);
                    function2 = function1;
                }
                int iM20876G2 = m20876G(function1, this.f44833s, iM20885P, iM20876G, c4178d, arrayList2, arrayList);
                Object obj = c4178d.f21293b;
                AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                Object[] objArr = (Object[]) obj;
                Arrays.fill(objArr, iM20876G2, 32, (Object) null);
                if (arrayList.isEmpty()) {
                    objArrM20872C = this.f44832f;
                    AbstractC6405j.m14275c(objArrM20872C);
                } else {
                    objArrM20872C = m20872C(this.f44832f, i12, this.f44830d, arrayList.iterator());
                }
                int size = i12 + (arrayList.size() << 5);
                if ((size & 31) != 0) {
                    C9629d.m18756N("invalid size");
                    throw null;
                }
                if (size == 0) {
                    this.f44830d = 0;
                } else {
                    int i13 = size - 1;
                    while (true) {
                        i11 = this.f44830d;
                        if ((i13 >> i11) != 0) {
                            break;
                        }
                        this.f44830d = i11 - 5;
                        Object[] objArr2 = objArrM20872C[0];
                        AbstractC6405j.m14276d(objArr2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                        objArrM20872C = objArr2;
                    }
                    objArrM20897z = m20897z(i13, i11, objArrM20872C);
                }
                this.f44832f = objArrM20897z;
                this.f44833s = objArr;
                this.f44826H = size + iM20876G2;
            }
            z9 = true;
        } else if (m20878I(function2, iM20885P, c4178d) != iM20885P) {
            z9 = true;
        }
        if (z9) {
            ((AbstractList) this).modCount++;
        }
        return z9;
    }

    /* JADX INFO: renamed from: K */
    public final Object[] m20880K(Object[] objArr, int i11, int i12, C4178d c4178d) {
        int iM22142a = AbstractC12613rc.m22142a(i12, i11);
        if (i11 == 0) {
            Object obj = objArr[iM22142a];
            Object[] objArrM20893v = m20893v(objArr);
            AbstractC7329l.m15691h(iM22142a, iM22142a + 1, 32, objArr, objArrM20893v);
            objArrM20893v[31] = c4178d.f21293b;
            c4178d.f21293b = obj;
            return objArrM20893v;
        }
        int iM22142a2 = objArr[31] == null ? AbstractC12613rc.m22142a(m20882M() - 1, i11) : 31;
        Object[] objArrM20893v2 = m20893v(objArr);
        int i13 = i11 - 5;
        int i14 = iM22142a + 1;
        if (i14 <= iM22142a2) {
            while (true) {
                Object obj2 = objArrM20893v2[iM22142a2];
                AbstractC6405j.m14276d(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArrM20893v2[iM22142a2] = m20880K((Object[]) obj2, i13, 0, c4178d);
                if (iM22142a2 == i14) {
                    break;
                }
                iM22142a2--;
            }
        }
        Object obj3 = objArrM20893v2[iM22142a];
        AbstractC6405j.m14276d(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrM20893v2[iM22142a] = m20880K((Object[]) obj3, i13, i12, c4178d);
        return objArrM20893v2;
    }

    /* JADX INFO: renamed from: L */
    public final Object m20881L(Object[] objArr, int i11, int i12, int i13) {
        int i14 = this.f44826H - i11;
        if (i14 == 1) {
            Object obj = this.f44833s[0];
            m20871B(i11, i12, objArr);
            return obj;
        }
        Object[] objArr2 = this.f44833s;
        Object obj2 = objArr2[i13];
        Object[] objArrM20893v = m20893v(objArr2);
        AbstractC7329l.m15691h(i13, i13 + 1, i14, objArr2, objArrM20893v);
        objArrM20893v[i14 - 1] = null;
        this.f44832f = objArr;
        this.f44833s = objArrM20893v;
        this.f44826H = (i11 + i14) - 1;
        this.f44830d = i12;
        return obj2;
    }

    /* JADX INFO: renamed from: M */
    public final int m20882M() {
        int i11 = this.f44826H;
        if (i11 <= 32) {
            return 0;
        }
        return (i11 - 1) & (-32);
    }

    /* JADX INFO: renamed from: N */
    public final Object[] m20883N(Object[] objArr, int i11, int i12, Object obj, C4178d c4178d) {
        int iM22142a = AbstractC12613rc.m22142a(i12, i11);
        Object[] objArrM20893v = m20893v(objArr);
        if (i11 != 0) {
            Object obj2 = objArrM20893v[iM22142a];
            AbstractC6405j.m14276d(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrM20893v[iM22142a] = m20883N((Object[]) obj2, i11 - 5, i12, obj, c4178d);
            return objArrM20893v;
        }
        if (objArrM20893v != objArr) {
            ((AbstractList) this).modCount++;
        }
        c4178d.f21293b = objArrM20893v[iM22142a];
        objArrM20893v[iM22142a] = obj;
        return objArrM20893v;
    }

    /* JADX INFO: renamed from: O */
    public final void m20884O(Collection collection, int i11, Object[] objArr, int i12, Object[][] objArr2, int i13, Object[] objArr3) {
        Object[] objArrM20895x;
        if (i13 < 1) {
            C9629d.m18756N("requires at least one nullBuffer");
            throw null;
        }
        Object[] objArrM20893v = m20893v(objArr);
        objArr2[0] = objArrM20893v;
        int i14 = i11 & 31;
        int size = ((collection.size() + i11) - 1) & 31;
        int i15 = (i12 - i14) + size;
        if (i15 < 32) {
            AbstractC7329l.m15691h(size + 1, i14, i12, objArrM20893v, objArr3);
        } else {
            int i16 = i15 - 31;
            if (i13 == 1) {
                objArrM20895x = objArrM20893v;
            } else {
                objArrM20895x = m20895x();
                i13--;
                objArr2[i13] = objArrM20895x;
            }
            int i17 = i12 - i16;
            AbstractC7329l.m15691h(0, i17, i12, objArrM20893v, objArr3);
            AbstractC7329l.m15691h(size + 1, i14, i17, objArrM20893v, objArrM20895x);
            objArr3 = objArrM20895x;
        }
        Iterator it = collection.iterator();
        m20869j(objArrM20893v, i14, it);
        for (int i18 = 1; i18 < i13; i18++) {
            Object[] objArrM20895x2 = m20895x();
            m20869j(objArrM20895x2, 0, it);
            objArr2[i18] = objArrM20895x2;
        }
        m20869j(objArr3, 0, it);
    }

    /* JADX INFO: renamed from: P */
    public final int m20885P() {
        int i11 = this.f44826H;
        return i11 <= 32 ? i11 : i11 - ((i11 - 1) & (-32));
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i11, Object obj) {
        AbstractC0000a.m1b(i11, mo15650e());
        if (i11 == mo15650e()) {
            add(obj);
            return;
        }
        ((AbstractList) this).modCount++;
        int iM20882M = m20882M();
        if (i11 >= iM20882M) {
            m20890r(i11 - iM20882M, obj, this.f44832f);
            return;
        }
        C4178d c4178d = new C4178d(2, null);
        Object[] objArr = this.f44832f;
        AbstractC6405j.m14275c(objArr);
        m20890r(0, c4178d.f21293b, m20889q(objArr, this.f44830d, i11, obj, c4178d));
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i11, Collection collection) {
        Collection collection2;
        Object[] objArrM20895x;
        AbstractC0000a.m1b(i11, this.f44826H);
        if (i11 == this.f44826H) {
            return addAll(collection);
        }
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int i12 = (i11 >> 5) << 5;
        int size = ((collection.size() + (this.f44826H - i12)) - 1) / 32;
        if (size == 0) {
            int i13 = i11 & 31;
            int size2 = ((collection.size() + i11) - 1) & 31;
            Object[] objArr = this.f44833s;
            Object[] objArrM20893v = m20893v(objArr);
            AbstractC7329l.m15691h(size2 + 1, i13, m20885P(), objArr, objArrM20893v);
            m20869j(objArrM20893v, i13, collection.iterator());
            this.f44833s = objArrM20893v;
            this.f44826H = collection.size() + this.f44826H;
            return true;
        }
        Object[][] objArr2 = new Object[size][];
        int iM20885P = m20885P();
        int size3 = collection.size() + this.f44826H;
        if (size3 > 32) {
            size3 -= (size3 - 1) & (-32);
        }
        if (i11 >= m20882M()) {
            objArrM20895x = m20895x();
            collection2 = collection;
            m20884O(collection2, i11, this.f44833s, iM20885P, objArr2, size, objArrM20895x);
            objArr2 = objArr2;
        } else {
            collection2 = collection;
            if (size3 > iM20885P) {
                int i14 = size3 - iM20885P;
                Object[] objArrM20894w = m20894w(i14, this.f44833s);
                m20888l(collection2, i11, i14, objArr2, size, objArrM20894w);
                objArr2 = objArr2;
                objArrM20895x = objArrM20894w;
            } else {
                Object[] objArr3 = this.f44833s;
                objArrM20895x = m20895x();
                int i15 = iM20885P - size3;
                AbstractC7329l.m15691h(0, i15, iM20885P, objArr3, objArrM20895x);
                int i16 = 32 - i15;
                Object[] objArrM20894w2 = m20894w(i16, this.f44833s);
                int i17 = size - 1;
                objArr2[i17] = objArrM20894w2;
                m20888l(collection2, i11, i16, objArr2, i17, objArrM20894w2);
                collection2 = collection2;
            }
        }
        this.f44832f = m20873D(this.f44832f, i12, objArr2);
        this.f44833s = objArrM20895x;
        this.f44826H = collection2.size() + this.f44826H;
        return true;
    }

    @Override // mu.AbstractC7322g
    /* JADX INFO: renamed from: e */
    public final int mo15650e() {
        return this.f44826H;
    }

    @Override // mu.AbstractC7322g
    /* JADX INFO: renamed from: f */
    public final Object mo15651f(int i11) {
        AbstractC0000a.m0a(i11, mo15650e());
        ((AbstractList) this).modCount++;
        int iM20882M = m20882M();
        if (i11 >= iM20882M) {
            return m20881L(this.f44832f, iM20882M, this.f44830d, i11 - iM20882M);
        }
        C4178d c4178d = new C4178d(2, this.f44833s[0]);
        Object[] objArr = this.f44832f;
        AbstractC6405j.m14275c(objArr);
        m20881L(m20880K(objArr, this.f44830d, i11, c4178d), iM20882M, this.f44830d, 0);
        return c4178d.f21293b;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i11) {
        Object[] objArr;
        AbstractC0000a.m0a(i11, mo15650e());
        if (m20882M() <= i11) {
            objArr = this.f44833s;
        } else {
            Object[] objArr2 = this.f44832f;
            AbstractC6405j.m14275c(objArr2);
            for (int i12 = this.f44830d; i12 > 0; i12 -= 5) {
                Object[] objArr3 = objArr2[AbstractC12613rc.m22142a(i11, i12)];
                AbstractC6405j.m14276d(objArr3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArr2 = objArr3;
            }
            objArr = objArr2;
        }
        return objArr[i11 & 31];
    }

    /* JADX INFO: renamed from: h */
    public final AbstractC11583b m20886h() {
        AbstractC11583b c11585d;
        Object[] objArr = this.f44832f;
        if (objArr == this.f44828b && this.f44833s == this.f44829c) {
            c11585d = this.f44827a;
        } else {
            this.f44831e = new C0007b();
            this.f44828b = objArr;
            Object[] objArr2 = this.f44833s;
            this.f44829c = objArr2;
            if (objArr != null) {
                c11585d = new C11585d(objArr, objArr2, this.f44826H, this.f44830d);
            } else if (objArr2.length == 0) {
                c11585d = C11589h.f44840b;
            } else {
                Object[] objArrCopyOf = Arrays.copyOf(objArr2, this.f44826H);
                AbstractC6405j.m14277e(objArrCopyOf, "copyOf(this, newSize)");
                c11585d = new C11589h(objArrCopyOf);
            }
        }
        this.f44827a = c11585d;
        return c11585d;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    /* JADX INFO: renamed from: k */
    public final int m20887k() {
        return ((AbstractList) this).modCount;
    }

    /* JADX INFO: renamed from: l */
    public final void m20888l(Collection collection, int i11, int i12, Object[][] objArr, int i13, Object[] objArr2) {
        if (this.f44832f == null) {
            throw new IllegalStateException("root is null");
        }
        int i14 = i11 >> 5;
        AbstractC11582a abstractC11582aM20892t = m20892t(m20882M() >> 5);
        int i15 = i13;
        Object[] objArrM20894w = objArr2;
        while (abstractC11582aM20892t.f44818a - 1 != i14) {
            Object[] objArr3 = (Object[]) abstractC11582aM20892t.previous();
            AbstractC7329l.m15691h(0, 32 - i12, 32, objArr3, objArrM20894w);
            objArrM20894w = m20894w(i12, objArr3);
            i15--;
            objArr[i15] = objArrM20894w;
        }
        Object[] objArr4 = (Object[]) abstractC11582aM20892t.previous();
        int iM20882M = i13 - (((m20882M() >> 5) - 1) - i14);
        if (iM20882M < i13) {
            objArr2 = objArr[iM20882M];
            AbstractC6405j.m14275c(objArr2);
        }
        m20884O(collection, i11, objArr4, 32, objArr, iM20882M, objArr2);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i11) {
        AbstractC0000a.m1b(i11, this.f44826H);
        return new C11588g(this, i11);
    }

    /* JADX INFO: renamed from: q */
    public final Object[] m20889q(Object[] objArr, int i11, int i12, Object obj, C4178d c4178d) {
        Object obj2;
        int iM22142a = AbstractC12613rc.m22142a(i12, i11);
        if (i11 == 0) {
            c4178d.f21293b = objArr[31];
            Object[] objArrM20893v = m20893v(objArr);
            AbstractC7329l.m15691h(iM22142a + 1, iM22142a, 31, objArr, objArrM20893v);
            objArrM20893v[iM22142a] = obj;
            return objArrM20893v;
        }
        Object[] objArrM20893v2 = m20893v(objArr);
        int i13 = i11 - 5;
        Object obj3 = objArrM20893v2[iM22142a];
        AbstractC6405j.m14276d(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrM20893v2[iM22142a] = m20889q((Object[]) obj3, i13, i12, obj, c4178d);
        while (true) {
            iM22142a++;
            if (iM22142a >= 32 || (obj2 = objArrM20893v2[iM22142a]) == null) {
                break;
            }
            objArrM20893v2[iM22142a] = m20889q((Object[]) obj2, i13, 0, c4178d.f21293b, c4178d);
        }
        return objArrM20893v2;
    }

    /* JADX INFO: renamed from: r */
    public final void m20890r(int i11, Object obj, Object[] objArr) {
        int iM20885P = m20885P();
        Object[] objArrM20893v = m20893v(this.f44833s);
        if (iM20885P >= 32) {
            Object[] objArr2 = this.f44833s;
            Object obj2 = objArr2[31];
            AbstractC7329l.m15691h(i11 + 1, i11, 31, objArr2, objArrM20893v);
            objArrM20893v[i11] = obj;
            m20874E(objArr, objArrM20893v, m20896y(obj2));
            return;
        }
        AbstractC7329l.m15691h(i11 + 1, i11, iM20885P, this.f44833s, objArrM20893v);
        objArrM20893v[i11] = obj;
        this.f44832f = objArr;
        this.f44833s = objArrM20893v;
        this.f44826H++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        return m20879J(new C3713s(2, collection));
    }

    /* JADX INFO: renamed from: s */
    public final boolean m20891s(Object[] objArr) {
        return objArr.length == 33 && objArr[32] == this.f44831e;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i11, Object obj) {
        AbstractC0000a.m0a(i11, mo15650e());
        if (m20882M() > i11) {
            C4178d c4178d = new C4178d(2, null);
            Object[] objArr = this.f44832f;
            AbstractC6405j.m14275c(objArr);
            this.f44832f = m20883N(objArr, this.f44830d, i11, obj, c4178d);
            return c4178d.f21293b;
        }
        Object[] objArrM20893v = m20893v(this.f44833s);
        if (objArrM20893v != this.f44833s) {
            ((AbstractList) this).modCount++;
        }
        int i12 = i11 & 31;
        Object obj2 = objArrM20893v[i12];
        objArrM20893v[i12] = obj;
        this.f44833s = objArrM20893v;
        return obj2;
    }

    /* JADX INFO: renamed from: t */
    public final AbstractC11582a m20892t(int i11) {
        Object[] objArr = this.f44832f;
        if (objArr == null) {
            throw new IllegalStateException("Invalid root");
        }
        int iM20882M = m20882M() >> 5;
        AbstractC0000a.m1b(i11, iM20882M);
        int i12 = this.f44830d;
        return i12 == 0 ? new C11584c(i11, objArr) : new C11590i(objArr, i11, iM20882M, i12 / 5);
    }

    /* JADX INFO: renamed from: v */
    public final Object[] m20893v(Object[] objArr) {
        if (objArr == null) {
            return m20895x();
        }
        if (m20891s(objArr)) {
            return objArr;
        }
        Object[] objArrM20895x = m20895x();
        int length = objArr.length;
        if (length > 32) {
            length = 32;
        }
        AbstractC7329l.m15695l(0, length, 6, objArr, objArrM20895x);
        return objArrM20895x;
    }

    /* JADX INFO: renamed from: w */
    public final Object[] m20894w(int i11, Object[] objArr) {
        if (m20891s(objArr)) {
            AbstractC7329l.m15691h(i11, 0, 32 - i11, objArr, objArr);
            return objArr;
        }
        Object[] objArrM20895x = m20895x();
        AbstractC7329l.m15691h(i11, 0, 32 - i11, objArr, objArrM20895x);
        return objArrM20895x;
    }

    /* JADX INFO: renamed from: x */
    public final Object[] m20895x() {
        Object[] objArr = new Object[33];
        objArr[32] = this.f44831e;
        return objArr;
    }

    /* JADX INFO: renamed from: y */
    public final Object[] m20896y(Object obj) {
        Object[] objArr = new Object[33];
        objArr[0] = obj;
        objArr[32] = this.f44831e;
        return objArr;
    }

    /* JADX INFO: renamed from: z */
    public final Object[] m20897z(int i11, int i12, Object[] objArr) {
        if (i12 < 0) {
            C9629d.m18756N("shift should be positive");
            throw null;
        }
        if (i12 == 0) {
            return objArr;
        }
        int iM22142a = AbstractC12613rc.m22142a(i11, i12);
        Object obj = objArr[iM22142a];
        AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object objM20897z = m20897z(i11, i12 - 5, (Object[]) obj);
        if (iM22142a < 31) {
            int i13 = iM22142a + 1;
            if (objArr[i13] != null) {
                if (m20891s(objArr)) {
                    Arrays.fill(objArr, i13, 32, (Object) null);
                }
                Object[] objArrM20895x = m20895x();
                AbstractC7329l.m15691h(0, 0, i13, objArr, objArrM20895x);
                objArr = objArrM20895x;
            }
        }
        if (objM20897z == objArr[iM22142a]) {
            return objArr;
        }
        Object[] objArrM20893v = m20893v(objArr);
        objArrM20893v[iM22142a] = objM20897z;
        return objArrM20893v;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        ((AbstractList) this).modCount++;
        int iM20885P = m20885P();
        if (iM20885P < 32) {
            Object[] objArrM20893v = m20893v(this.f44833s);
            objArrM20893v[iM20885P] = obj;
            this.f44833s = objArrM20893v;
            this.f44826H = mo15650e() + 1;
        } else {
            m20874E(this.f44832f, this.f44833s, m20896y(obj));
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int iM20885P = m20885P();
        Iterator it = collection.iterator();
        if (32 - iM20885P >= collection.size()) {
            Object[] objArrM20893v = m20893v(this.f44833s);
            m20869j(objArrM20893v, iM20885P, it);
            this.f44833s = objArrM20893v;
            this.f44826H = collection.size() + this.f44826H;
            return true;
        }
        int size = ((collection.size() + iM20885P) - 1) / 32;
        Object[][] objArr = new Object[size][];
        Object[] objArrM20893v2 = m20893v(this.f44833s);
        m20869j(objArrM20893v2, iM20885P, it);
        objArr[0] = objArrM20893v2;
        for (int i11 = 1; i11 < size; i11++) {
            Object[] objArrM20895x = m20895x();
            m20869j(objArrM20895x, 0, it);
            objArr[i11] = objArrM20895x;
        }
        this.f44832f = m20873D(this.f44832f, m20882M(), objArr);
        Object[] objArrM20895x2 = m20895x();
        m20869j(objArrM20895x2, 0, it);
        this.f44833s = objArrM20895x2;
        this.f44826H = collection.size() + this.f44826H;
        return true;
    }
}
