package org.bouncycastle.jcajce.provider.asymmetric.ecgost;

import c10.C1402y;
import f00.C4469b;
import f00.C4478f0;
import g00.C5003g;
import g00.C5005i;
import g00.C5007k;
import g20.InterfaceC5036c;
import h20.C5286c;
import h20.C5287d;
import h20.C5288e;
import j20.AbstractC6005h;
import j20.AbstractC6013p;
import java.io.IOException;
import java.math.BigInteger;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.EllipticCurve;
import org.bouncycastle.jcajce.provider.asymmetric.util.EC5Util;
import org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil;
import org.bouncycastle.jcajce.provider.asymmetric.util.KeyUtil;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import p410qz.AbstractC8741c;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8786r;
import p410qz.AbstractC8792t;
import p410qz.C8783q;
import p410qz.C8805x0;
import p410qz.InterfaceC8753g;
import p474u9.AbstractC10140h7;
import tz.AbstractC9929b;
import tz.C9933f;
import tz.InterfaceC9928a;

/* JADX INFO: loaded from: classes2.dex */
public class BCECGOST3410PublicKey implements ECPublicKey, InterfaceC5036c {

    /* JADX INFO: renamed from: a */
    public String f33026a;

    /* JADX INFO: renamed from: b */
    public transient C1402y f33027b;

    /* JADX INFO: renamed from: c */
    public transient ECParameterSpec f33028c;

    /* JADX INFO: renamed from: d */
    public transient AbstractC8774n f33029d;

    public BCECGOST3410PublicKey(C4478f0 c4478f0) {
        C8783q c8783qM18012F;
        this.f33026a = "ECGOST3410";
        AbstractC8741c abstractC8741c = c4478f0.f22023b;
        this.f33026a = "ECGOST3410";
        try {
            byte[] bArr = ((AbstractC8786r) AbstractC8792t.m18030y(abstractC8741c.m17954C())).f36714a;
            byte[] bArr2 = new byte[65];
            bArr2[0] = 4;
            for (int i11 = 1; i11 <= 32; i11++) {
                bArr2[i11] = bArr[32 - i11];
                bArr2[i11 + 32] = bArr[64 - i11];
            }
            InterfaceC8753g interfaceC8753g = c4478f0.f22022a.f21997b;
            if (interfaceC8753g instanceof C8783q) {
                c8783qM18012F = C8783q.m18012F(interfaceC8753g);
                this.f33029d = c8783qM18012F;
            } else {
                C9933f c9933fM19189q = C9933f.m19189q(interfaceC8753g);
                this.f33029d = c9933fM19189q;
                c8783qM18012F = c9933fM19189q.f40668a;
            }
            C5286c c5286cM19386a = AbstractC10140h7.m19386a(AbstractC9929b.m19186e(c8783qM18012F));
            AbstractC6005h abstractC6005h = c5286cM19386a.f24521a;
            EllipticCurve ellipticCurveM16731b = EC5Util.m16731b(abstractC6005h);
            this.f33027b = new C1402y(abstractC6005h.m13765g(bArr2), ECUtil.m16745e(null, c5286cM19386a));
            this.f33028c = new C5287d(AbstractC9929b.m19186e(c8783qM18012F), ellipticCurveM16731b, EC5Util.m16734e(c5286cM19386a.f24523c), c5286cM19386a.f24524d, c5286cM19386a.f24525e);
        } catch (IOException unused) {
            throw new IllegalArgumentException("error recovering public key");
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m16684b(byte[] bArr, int i11, BigInteger bigInteger) {
        byte[] byteArray = bigInteger.toByteArray();
        if (byteArray.length < 32) {
            byte[] bArr2 = new byte[32];
            System.arraycopy(byteArray, 0, bArr2, 32 - byteArray.length, byteArray.length);
            byteArray = bArr2;
        }
        for (int i12 = 0; i12 != 32; i12++) {
            bArr[i11 + i12] = byteArray[(byteArray.length - 1) - i12];
        }
    }

    /* JADX INFO: renamed from: a */
    public final C5288e m16685a() {
        ECParameterSpec eCParameterSpec = this.f33028c;
        return eCParameterSpec != null ? EC5Util.m16735f(eCParameterSpec) : BouncyCastleProvider.f33728c.mo16807b();
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC8753g m16686c() {
        if (this.f33029d == null) {
            ECParameterSpec eCParameterSpec = this.f33028c;
            if (eCParameterSpec instanceof C5287d) {
                this.f33029d = new C9933f(AbstractC9929b.m19187f(((C5287d) eCParameterSpec).f24520a), InterfaceC9928a.f40647o);
            }
        }
        return this.f33029d;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof BCECGOST3410PublicKey)) {
            return false;
        }
        BCECGOST3410PublicKey bCECGOST3410PublicKey = (BCECGOST3410PublicKey) obj;
        return this.f33027b.f5684c.m13807d(bCECGOST3410PublicKey.f33027b.f5684c) && m16685a().equals(bCECGOST3410PublicKey.m16685a());
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return this.f33026a;
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        InterfaceC8753g interfaceC8753gM16686c = m16686c();
        if (interfaceC8753gM16686c == null) {
            ECParameterSpec eCParameterSpec = this.f33028c;
            if (eCParameterSpec instanceof C5287d) {
                interfaceC8753gM16686c = new C9933f(AbstractC9929b.m19187f(((C5287d) eCParameterSpec).f24520a), InterfaceC9928a.f40647o);
            } else {
                AbstractC6005h abstractC6005hM16730a = EC5Util.m16730a(eCParameterSpec.getCurve());
                interfaceC8753gM16686c = new C5003g(new C5005i(abstractC6005hM16730a, new C5007k(EC5Util.m16732c(abstractC6005hM16730a, this.f33028c.getGenerator()), false), this.f33028c.getOrder(), BigInteger.valueOf(this.f33028c.getCofactor()), this.f33028c.getCurve().getSeed()));
            }
        }
        AbstractC6013p abstractC6013p = this.f33027b.f5684c;
        abstractC6013p.m13806b();
        BigInteger bigIntegerMo13729L = abstractC6013p.f26912b.mo13729L();
        BigInteger bigIntegerMo13729L2 = this.f33027b.f5684c.m13808e().mo13729L();
        byte[] bArr = new byte[64];
        m16684b(bArr, 0, bigIntegerMo13729L);
        m16684b(bArr, 32, bigIntegerMo13729L2);
        try {
            return KeyUtil.m16760c(new C4478f0(new C4469b(InterfaceC9928a.f40644l, interfaceC8753gM16686c), new C8805x0(bArr)));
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
        ECParameterSpec eCParameterSpec = this.f33028c;
        if (eCParameterSpec == null) {
            return null;
        }
        return EC5Util.m16735f(eCParameterSpec);
    }

    @Override // java.security.interfaces.ECKey
    public final ECParameterSpec getParams() {
        return this.f33028c;
    }

    @Override // g20.InterfaceC5036c
    public final AbstractC6013p getQ() {
        return this.f33028c == null ? this.f33027b.f5684c.m13816p().mo13784c() : this.f33027b.f5684c;
    }

    @Override // java.security.interfaces.ECPublicKey
    public final ECPoint getW() {
        return EC5Util.m16734e(this.f33027b.f5684c);
    }

    public final int hashCode() {
        return m16685a().hashCode() ^ this.f33027b.f5684c.hashCode();
    }

    public final String toString() {
        return ECUtil.m16751k(this.f33026a, this.f33027b.f5684c, m16685a());
    }
}
