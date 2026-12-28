package j20;

import b50.AbstractC1062b;
import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.Hashtable;
import n20.C7463b;
import q20.InterfaceC8495a;

/* JADX INFO: renamed from: j20.h */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6005h {

    /* JADX INFO: renamed from: a */
    public final InterfaceC8495a f26890a;

    /* JADX INFO: renamed from: b */
    public AbstractC5996a0 f26891b;

    /* JADX INFO: renamed from: c */
    public AbstractC5996a0 f26892c;

    /* JADX INFO: renamed from: d */
    public BigInteger f26893d;

    /* JADX INFO: renamed from: e */
    public BigInteger f26894e;

    /* JADX INFO: renamed from: f */
    public int f26895f = 0;

    /* JADX INFO: renamed from: g */
    public C7463b f26896g = null;

    /* JADX INFO: renamed from: h */
    public AbstractC5996a0 f26897h = null;

    public AbstractC6005h(InterfaceC8495a interfaceC8495a) {
        this.f26890a = interfaceC8495a;
    }

    /* JADX INFO: renamed from: a */
    public abstract AbstractC6005h mo13755a();

    /* JADX INFO: renamed from: b */
    public AbstractC5996a0 mo13756b(AbstractC6013p[] abstractC6013pArr, int i11) {
        int iMo13767k = mo13767k();
        byte[] bArr = new byte[i11 * iMo13767k * 2];
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            AbstractC6013p abstractC6013p = abstractC6013pArr[i13];
            abstractC6013p.f26912b.mo13734g(i12, bArr);
            int i14 = i12 + iMo13767k;
            abstractC6013p.f26913c.mo13734g(i14, bArr);
            i12 = i14 + iMo13767k;
        }
        return new C5997b(this, i11, iMo13767k, bArr);
    }

    /* JADX INFO: renamed from: c */
    public AbstractC5996a0 mo13757c() {
        C7463b c7463b = this.f26896g;
        return c7463b instanceof C7463b ? new C6016s(this, c7463b) : new C6014q(1);
    }

    /* JADX INFO: renamed from: d */
    public AbstractC6013p mo13747d(BigInteger bigInteger, BigInteger bigInteger2) {
        return mo13758e(mo13760j(bigInteger), mo13760j(bigInteger2));
    }

    /* JADX INFO: renamed from: e */
    public abstract AbstractC6013p mo13758e(AbstractC5996a0 abstractC5996a0, AbstractC5996a0 abstractC5996a1);

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof AbstractC6005h) && m13766i((AbstractC6005h) obj);
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public abstract AbstractC6013p mo13759f(AbstractC5996a0 abstractC5996a0, AbstractC5996a0 abstractC5996a1, AbstractC5996a0[] abstractC5996a0Arr);

    /* JADX INFO: renamed from: g */
    public final AbstractC6013p m13765g(byte[] bArr) {
        AbstractC6013p abstractC6013pMo13762m;
        int iMo13767k = mo13767k();
        byte b9 = bArr[0];
        if (b9 != 0) {
            if (b9 == 2 || b9 == 3) {
                if (bArr.length != iMo13767k + 1) {
                    throw new IllegalArgumentException("Incorrect length for compressed encoding");
                }
                abstractC6013pMo13762m = mo13748h(b9 & 1, AbstractC1062b.m2608f(1, iMo13767k, bArr));
                if (!abstractC6013pMo13762m.m13812k(true, true)) {
                    throw new IllegalArgumentException("Invalid point");
                }
            } else if (b9 != 4) {
                if (b9 != 6 && b9 != 7) {
                    throw new IllegalArgumentException("Invalid point encoding 0x" + Integer.toString(b9, 16));
                }
                if (bArr.length != (iMo13767k * 2) + 1) {
                    throw new IllegalArgumentException("Incorrect length for hybrid encoding");
                }
                BigInteger bigIntegerM2608f = AbstractC1062b.m2608f(1, iMo13767k, bArr);
                BigInteger bigIntegerM2608f2 = AbstractC1062b.m2608f(iMo13767k + 1, iMo13767k, bArr);
                if (bigIntegerM2608f2.testBit(0) != (b9 == 7)) {
                    throw new IllegalArgumentException("Inconsistent Y coordinate in hybrid encoding");
                }
                abstractC6013pMo13762m = m13770t(bigIntegerM2608f, bigIntegerM2608f2);
            } else {
                if (bArr.length != (iMo13767k * 2) + 1) {
                    throw new IllegalArgumentException("Incorrect length for uncompressed encoding");
                }
                abstractC6013pMo13762m = m13770t(AbstractC1062b.m2608f(1, iMo13767k, bArr), AbstractC1062b.m2608f(iMo13767k + 1, iMo13767k, bArr));
            }
        } else {
            if (bArr.length != 1) {
                throw new IllegalArgumentException("Incorrect length for infinity encoding");
            }
            abstractC6013pMo13762m = mo13762m();
        }
        if (b9 == 0 || !abstractC6013pMo13762m.m13813l()) {
            return abstractC6013pMo13762m;
        }
        throw new IllegalArgumentException("Invalid infinity encoding");
    }

    /* JADX INFO: renamed from: h */
    public abstract AbstractC6013p mo13748h(int i11, BigInteger bigInteger);

    public final int hashCode() {
        return Integer.rotateLeft(this.f26892c.mo13729L().hashCode(), 16) ^ (this.f26890a.hashCode() ^ Integer.rotateLeft(this.f26891b.mo13729L().hashCode(), 8));
    }

    /* JADX INFO: renamed from: i */
    public final boolean m13766i(AbstractC6005h abstractC6005h) {
        if (this != abstractC6005h) {
            return abstractC6005h != null && this.f26890a.equals(abstractC6005h.f26890a) && this.f26891b.mo13729L().equals(abstractC6005h.f26891b.mo13729L()) && this.f26892c.mo13729L().equals(abstractC6005h.f26892c.mo13729L());
        }
        return true;
    }

    /* JADX INFO: renamed from: j */
    public abstract AbstractC5996a0 mo13760j(BigInteger bigInteger);

    /* JADX INFO: renamed from: k */
    public int mo13767k() {
        return (mo13761l() + 7) / 8;
    }

    /* JADX INFO: renamed from: l */
    public abstract int mo13761l();

    /* JADX INFO: renamed from: m */
    public abstract AbstractC6013p mo13762m();

    /* JADX INFO: renamed from: n */
    public AbstractC6013p mo13764n(AbstractC6013p abstractC6013p) {
        if (this == abstractC6013p.f26911a) {
            return abstractC6013p;
        }
        if (abstractC6013p.m13813l()) {
            return mo13762m();
        }
        AbstractC6013p abstractC6013pM13816p = abstractC6013p.m13816p();
        return mo13747d(abstractC6013pM13816p.f26912b.mo13729L(), abstractC6013pM13816p.mo13786i().mo13729L());
    }

    /* JADX INFO: renamed from: o */
    public abstract boolean mo13749o(BigInteger bigInteger);

    /* JADX INFO: renamed from: p */
    public final void m13768p(AbstractC6013p[] abstractC6013pArr, int i11, int i12, AbstractC5996a0 abstractC5996a0) {
        if (i11 < 0 || i12 < 0 || i11 > abstractC6013pArr.length - i12) {
            throw new IllegalArgumentException("invalid range specified for 'points'");
        }
        for (int i13 = 0; i13 < i12; i13++) {
            AbstractC6013p abstractC6013p = abstractC6013pArr[i11 + i13];
            if (abstractC6013p != null && this != abstractC6013p.f26911a) {
                throw new IllegalArgumentException("'points' entries must be null or on this curve");
            }
        }
        int i14 = this.f26895f;
        if (i14 == 0 || i14 == 5) {
            if (abstractC5996a0 != null) {
                throw new IllegalArgumentException("'iso' not valid for affine coordinates");
            }
            return;
        }
        AbstractC5996a0[] abstractC5996a0Arr = new AbstractC5996a0[i12];
        int[] iArr = new int[i12];
        int i15 = 0;
        for (int i16 = 0; i16 < i12; i16++) {
            int i17 = i11 + i16;
            AbstractC6013p abstractC6013p2 = abstractC6013pArr[i17];
            if (abstractC6013p2 != null && (abstractC5996a0 != null || !abstractC6013p2.m13814m())) {
                abstractC5996a0Arr[i15] = abstractC6013p2.m13811j();
                iArr[i15] = i17;
                i15++;
            }
        }
        if (i15 == 0) {
            return;
        }
        AbstractC5996a0[] abstractC5996a0Arr2 = new AbstractC5996a0[i15];
        abstractC5996a0Arr2[0] = abstractC5996a0Arr[0];
        int i18 = 0;
        while (true) {
            int i19 = i18 + 1;
            if (i19 >= i15) {
                break;
            }
            abstractC5996a0Arr2[i19] = abstractC5996a0Arr2[i18].mo13744x(abstractC5996a0Arr[i19]);
            i18 = i19;
        }
        if (abstractC5996a0 != null) {
            abstractC5996a0Arr2[i18] = abstractC5996a0Arr2[i18].mo13744x(abstractC5996a0);
        }
        AbstractC5996a0 abstractC5996a0Mo13738q = abstractC5996a0Arr2[i18].mo13738q();
        while (i18 > 0) {
            int i21 = i18 - 1;
            AbstractC5996a0 abstractC5996a1 = abstractC5996a0Arr[i18];
            abstractC5996a0Arr[i18] = abstractC5996a0Arr2[i21].mo13744x(abstractC5996a0Mo13738q);
            abstractC5996a0Mo13738q = abstractC5996a0Mo13738q.mo13744x(abstractC5996a1);
            i18 = i21;
        }
        abstractC5996a0Arr[0] = abstractC5996a0Mo13738q;
        for (int i22 = 0; i22 < i15; i22++) {
            int i23 = iArr[i22];
            abstractC6013pArr[i23] = abstractC6013pArr[i23].m13817q(abstractC5996a0Arr[i22]);
        }
    }

    /* JADX INFO: renamed from: q */
    public final InterfaceC6019v m13769q(AbstractC6013p abstractC6013p, String str, InterfaceC6018u interfaceC6018u) {
        Hashtable hashtable;
        InterfaceC6019v interfaceC6019vMo538k;
        if (abstractC6013p == null || this != abstractC6013p.f26911a) {
            throw new IllegalArgumentException("'point' must be non-null and on this curve");
        }
        synchronized (abstractC6013p) {
            try {
                hashtable = abstractC6013p.f26915e;
                if (hashtable == null) {
                    hashtable = new Hashtable(4);
                    abstractC6013p.f26915e = hashtable;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        synchronized (hashtable) {
            try {
                InterfaceC6019v interfaceC6019v = (InterfaceC6019v) hashtable.get(str);
                interfaceC6019vMo538k = interfaceC6018u.mo538k(interfaceC6019v);
                if (interfaceC6019vMo538k != interfaceC6019v) {
                    hashtable.put(str, interfaceC6019vMo538k);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return interfaceC6019vMo538k;
    }

    /* JADX INFO: renamed from: r */
    public abstract AbstractC5996a0 mo13750r(SecureRandom secureRandom);

    /* JADX INFO: renamed from: s */
    public abstract boolean mo13763s(int i11);

    /* JADX INFO: renamed from: t */
    public final AbstractC6013p m13770t(BigInteger bigInteger, BigInteger bigInteger2) {
        AbstractC6013p abstractC6013pMo13747d = mo13747d(bigInteger, bigInteger2);
        if (abstractC6013pMo13747d.m13812k(false, true)) {
            return abstractC6013pMo13747d;
        }
        throw new IllegalArgumentException("Invalid point coordinates");
    }
}
