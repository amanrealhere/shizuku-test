package org.bouncycastle.jcajce.provider.symmetric.util;

import b50.AbstractC1064d;
import java.io.IOException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import javax.crypto.spec.IvParameterSpec;
import p410qz.AbstractC8786r;
import p410qz.AbstractC8792t;
import p410qz.C8805x0;

/* JADX INFO: loaded from: classes2.dex */
public class IvAlgorithmParameters extends BaseAlgorithmParameters {

    /* JADX INFO: renamed from: a */
    public byte[] f33697a;

    @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameters
    /* JADX INFO: renamed from: b */
    public final AlgorithmParameterSpec mo16704b(Class cls) throws InvalidParameterSpecException {
        if (cls == IvParameterSpec.class || cls == AlgorithmParameterSpec.class) {
            return new IvParameterSpec(this.f33697a);
        }
        throw new InvalidParameterSpecException("unknown parameter spec passed to IV parameters object.");
    }

    @Override // java.security.AlgorithmParametersSpi
    public final byte[] engineGetEncoded() {
        return engineGetEncoded("ASN.1");
    }

    @Override // java.security.AlgorithmParametersSpi
    public final void engineInit(AlgorithmParameterSpec algorithmParameterSpec) throws InvalidParameterSpecException {
        if (!(algorithmParameterSpec instanceof IvParameterSpec)) {
            throw new InvalidParameterSpecException("IvParameterSpec required to initialise a IV parameters algorithm parameters object");
        }
        this.f33697a = ((IvParameterSpec) algorithmParameterSpec).getIV();
    }

    @Override // java.security.AlgorithmParametersSpi
    public String engineToString() {
        return "IV Parameters";
    }

    @Override // java.security.AlgorithmParametersSpi
    public final byte[] engineGetEncoded(String str) {
        if (BaseAlgorithmParameters.m16888a(str)) {
            return new C8805x0(engineGetEncoded("RAW")).getEncoded();
        }
        if (str.equals("RAW")) {
            return AbstractC1064d.m2647h(this.f33697a);
        }
        return null;
    }

    @Override // java.security.AlgorithmParametersSpi
    public final void engineInit(byte[] bArr) {
        if (bArr.length >= 2 && bArr.length % 8 != 0 && bArr[0] == 4 && bArr[1] == bArr.length - 2) {
            bArr = ((AbstractC8786r) AbstractC8792t.m18030y(bArr)).f36714a;
        }
        this.f33697a = AbstractC1064d.m2647h(bArr);
    }

    @Override // java.security.AlgorithmParametersSpi
    public final void engineInit(byte[] bArr, String str) throws IOException {
        if (!BaseAlgorithmParameters.m16888a(str)) {
            if (!str.equals("RAW")) {
                throw new IOException("Unknown parameters format in IV parameters object");
            }
            engineInit(bArr);
        } else {
            try {
                engineInit(((AbstractC8786r) AbstractC8792t.m18030y(bArr)).f36714a);
            } catch (Exception e2) {
                throw AbstractC1064d.m2620H(e2, "Exception decoding: " + e2);
            }
        }
    }
}
