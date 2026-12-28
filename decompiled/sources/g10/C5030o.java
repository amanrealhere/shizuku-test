package g10;

import b50.AbstractC1062b;
import c10.AbstractC1393v;
import c10.C1347f1;
import c10.C1384s;
import c10.C1399x;
import c10.C1402y;
import c50.AbstractC1559c;
import h00.AbstractC5254o;
import h00.C5240h;
import h00.InterfaceC5238g;
import h00.InterfaceC5249l0;
import h00.InterfaceC5263v;
import j20.AbstractC5996a0;
import j20.AbstractC6013p;
import j20.C6014q;
import j20.InterfaceC5995a;
import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.logging.Level;
import java.util.logging.Logger;
import l00.AbstractC6492j;
import p522w9.AbstractC11345v0;

/* JADX INFO: renamed from: g10.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C5030o implements InterfaceC5249l0, InterfaceC5995a {

    /* JADX INFO: renamed from: L */
    public static final Logger f23736L = Logger.getLogger(C5030o.class.getName());

    /* JADX INFO: renamed from: H */
    public byte[] f23737H;

    /* JADX INFO: renamed from: a */
    public final C5028m f23738a;

    /* JADX INFO: renamed from: b */
    public final AbstractC6492j f23739b;

    /* JADX INFO: renamed from: c */
    public final C5027l f23740c;

    /* JADX INFO: renamed from: d */
    public int f23741d;

    /* JADX INFO: renamed from: e */
    public C1384s f23742e;

    /* JADX INFO: renamed from: f */
    public AbstractC6013p f23743f;

    /* JADX INFO: renamed from: s */
    public AbstractC1393v f23744s;

    public C5030o(AbstractC6492j abstractC6492j) {
        C5027l c5027l = C5027l.f23721c;
        this.f23738a = new C5028m();
        this.f23741d = 0;
        this.f23740c = c5027l;
        this.f23739b = abstractC6492j;
    }

    /* JADX INFO: renamed from: b */
    public static void m12474b(InterfaceC5263v interfaceC5263v, AbstractC5996a0 abstractC5996a0) {
        int iMo13735j = abstractC5996a0.mo13735j();
        byte[] bArr = new byte[iMo13735j];
        abstractC5996a0.mo13734g(0, bArr);
        interfaceC5263v.mo11227e(0, iMo13735j, bArr);
    }

    @Override // h00.InterfaceC5249l0
    /* JADX INFO: renamed from: a */
    public final void mo1363a(boolean z9, InterfaceC5238g interfaceC5238g) {
        AbstractC6013p abstractC6013pM13816p;
        SecureRandom secureRandomM12722b;
        byte[] bArrM3438c = AbstractC1559c.m3438c("31323334353637383132333435363738");
        if (z9) {
            if (interfaceC5238g instanceof C1347f1) {
                C1347f1 c1347f1 = (C1347f1) interfaceC5238g;
                InterfaceC5238g interfaceC5238g2 = c1347f1.f5522b;
                secureRandomM12722b = c1347f1.f5521a;
                interfaceC5238g = interfaceC5238g2;
            } else {
                secureRandomM12722b = null;
            }
            C1399x c1399x = (C1399x) interfaceC5238g;
            this.f23744s = c1399x;
            C1384s c1384s = c1399x.f5659b;
            this.f23742e = c1384s;
            BigInteger bigInteger = c1399x.f5673c;
            BigInteger bigInteger2 = c1384s.f5643d;
            BigInteger bigInteger3 = InterfaceC5995a.f26860y0;
            if (bigInteger.compareTo(bigInteger3) < 0 || bigInteger.compareTo(bigInteger2.subtract(bigInteger3)) >= 0) {
                throw new IllegalArgumentException("SM2 private key out of range");
            }
            if (secureRandomM12722b == null) {
                secureRandomM12722b = AbstractC5254o.m12722b();
            } else {
                ThreadLocal threadLocal = AbstractC5254o.f24432a;
            }
            C5028m c5028m = this.f23738a;
            c5028m.f23724a = bigInteger2;
            c5028m.f23725b = secureRandomM12722b;
            abstractC6013pM13816p = new C6014q(0).m13743w(this.f23742e.f5642c, bigInteger).m13816p();
        } else {
            C1402y c1402y = (C1402y) interfaceC5238g;
            this.f23744s = c1402y;
            this.f23742e = c1402y.f5659b;
            abstractC6013pM13816p = c1402y.f5684c;
        }
        this.f23743f = abstractC6013pM13816p;
        AbstractC11345v0.m20592a("ECNR", this.f23744s, z9);
        AbstractC5254o.m12721a();
        AbstractC6492j abstractC6492j = this.f23739b;
        abstractC6492j.reset();
        int length = bArrM3438c.length * 8;
        abstractC6492j.mo11226d((byte) (length >>> 8));
        abstractC6492j.mo11226d((byte) length);
        abstractC6492j.mo11227e(0, bArrM3438c.length, bArrM3438c);
        m12474b(abstractC6492j, this.f23742e.f5640a.f26891b);
        m12474b(abstractC6492j, this.f23742e.f5640a.f26892c);
        AbstractC6013p abstractC6013p = this.f23742e.f5642c;
        abstractC6013p.m13806b();
        m12474b(abstractC6492j, abstractC6013p.f26912b);
        m12474b(abstractC6492j, this.f23742e.f5642c.m13808e());
        AbstractC6013p abstractC6013p2 = this.f23743f;
        abstractC6013p2.m13806b();
        m12474b(abstractC6492j, abstractC6013p2.f26912b);
        m12474b(abstractC6492j, this.f23743f.m13808e());
        byte[] bArr = new byte[abstractC6492j.mo11228i()];
        abstractC6492j.mo11225c(0, bArr);
        this.f23737H = bArr;
        this.f23741d = 1;
    }

    /* JADX INFO: renamed from: c */
    public final void m12475c() {
        int i11 = this.f23741d;
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("SM2Signer needs to be initialized");
            }
        } else {
            byte[] bArr = this.f23737H;
            this.f23739b.mo11227e(0, bArr.length, bArr);
            this.f23741d = 2;
        }
    }

    @Override // h00.InterfaceC5249l0
    /* JADX INFO: renamed from: d */
    public final void mo1366d(byte b9) {
        m12475c();
        this.f23739b.mo11226d(b9);
    }

    @Override // h00.InterfaceC5249l0
    /* JADX INFO: renamed from: e */
    public final void mo1367e(int i11, int i12, byte[] bArr) {
        m12475c();
        this.f23739b.mo11227e(i11, i12, bArr);
    }

    /* JADX INFO: renamed from: f */
    public final void m12476f() {
        int i11 = this.f23741d;
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("SM2Signer needs to be initialized");
            }
            this.f23739b.reset();
            this.f23741d = 1;
        }
    }

    /* JADX INFO: renamed from: g */
    public final boolean m12477g(BigInteger bigInteger, BigInteger bigInteger2) {
        String str;
        BigInteger bigInteger3 = this.f23742e.f5643d;
        BigInteger bigInteger4 = InterfaceC5995a.f26860y0;
        int iCompareTo = bigInteger.compareTo(bigInteger4);
        Logger logger = f23736L;
        if (iCompareTo < 0 || bigInteger.compareTo(bigInteger3) >= 0) {
            if (logger.isLoggable(Level.FINE)) {
                str = "SM2 signature verification failed: r out of range";
                logger.fine(str);
                return false;
            }
            return false;
        }
        if (bigInteger2.compareTo(bigInteger4) < 0 || bigInteger2.compareTo(bigInteger3) >= 0) {
            if (logger.isLoggable(Level.FINE)) {
                str = "SM2 signature verification failed: s out of range";
                logger.fine(str);
                return false;
            }
            return false;
        }
        AbstractC6492j abstractC6492j = this.f23739b;
        byte[] bArr = new byte[abstractC6492j.mo11228i()];
        abstractC6492j.mo11225c(0, bArr);
        BigInteger bigInteger5 = new BigInteger(1, bArr);
        BigInteger bigIntegerMod = bigInteger.add(bigInteger2).mod(bigInteger3);
        if (bigIntegerMod.equals(InterfaceC5995a.f26859x0)) {
            if (logger.isLoggable(Level.FINE)) {
                str = "SM2 signature verification failed: t equals zero";
                logger.fine(str);
                return false;
            }
            return false;
        }
        AbstractC6013p abstractC6013pM13816p = AbstractC5996a0.m13711J(this.f23742e.f5642c, bigInteger2, ((C1402y) this.f23744s).f5684c, bigIntegerMod).m13816p();
        if (!abstractC6013pM13816p.m13813l()) {
            abstractC6013pM13816p.m13806b();
            return bigInteger5.add(abstractC6013pM13816p.f26912b.mo13729L()).mod(bigInteger3).equals(bigInteger);
        }
        if (logger.isLoggable(Level.FINE)) {
            str = "SM2 signature verification failed: calculated point at infinity";
            logger.fine(str);
            return false;
        }
        return false;
    }

    @Override // h00.InterfaceC5249l0
    /* JADX INFO: renamed from: i */
    public final boolean mo1371i(byte[] bArr) {
        m12475c();
        try {
            BigInteger[] bigIntegerArrMo12439a = this.f23740c.mo12439a(this.f23742e.f5643d, bArr);
            return m12477g(bigIntegerArrMo12439a[0], bigIntegerArrMo12439a[1]);
        } catch (Exception e2) {
            Logger logger = f23736L;
            Level level = Level.FINE;
            if (logger.isLoggable(level)) {
                logger.log(level, "SM2 signature verification failed due to exception", (Throwable) e2);
            }
            return false;
        } finally {
            m12476f();
        }
    }

    @Override // h00.InterfaceC5249l0
    /* JADX INFO: renamed from: k */
    public final byte[] mo1373k() {
        m12475c();
        AbstractC6492j abstractC6492j = this.f23739b;
        byte[] bArr = new byte[abstractC6492j.mo11228i()];
        abstractC6492j.mo11225c(0, bArr);
        BigInteger bigInteger = this.f23742e.f5643d;
        BigInteger bigInteger2 = new BigInteger(1, bArr);
        BigInteger bigInteger3 = ((C1399x) this.f23744s).f5673c;
        C6014q c6014q = new C6014q(0);
        while (true) {
            BigInteger bigIntegerMo2241a = this.f23738a.mo2241a();
            AbstractC6013p abstractC6013pM13816p = c6014q.m13743w(this.f23742e.f5642c, bigIntegerMo2241a).m13816p();
            abstractC6013pM13816p.m13806b();
            BigInteger bigIntegerMod = bigInteger2.add(abstractC6013pM13816p.f26912b.mo13729L()).mod(bigInteger);
            BigInteger bigInteger4 = InterfaceC5995a.f26859x0;
            if (!bigIntegerMod.equals(bigInteger4) && !bigIntegerMod.add(bigIntegerMo2241a).equals(bigInteger)) {
                BigInteger bigIntegerMod2 = AbstractC1062b.m2611i(bigInteger, bigInteger3.add(InterfaceC5995a.f26860y0)).multiply(bigIntegerMo2241a.subtract(bigIntegerMod.multiply(bigInteger3)).mod(bigInteger)).mod(bigInteger);
                if (!bigIntegerMod2.equals(bigInteger4)) {
                    try {
                        try {
                            byte[] bArrMo12440b = this.f23740c.mo12440b(this.f23742e.f5643d, bigIntegerMod, bigIntegerMod2);
                            m12476f();
                            return bArrMo12440b;
                        } catch (Exception e2) {
                            throw new C5240h(e2, "unable to encode signature: " + e2.getMessage());
                        }
                    } catch (Throwable th2) {
                        m12476f();
                        throw th2;
                    }
                }
            }
        }
    }
}
