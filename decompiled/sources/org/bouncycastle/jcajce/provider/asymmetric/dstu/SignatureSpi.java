package org.bouncycastle.jcajce.provider.asymmetric.dstu;

import b00.C0969d;
import b50.AbstractC1064d;
import c10.AbstractC1333b;
import c10.C1347f1;
import f00.InterfaceC4496o0;
import g10.C5018c;
import g20.InterfaceC5034a;
import h00.InterfaceC5238g;
import java.math.BigInteger;
import java.security.AlgorithmParameters;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.SignatureException;
import java.security.spec.AlgorithmParameterSpec;
import l00.C6484f;
import org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil;
import p410qz.AbstractC8786r;
import p410qz.AbstractC8792t;
import p410qz.C8805x0;
import p599yz.InterfaceC12916o;

/* JADX INFO: loaded from: classes2.dex */
public class SignatureSpi extends java.security.SignatureSpi implements InterfaceC12916o, InterfaceC4496o0 {

    /* JADX INFO: renamed from: a */
    public C6484f f32951a;

    /* JADX INFO: renamed from: b */
    public final C5018c f32952b = new C5018c();

    /* JADX INFO: renamed from: a */
    public static byte[] m16670a(byte[] bArr) {
        byte[] bArr2 = new byte[128];
        for (int i11 = 0; i11 < bArr.length; i11++) {
            int i12 = i11 * 2;
            bArr2[i12] = (byte) ((bArr[i11] >> 4) & 15);
            bArr2[i12 + 1] = (byte) (bArr[i11] & 15);
        }
        return bArr2;
    }

    @Override // java.security.SignatureSpi
    public final Object engineGetParameter(String str) {
        throw new UnsupportedOperationException("engineSetParameter unsupported");
    }

    @Override // java.security.SignatureSpi
    public final AlgorithmParameters engineGetParameters() {
        return null;
    }

    @Override // java.security.SignatureSpi
    public final void engineInitSign(PrivateKey privateKey) throws InvalidKeyException {
        AbstractC1333b abstractC1333bM16742b;
        C6484f c6484f;
        boolean z9 = privateKey instanceof BCDSTU4145PrivateKey;
        byte[] bArr = C0969d.f4056d;
        if (z9) {
            abstractC1333bM16742b = ECUtil.m16742b(privateKey);
            c6484f = new C6484f(m16670a(AbstractC1064d.m2647h(bArr)));
        } else {
            boolean z11 = privateKey instanceof InterfaceC5034a;
            abstractC1333bM16742b = ECUtil.m16742b(privateKey);
            c6484f = z11 ? new C6484f(m16670a(AbstractC1064d.m2647h(bArr))) : new C6484f(m16670a(AbstractC1064d.m2647h(bArr)));
        }
        this.f32951a = c6484f;
        SecureRandom secureRandom = ((java.security.SignatureSpi) this).appRandom;
        C5018c c5018c = this.f32952b;
        if (secureRandom != null) {
            c5018c.mo208a(true, new C1347f1(abstractC1333bM16742b, secureRandom));
        } else {
            c5018c.mo208a(true, abstractC1333bM16742b);
        }
    }

    @Override // java.security.SignatureSpi
    public final void engineInitVerify(PublicKey publicKey) throws InvalidKeyException {
        InterfaceC5238g interfaceC5238gM16743c;
        boolean z9 = publicKey instanceof BCDSTU4145PublicKey;
        byte[] bArr = C0969d.f4056d;
        if (z9) {
            BCDSTU4145PublicKey bCDSTU4145PublicKey = (BCDSTU4145PublicKey) publicKey;
            interfaceC5238gM16743c = bCDSTU4145PublicKey.f32944b;
            C0969d c0969d = bCDSTU4145PublicKey.f32946d;
            this.f32951a = new C6484f(m16670a(c0969d != null ? AbstractC1064d.m2647h(c0969d.f4059c) : AbstractC1064d.m2647h(bArr)));
        } else {
            interfaceC5238gM16743c = ECUtil.m16743c(publicKey);
            this.f32951a = new C6484f(m16670a(AbstractC1064d.m2647h(bArr)));
        }
        this.f32952b.mo208a(false, interfaceC5238gM16743c);
    }

    @Override // java.security.SignatureSpi
    public final void engineSetParameter(String str, Object obj) {
        throw new UnsupportedOperationException("engineSetParameter unsupported");
    }

    @Override // java.security.SignatureSpi
    public byte[] engineSign() throws SignatureException {
        this.f32951a.getClass();
        byte[] bArr = new byte[32];
        this.f32951a.mo11225c(0, bArr);
        try {
            BigInteger[] bigIntegerArrMo213f = this.f32952b.mo213f(bArr);
            byte[] byteArray = bigIntegerArrMo213f[0].toByteArray();
            byte[] byteArray2 = bigIntegerArrMo213f[1].toByteArray();
            int length = (byteArray.length > byteArray2.length ? byteArray.length : byteArray2.length) * 2;
            byte[] bArr2 = new byte[length];
            System.arraycopy(byteArray2, 0, bArr2, (length / 2) - byteArray2.length, byteArray2.length);
            System.arraycopy(byteArray, 0, bArr2, length - byteArray.length, byteArray.length);
            return new C8805x0(bArr2).getEncoded();
        } catch (Exception e2) {
            throw new SignatureException(e2.toString());
        }
    }

    @Override // java.security.SignatureSpi
    public final void engineUpdate(byte b9) {
        this.f32951a.mo11226d(b9);
    }

    @Override // java.security.SignatureSpi
    public boolean engineVerify(byte[] bArr) throws SignatureException {
        this.f32951a.getClass();
        byte[] bArr2 = new byte[32];
        this.f32951a.mo11225c(0, bArr2);
        try {
            byte[] bArr3 = ((AbstractC8786r) AbstractC8792t.m18030y(bArr)).f36714a;
            byte[] bArr4 = new byte[bArr3.length / 2];
            byte[] bArr5 = new byte[bArr3.length / 2];
            System.arraycopy(bArr3, 0, bArr5, 0, bArr3.length / 2);
            System.arraycopy(bArr3, bArr3.length / 2, bArr4, 0, bArr3.length / 2);
            BigInteger[] bigIntegerArr = {new BigInteger(1, bArr4), new BigInteger(1, bArr5)};
            return this.f32952b.mo214g(bigIntegerArr[0], bigIntegerArr[1], bArr2);
        } catch (Exception unused) {
            throw new SignatureException("error decoding signature bytes.");
        }
    }

    @Override // java.security.SignatureSpi
    public final void engineSetParameter(AlgorithmParameterSpec algorithmParameterSpec) {
        throw new UnsupportedOperationException("engineSetParameter unsupported");
    }

    @Override // java.security.SignatureSpi
    public final void engineUpdate(byte[] bArr, int i11, int i12) {
        this.f32951a.mo11227e(i11, i12, bArr);
    }
}
