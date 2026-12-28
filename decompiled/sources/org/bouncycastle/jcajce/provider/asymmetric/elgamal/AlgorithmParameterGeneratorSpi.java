package org.bouncycastle.jcajce.provider.asymmetric.elgamal;

import b50.AbstractC1062b;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import h00.AbstractC5254o;
import java.math.BigInteger;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.Provider;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.spec.DHGenParameterSpec;
import javax.crypto.spec.DHParameterSpec;
import org.bouncycastle.jcajce.provider.asymmetric.util.BaseAlgorithmParameterGeneratorSpi;
import q00.AbstractC8477g;

/* JADX INFO: loaded from: classes2.dex */
public class AlgorithmParameterGeneratorSpi extends BaseAlgorithmParameterGeneratorSpi {

    /* JADX INFO: renamed from: b */
    public SecureRandom f33113b;

    /* JADX INFO: renamed from: c */
    public int f33114c = SpenSettingSelectionInfo.FIND_TYPE_FORMULA;

    /* JADX INFO: renamed from: d */
    public int f33115d = 0;

    @Override // java.security.AlgorithmParameterGeneratorSpi
    public final AlgorithmParameters engineGenerateParameters() {
        SecureRandom secureRandomM12722b = this.f33113b;
        int i11 = this.f33114c;
        if (secureRandomM12722b == null) {
            secureRandomM12722b = AbstractC5254o.m12722b();
        }
        BigInteger bigInteger = AbstractC8477g.m17589a(i11, 20, secureRandomM12722b)[0];
        BigInteger bigInteger2 = AbstractC1062b.f4801c;
        try {
            AlgorithmParameters algorithmParameters = AlgorithmParameters.getInstance("ElGamal", (Provider) this.f33302a.f21320b);
            algorithmParameters.init(new DHParameterSpec(bigInteger, bigInteger2, this.f33115d));
            return algorithmParameters;
        } catch (Exception e2) {
            throw new RuntimeException(e2.getMessage());
        }
    }

    @Override // java.security.AlgorithmParameterGeneratorSpi
    public final void engineInit(int i11, SecureRandom secureRandom) {
        this.f33114c = i11;
        this.f33113b = secureRandom;
    }

    @Override // java.security.AlgorithmParameterGeneratorSpi
    public final void engineInit(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
        if (!(algorithmParameterSpec instanceof DHGenParameterSpec)) {
            throw new InvalidAlgorithmParameterException("DH parameter generator requires a DHGenParameterSpec for initialisation");
        }
        DHGenParameterSpec dHGenParameterSpec = (DHGenParameterSpec) algorithmParameterSpec;
        this.f33114c = dHGenParameterSpec.getPrimeSize();
        this.f33115d = dHGenParameterSpec.getExponentSize();
        this.f33113b = secureRandom;
    }
}
