package org.bouncycastle.jcajce.provider.asymmetric.dstu;

import b00.C0969d;
import b00.InterfaceC0970e;
import c10.C1402y;
import f00.C4469b;
import f00.C4478f0;
import g00.C5003g;
import g00.C5005i;
import g00.C5007k;
import g20.InterfaceC5036c;
import h20.C5287d;
import h20.C5288e;
import j20.AbstractC5996a0;
import j20.AbstractC6005h;
import j20.AbstractC6013p;
import java.io.IOException;
import java.math.BigInteger;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import org.bouncycastle.jcajce.provider.asymmetric.util.EC5Util;
import org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil;
import org.bouncycastle.jcajce.provider.asymmetric.util.KeyUtil;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import p410qz.C8783q;
import p410qz.C8805x0;
import p410qz.InterfaceC8753g;
import p474u9.AbstractC10187m;

/* JADX INFO: loaded from: classes2.dex */
public class BCDSTU4145PublicKey implements ECPublicKey, InterfaceC5036c {

    /* JADX INFO: renamed from: a */
    public String f32943a;

    /* JADX INFO: renamed from: b */
    public transient C1402y f32944b;

    /* JADX INFO: renamed from: c */
    public transient ECParameterSpec f32945c;

    /* JADX INFO: renamed from: d */
    public transient C0969d f32946d;

    /* JADX INFO: renamed from: b */
    public static void m16668b(byte[] bArr) {
        for (int i11 = 0; i11 < bArr.length / 2; i11++) {
            byte b9 = bArr[i11];
            bArr[i11] = bArr[(bArr.length - 1) - i11];
            bArr[(bArr.length - 1) - i11] = b9;
        }
    }

    /* JADX INFO: renamed from: a */
    public final C5288e m16669a() {
        ECParameterSpec eCParameterSpec = this.f32945c;
        return eCParameterSpec != null ? EC5Util.m16735f(eCParameterSpec) : BouncyCastleProvider.f33728c.mo16807b();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof BCDSTU4145PublicKey)) {
            return false;
        }
        BCDSTU4145PublicKey bCDSTU4145PublicKey = (BCDSTU4145PublicKey) obj;
        return this.f32944b.f5684c.m13807d(bCDSTU4145PublicKey.f32944b.f5684c) && m16669a().equals(bCDSTU4145PublicKey.m16669a());
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return this.f32943a;
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        InterfaceC8753g c5003g = this.f32946d;
        if (c5003g == null) {
            ECParameterSpec eCParameterSpec = this.f32945c;
            if (eCParameterSpec instanceof C5287d) {
                c5003g = new C0969d(new C8783q(((C5287d) this.f32945c).f24520a));
            } else {
                AbstractC6005h abstractC6005hM16730a = EC5Util.m16730a(eCParameterSpec.getCurve());
                c5003g = new C5003g(new C5005i(abstractC6005hM16730a, new C5007k(EC5Util.m16732c(abstractC6005hM16730a, this.f32945c.getGenerator()), false), this.f32945c.getOrder(), BigInteger.valueOf(this.f32945c.getCofactor()), this.f32945c.getCurve().getSeed()));
            }
        }
        AbstractC6013p abstractC6013pM13816p = this.f32944b.f5684c.m13816p();
        abstractC6013pM13816p.m13806b();
        AbstractC5996a0 abstractC5996a0 = abstractC6013pM13816p.f26912b;
        int iMo13735j = abstractC5996a0.mo13735j();
        byte[] bArr = new byte[iMo13735j];
        abstractC5996a0.mo13734g(0, bArr);
        if (!abstractC5996a0.mo13740t()) {
            int i11 = iMo13735j - 1;
            if (AbstractC10187m.m19466b(abstractC6013pM13816p.m13808e().mo13733f(abstractC5996a0)).mo13739s()) {
                bArr[i11] = (byte) (bArr[i11] | 1);
            } else {
                bArr[i11] = (byte) (bArr[i11] & 254);
            }
        }
        try {
            return KeyUtil.m16760c(new C4478f0(new C4469b(InterfaceC0970e.f4067b, c5003g), new C8805x0(bArr)));
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "X.509";
    }

    @Override // g20.InterfaceC5034a
    public final C5288e getParameters() {
        ECParameterSpec eCParameterSpec = this.f32945c;
        if (eCParameterSpec == null) {
            return null;
        }
        return EC5Util.m16735f(eCParameterSpec);
    }

    @Override // java.security.interfaces.ECKey
    public final ECParameterSpec getParams() {
        return this.f32945c;
    }

    @Override // g20.InterfaceC5036c
    public final AbstractC6013p getQ() {
        AbstractC6013p abstractC6013p = this.f32944b.f5684c;
        return this.f32945c == null ? abstractC6013p.m13816p().mo13784c() : abstractC6013p;
    }

    @Override // java.security.interfaces.ECPublicKey
    public final ECPoint getW() {
        return EC5Util.m16734e(this.f32944b.f5684c);
    }

    public final int hashCode() {
        return m16669a().hashCode() ^ this.f32944b.f5684c.hashCode();
    }

    public final String toString() {
        return ECUtil.m16751k(this.f32943a, this.f32944b.f5684c, m16669a());
    }
}
