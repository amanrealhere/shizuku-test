package org.bouncycastle.jcajce.provider.asymmetric.edec;

import androidx.fragment.app.C0468m0;
import b50.AbstractC1064d;
import c10.AbstractC1333b;
import c10.C1331a0;
import c10.C1334b0;
import c10.C1337c0;
import c10.C1405z;
import c20.C1493e;
import d20.C3821a;
import g10.C5020e;
import h00.C5240h;
import h00.InterfaceC5249l0;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.PublicKey;
import java.security.SignatureException;
import java.security.spec.AlgorithmParameterSpec;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes2.dex */
public class SignatureSpi extends java.security.SignatureSpi {

    /* JADX INFO: renamed from: h */
    public static final byte[] f33105h = new byte[0];

    /* JADX INFO: renamed from: b */
    public final String f33107b;

    /* JADX INFO: renamed from: c */
    public InterfaceC5249l0 f33108c;

    /* JADX INFO: renamed from: f */
    public String f33111f;

    /* JADX INFO: renamed from: g */
    public AlgorithmParameters f33112g;

    /* JADX INFO: renamed from: a */
    public final C3821a f33106a = new C3821a();

    /* JADX INFO: renamed from: d */
    public byte[] f33109d = null;

    /* JADX INFO: renamed from: e */
    public boolean f33110e = false;

    public static final class Ed25519 extends SignatureSpi {
        public Ed25519() {
            super("Ed25519");
        }
    }

    public static final class Ed448 extends SignatureSpi {
        public Ed448() {
            super("Ed448");
        }
    }

    public static final class EdDSA extends SignatureSpi {
        public EdDSA() {
            super(null);
        }
    }

    public SignatureSpi(String str) {
        this.f33107b = str;
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC5249l0 m16701a(String str) throws InvalidKeyException {
        String str2 = this.f33107b;
        if (str2 != null && !str.equals(str2)) {
            throw new InvalidKeyException("inappropriate key for ".concat(str2));
        }
        this.f33111f = str;
        byte[] bArr = this.f33109d;
        if (bArr == null) {
            bArr = f33105h;
        }
        if (str.equals("Ed448")) {
            return new C5020e(bArr, 1);
        }
        return bArr.length != 0 ? new C5020e(bArr, 0) : new C0468m0(3);
    }

    @Override // java.security.SignatureSpi
    public final Object engineGetParameter(String str) {
        throw new UnsupportedOperationException("engineGetParameter unsupported");
    }

    @Override // java.security.SignatureSpi
    public final AlgorithmParameters engineGetParameters() {
        if (this.f33112g == null && this.f33110e) {
            String str = this.f33107b;
            if (str == null) {
                str = this.f33111f;
            }
            if (str == null) {
                return null;
            }
            try {
                AlgorithmParameters algorithmParameters = AlgorithmParameters.getInstance(str, (Provider) this.f33106a.f21320b);
                this.f33112g = algorithmParameters;
                algorithmParameters.init(new C1493e(str, this.f33109d));
            } catch (Exception e2) {
                throw AbstractC1064d.m2614B(e2, e2.getMessage());
            }
        }
        return this.f33112g;
    }

    @Override // java.security.SignatureSpi
    public final void engineInitSign(PrivateKey privateKey) throws InvalidKeyException {
        String str;
        AbstractC1333b abstractC1333bM16698a = EdECUtil.m16698a(privateKey);
        if (abstractC1333bM16698a instanceof C1405z) {
            str = "Ed25519";
        } else {
            if (!(abstractC1333bM16698a instanceof C1334b0)) {
                throw new InvalidKeyException("unsupported private key type");
            }
            str = "Ed448";
        }
        this.f33108c = m16701a(str);
        this.f33108c.mo1363a(true, abstractC1333bM16698a);
    }

    @Override // java.security.SignatureSpi
    public final void engineInitVerify(PublicKey publicKey) throws InvalidKeyException {
        String str;
        AbstractC1333b abstractC1333bM16699b = EdECUtil.m16699b(publicKey);
        if (abstractC1333bM16699b instanceof C1331a0) {
            str = "Ed25519";
        } else {
            if (!(abstractC1333bM16699b instanceof C1337c0)) {
                throw new InvalidKeyException("unsupported public key type");
            }
            str = "Ed448";
        }
        this.f33108c = m16701a(str);
        this.f33108c.mo1363a(false, abstractC1333bM16699b);
    }

    @Override // java.security.SignatureSpi
    public final void engineSetParameter(String str, Object obj) {
        throw new UnsupportedOperationException("engineSetParameter unsupported");
    }

    @Override // java.security.SignatureSpi
    public final byte[] engineSign() throws SignatureException {
        try {
            return this.f33108c.mo1373k();
        } catch (C5240h e2) {
            throw new SignatureException(e2.getMessage());
        }
    }

    @Override // java.security.SignatureSpi
    public final void engineUpdate(byte b9) {
        this.f33108c.mo1366d(b9);
    }

    @Override // java.security.SignatureSpi
    public final boolean engineVerify(byte[] bArr) {
        return this.f33108c.mo1371i(bArr);
    }

    @Override // java.security.SignatureSpi
    public final void engineSetParameter(AlgorithmParameterSpec algorithmParameterSpec) throws InvalidAlgorithmParameterException {
        String str;
        if (!(algorithmParameterSpec instanceof C1493e)) {
            throw new InvalidAlgorithmParameterException("unknown AlgorithmParameterSpec for EdDSA: ".concat(algorithmParameterSpec == null ? "null" : algorithmParameterSpec.getClass().getName()));
        }
        C1493e c1493e = (C1493e) algorithmParameterSpec;
        String str2 = c1493e.f6009a;
        if (str2 != null && (str = this.f33107b) != null && !str2.equals(str)) {
            throw new InvalidAlgorithmParameterException(AbstractC0073a.m162n("parameterSpec for ", str2, " inappropriate for ", str));
        }
        byte[] bArrM2647h = AbstractC1064d.m2647h(c1493e.f6010b);
        if (this.f33108c != null) {
            throw new InvalidAlgorithmParameterException("cannot set parameters after initSign / initVerify");
        }
        if (bArrM2647h != null && bArrM2647h.length > 255) {
            throw new InvalidAlgorithmParameterException("context too long - must be at most 255 bytes");
        }
        this.f33109d = AbstractC1064d.m2647h(bArrM2647h);
        this.f33110e = true;
        this.f33112g = null;
    }

    @Override // java.security.SignatureSpi
    public final void engineUpdate(byte[] bArr, int i11, int i12) {
        this.f33108c.mo1367e(i11, i12, bArr);
    }
}
