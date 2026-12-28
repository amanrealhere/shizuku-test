package org.bouncycastle.jcajce.provider.asymmetric.ecgost12;

import b50.AbstractC1062b;
import f00.C4469b;
import g00.C5003g;
import g00.C5005i;
import g00.C5007k;
import g20.InterfaceC5035b;
import g20.InterfaceC5041h;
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
import p410qz.AbstractC8804x;
import p410qz.C8783q;
import p410qz.C8805x0;
import p410qz.InterfaceC8753g;
import p599yz.C12918q;
import p625zz.C13228a;
import tz.C9933f;
import x10.InterfaceC11602a;

/* JADX INFO: loaded from: classes2.dex */
public class BCECGOST3410_2012PrivateKey implements ECPrivateKey, InterfaceC5035b, InterfaceC5041h {

    /* JADX INFO: renamed from: a */
    public String f33041a;

    /* JADX INFO: renamed from: b */
    public transient C9933f f33042b;

    /* JADX INFO: renamed from: c */
    public transient BigInteger f33043c;

    /* JADX INFO: renamed from: d */
    public transient ECParameterSpec f33044d;

    /* JADX INFO: renamed from: e */
    public transient AbstractC8741c f33045e;

    /* JADX INFO: renamed from: f */
    public transient PKCS12BagAttributeCarrierImpl f33046f;

    /* JADX INFO: renamed from: a */
    public final C5288e m16688a() {
        ECParameterSpec eCParameterSpec = this.f33044d;
        return eCParameterSpec != null ? EC5Util.m16735f(eCParameterSpec) : BouncyCastleProvider.f33728c.mo16807b();
    }

    @Override // g20.InterfaceC5041h
    /* JADX INFO: renamed from: c */
    public final InterfaceC8753g mo12515c(C8783q c8783q) {
        return this.f33046f.mo12515c(c8783q);
    }

    @Override // g20.InterfaceC5041h
    /* JADX INFO: renamed from: d */
    public final void mo12516d(C8783q c8783q, InterfaceC8753g interfaceC8753g) {
        this.f33046f.mo12516d(c8783q, interfaceC8753g);
    }

    @Override // g20.InterfaceC5041h
    /* JADX INFO: renamed from: e */
    public final Enumeration mo12517e() {
        return this.f33046f.f33319b.elements();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof BCECGOST3410_2012PrivateKey)) {
            return false;
        }
        BCECGOST3410_2012PrivateKey bCECGOST3410_2012PrivateKey = (BCECGOST3410_2012PrivateKey) obj;
        return m16688a().equals(bCECGOST3410_2012PrivateKey.m16688a()) && AbstractC1062b.m2603a(Math.max((m16688a().f24524d.bitLength() + 7) / 8, (bCECGOST3410_2012PrivateKey.m16688a().f24524d.bitLength() + 7) / 8), this.f33043c, bCECGOST3410_2012PrivateKey.f33043c);
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return this.f33041a;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:34:0x00e3  */
    @Override // java.security.Key
    public final byte[] getEncoded() {
        C5003g c5003g;
        int iM16748h;
        AbstractC8741c abstractC8741c;
        C13228a c13228a;
        boolean z9 = this.f33043c.bitLength() > 256;
        C8783q c8783q = z9 ? InterfaceC11602a.f44923f : InterfaceC11602a.f44922e;
        int i11 = z9 ? 64 : 32;
        try {
            if (this.f33042b != null) {
                byte[] bArr = new byte[i11];
                byte[] byteArray = this.f33043c.toByteArray();
                if (byteArray.length < i11) {
                    byte[] bArr2 = new byte[i11];
                    System.arraycopy(byteArray, 0, bArr2, i11 - byteArray.length, byteArray.length);
                    byteArray = bArr2;
                }
                for (int i12 = 0; i12 != i11; i12++) {
                    bArr[i12] = byteArray[(byteArray.length - 1) - i12];
                }
                return new C12918q(new C4469b(c8783q, this.f33042b), new C8805x0(bArr), (AbstractC8804x) null, (byte[]) null).m18007m("DER");
            }
            ECParameterSpec eCParameterSpec = this.f33044d;
            if (!(eCParameterSpec instanceof C5287d)) {
                if (eCParameterSpec == null) {
                    c5003g = new C5003g();
                    iM16748h = ECUtil.m16748h(BouncyCastleProvider.f33728c, null, this.f33043c);
                } else {
                    AbstractC6005h abstractC6005hM16730a = EC5Util.m16730a(eCParameterSpec.getCurve());
                    c5003g = new C5003g(new C5005i(abstractC6005hM16730a, new C5007k(EC5Util.m16732c(abstractC6005hM16730a, this.f33044d.getGenerator()), false), this.f33044d.getOrder(), BigInteger.valueOf(this.f33044d.getCofactor()), this.f33044d.getCurve().getSeed()));
                }
                abstractC8741c = this.f33045e;
                if (abstractC8741c != null) {
                    c13228a = new C13228a(iM16748h, this.f33043c, abstractC8741c, c5003g);
                } else {
                    c13228a = new C13228a(iM16748h, this.f33043c, null, c5003g);
                }
                return new C12918q(new C4469b(c8783q, c5003g.f23585a), c13228a.f48516a, (AbstractC8804x) null, (byte[]) null).m18007m("DER");
            }
            C8783q c8783qM16747g = ECUtil.m16747g(((C5287d) eCParameterSpec).f24520a);
            if (c8783qM16747g == null) {
                c8783qM16747g = new C8783q(((C5287d) this.f33044d).f24520a);
            }
            c5003g = new C5003g(c8783qM16747g);
            iM16748h = ECUtil.m16748h(BouncyCastleProvider.f33728c, this.f33044d.getOrder(), this.f33043c);
            abstractC8741c = this.f33045e;
            if (abstractC8741c != null) {
                c13228a = new C13228a(iM16748h, this.f33043c, abstractC8741c, c5003g);
            } else {
                c13228a = new C13228a(iM16748h, this.f33043c, null, c5003g);
            }
            return new C12918q(new C4469b(c8783q, c5003g.f23585a), c13228a.f48516a, (AbstractC8804x) null, (byte[]) null).m18007m("DER");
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
        ECParameterSpec eCParameterSpec = this.f33044d;
        if (eCParameterSpec == null) {
            return null;
        }
        return EC5Util.m16735f(eCParameterSpec);
    }

    @Override // java.security.interfaces.ECKey
    public final ECParameterSpec getParams() {
        return this.f33044d;
    }

    @Override // java.security.interfaces.ECPrivateKey
    public final BigInteger getS() {
        return this.f33043c;
    }

    public final int hashCode() {
        return ECUtil.m16749i(this.f33043c, m16688a());
    }

    @Override // g20.InterfaceC5035b
    /* JADX INFO: renamed from: m */
    public final BigInteger mo12514m() {
        return this.f33043c;
    }

    public final String toString() {
        return ECUtil.m16750j(this.f33041a, this.f33043c, m16688a());
    }
}
