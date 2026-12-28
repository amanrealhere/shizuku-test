package org.bouncycastle.jcajce.provider.asymmetric.dstu;

import b00.InterfaceC0970e;
import b50.AbstractC1062b;
import f00.C4469b;
import g00.C5003g;
import g00.C5005i;
import g00.C5007k;
import g00.InterfaceC5009m;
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
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.AbstractC8804x;
import p410qz.C8783q;
import p410qz.InterfaceC8753g;
import p599yz.C12918q;
import p625zz.C13228a;

/* JADX INFO: loaded from: classes2.dex */
public class BCDSTU4145PrivateKey implements ECPrivateKey, InterfaceC5035b, InterfaceC5041h {

    /* JADX INFO: renamed from: a */
    public String f32938a;

    /* JADX INFO: renamed from: b */
    public transient BigInteger f32939b;

    /* JADX INFO: renamed from: c */
    public transient ECParameterSpec f32940c;

    /* JADX INFO: renamed from: d */
    public transient AbstractC8741c f32941d;

    /* JADX INFO: renamed from: e */
    public transient PKCS12BagAttributeCarrierImpl f32942e;

    /* JADX INFO: renamed from: b */
    public static void m16666b(byte[] bArr) {
        for (int i11 = 0; i11 < bArr.length / 2; i11++) {
            byte b9 = bArr[i11];
            bArr[i11] = bArr[(bArr.length - 1) - i11];
            bArr[(bArr.length - 1) - i11] = b9;
        }
    }

    /* JADX INFO: renamed from: a */
    public final C5288e m16667a() {
        ECParameterSpec eCParameterSpec = this.f32940c;
        return eCParameterSpec != null ? EC5Util.m16735f(eCParameterSpec) : BouncyCastleProvider.f33728c.mo16807b();
    }

    @Override // g20.InterfaceC5041h
    /* JADX INFO: renamed from: c */
    public final InterfaceC8753g mo12515c(C8783q c8783q) {
        return this.f32942e.mo12515c(c8783q);
    }

    @Override // g20.InterfaceC5041h
    /* JADX INFO: renamed from: d */
    public final void mo12516d(C8783q c8783q, InterfaceC8753g interfaceC8753g) {
        this.f32942e.mo12516d(c8783q, interfaceC8753g);
    }

    @Override // g20.InterfaceC5041h
    /* JADX INFO: renamed from: e */
    public final Enumeration mo12517e() {
        return this.f32942e.f33319b.elements();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof BCDSTU4145PrivateKey)) {
            return false;
        }
        BCDSTU4145PrivateKey bCDSTU4145PrivateKey = (BCDSTU4145PrivateKey) obj;
        return m16667a().equals(bCDSTU4145PrivateKey.m16667a()) && AbstractC1062b.m2603a(Math.max((m16667a().f24524d.bitLength() + 7) / 8, (bCDSTU4145PrivateKey.m16667a().f24524d.bitLength() + 7) / 8), this.f32939b, bCDSTU4145PrivateKey.f32939b);
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return this.f32938a;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0084  */
    /* JADX WARN: Code duplicated, block: B:15:0x008a  */
    /* JADX WARN: Code duplicated, block: B:19:0x009d A[Catch: IOException -> 0x00bd, TRY_ENTER, TryCatch #0 {IOException -> 0x00bd, blocks: (B:16:0x008f, B:19:0x009d, B:21:0x00b6, B:20:0x00aa), top: B:24:0x008f }] */
    /* JADX WARN: Code duplicated, block: B:20:0x00aa A[Catch: IOException -> 0x00bd, TryCatch #0 {IOException -> 0x00bd, blocks: (B:16:0x008f, B:19:0x009d, B:21:0x00b6, B:20:0x00aa), top: B:24:0x008f }] */
    @Override // java.security.Key
    public final byte[] getEncoded() {
        C5003g c5003g;
        int iM16748h;
        AbstractC8741c abstractC8741c;
        C13228a c13228a;
        AbstractC8801w abstractC8801w;
        boolean zEquals;
        AbstractC8792t abstractC8792t;
        C12918q c12918q;
        ECParameterSpec eCParameterSpec = this.f32940c;
        try {
            if (!(eCParameterSpec instanceof C5287d)) {
                if (eCParameterSpec == null) {
                    c5003g = new C5003g();
                    iM16748h = ECUtil.m16748h(BouncyCastleProvider.f33728c, null, this.f32939b);
                } else {
                    AbstractC6005h abstractC6005hM16730a = EC5Util.m16730a(eCParameterSpec.getCurve());
                    c5003g = new C5003g(new C5005i(abstractC6005hM16730a, new C5007k(EC5Util.m16732c(abstractC6005hM16730a, this.f32940c.getGenerator()), false), this.f32940c.getOrder(), BigInteger.valueOf(this.f32940c.getCofactor()), this.f32940c.getCurve().getSeed()));
                }
                abstractC8741c = this.f32941d;
                if (abstractC8741c != null) {
                    c13228a = new C13228a(iM16748h, this.f32939b, abstractC8741c, c5003g);
                } else {
                    c13228a = new C13228a(iM16748h, this.f32939b, null, c5003g);
                }
                abstractC8801w = c13228a.f48516a;
                zEquals = this.f32938a.equals("DSTU4145");
                abstractC8792t = c5003g.f23585a;
                if (zEquals) {
                    c12918q = new C12918q(new C4469b(InterfaceC0970e.f4067b, abstractC8792t), abstractC8801w, (AbstractC8804x) null, (byte[]) null);
                } else {
                    c12918q = new C12918q(new C4469b(InterfaceC5009m.f23604C, abstractC8792t), abstractC8801w, (AbstractC8804x) null, (byte[]) null);
                }
                return c12918q.m18007m("DER");
            }
            C8783q c8783qM16747g = ECUtil.m16747g(((C5287d) eCParameterSpec).f24520a);
            if (c8783qM16747g == null) {
                c8783qM16747g = new C8783q(((C5287d) this.f32940c).f24520a);
            }
            c5003g = new C5003g(c8783qM16747g);
            abstractC8801w = c13228a.f48516a;
            zEquals = this.f32938a.equals("DSTU4145");
            abstractC8792t = c5003g.f23585a;
            if (zEquals) {
                c12918q = new C12918q(new C4469b(InterfaceC0970e.f4067b, abstractC8792t), abstractC8801w, (AbstractC8804x) null, (byte[]) null);
            } else {
                c12918q = new C12918q(new C4469b(InterfaceC5009m.f23604C, abstractC8792t), abstractC8801w, (AbstractC8804x) null, (byte[]) null);
            }
            return c12918q.m18007m("DER");
        } catch (IOException unused) {
            return null;
        }
        iM16748h = ECUtil.m16748h(BouncyCastleProvider.f33728c, this.f32940c.getOrder(), this.f32939b);
        abstractC8741c = this.f32941d;
        if (abstractC8741c != null) {
            c13228a = new C13228a(iM16748h, this.f32939b, abstractC8741c, c5003g);
        } else {
            c13228a = new C13228a(iM16748h, this.f32939b, null, c5003g);
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "PKCS#8";
    }

    @Override // g20.InterfaceC5034a
    public final C5288e getParameters() {
        ECParameterSpec eCParameterSpec = this.f32940c;
        if (eCParameterSpec == null) {
            return null;
        }
        return EC5Util.m16735f(eCParameterSpec);
    }

    @Override // java.security.interfaces.ECKey
    public final ECParameterSpec getParams() {
        return this.f32940c;
    }

    @Override // java.security.interfaces.ECPrivateKey
    public final BigInteger getS() {
        return this.f32939b;
    }

    public final int hashCode() {
        return ECUtil.m16749i(this.f32939b, m16667a());
    }

    @Override // g20.InterfaceC5035b
    /* JADX INFO: renamed from: m */
    public final BigInteger mo12514m() {
        return this.f32939b;
    }

    public final String toString() {
        return ECUtil.m16750j(this.f32938a, this.f32939b, m16667a());
    }
}
