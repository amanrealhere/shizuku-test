package org.bouncycastle.jcajce.provider.asymmetric.edec;

import b50.AbstractC1064d;
import c20.C1493e;
import java.io.IOException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes2.dex */
public class AlgorithmParametersSpi extends java.security.AlgorithmParametersSpi {

    /* JADX INFO: renamed from: a */
    public final String f33068a;

    /* JADX INFO: renamed from: b */
    public byte[] f33069b;

    /* JADX INFO: renamed from: c */
    public boolean f33070c;

    public static class Ed25519 extends AlgorithmParametersSpi {
        public Ed25519() {
            super("Ed25519");
        }
    }

    public static class Ed448 extends AlgorithmParametersSpi {
        public Ed448() {
            super("Ed448");
        }
    }

    public AlgorithmParametersSpi(String str) {
        this.f33068a = str;
    }

    @Override // java.security.AlgorithmParametersSpi
    public final byte[] engineGetEncoded() throws IOException {
        throw new IOException("EdDSA parameters have no encoded form (RFC 8410)");
    }

    @Override // java.security.AlgorithmParametersSpi
    public final AlgorithmParameterSpec engineGetParameterSpec(Class cls) throws InvalidParameterSpecException {
        if (cls == null) {
            throw new NullPointerException("argument to getParameterSpec must not be null");
        }
        if (!this.f33070c) {
            throw new InvalidParameterSpecException("parameters not initialized");
        }
        if (cls == C1493e.class || cls == AlgorithmParameterSpec.class) {
            return new C1493e(this.f33068a, this.f33069b);
        }
        throw new InvalidParameterSpecException("AlgorithmParameterSpec not recognized: ".concat(cls.getName()));
    }

    @Override // java.security.AlgorithmParametersSpi
    public final void engineInit(AlgorithmParameterSpec algorithmParameterSpec) throws InvalidParameterSpecException {
        if (!(algorithmParameterSpec instanceof C1493e)) {
            throw new InvalidParameterSpecException("unknown AlgorithmParameterSpec for EdDSA: ".concat(algorithmParameterSpec == null ? "null" : algorithmParameterSpec.getClass().getName()));
        }
        this.f33069b = AbstractC1064d.m2647h(((C1493e) algorithmParameterSpec).f6010b);
        this.f33070c = true;
    }

    @Override // java.security.AlgorithmParametersSpi
    public final String engineToString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f33068a);
        sb2.append(" Parameters [prehash=false, context=");
        return AbstractC0073a.m167s(sb2, this.f33069b == null ? "none" : AbstractC6317a.m14169m(new StringBuilder(), this.f33069b.length, " bytes"), "]");
    }

    @Override // java.security.AlgorithmParametersSpi
    public final byte[] engineGetEncoded(String str) throws IOException {
        throw new IOException("EdDSA parameters have no encoded form (RFC 8410)");
    }

    @Override // java.security.AlgorithmParametersSpi
    public final void engineInit(byte[] bArr) throws IOException {
        throw new IOException("EdDSA parameters have no encoded form (RFC 8410)");
    }

    @Override // java.security.AlgorithmParametersSpi
    public final void engineInit(byte[] bArr, String str) throws IOException {
        throw new IOException("EdDSA parameters have no encoded form (RFC 8410)");
    }
}
