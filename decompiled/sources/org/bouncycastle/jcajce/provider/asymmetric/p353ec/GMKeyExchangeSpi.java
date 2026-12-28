package org.bouncycastle.jcajce.provider.asymmetric.p353ec;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.spec.AlgorithmParameterSpec;
import l00.C6491i0;
import org.bouncycastle.jcajce.provider.asymmetric.util.BaseAgreementSpi;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes2.dex */
public class GMKeyExchangeSpi extends BaseAgreementSpi {

    /* JADX INFO: renamed from: h */
    public final String f32977h;

    public static class SM2 extends GMKeyExchangeSpi {
    }

    public GMKeyExchangeSpi() {
        super("SM2", null);
        this.f32977h = "SM2";
        new C6491i0();
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseAgreementSpi
    /* JADX INFO: renamed from: a */
    public final byte[] mo16660a() {
        return null;
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseAgreementSpi
    /* JADX INFO: renamed from: b */
    public final void mo16661b(Key key, AlgorithmParameterSpec algorithmParameterSpec) throws InvalidKeyException, InvalidAlgorithmParameterException {
        if (algorithmParameterSpec != null) {
            throw new InvalidAlgorithmParameterException("No algorithm parameters supported");
        }
        if (key instanceof PrivateKey) {
            if (algorithmParameterSpec != null) {
                throw new ClassCastException();
            }
            throw null;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f32977h);
        sb2.append(" key agreement requires ");
        String name = BCECPrivateKey.class.getName();
        sb2.append(name.substring(name.lastIndexOf(46) + 1));
        sb2.append(" for initialisation");
        throw new InvalidKeyException(sb2.toString());
    }

    @Override // javax.crypto.KeyAgreementSpi
    public final Key engineDoPhase(Key key, boolean z9) {
        throw new IllegalStateException(AbstractC0073a.m167s(new StringBuilder(), this.f32977h, " not initialised."));
    }
}
