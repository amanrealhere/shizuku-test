package org.bouncycastle.jcajce.provider.asymmetric.p352dh;

import b50.AbstractC1062b;
import b50.AbstractC1068h;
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
import org.bouncycastle.jcajce.provider.asymmetric.util.PrimeCertaintyCalculator;
import q00.AbstractC8477g;

/* JADX INFO: loaded from: classes2.dex */
public class AlgorithmParameterGeneratorSpi extends BaseAlgorithmParameterGeneratorSpi {

    /* JADX INFO: renamed from: b */
    public SecureRandom f32880b;

    /* JADX INFO: renamed from: c */
    public int f32881c = SpenSettingSelectionInfo.FIND_TYPE_TABLE;

    /* JADX INFO: renamed from: d */
    public int f32882d = 0;

    @Override // java.security.AlgorithmParameterGeneratorSpi
    public final AlgorithmParameters engineGenerateParameters() {
        int iM16761a = PrimeCertaintyCalculator.m16761a(this.f32881c);
        int i11 = this.f32881c;
        SecureRandom secureRandomM12722b = this.f32880b;
        if (secureRandomM12722b == null) {
            secureRandomM12722b = AbstractC5254o.m12722b();
        } else {
            ThreadLocal threadLocal = AbstractC5254o.f24432a;
        }
        BigInteger bigInteger = AbstractC8477g.m17589a(i11, iM16761a, secureRandomM12722b)[0];
        BigInteger bigInteger2 = AbstractC1062b.f4801c;
        if (160 >= bigInteger.bitLength() && !AbstractC1068h.m2669c("org.bouncycastle.dh.allow_unsafe_p_value")) {
            throw new IllegalArgumentException("unsafe p value so small specific l required");
        }
        try {
            AlgorithmParameters algorithmParameters = AlgorithmParameters.getInstance("DH", (Provider) this.f33302a.f21320b);
            algorithmParameters.init(new DHParameterSpec(bigInteger, bigInteger2, this.f32882d));
            return algorithmParameters;
        } catch (Exception e2) {
            throw new RuntimeException(e2.getMessage());
        }
    }

    @Override // java.security.AlgorithmParameterGeneratorSpi
    public final void engineInit(int i11, SecureRandom secureRandom) {
        this.f32881c = i11;
        this.f32880b = secureRandom;
    }

    @Override // java.security.AlgorithmParameterGeneratorSpi
    public final void engineInit(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
        if (!(algorithmParameterSpec instanceof DHGenParameterSpec)) {
            throw new InvalidAlgorithmParameterException("DH parameter generator requires a DHGenParameterSpec for initialisation");
        }
        DHGenParameterSpec dHGenParameterSpec = (DHGenParameterSpec) algorithmParameterSpec;
        this.f32881c = dHGenParameterSpec.getPrimeSize();
        this.f32882d = dHGenParameterSpec.getExponentSize();
        this.f32880b = secureRandom;
    }
}
