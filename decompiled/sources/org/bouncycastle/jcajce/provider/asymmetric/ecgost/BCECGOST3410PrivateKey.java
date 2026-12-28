package org.bouncycastle.jcajce.provider.asymmetric.ecgost;

import b50.AbstractC1062b;
import f00.C4469b;
import g00.C5003g;
import g00.C5005i;
import g00.C5007k;
import g20.InterfaceC5035b;
import g20.InterfaceC5041h;
import h20.C5286c;
import h20.C5287d;
import h20.C5288e;
import j20.AbstractC6005h;
import java.io.IOException;
import java.math.BigInteger;
import java.security.interfaces.ECPrivateKey;
import java.security.spec.ECParameterSpec;
import java.util.Enumeration;
import org.bouncycastle.jcajce.provider.asymmetric.util.EC5Util;
import org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil;
import org.bouncycastle.jcajce.provider.asymmetric.util.PKCS12BagAttributeCarrierImpl;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import p410qz.AbstractC8741c;
import p410qz.AbstractC8771m;
import p410qz.AbstractC8786r;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.AbstractC8804x;
import p410qz.C8768l;
import p410qz.C8783q;
import p410qz.C8805x0;
import p410qz.InterfaceC8753g;
import p474u9.AbstractC10140h7;
import p522w9.AbstractC11327u0;
import p599yz.C12918q;
import p625zz.C13228a;
import tz.AbstractC9929b;
import tz.C9933f;
import tz.InterfaceC9928a;

/* JADX INFO: loaded from: classes2.dex */
public class BCECGOST3410PrivateKey implements ECPrivateKey, InterfaceC5035b, InterfaceC5041h {

    /* JADX INFO: renamed from: b */
    public transient InterfaceC8753g f33021b;

    /* JADX INFO: renamed from: c */
    public transient BigInteger f33022c;

    /* JADX INFO: renamed from: d */
    public transient ECParameterSpec f33023d;

    /* JADX INFO: renamed from: e */
    public transient AbstractC8741c f33024e;

    /* JADX INFO: renamed from: a */
    public String f33020a = "ECGOST3410";

    /* JADX INFO: renamed from: f */
    public transient PKCS12BagAttributeCarrierImpl f33025f = new PKCS12BagAttributeCarrierImpl();

    /* JADX WARN: Code duplicated, block: B:32:0x0106  */
    /* JADX WARN: Code duplicated, block: B:34:0x0111  */
    public BCECGOST3410PrivateKey(C12918q c12918q) {
        ECParameterSpec eCParameterSpec;
        AbstractC8792t abstractC8792tM22411s;
        InterfaceC8753g interfaceC8753g = c12918q.f47790b.f21997b;
        AbstractC8792t abstractC8792tMo2505f = interfaceC8753g.mo2505f();
        if ((abstractC8792tMo2505f instanceof AbstractC8801w) && (AbstractC8801w.m18046D(abstractC8792tMo2505f).size() == 2 || AbstractC8801w.m18046D(abstractC8792tMo2505f).size() == 3)) {
            C9933f c9933fM19189q = C9933f.m19189q(interfaceC8753g);
            this.f33021b = c9933fM19189q;
            C5286c c5286cM19386a = AbstractC10140h7.m19386a(AbstractC9929b.m19186e(c9933fM19189q.f40668a));
            this.f33023d = new C5287d(AbstractC9929b.m19186e(c9933fM19189q.f40668a), EC5Util.m16731b(c5286cM19386a.f24521a), EC5Util.m16734e(c5286cM19386a.f24523c), c5286cM19386a.f24524d, c5286cM19386a.f24525e);
            AbstractC8792t abstractC8792tM22411s2 = c12918q.m22411s();
            if (abstractC8792tM22411s2 instanceof C8768l) {
                this.f33022c = C8768l.m17994B(abstractC8792tM22411s2).m17998C();
                return;
            }
            byte[] bArr = AbstractC8786r.m18027B(abstractC8792tM22411s2).f36714a;
            byte[] bArr2 = new byte[bArr.length];
            for (int i11 = 0; i11 != bArr.length; i11++) {
                bArr2[i11] = bArr[(bArr.length - 1) - i11];
            }
            this.f33022c = new BigInteger(1, bArr2);
            return;
        }
        AbstractC8792t abstractC8792t = C5003g.m12418q(interfaceC8753g).f23585a;
        if (!(abstractC8792t instanceof C8783q)) {
            if (abstractC8792t instanceof AbstractC8771m) {
                this.f33023d = null;
            } else {
                C5005i c5005iM12419q = C5005i.m12419q(abstractC8792t);
                AbstractC6005h abstractC6005h = c5005iM12419q.f23591b.f23586a;
                c5005iM12419q.m12420r();
                eCParameterSpec = new ECParameterSpec(EC5Util.m16731b(abstractC6005h), EC5Util.m16734e(c5005iM12419q.f23592c.m12423q()), c5005iM12419q.f23593d, c5005iM12419q.f23594e.intValue());
            }
            abstractC8792tM22411s = c12918q.m22411s();
            if (abstractC8792tM22411s instanceof C8768l) {
                this.f33022c = C8768l.m17994B(abstractC8792tM22411s).m17999D();
                return;
            }
            C13228a c13228aM22702q = C13228a.m22702q(abstractC8792tM22411s);
            this.f33022c = c13228aM22702q.m22703r();
            this.f33024e = c13228aM22702q.m22705t();
        }
        C8783q c8783qM18012F = C8783q.m18012F(abstractC8792t);
        C5005i c5005iM16746f = ECUtil.m16746f(c8783qM18012F);
        if (c5005iM16746f == null) {
            throw new IllegalStateException();
        }
        String strM20575d = AbstractC11327u0.m20575d(c8783qM18012F);
        AbstractC6005h abstractC6005h2 = c5005iM16746f.f23591b.f23586a;
        c5005iM16746f.m12420r();
        eCParameterSpec = new C5287d(strM20575d, EC5Util.m16731b(abstractC6005h2), EC5Util.m16734e(c5005iM16746f.f23592c.m12423q()), c5005iM16746f.f23593d, c5005iM16746f.f23594e);
        this.f33023d = eCParameterSpec;
        abstractC8792tM22411s = c12918q.m22411s();
        if (abstractC8792tM22411s instanceof C8768l) {
            this.f33022c = C8768l.m17994B(abstractC8792tM22411s).m17999D();
            return;
        }
        C13228a c13228aM22702q2 = C13228a.m22702q(abstractC8792tM22411s);
        this.f33022c = c13228aM22702q2.m22703r();
        this.f33024e = c13228aM22702q2.m22705t();
    }

    /* JADX INFO: renamed from: a */
    public final C5288e m16683a() {
        ECParameterSpec eCParameterSpec = this.f33023d;
        return eCParameterSpec != null ? EC5Util.m16735f(eCParameterSpec) : BouncyCastleProvider.f33728c.mo16807b();
    }

    @Override // g20.InterfaceC5041h
    /* JADX INFO: renamed from: c */
    public final InterfaceC8753g mo12515c(C8783q c8783q) {
        return this.f33025f.mo12515c(c8783q);
    }

    @Override // g20.InterfaceC5041h
    /* JADX INFO: renamed from: d */
    public final void mo12516d(C8783q c8783q, InterfaceC8753g interfaceC8753g) {
        this.f33025f.mo12516d(c8783q, interfaceC8753g);
    }

    @Override // g20.InterfaceC5041h
    /* JADX INFO: renamed from: e */
    public final Enumeration mo12517e() {
        return this.f33025f.f33319b.elements();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof BCECGOST3410PrivateKey)) {
            return false;
        }
        BCECGOST3410PrivateKey bCECGOST3410PrivateKey = (BCECGOST3410PrivateKey) obj;
        return m16683a().equals(bCECGOST3410PrivateKey.m16683a()) && AbstractC1062b.m2603a(Math.max((m16683a().f24524d.bitLength() + 7) / 8, (bCECGOST3410PrivateKey.m16683a().f24524d.bitLength() + 7) / 8), this.f33022c, bCECGOST3410PrivateKey.f33022c);
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return this.f33020a;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:24:0x00cc  */
    @Override // java.security.Key
    public final byte[] getEncoded() {
        C5003g c5003g;
        int iM16748h;
        AbstractC8741c abstractC8741c;
        C13228a c13228a;
        try {
            if (this.f33021b != null) {
                byte[] bArr = new byte[32];
                byte[] byteArray = this.f33022c.toByteArray();
                if (byteArray.length < 32) {
                    byte[] bArr2 = new byte[32];
                    System.arraycopy(byteArray, 0, bArr2, 32 - byteArray.length, byteArray.length);
                    byteArray = bArr2;
                }
                for (int i11 = 0; i11 != 32; i11++) {
                    bArr[i11] = byteArray[(byteArray.length - 1) - i11];
                }
                return new C12918q(new C4469b(InterfaceC9928a.f40644l, this.f33021b), new C8805x0(bArr), (AbstractC8804x) null, (byte[]) null).m18007m("DER");
            }
            ECParameterSpec eCParameterSpec = this.f33023d;
            if (!(eCParameterSpec instanceof C5287d)) {
                if (eCParameterSpec == null) {
                    c5003g = new C5003g();
                    iM16748h = ECUtil.m16748h(BouncyCastleProvider.f33728c, null, this.f33022c);
                } else {
                    AbstractC6005h abstractC6005hM16730a = EC5Util.m16730a(eCParameterSpec.getCurve());
                    c5003g = new C5003g(new C5005i(abstractC6005hM16730a, new C5007k(EC5Util.m16732c(abstractC6005hM16730a, this.f33023d.getGenerator()), false), this.f33023d.getOrder(), BigInteger.valueOf(this.f33023d.getCofactor()), this.f33023d.getCurve().getSeed()));
                }
                abstractC8741c = this.f33024e;
                if (abstractC8741c != null) {
                    c13228a = new C13228a(iM16748h, this.f33022c, abstractC8741c, c5003g);
                } else {
                    c13228a = new C13228a(iM16748h, this.f33022c, null, c5003g);
                }
                return new C12918q(new C4469b(InterfaceC9928a.f40644l, c5003g.f23585a), c13228a.f48516a, (AbstractC8804x) null, (byte[]) null).m18007m("DER");
            }
            C8783q c8783qM16747g = ECUtil.m16747g(((C5287d) eCParameterSpec).f24520a);
            if (c8783qM16747g == null) {
                c8783qM16747g = new C8783q(((C5287d) this.f33023d).f24520a);
            }
            c5003g = new C5003g(c8783qM16747g);
            iM16748h = ECUtil.m16748h(BouncyCastleProvider.f33728c, this.f33023d.getOrder(), this.f33022c);
            abstractC8741c = this.f33024e;
            if (abstractC8741c != null) {
                c13228a = new C13228a(iM16748h, this.f33022c, abstractC8741c, c5003g);
            } else {
                c13228a = new C13228a(iM16748h, this.f33022c, null, c5003g);
            }
            return new C12918q(new C4469b(InterfaceC9928a.f40644l, c5003g.f23585a), c13228a.f48516a, (AbstractC8804x) null, (byte[]) null).m18007m("DER");
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "PKCS#8";
    }

    @Override // g20.InterfaceC5034a
    public final C5288e getParameters() {
        ECParameterSpec eCParameterSpec = this.f33023d;
        if (eCParameterSpec == null) {
            return null;
        }
        return EC5Util.m16735f(eCParameterSpec);
    }

    @Override // java.security.interfaces.ECKey
    public final ECParameterSpec getParams() {
        return this.f33023d;
    }

    @Override // java.security.interfaces.ECPrivateKey
    public final BigInteger getS() {
        return this.f33022c;
    }

    public final int hashCode() {
        return ECUtil.m16749i(this.f33022c, m16683a());
    }

    @Override // g20.InterfaceC5035b
    /* JADX INFO: renamed from: m */
    public final BigInteger mo12514m() {
        return this.f33022c;
    }

    public final String toString() {
        return ECUtil.m16750j(this.f33020a, this.f33022c, m16683a());
    }
}
