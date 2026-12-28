package p570y0;

import java.util.Arrays;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import p002a1.C0006a;
import p002a1.C0007b;
import p005a4.C0099k;
import p024b1.C0974d;
import p200hv.C5477f;
import p450t0.C9629d;
import p522w9.AbstractC11346v1;
import p578y9.AbstractC12578pd;

/* JADX INFO: renamed from: y0.k */
/* JADX INFO: loaded from: classes.dex */
public final class C12198k {

    /* JADX INFO: renamed from: e */
    public static final C12198k f46177e = new C12198k(0, 0, new Object[0], null);

    /* JADX INFO: renamed from: a */
    public int f46178a;

    /* JADX INFO: renamed from: b */
    public int f46179b;

    /* JADX INFO: renamed from: c */
    public final C0007b f46180c;

    /* JADX INFO: renamed from: d */
    public Object[] f46181d;

    public C12198k(int i11, int i12, Object[] objArr, C0007b c0007b) {
        this.f46178a = i11;
        this.f46179b = i12;
        this.f46180c = c0007b;
        this.f46181d = objArr;
    }

    /* JADX INFO: renamed from: j */
    public static C12198k m21710j(int i11, Object obj, Object obj2, int i12, Object obj3, Object obj4, int i13, C0007b c0007b) {
        if (i13 > 30) {
            return new C12198k(0, 0, new Object[]{obj, obj2, obj3, obj4}, c0007b);
        }
        int iM22101d = AbstractC12578pd.m22101d(i11, i13);
        int iM22101d2 = AbstractC12578pd.m22101d(i12, i13);
        if (iM22101d != iM22101d2) {
            return new C12198k((1 << iM22101d) | (1 << iM22101d2), 0, iM22101d < iM22101d2 ? new Object[]{obj, obj2, obj3, obj4} : new Object[]{obj3, obj4, obj, obj2}, c0007b);
        }
        return new C12198k(0, 1 << iM22101d, new Object[]{m21710j(i11, obj, obj2, i12, obj3, obj4, i13 + 5, c0007b)}, c0007b);
    }

    /* JADX INFO: renamed from: a */
    public final Object[] m21711a(int i11, int i12, int i13, Object obj, Object obj2, int i14, C0007b c0007b) {
        Object obj3 = this.f46181d[i11];
        C12198k c12198kM21710j = m21710j(obj3 != null ? obj3.hashCode() : 0, obj3, m21733x(i11), i13, obj, obj2, i14 + 5, c0007b);
        int iM21729t = m21729t(i12);
        int i15 = iM21729t + 1;
        Object[] objArr = this.f46181d;
        Object[] objArr2 = new Object[objArr.length - 1];
        AbstractC7329l.m15695l(0, i11, 6, objArr, objArr2);
        AbstractC7329l.m15691h(i11, i11 + 2, i15, objArr, objArr2);
        objArr2[iM21729t - 1] = c12198kM21710j;
        AbstractC7329l.m15691h(iM21729t, i15, objArr.length, objArr, objArr2);
        return objArr2;
    }

    /* JADX INFO: renamed from: b */
    public final int m21712b() {
        if (this.f46179b == 0) {
            return this.f46181d.length / 2;
        }
        int iBitCount = Integer.bitCount(this.f46178a);
        int length = this.f46181d.length;
        for (int i11 = iBitCount * 2; i11 < length; i11++) {
            iBitCount += m21728s(i11).m21712b();
        }
        return iBitCount;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m21713c(Object obj) {
        C5477f c5477fM20599f = AbstractC11346v1.m20599f(AbstractC11346v1.m20600g(0, this.f46181d.length), 2);
        int i11 = c5477fM20599f.f25222a;
        int i12 = c5477fM20599f.f25223b;
        int i13 = c5477fM20599f.f25224c;
        if ((i13 > 0 && i11 <= i12) || (i13 < 0 && i12 <= i11)) {
            while (!AbstractC6405j.m14274b(obj, this.f46181d[i11])) {
                if (i11 != i12) {
                    i11 += i13;
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m21714d(int i11, int i12, Object obj) {
        int iM22101d = 1 << AbstractC12578pd.m22101d(i11, i12);
        if (m21718h(iM22101d)) {
            return AbstractC6405j.m14274b(obj, this.f46181d[m21716f(iM22101d)]);
        }
        if (!m21719i(iM22101d)) {
            return false;
        }
        C12198k c12198kM21728s = m21728s(m21729t(iM22101d));
        return i12 == 30 ? c12198kM21728s.m21713c(obj) : c12198kM21728s.m21714d(i11, i12 + 5, obj);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m21715e(C12198k c12198k) {
        if (this == c12198k) {
            return true;
        }
        if (this.f46179b == c12198k.f46179b && this.f46178a == c12198k.f46178a) {
            int length = this.f46181d.length;
            for (int i11 = 0; i11 < length; i11++) {
                if (this.f46181d[i11] == c12198k.f46181d[i11]) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final int m21716f(int i11) {
        return Integer.bitCount(this.f46178a & (i11 - 1)) * 2;
    }

    /* JADX INFO: renamed from: g */
    public final Object m21717g(int i11, int i12, Object obj) {
        int iM22101d = 1 << AbstractC12578pd.m22101d(i11, i12);
        if (m21718h(iM22101d)) {
            int iM21716f = m21716f(iM22101d);
            if (AbstractC6405j.m14274b(obj, this.f46181d[iM21716f])) {
                return m21733x(iM21716f);
            }
            return null;
        }
        if (!m21719i(iM22101d)) {
            return null;
        }
        C12198k c12198kM21728s = m21728s(m21729t(iM22101d));
        if (i12 != 30) {
            return c12198kM21728s.m21717g(i11, i12 + 5, obj);
        }
        C5477f c5477fM20599f = AbstractC11346v1.m20599f(AbstractC11346v1.m20600g(0, c12198kM21728s.f46181d.length), 2);
        int i13 = c5477fM20599f.f25222a;
        int i14 = c5477fM20599f.f25223b;
        int i15 = c5477fM20599f.f25224c;
        if ((i15 <= 0 || i13 > i14) && (i15 >= 0 || i14 > i13)) {
            return null;
        }
        while (!AbstractC6405j.m14274b(obj, c12198kM21728s.f46181d[i13])) {
            if (i13 == i14) {
                return null;
            }
            i13 += i15;
        }
        return c12198kM21728s.m21733x(i13);
    }

    /* JADX INFO: renamed from: h */
    public final boolean m21718h(int i11) {
        return (this.f46178a & i11) != 0;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m21719i(int i11) {
        return (this.f46179b & i11) != 0;
    }

    /* JADX INFO: renamed from: k */
    public final C12198k m21720k(int i11, C0974d c0974d) {
        c0974d.m2516e(c0974d.f4106e - 1);
        c0974d.f4104c = m21733x(i11);
        Object[] objArr = this.f46181d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.f46180c != c0974d.f4102a) {
            return new C12198k(0, 0, AbstractC12578pd.m22099b(i11, objArr), c0974d.f4102a);
        }
        this.f46181d = AbstractC12578pd.m22099b(i11, objArr);
        return this;
    }

    /* JADX INFO: renamed from: l */
    public final C12198k m21721l(int i11, Object obj, Object obj2, int i12, C0974d c0974d) {
        C0974d c0974d2;
        C12198k c12198kM21721l;
        int iM22101d = 1 << AbstractC12578pd.m22101d(i11, i12);
        boolean zM21718h = m21718h(iM22101d);
        C0007b c0007b = this.f46180c;
        if (zM21718h) {
            int iM21716f = m21716f(iM22101d);
            if (!AbstractC6405j.m14274b(obj, this.f46181d[iM21716f])) {
                c0974d.m2516e(c0974d.f4106e + 1);
                C0007b c0007b2 = c0974d.f4102a;
                if (c0007b != c0007b2) {
                    return new C12198k(this.f46178a ^ iM22101d, this.f46179b | iM22101d, m21711a(iM21716f, iM22101d, i11, obj, obj2, i12, c0007b2), c0007b2);
                }
                this.f46181d = m21711a(iM21716f, iM22101d, i11, obj, obj2, i12, c0007b2);
                this.f46178a ^= iM22101d;
                this.f46179b |= iM22101d;
                return this;
            }
            c0974d.f4104c = m21733x(iM21716f);
            if (m21733x(iM21716f) == obj2) {
                return this;
            }
            if (c0007b == c0974d.f4102a) {
                this.f46181d[iM21716f + 1] = obj2;
                return this;
            }
            c0974d.f4105d++;
            Object[] objArr = this.f46181d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            AbstractC6405j.m14277e(objArrCopyOf, "copyOf(this, size)");
            objArrCopyOf[iM21716f + 1] = obj2;
            return new C12198k(this.f46178a, this.f46179b, objArrCopyOf, c0974d.f4102a);
        }
        if (!m21719i(iM22101d)) {
            c0974d.m2516e(c0974d.f4106e + 1);
            C0007b c0007b3 = c0974d.f4102a;
            int iM21716f2 = m21716f(iM22101d);
            if (c0007b != c0007b3) {
                return new C12198k(this.f46178a | iM22101d, this.f46179b, AbstractC12578pd.m22098a(this.f46181d, iM21716f2, obj, obj2), c0007b3);
            }
            this.f46181d = AbstractC12578pd.m22098a(this.f46181d, iM21716f2, obj, obj2);
            this.f46178a |= iM22101d;
            return this;
        }
        int iM21729t = m21729t(iM22101d);
        C12198k c12198kM21728s = m21728s(iM21729t);
        if (i12 == 30) {
            C5477f c5477fM20599f = AbstractC11346v1.m20599f(AbstractC11346v1.m20600g(0, c12198kM21728s.f46181d.length), 2);
            int i13 = c5477fM20599f.f25222a;
            int i14 = c5477fM20599f.f25223b;
            int i15 = c5477fM20599f.f25224c;
            if ((i15 > 0 && i13 <= i14) || (i15 < 0 && i14 <= i13)) {
                while (true) {
                    if (!AbstractC6405j.m14274b(obj, c12198kM21728s.f46181d[i13])) {
                        if (i13 == i14) {
                            c0974d.m2516e(c0974d.f4106e + 1);
                            c12198kM21721l = new C12198k(0, 0, AbstractC12578pd.m22098a(c12198kM21728s.f46181d, 0, obj, obj2), c0974d.f4102a);
                            break;
                        }
                        i13 += i15;
                    } else {
                        c0974d.f4104c = c12198kM21728s.m21733x(i13);
                        if (c12198kM21728s.f46180c != c0974d.f4102a) {
                            c0974d.f4105d++;
                            Object[] objArr2 = c12198kM21728s.f46181d;
                            Object[] objArrCopyOf2 = Arrays.copyOf(objArr2, objArr2.length);
                            AbstractC6405j.m14277e(objArrCopyOf2, "copyOf(this, size)");
                            objArrCopyOf2[i13 + 1] = obj2;
                            c12198kM21721l = new C12198k(0, 0, objArrCopyOf2, c0974d.f4102a);
                            break;
                        }
                        c12198kM21728s.f46181d[i13 + 1] = obj2;
                        c12198kM21721l = c12198kM21728s;
                        break;
                    }
                }
            } else {
                c0974d.m2516e(c0974d.f4106e + 1);
                c12198kM21721l = new C12198k(0, 0, AbstractC12578pd.m22098a(c12198kM21728s.f46181d, 0, obj, obj2), c0974d.f4102a);
                break;
            }
            c0974d2 = c0974d;
        } else {
            c0974d2 = c0974d;
            c12198kM21721l = c12198kM21728s.m21721l(i11, obj, obj2, i12 + 5, c0974d2);
        }
        return c12198kM21728s == c12198kM21721l ? this : m21727r(iM21729t, c12198kM21721l, c0974d2.f4102a);
    }

    /* JADX INFO: renamed from: m */
    public final C12198k m21722m(C12198k c12198k, int i11, C0006a c0006a, C0974d c0974d) {
        C12198k c12198k2;
        Object[] objArr;
        C12198k c12198kM21710j;
        if (this == c12198k) {
            c0006a.f30a += m21712b();
            return this;
        }
        int i12 = 0;
        if (i11 > 30) {
            C0007b c0007b = c0974d.f4102a;
            int i13 = c12198k.f46179b;
            Object[] objArr2 = this.f46181d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length + c12198k.f46181d.length);
            AbstractC6405j.m14277e(objArrCopyOf, "copyOf(this, newSize)");
            int length = this.f46181d.length;
            C5477f c5477fM20599f = AbstractC11346v1.m20599f(AbstractC11346v1.m20600g(0, c12198k.f46181d.length), 2);
            int i14 = c5477fM20599f.f25222a;
            int i15 = c5477fM20599f.f25223b;
            int i16 = c5477fM20599f.f25224c;
            if ((i16 > 0 && i14 <= i15) || (i16 < 0 && i15 <= i14)) {
                while (true) {
                    if (m21713c(c12198k.f46181d[i14])) {
                        c0006a.f30a++;
                    } else {
                        Object[] objArr3 = c12198k.f46181d;
                        objArrCopyOf[length] = objArr3[i14];
                        objArrCopyOf[length + 1] = objArr3[i14 + 1];
                        length += 2;
                    }
                    if (i14 == i15) {
                        break;
                    }
                    i14 += i16;
                }
            }
            if (length != this.f46181d.length) {
                if (length == c12198k.f46181d.length) {
                    return c12198k;
                }
                if (length == objArrCopyOf.length) {
                    return new C12198k(0, 0, objArrCopyOf, c0007b);
                }
                Object[] objArrCopyOf2 = Arrays.copyOf(objArrCopyOf, length);
                AbstractC6405j.m14277e(objArrCopyOf2, "copyOf(this, newSize)");
                return new C12198k(0, 0, objArrCopyOf2, c0007b);
            }
        } else {
            int i17 = this.f46179b | c12198k.f46179b;
            int i18 = this.f46178a;
            int i19 = c12198k.f46178a;
            int i21 = (i18 ^ i19) & (~i17);
            int i22 = i18 & i19;
            int i23 = i21;
            while (i22 != 0) {
                int iLowestOneBit = Integer.lowestOneBit(i22);
                if (AbstractC6405j.m14274b(this.f46181d[m21716f(iLowestOneBit)], c12198k.f46181d[c12198k.m21716f(iLowestOneBit)])) {
                    i23 |= iLowestOneBit;
                } else {
                    i17 |= iLowestOneBit;
                }
                i22 ^= iLowestOneBit;
            }
            if ((i17 & i23) != 0) {
                C9629d.m18757O("Check failed.");
                throw null;
            }
            if (AbstractC6405j.m14274b(this.f46180c, c0974d.f4102a) && this.f46178a == i23 && this.f46179b == i17) {
                c12198k2 = this;
            } else {
                c12198k2 = new C12198k(i23, i17, new Object[Integer.bitCount(i17) + (Integer.bitCount(i23) * 2)], null);
            }
            int i24 = i17;
            int i25 = 0;
            while (i24 != 0) {
                int iLowestOneBit2 = Integer.lowestOneBit(i24);
                Object[] objArr4 = c12198k2.f46181d;
                int length2 = (objArr4.length - 1) - i25;
                if (m21719i(iLowestOneBit2)) {
                    c12198kM21710j = m21728s(m21729t(iLowestOneBit2));
                    if (c12198k.m21719i(iLowestOneBit2)) {
                        c12198kM21710j = c12198kM21710j.m21722m(c12198k.m21728s(c12198k.m21729t(iLowestOneBit2)), i11 + 5, c0006a, c0974d);
                        objArr = objArr4;
                    } else if (c12198k.m21718h(iLowestOneBit2)) {
                        int iM21716f = c12198k.m21716f(iLowestOneBit2);
                        Object obj = c12198k.f46181d[iM21716f];
                        Object objM21733x = c12198k.m21733x(iM21716f);
                        int i26 = c0974d.f4106e;
                        objArr = objArr4;
                        c12198kM21710j = c12198kM21710j.m21721l(obj != null ? obj.hashCode() : i12, obj, objM21733x, i11 + 5, c0974d);
                        if (c0974d.f4106e == i26) {
                            c0006a.f30a++;
                        }
                    } else {
                        objArr = objArr4;
                    }
                } else {
                    objArr = objArr4;
                    if (c12198k.m21719i(iLowestOneBit2)) {
                        C12198k c12198kM21728s = c12198k.m21728s(c12198k.m21729t(iLowestOneBit2));
                        if (m21718h(iLowestOneBit2)) {
                            int iM21716f2 = m21716f(iLowestOneBit2);
                            Object obj2 = this.f46181d[iM21716f2];
                            int i27 = i11 + 5;
                            if (c12198kM21728s.m21714d(obj2 != null ? obj2.hashCode() : 0, i27, obj2)) {
                                c0006a.f30a++;
                                c12198kM21710j = c12198kM21728s;
                            } else {
                                c12198kM21710j = c12198kM21728s.m21721l(obj2 != null ? obj2.hashCode() : 0, obj2, m21733x(iM21716f2), i27, c0974d);
                            }
                        } else {
                            c12198kM21710j = c12198kM21728s;
                        }
                    } else {
                        int iM21716f3 = m21716f(iLowestOneBit2);
                        Object obj3 = this.f46181d[iM21716f3];
                        Object objM21733x2 = m21733x(iM21716f3);
                        int iM21716f4 = c12198k.m21716f(iLowestOneBit2);
                        Object obj4 = c12198k.f46181d[iM21716f4];
                        c12198kM21710j = m21710j(obj3 != null ? obj3.hashCode() : 0, obj3, objM21733x2, obj4 != null ? obj4.hashCode() : 0, obj4, c12198k.m21733x(iM21716f4), i11 + 5, c0974d.f4102a);
                    }
                }
                objArr[length2] = c12198kM21710j;
                i25++;
                i24 ^= iLowestOneBit2;
                i12 = 0;
            }
            int i28 = 0;
            while (i23 != 0) {
                int iLowestOneBit3 = Integer.lowestOneBit(i23);
                int i29 = i28 * 2;
                if (c12198k.m21718h(iLowestOneBit3)) {
                    int iM21716f5 = c12198k.m21716f(iLowestOneBit3);
                    Object[] objArr5 = c12198k2.f46181d;
                    objArr5[i29] = c12198k.f46181d[iM21716f5];
                    objArr5[i29 + 1] = c12198k.m21733x(iM21716f5);
                    if (m21718h(iLowestOneBit3)) {
                        c0006a.f30a++;
                    }
                } else {
                    int iM21716f6 = m21716f(iLowestOneBit3);
                    Object[] objArr6 = c12198k2.f46181d;
                    objArr6[i29] = this.f46181d[iM21716f6];
                    objArr6[i29 + 1] = m21733x(iM21716f6);
                }
                i28++;
                i23 ^= iLowestOneBit3;
            }
            if (!m21715e(c12198k2)) {
                return c12198k.m21715e(c12198k2) ? c12198k : c12198k2;
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: n */
    public final C12198k m21723n(int i11, Object obj, int i12, C0974d c0974d) {
        C12198k c12198kM21723n;
        int iM22101d = 1 << AbstractC12578pd.m22101d(i11, i12);
        if (m21718h(iM22101d)) {
            int iM21716f = m21716f(iM22101d);
            if (AbstractC6405j.m14274b(obj, this.f46181d[iM21716f])) {
                return m21725p(iM21716f, iM22101d, c0974d);
            }
        } else if (m21719i(iM22101d)) {
            int iM21729t = m21729t(iM22101d);
            C12198k c12198kM21728s = m21728s(iM21729t);
            if (i12 == 30) {
                C5477f c5477fM20599f = AbstractC11346v1.m20599f(AbstractC11346v1.m20600g(0, c12198kM21728s.f46181d.length), 2);
                int i13 = c5477fM20599f.f25222a;
                int i14 = c5477fM20599f.f25223b;
                int i15 = c5477fM20599f.f25224c;
                if ((i15 > 0 && i13 <= i14) || (i15 < 0 && i14 <= i13)) {
                    while (true) {
                        if (!AbstractC6405j.m14274b(obj, c12198kM21728s.f46181d[i13])) {
                            if (i13 == i14) {
                                c12198kM21723n = c12198kM21728s;
                                break;
                            }
                            i13 += i15;
                        } else {
                            c12198kM21723n = c12198kM21728s.m21720k(i13, c0974d);
                            break;
                        }
                    }
                } else {
                    c12198kM21723n = c12198kM21728s;
                    break;
                }
            } else {
                c12198kM21723n = c12198kM21728s.m21723n(i11, obj, i12 + 5, c0974d);
            }
            return m21726q(c12198kM21728s, c12198kM21723n, iM21729t, iM22101d, c0974d.f4102a);
        }
        return this;
    }

    /* JADX INFO: renamed from: o */
    public final C12198k m21724o(int i11, Object obj, Object obj2, int i12, C0974d c0974d) {
        C0974d c0974d2;
        C12198k c12198kM21724o;
        int iM22101d = 1 << AbstractC12578pd.m22101d(i11, i12);
        if (m21718h(iM22101d)) {
            int iM21716f = m21716f(iM22101d);
            return (AbstractC6405j.m14274b(obj, this.f46181d[iM21716f]) && AbstractC6405j.m14274b(obj2, m21733x(iM21716f))) ? m21725p(iM21716f, iM22101d, c0974d) : this;
        }
        if (!m21719i(iM22101d)) {
            return this;
        }
        int iM21729t = m21729t(iM22101d);
        C12198k c12198kM21728s = m21728s(iM21729t);
        if (i12 == 30) {
            C5477f c5477fM20599f = AbstractC11346v1.m20599f(AbstractC11346v1.m20600g(0, c12198kM21728s.f46181d.length), 2);
            int i13 = c5477fM20599f.f25222a;
            int i14 = c5477fM20599f.f25223b;
            int i15 = c5477fM20599f.f25224c;
            if ((i15 > 0 && i13 <= i14) || (i15 < 0 && i14 <= i13)) {
                while (true) {
                    if (!AbstractC6405j.m14274b(obj, c12198kM21728s.f46181d[i13]) || !AbstractC6405j.m14274b(obj2, c12198kM21728s.m21733x(i13))) {
                        if (i13 == i14) {
                            c12198kM21724o = c12198kM21728s;
                            break;
                        }
                        i13 += i15;
                    } else {
                        c12198kM21724o = c12198kM21728s.m21720k(i13, c0974d);
                        break;
                    }
                }
            } else {
                c12198kM21724o = c12198kM21728s;
                break;
            }
            c0974d2 = c0974d;
        } else {
            c0974d2 = c0974d;
            c12198kM21724o = c12198kM21728s.m21724o(i11, obj, obj2, i12 + 5, c0974d2);
        }
        return m21726q(c12198kM21728s, c12198kM21724o, iM21729t, iM22101d, c0974d2.f4102a);
    }

    /* JADX INFO: renamed from: p */
    public final C12198k m21725p(int i11, int i12, C0974d c0974d) {
        c0974d.m2516e(c0974d.f4106e - 1);
        c0974d.f4104c = m21733x(i11);
        Object[] objArr = this.f46181d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.f46180c != c0974d.f4102a) {
            return new C12198k(i12 ^ this.f46178a, this.f46179b, AbstractC12578pd.m22099b(i11, objArr), c0974d.f4102a);
        }
        this.f46181d = AbstractC12578pd.m22099b(i11, objArr);
        this.f46178a ^= i12;
        return this;
    }

    /* JADX INFO: renamed from: q */
    public final C12198k m21726q(C12198k c12198k, C12198k c12198k2, int i11, int i12, C0007b c0007b) {
        C0007b c0007b2 = this.f46180c;
        if (c12198k2 != null) {
            return (c0007b2 == c0007b || c12198k != c12198k2) ? m21727r(i11, c12198k2, c0007b) : this;
        }
        Object[] objArr = this.f46181d;
        if (objArr.length == 1) {
            return null;
        }
        if (c0007b2 != c0007b) {
            return new C12198k(this.f46178a, this.f46179b ^ i12, AbstractC12578pd.m22100c(i11, objArr), c0007b);
        }
        this.f46181d = AbstractC12578pd.m22100c(i11, objArr);
        this.f46179b ^= i12;
        return this;
    }

    /* JADX INFO: renamed from: r */
    public final C12198k m21727r(int i11, C12198k c12198k, C0007b c0007b) {
        Object[] objArr = this.f46181d;
        if (objArr.length == 1 && c12198k.f46181d.length == 2 && c12198k.f46179b == 0) {
            c12198k.f46178a = this.f46179b;
            return c12198k;
        }
        if (this.f46180c == c0007b) {
            objArr[i11] = c12198k;
            return this;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        AbstractC6405j.m14277e(objArrCopyOf, "copyOf(this, size)");
        objArrCopyOf[i11] = c12198k;
        return new C12198k(this.f46178a, this.f46179b, objArrCopyOf, c0007b);
    }

    /* JADX INFO: renamed from: s */
    public final C12198k m21728s(int i11) {
        Object obj = this.f46181d[i11];
        AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode>");
        return (C12198k) obj;
    }

    /* JADX INFO: renamed from: t */
    public final int m21729t(int i11) {
        return (this.f46181d.length - 1) - Integer.bitCount(this.f46179b & (i11 - 1));
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00d8, code lost:
    
        if (r13 == null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00e1, code lost:
    
        if (r13 == null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00e4, code lost:
    
        r13.f268c = m21732w(r11, r4, (p570y0.C12198k) r13.f268c);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00ee, code lost:
    
        return r13;
     */
    /* JADX INFO: renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C0099k m21730u(Object obj, int i11, Object obj2, int i12) {
        C0099k c0099kM21730u;
        int i13 = 1;
        int iM22101d = 1 << AbstractC12578pd.m22101d(i11, i12);
        int i14 = 0;
        if (m21718h(iM22101d)) {
            int iM21716f = m21716f(iM22101d);
            if (!AbstractC6405j.m14274b(obj, this.f46181d[iM21716f])) {
                return new C0099k(i13, 13, new C12198k(this.f46178a ^ iM22101d, this.f46179b | iM22101d, m21711a(iM21716f, iM22101d, i11, obj, obj2, i12, null), null));
            }
            if (m21733x(iM21716f) != obj2) {
                Object[] objArr = this.f46181d;
                Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
                AbstractC6405j.m14277e(objArrCopyOf, "copyOf(this, size)");
                objArrCopyOf[iM21716f + 1] = obj2;
                return new C0099k(i14, 13, new C12198k(this.f46178a, this.f46179b, objArrCopyOf, null));
            }
        } else {
            if (!m21719i(iM22101d)) {
                return new C0099k(i13, 13, new C12198k(this.f46178a | iM22101d, this.f46179b, AbstractC12578pd.m22098a(this.f46181d, m21716f(iM22101d), obj, obj2), null));
            }
            int iM21729t = m21729t(iM22101d);
            C12198k c12198kM21728s = m21728s(iM21729t);
            if (i12 == 30) {
                C5477f c5477fM20599f = AbstractC11346v1.m20599f(AbstractC11346v1.m20600g(0, c12198kM21728s.f46181d.length), 2);
                int i15 = c5477fM20599f.f25222a;
                int i16 = c5477fM20599f.f25223b;
                int i17 = c5477fM20599f.f25224c;
                if ((i17 > 0 && i15 <= i16) || (i17 < 0 && i16 <= i15)) {
                    while (true) {
                        if (!AbstractC6405j.m14274b(obj, c12198kM21728s.f46181d[i15])) {
                            if (i15 == i16) {
                                c0099kM21730u = new C0099k(i13, 13, new C12198k(0, 0, AbstractC12578pd.m22098a(c12198kM21728s.f46181d, 0, obj, obj2), null));
                                break;
                            }
                            i15 += i17;
                        } else {
                            if (obj2 != c12198kM21728s.m21733x(i15)) {
                                Object[] objArr2 = c12198kM21728s.f46181d;
                                Object[] objArrCopyOf2 = Arrays.copyOf(objArr2, objArr2.length);
                                AbstractC6405j.m14277e(objArrCopyOf2, "copyOf(this, size)");
                                objArrCopyOf2[i15 + 1] = obj2;
                                c0099kM21730u = new C0099k(i14, 13, new C12198k(0, 0, objArrCopyOf2, null));
                                break;
                            }
                            c0099kM21730u = null;
                            break;
                        }
                    }
                } else {
                    c0099kM21730u = new C0099k(i13, 13, new C12198k(0, 0, AbstractC12578pd.m22098a(c12198kM21728s.f46181d, 0, obj, obj2), null));
                    break;
                }
            } else {
                c0099kM21730u = c12198kM21728s.m21730u(obj, i11, obj2, i12 + 5);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: v */
    public final C12198k m21731v(int i11, int i12, Object obj) {
        C12198k c12198kM21731v;
        int iM22101d = 1 << AbstractC12578pd.m22101d(i11, i12);
        if (m21718h(iM22101d)) {
            int iM21716f = m21716f(iM22101d);
            if (!AbstractC6405j.m14274b(obj, this.f46181d[iM21716f])) {
                return this;
            }
            Object[] objArr = this.f46181d;
            if (objArr.length != 2) {
                return new C12198k(this.f46178a ^ iM22101d, this.f46179b, AbstractC12578pd.m22099b(iM21716f, objArr), null);
            }
        } else {
            if (!m21719i(iM22101d)) {
                return this;
            }
            int iM21729t = m21729t(iM22101d);
            C12198k c12198kM21728s = m21728s(iM21729t);
            if (i12 == 30) {
                C5477f c5477fM20599f = AbstractC11346v1.m20599f(AbstractC11346v1.m20600g(0, c12198kM21728s.f46181d.length), 2);
                int i13 = c5477fM20599f.f25222a;
                int i14 = c5477fM20599f.f25223b;
                int i15 = c5477fM20599f.f25224c;
                if ((i15 > 0 && i13 <= i14) || (i15 < 0 && i14 <= i13)) {
                    while (true) {
                        if (!AbstractC6405j.m14274b(obj, c12198kM21728s.f46181d[i13])) {
                            if (i13 == i14) {
                                c12198kM21731v = c12198kM21728s;
                                break;
                            }
                            i13 += i15;
                        } else {
                            Object[] objArr2 = c12198kM21728s.f46181d;
                            if (objArr2.length != 2) {
                                c12198kM21731v = new C12198k(0, 0, AbstractC12578pd.m22099b(i13, objArr2), null);
                                break;
                            }
                            c12198kM21731v = null;
                            break;
                        }
                    }
                } else {
                    c12198kM21731v = c12198kM21728s;
                    break;
                }
            } else {
                c12198kM21731v = c12198kM21728s.m21731v(i11, i12 + 5, obj);
            }
            if (c12198kM21731v != null) {
                return c12198kM21728s != c12198kM21731v ? m21732w(iM21729t, iM22101d, c12198kM21731v) : this;
            }
            Object[] objArr3 = this.f46181d;
            if (objArr3.length != 1) {
                return new C12198k(this.f46178a, this.f46179b ^ iM22101d, AbstractC12578pd.m22100c(iM21729t, objArr3), null);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: w */
    public final C12198k m21732w(int i11, int i12, C12198k c12198k) {
        Object[] objArr = c12198k.f46181d;
        if (objArr.length != 2 || c12198k.f46179b != 0) {
            Object[] objArr2 = this.f46181d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length);
            AbstractC6405j.m14277e(objArrCopyOf, "copyOf(this, newSize)");
            objArrCopyOf[i11] = c12198k;
            return new C12198k(this.f46178a, this.f46179b, objArrCopyOf, null);
        }
        if (this.f46181d.length == 1) {
            c12198k.f46178a = this.f46179b;
            return c12198k;
        }
        int iM21716f = m21716f(i12);
        Object[] objArr3 = this.f46181d;
        Object obj = objArr[0];
        Object obj2 = objArr[1];
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr3, objArr3.length + 1);
        AbstractC6405j.m14277e(objArrCopyOf2, "copyOf(this, newSize)");
        AbstractC7329l.m15691h(i11 + 2, i11 + 1, objArr3.length, objArrCopyOf2, objArrCopyOf2);
        AbstractC7329l.m15691h(iM21716f + 2, iM21716f, i11, objArrCopyOf2, objArrCopyOf2);
        objArrCopyOf2[iM21716f] = obj;
        objArrCopyOf2[iM21716f + 1] = obj2;
        return new C12198k(this.f46178a ^ i12, this.f46179b ^ i12, objArrCopyOf2, null);
    }

    /* JADX INFO: renamed from: x */
    public final Object m21733x(int i11) {
        return this.f46181d[i11 + 1];
    }
}
