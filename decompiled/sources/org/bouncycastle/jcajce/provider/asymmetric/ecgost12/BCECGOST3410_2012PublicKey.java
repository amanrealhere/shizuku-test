package org.bouncycastle.jcajce.provider.asymmetric.ecgost12;

import c10.C1402y;
import f00.C4469b;
import f00.C4478f0;
import g00.C5003g;
import g00.C5005i;
import g00.C5007k;
import g20.InterfaceC5036c;
import h20.C5287d;
import h20.C5288e;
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
import tz.AbstractC9929b;
import tz.C9933f;
import x10.InterfaceC11602a;

/* JADX INFO: loaded from: classes2.dex */
public class BCECGOST3410_2012PublicKey implements ECPublicKey, InterfaceC5036c {

    /* JADX INFO: renamed from: a */
    public String f33047a;

    /* JADX INFO: renamed from: b */
    public transient C1402y f33048b;

    /* JADX INFO: renamed from: c */
    public transient ECParameterSpec f33049c;

    /* JADX INFO: renamed from: d */
    public transient C9933f f33050d;

    /* JADX INFO: renamed from: b */
    public static void m16689b(int i11, int i12, BigInteger bigInteger, byte[] bArr) {
        byte[] byteArray = bigInteger.toByteArray();
        if (byteArray.length < i11) {
            byte[] bArr2 = new byte[i11];
            System.arraycopy(byteArray, 0, bArr2, i11 - byteArray.length, byteArray.length);
            byteArray = bArr2;
        }
        for (int i13 = 0; i13 != i11; i13++) {
            bArr[i12 + i13] = byteArray[(byteArray.length - 1) - i13];
        }
    }

    /* JADX INFO: renamed from: a */
    public final C5288e m16690a() {
        ECParameterSpec eCParameterSpec = this.f33049c;
        return eCParameterSpec != null ? EC5Util.m16735f(eCParameterSpec) : BouncyCastleProvider.f33728c.mo16807b();
    }

    /* JADX INFO: renamed from: c */
    public final C9933f m16691c() {
        C9933f c9933f;
        if (this.f33050d == null && (this.f33049c instanceof C5287d)) {
            AbstractC6013p abstractC6013p = this.f33048b.f5684c;
            abstractC6013p.m13806b();
            boolean z9 = abstractC6013p.f26912b.mo13729L().bitLength() > 256;
            C8783q c8783qM19187f = AbstractC9929b.m19187f(((C5287d) this.f33049c).f24520a);
            if (z9) {
                c9933f = new C9933f(c8783qM19187f, InterfaceC11602a.f44919b);
            } else {
                c9933f = (c8783qM19187f.m18033x(InterfaceC11602a.f44929l) || c8783qM19187f.m18033x(InterfaceC11602a.f44930m) || c8783qM19187f.m18033x(InterfaceC11602a.f44931n)) ? new C9933f(c8783qM19187f, null) : new C9933f(c8783qM19187f, InterfaceC11602a.f44918a);
            }
            this.f33050d = c9933f;
        }
        return this.f33050d;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof BCECGOST3410_2012PublicKey)) {
            return false;
        }
        BCECGOST3410_2012PublicKey bCECGOST3410_2012PublicKey = (BCECGOST3410_2012PublicKey) obj;
        return this.f33048b.f5684c.m13807d(bCECGOST3410_2012PublicKey.f33048b.f5684c) && m16690a().equals(bCECGOST3410_2012PublicKey.m16690a());
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return this.f33047a;
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        C8783q c8783q;
        int i11;
        AbstractC6013p abstractC6013p = this.f33048b.f5684c;
        abstractC6013p.m13806b();
        BigInteger bigIntegerMo13729L = abstractC6013p.f26912b.mo13729L();
        BigInteger bigIntegerMo13729L2 = this.f33048b.f5684c.m13808e().mo13729L();
        boolean z9 = bigIntegerMo13729L.bitLength() > 256;
        InterfaceC8753g interfaceC8753gM16691c = m16691c();
        if (interfaceC8753gM16691c == null) {
            ECParameterSpec eCParameterSpec = this.f33049c;
            if (eCParameterSpec instanceof C5287d) {
                C8783q c8783qM19187f = AbstractC9929b.m19187f(((C5287d) eCParameterSpec).f24520a);
                if (z9) {
                    interfaceC8753gM16691c = new C9933f(c8783qM19187f, InterfaceC11602a.f44919b);
                } else {
                    interfaceC8753gM16691c = (c8783qM19187f.m18033x(InterfaceC11602a.f44929l) || c8783qM19187f.m18033x(InterfaceC11602a.f44930m) || c8783qM19187f.m18033x(InterfaceC11602a.f44931n)) ? new C9933f(c8783qM19187f, null) : new C9933f(c8783qM19187f, InterfaceC11602a.f44918a);
                }
            } else {
                AbstractC6005h abstractC6005hM16730a = EC5Util.m16730a(eCParameterSpec.getCurve());
                interfaceC8753gM16691c = new C5003g(new C5005i(abstractC6005hM16730a, new C5007k(EC5Util.m16732c(abstractC6005hM16730a, this.f33049c.getGenerator()), false), this.f33049c.getOrder(), BigInteger.valueOf(this.f33049c.getCofactor()), this.f33049c.getCurve().getSeed()));
            }
        }
        int i12 = 64;
        if (z9) {
            c8783q = InterfaceC11602a.f44923f;
            i11 = 64;
            i12 = 128;
        } else {
            c8783q = InterfaceC11602a.f44922e;
            i11 = 32;
        }
        byte[] bArr = new byte[i12];
        int i13 = i12 / 2;
        m16689b(i13, 0, bigIntegerMo13729L, bArr);
        m16689b(i13, i11, bigIntegerMo13729L2, bArr);
        try {
            return KeyUtil.m16760c(new C4478f0(new C4469b(c8783q, interfaceC8753gM16691c), new C8805x0(bArr)));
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
        ECParameterSpec eCParameterSpec = this.f33049c;
        if (eCParameterSpec == null) {
            return null;
        }
        return EC5Util.m16735f(eCParameterSpec);
    }

    @Override // java.security.interfaces.ECKey
    public final ECParameterSpec getParams() {
        return this.f33049c;
    }

    @Override // g20.InterfaceC5036c
    public final AbstractC6013p getQ() {
        return this.f33049c == null ? this.f33048b.f5684c.m13816p().mo13784c() : this.f33048b.f5684c;
    }

    @Override // java.security.interfaces.ECPublicKey
    public final ECPoint getW() {
        return EC5Util.m16734e(this.f33048b.f5684c);
    }

    public final int hashCode() {
        return m16690a().hashCode() ^ this.f33048b.f5684c.hashCode();
    }

    public final String toString() {
        return ECUtil.m16751k(this.f33047a, this.f33048b.f5684c, m16690a());
    }
}
