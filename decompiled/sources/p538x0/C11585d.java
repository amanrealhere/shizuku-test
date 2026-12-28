package p538x0;

import java.util.Arrays;
import java.util.ListIterator;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import p000a.AbstractC0000a;
import p080d1.C3713s;
import p111e4.C4178d;
import p450t0.C9629d;
import p578y9.AbstractC12613rc;

/* JADX INFO: renamed from: x0.d */
/* JADX INFO: loaded from: classes.dex */
public final class C11585d extends AbstractC11583b {

    /* JADX INFO: renamed from: a */
    public final Object[] f44822a;

    /* JADX INFO: renamed from: b */
    public final Object[] f44823b;

    /* JADX INFO: renamed from: c */
    public final int f44824c;

    /* JADX INFO: renamed from: d */
    public final int f44825d;

    public C11585d(Object[] objArr, Object[] objArr2, int i11, int i12) {
        this.f44822a = objArr;
        this.f44823b = objArr2;
        this.f44824c = i11;
        this.f44825d = i12;
        if (mo13558e() > 32) {
            int length = objArr2.length;
            return;
        }
        C9629d.m18756N("Trie-based persistent vector should have at least 33 elements, got " + mo13558e());
        throw null;
    }

    /* JADX INFO: renamed from: B */
    public static Object[] m20860B(int i11, int i12, Object obj, Object[] objArr) {
        int iM22142a = AbstractC12613rc.m22142a(i12, i11);
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        AbstractC6405j.m14277e(objArrCopyOf, "copyOf(this, newSize)");
        if (i11 == 0) {
            objArrCopyOf[iM22142a] = obj;
            return objArrCopyOf;
        }
        Object obj2 = objArrCopyOf[iM22142a];
        AbstractC6405j.m14276d(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrCopyOf[iM22142a] = m20860B(i11 - 5, i12, obj, (Object[]) obj2);
        return objArrCopyOf;
    }

    /* JADX INFO: renamed from: s */
    public static Object[] m20861s(Object[] objArr, int i11, int i12, Object obj, C4178d c4178d) {
        Object[] objArrCopyOf;
        int iM22142a = AbstractC12613rc.m22142a(i12, i11);
        if (i11 == 0) {
            if (iM22142a == 0) {
                objArrCopyOf = new Object[32];
            } else {
                objArrCopyOf = Arrays.copyOf(objArr, 32);
                AbstractC6405j.m14277e(objArrCopyOf, "copyOf(this, newSize)");
            }
            AbstractC7329l.m15691h(iM22142a + 1, iM22142a, 31, objArr, objArrCopyOf);
            c4178d.f21293b = objArr[31];
            objArrCopyOf[iM22142a] = obj;
            return objArrCopyOf;
        }
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        AbstractC6405j.m14277e(objArrCopyOf2, "copyOf(this, newSize)");
        int i13 = i11 - 5;
        Object obj2 = objArr[iM22142a];
        AbstractC6405j.m14276d(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrCopyOf2[iM22142a] = m20861s((Object[]) obj2, i13, i12, obj, c4178d);
        while (true) {
            iM22142a++;
            if (iM22142a >= 32 || objArrCopyOf2[iM22142a] == null) {
                break;
            }
            Object obj3 = objArr[iM22142a];
            AbstractC6405j.m14276d(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrCopyOf2[iM22142a] = m20861s((Object[]) obj3, i13, 0, c4178d.f21293b, c4178d);
        }
        return objArrCopyOf2;
    }

    /* JADX INFO: renamed from: v */
    public static Object[] m20862v(Object[] objArr, int i11, int i12, C4178d c4178d) {
        Object[] objArrM20862v;
        int iM22142a = AbstractC12613rc.m22142a(i12, i11);
        if (i11 == 5) {
            c4178d.f21293b = objArr[iM22142a];
            objArrM20862v = null;
        } else {
            Object obj = objArr[iM22142a];
            AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrM20862v = m20862v((Object[]) obj, i11 - 5, i12, c4178d);
        }
        if (objArrM20862v == null && iM22142a == 0) {
            return null;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        AbstractC6405j.m14277e(objArrCopyOf, "copyOf(this, newSize)");
        objArrCopyOf[iM22142a] = objArrM20862v;
        return objArrCopyOf;
    }

    /* JADX INFO: renamed from: A */
    public final int m20863A() {
        return (this.f44824c - 1) & (-32);
    }

    @Override // mu.AbstractC7310a
    /* JADX INFO: renamed from: e */
    public final int mo13558e() {
        return this.f44824c;
    }

    @Override // p538x0.AbstractC11583b
    /* JADX INFO: renamed from: f */
    public final AbstractC11583b mo20853f(int i11, Object obj) {
        int i12 = this.f44824c;
        AbstractC0000a.m1b(i11, i12);
        if (i11 == i12) {
            return mo20854h(obj);
        }
        int iM20863A = m20863A();
        Object[] objArr = this.f44822a;
        if (i11 >= iM20863A) {
            return m20864t(i11 - iM20863A, obj, objArr);
        }
        C4178d c4178d = new C4178d(2, null);
        return m20864t(0, c4178d.f21293b, m20861s(objArr, this.f44825d, i11, obj, c4178d));
    }

    @Override // java.util.List
    public final Object get(int i11) {
        Object[] objArr;
        AbstractC0000a.m0a(i11, mo13558e());
        if (m20863A() <= i11) {
            objArr = this.f44823b;
        } else {
            Object[] objArr2 = this.f44822a;
            for (int i12 = this.f44825d; i12 > 0; i12 -= 5) {
                Object[] objArr3 = objArr2[AbstractC12613rc.m22142a(i11, i12)];
                AbstractC6405j.m14276d(objArr3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArr2 = objArr3;
            }
            objArr = objArr2;
        }
        return objArr[i11 & 31];
    }

    @Override // p538x0.AbstractC11583b
    /* JADX INFO: renamed from: h */
    public final AbstractC11583b mo20854h(Object obj) {
        int iM20863A = m20863A();
        int i11 = this.f44824c;
        int i12 = i11 - iM20863A;
        Object[] objArr = this.f44822a;
        Object[] objArr2 = this.f44823b;
        if (i12 >= 32) {
            Object[] objArr3 = new Object[32];
            objArr3[0] = obj;
            return m20865w(objArr, objArr2, objArr3);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
        AbstractC6405j.m14277e(objArrCopyOf, "copyOf(this, newSize)");
        objArrCopyOf[i12] = obj;
        return new C11585d(objArr, objArrCopyOf, i11 + 1, this.f44825d);
    }

    @Override // p538x0.AbstractC11583b
    /* JADX INFO: renamed from: k */
    public final C11586e mo20856k() {
        return new C11586e(this, this.f44822a, this.f44823b, this.f44825d);
    }

    @Override // p538x0.AbstractC11583b
    /* JADX INFO: renamed from: l */
    public final AbstractC11583b mo20857l(C3713s c3713s) {
        C11586e c11586e = new C11586e(this, this.f44822a, this.f44823b, this.f44825d);
        c11586e.m20879J(c3713s);
        return c11586e.m20886h();
    }

    @Override // mu.AbstractC7318e, java.util.List
    public final ListIterator listIterator(int i11) {
        AbstractC0000a.m1b(i11, this.f44824c);
        return new C11587f(i11, this.f44824c, (this.f44825d / 5) + 1, this.f44822a, this.f44823b);
    }

    @Override // p538x0.AbstractC11583b
    /* JADX INFO: renamed from: q */
    public final AbstractC11583b mo20858q(int i11) {
        AbstractC0000a.m0a(i11, this.f44824c);
        int iM20863A = m20863A();
        Object[] objArr = this.f44822a;
        int i12 = this.f44825d;
        return i11 >= iM20863A ? m20868z(objArr, iM20863A, i12, i11 - iM20863A) : m20868z(m20867y(objArr, i12, i11, new C4178d(2, this.f44823b[0])), iM20863A, i12, 0);
    }

    @Override // p538x0.AbstractC11583b
    /* JADX INFO: renamed from: r */
    public final AbstractC11583b mo20859r(int i11, Object obj) {
        int i12 = this.f44824c;
        AbstractC0000a.m0a(i11, i12);
        int iM20863A = m20863A();
        Object[] objArr = this.f44822a;
        Object[] objArr2 = this.f44823b;
        int i13 = this.f44825d;
        if (iM20863A > i11) {
            return new C11585d(m20860B(i13, i11, obj, objArr), objArr2, i12, i13);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
        AbstractC6405j.m14277e(objArrCopyOf, "copyOf(this, newSize)");
        objArrCopyOf[i11 & 31] = obj;
        return new C11585d(objArr, objArrCopyOf, i12, i13);
    }

    /* JADX INFO: renamed from: t */
    public final C11585d m20864t(int i11, Object obj, Object[] objArr) {
        int iM20863A = m20863A();
        int i12 = this.f44824c;
        int i13 = i12 - iM20863A;
        Object[] objArr2 = this.f44823b;
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
        AbstractC6405j.m14277e(objArrCopyOf, "copyOf(this, newSize)");
        if (i13 < 32) {
            AbstractC7329l.m15691h(i11 + 1, i11, i13, objArr2, objArrCopyOf);
            objArrCopyOf[i11] = obj;
            return new C11585d(objArr, objArrCopyOf, i12 + 1, this.f44825d);
        }
        Object obj2 = objArr2[31];
        AbstractC7329l.m15691h(i11 + 1, i11, i13 - 1, objArr2, objArrCopyOf);
        objArrCopyOf[i11] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = obj2;
        return m20865w(objArr, objArrCopyOf, objArr3);
    }

    /* JADX INFO: renamed from: w */
    public final C11585d m20865w(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int i11 = this.f44824c;
        int i12 = i11 >> 5;
        int i13 = this.f44825d;
        if (i12 <= (1 << i13)) {
            return new C11585d(m20866x(i13, objArr, objArr2), objArr3, i11 + 1, i13);
        }
        Object[] objArr4 = new Object[32];
        objArr4[0] = objArr;
        int i14 = i13 + 5;
        return new C11585d(m20866x(i14, objArr4, objArr2), objArr3, i11 + 1, i14);
    }

    /* JADX INFO: renamed from: x */
    public final Object[] m20866x(int i11, Object[] objArr, Object[] objArr2) {
        Object[] objArrCopyOf;
        int iM22142a = AbstractC12613rc.m22142a(mo13558e() - 1, i11);
        if (objArr != null) {
            objArrCopyOf = Arrays.copyOf(objArr, 32);
            AbstractC6405j.m14277e(objArrCopyOf, "copyOf(this, newSize)");
        } else {
            objArrCopyOf = new Object[32];
        }
        if (i11 == 5) {
            objArrCopyOf[iM22142a] = objArr2;
            return objArrCopyOf;
        }
        objArrCopyOf[iM22142a] = m20866x(i11 - 5, (Object[]) objArrCopyOf[iM22142a], objArr2);
        return objArrCopyOf;
    }

    /* JADX INFO: renamed from: y */
    public final Object[] m20867y(Object[] objArr, int i11, int i12, C4178d c4178d) {
        Object[] objArrCopyOf;
        int iM22142a = AbstractC12613rc.m22142a(i12, i11);
        if (i11 == 0) {
            if (iM22142a == 0) {
                objArrCopyOf = new Object[32];
            } else {
                objArrCopyOf = Arrays.copyOf(objArr, 32);
                AbstractC6405j.m14277e(objArrCopyOf, "copyOf(this, newSize)");
            }
            AbstractC7329l.m15691h(iM22142a, iM22142a + 1, 32, objArr, objArrCopyOf);
            objArrCopyOf[31] = c4178d.f21293b;
            c4178d.f21293b = objArr[iM22142a];
            return objArrCopyOf;
        }
        int iM22142a2 = objArr[31] == null ? AbstractC12613rc.m22142a(m20863A() - 1, i11) : 31;
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        AbstractC6405j.m14277e(objArrCopyOf2, "copyOf(this, newSize)");
        int i13 = i11 - 5;
        int i14 = iM22142a + 1;
        if (i14 <= iM22142a2) {
            while (true) {
                Object obj = objArrCopyOf2[iM22142a2];
                AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArrCopyOf2[iM22142a2] = m20867y((Object[]) obj, i13, 0, c4178d);
                if (iM22142a2 == i14) {
                    break;
                }
                iM22142a2--;
            }
        }
        Object obj2 = objArrCopyOf2[iM22142a];
        AbstractC6405j.m14276d(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrCopyOf2[iM22142a] = m20867y((Object[]) obj2, i13, i12, c4178d);
        return objArrCopyOf2;
    }

    /* JADX INFO: renamed from: z */
    public final AbstractC11583b m20868z(Object[] objArr, int i11, int i12, int i13) {
        int i14 = this.f44824c - i11;
        if (i14 != 1) {
            Object[] objArr2 = this.f44823b;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
            AbstractC6405j.m14277e(objArrCopyOf, "copyOf(this, newSize)");
            int i15 = i14 - 1;
            if (i13 < i15) {
                AbstractC7329l.m15691h(i13, i13 + 1, i14, objArr2, objArrCopyOf);
            }
            objArrCopyOf[i15] = null;
            return new C11585d(objArr, objArrCopyOf, (i11 + i14) - 1, i12);
        }
        if (i12 == 0) {
            if (objArr.length == 33) {
                objArr = Arrays.copyOf(objArr, 32);
                AbstractC6405j.m14277e(objArr, "copyOf(this, newSize)");
            }
            return new C11589h(objArr);
        }
        C4178d c4178d = new C4178d(2, null);
        Object[] objArrM20862v = m20862v(objArr, i12, i11 - 1, c4178d);
        AbstractC6405j.m14275c(objArrM20862v);
        Object obj = c4178d.f21293b;
        AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr3 = (Object[]) obj;
        if (objArrM20862v[1] != null) {
            return new C11585d(objArrM20862v, objArr3, i11, i12);
        }
        Object obj2 = objArrM20862v[0];
        AbstractC6405j.m14276d(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        return new C11585d((Object[]) obj2, objArr3, i11, i12 - 5);
    }
}
