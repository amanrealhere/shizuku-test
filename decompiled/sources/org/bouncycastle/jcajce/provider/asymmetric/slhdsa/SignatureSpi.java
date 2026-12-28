package org.bouncycastle.jcajce.provider.asymmetric.slhdsa;

import b50.AbstractC1064d;
import c10.C1341d1;
import c10.C1347f1;
import c10.C1380q1;
import c10.C1386s1;
import c10.C1389t1;
import g10.C5029n;
import h00.InterfaceC5238g;
import i10.AbstractC5603e;
import java.io.ByteArrayOutputStream;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.SignatureException;
import org.bouncycastle.jcajce.provider.asymmetric.util.BaseDeterministicOrRandomSignature;

/* JADX INFO: loaded from: classes2.dex */
public class SignatureSpi extends BaseDeterministicOrRandomSignature {

    /* JADX INFO: renamed from: g */
    public final ByteArrayOutputStream f33293g = new ByteArrayOutputStream();

    /* JADX INFO: renamed from: h */
    public final C5029n f33294h;

    public static class Direct extends SignatureSpi {
        public Direct() {
            super(new C5029n());
        }
    }

    public SignatureSpi(C5029n c5029n) {
        this.f33294h = c5029n;
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseDeterministicOrRandomSignature
    /* JADX INFO: renamed from: b */
    public final void mo16711b(boolean z9, InterfaceC5238g interfaceC5238g) {
        C1380q1 c1380q1;
        boolean z11 = interfaceC5238g instanceof C1341d1;
        C5029n c5029n = this.f33294h;
        if (z11) {
            c5029n.getClass();
            C1341d1 c1341d1 = (C1341d1) interfaceC5238g;
            InterfaceC5238g interfaceC5238g2 = c1341d1.f5511a;
            byte[] bArr = c1341d1.f5512b;
            int length = bArr.length;
            if (length > 255) {
                throw new IllegalArgumentException("context too long");
            }
            byte[] bArr2 = new byte[length + 2];
            c5029n.f23727a = bArr2;
            bArr2[0] = 0;
            bArr2[1] = (byte) length;
            if (bArr.length != length) {
                throw new IllegalArgumentException("len");
            }
            System.arraycopy(bArr, 0, bArr2, 2, length);
            interfaceC5238g = interfaceC5238g2;
        } else {
            c5029n.f23727a = C5029n.f23726j;
        }
        if (z9) {
            c5029n.f23729c = null;
            if (interfaceC5238g instanceof C1347f1) {
                C1347f1 c1347f1 = (C1347f1) interfaceC5238g;
                c5029n.f23730d = (C1386s1) c1347f1.f5522b;
                c5029n.f23731e = c1347f1.f5521a;
            } else {
                c5029n.f23730d = (C1386s1) interfaceC5238g;
                c5029n.f23731e = null;
            }
            c5029n.f23734h = AbstractC1064d.m2647h(c5029n.f23730d.f5648c.f5638b);
            c5029n.f23735i = AbstractC1064d.m2647h(c5029n.f23730d.f5648c.f5639c);
            c5029n.f23732f = AbstractC1064d.m2647h(c5029n.f23730d.f5649d.f5638b);
            c5029n.f23733g = AbstractC1064d.m2647h(c5029n.f23730d.f5649d.f5639c);
            c1380q1 = (C1380q1) c5029n.f23730d.f220b;
            c5029n.f23728b = new byte[c1380q1.f5629b.m3053c()];
        } else {
            C1389t1 c1389t1 = (C1389t1) interfaceC5238g;
            c5029n.f23729c = c1389t1;
            c5029n.f23730d = null;
            c5029n.f23731e = null;
            c5029n.f23734h = null;
            c5029n.f23735i = null;
            c5029n.f23732f = AbstractC1064d.m2647h(c1389t1.f5654c);
            c5029n.f23733g = AbstractC1064d.m2647h(c5029n.f23729c.f5655d);
            c1380q1 = (C1380q1) c5029n.f23729c.f220b;
        }
        if (c1380q1.f5630c != 0) {
            throw new IllegalArgumentException("\"pure\" slh-dsa must use non pre-hash parameters");
        }
        this.f33293g.reset();
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseDeterministicOrRandomSignature
    /* JADX INFO: renamed from: c */
    public final void mo16712c(PrivateKey privateKey, SecureRandom secureRandom) throws InvalidKeyException {
        ((java.security.SignatureSpi) this).appRandom = secureRandom;
        if (!(privateKey instanceof BCSLHDSAPrivateKey)) {
            throw new InvalidKeyException("unknown private key passed to SLH-DSA");
        }
        this.f33309e = ((BCSLHDSAPrivateKey) privateKey).f33282a;
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseDeterministicOrRandomSignature
    /* JADX INFO: renamed from: d */
    public final void mo16713d(byte b9) {
        this.f33293g.write(b9);
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseDeterministicOrRandomSignature
    /* JADX INFO: renamed from: e */
    public final void mo16714e(int i11, int i12, byte[] bArr) {
        this.f33293g.write(bArr, i11, i12);
    }

    @Override // java.security.SignatureSpi
    public final byte[] engineSign() throws SignatureException {
        ByteArrayOutputStream byteArrayOutputStream = this.f33293g;
        if (!(this.f33309e instanceof C1386s1)) {
            throw new SignatureException("engine initialized for verification");
        }
        try {
            try {
                byte[] bArrM12473a = this.f33294h.m12473a(byteArrayOutputStream.toByteArray());
                this.f33310f = true;
                byteArrayOutputStream.reset();
                return bArrM12473a;
            } catch (Exception e2) {
                throw new SignatureException(e2.toString());
            }
        } catch (Throwable th2) {
            this.f33310f = true;
            byteArrayOutputStream.reset();
            throw th2;
        }
    }

    @Override // java.security.SignatureSpi
    public final boolean engineVerify(byte[] bArr) throws SignatureException {
        ByteArrayOutputStream byteArrayOutputStream = this.f33293g;
        if (!(this.f33309e instanceof C1389t1)) {
            throw new SignatureException("engine initialized for signing");
        }
        try {
            C5029n c5029n = this.f33294h;
            return AbstractC5603e.m13119i((C1380q1) c5029n.f23729c.f220b, c5029n.f23732f, c5029n.f23733g, c5029n.f23727a, byteArrayOutputStream.toByteArray(), bArr);
        } finally {
            this.f33310f = true;
            byteArrayOutputStream.reset();
        }
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseDeterministicOrRandomSignature
    /* JADX INFO: renamed from: f */
    public final void mo16715f(PublicKey publicKey) throws InvalidKeyException {
        if (!(publicKey instanceof BCSLHDSAPublicKey)) {
            throw new InvalidKeyException("unknown public key passed to SLH-DSA");
        }
        this.f33309e = ((BCSLHDSAPublicKey) publicKey).f33284a;
    }
}
