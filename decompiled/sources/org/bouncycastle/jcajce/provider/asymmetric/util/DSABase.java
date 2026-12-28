package org.bouncycastle.jcajce.provider.asymmetric.util;

import f00.InterfaceC4496o0;
import g10.InterfaceC5016a;
import h00.InterfaceC5256p;
import h00.InterfaceC5263v;
import java.math.BigInteger;
import java.security.SignatureException;
import java.security.SignatureSpi;
import java.security.spec.AlgorithmParameterSpec;
import p599yz.InterfaceC12916o;

/* JADX INFO: loaded from: classes2.dex */
public abstract class DSABase extends SignatureSpi implements InterfaceC12916o, InterfaceC4496o0 {

    /* JADX INFO: renamed from: a */
    public InterfaceC5263v f33313a;

    /* JADX INFO: renamed from: b */
    public InterfaceC5256p f33314b;

    /* JADX INFO: renamed from: c */
    public InterfaceC5016a f33315c;

    @Override // java.security.SignatureSpi
    public final Object engineGetParameter(String str) {
        throw new UnsupportedOperationException("engineSetParameter unsupported");
    }

    @Override // java.security.SignatureSpi
    public final void engineSetParameter(String str, Object obj) {
        throw new UnsupportedOperationException("engineSetParameter unsupported");
    }

    @Override // java.security.SignatureSpi
    public final byte[] engineSign() throws SignatureException {
        InterfaceC5256p interfaceC5256p = this.f33314b;
        InterfaceC5263v interfaceC5263v = this.f33313a;
        byte[] bArr = new byte[interfaceC5263v.mo11228i()];
        interfaceC5263v.mo11225c(0, bArr);
        try {
            BigInteger[] bigIntegerArrMo213f = interfaceC5256p.mo213f(bArr);
            return this.f33315c.mo12440b(interfaceC5256p.getOrder(), bigIntegerArrMo213f[0], bigIntegerArrMo213f[1]);
        } catch (Exception e2) {
            throw new SignatureException(e2.toString());
        }
    }

    @Override // java.security.SignatureSpi
    public final void engineUpdate(byte b9) {
        this.f33313a.mo11226d(b9);
    }

    @Override // java.security.SignatureSpi
    public final boolean engineVerify(byte[] bArr) throws SignatureException {
        InterfaceC5256p interfaceC5256p = this.f33314b;
        InterfaceC5263v interfaceC5263v = this.f33313a;
        byte[] bArr2 = new byte[interfaceC5263v.mo11228i()];
        interfaceC5263v.mo11225c(0, bArr2);
        try {
            BigInteger[] bigIntegerArrMo12439a = this.f33315c.mo12439a(interfaceC5256p.getOrder(), bArr);
            return interfaceC5256p.mo214g(bigIntegerArrMo12439a[0], bigIntegerArrMo12439a[1], bArr2);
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
        this.f33313a.mo11227e(i11, i12, bArr);
    }
}
