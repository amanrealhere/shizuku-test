package org.bouncycastle.jcajce.provider.asymmetric.dsa;

import androidx.datastore.preferences.protobuf.C0371k;
import c10.C1372o;
import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import h00.AbstractC5254o;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidParameterException;
import java.security.Provider;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.DSAParameterSpec;
import l00.C6479c0;
import org.bouncycastle.jcajce.provider.asymmetric.util.BaseAlgorithmParameterGeneratorSpi;
import org.bouncycastle.jcajce.provider.asymmetric.util.PrimeCertaintyCalculator;
import q00.C8479i;

/* JADX INFO: loaded from: classes2.dex */
public class AlgorithmParameterGeneratorSpi extends BaseAlgorithmParameterGeneratorSpi {

    /* JADX INFO: renamed from: b */
    public SecureRandom f32916b;

    /* JADX INFO: renamed from: c */
    public int f32917c = SpenSettingSelectionInfo.FIND_TYPE_TABLE;

    @Override // java.security.AlgorithmParameterGeneratorSpi
    public final AlgorithmParameters engineGenerateParameters() {
        C8479i c8479i = this.f32917c <= 1024 ? new C8479i() : new C8479i(new C6479c0());
        if (this.f32916b == null) {
            this.f32916b = AbstractC5254o.m12722b();
        }
        int iM16761a = PrimeCertaintyCalculator.m16761a(this.f32917c);
        int i11 = this.f32917c;
        if (i11 == 1024) {
            c8479i.m17593d(new C0371k(SpenSettingSelectionInfo.FIND_TYPE_FORMULA, MOCRLang.GURMUKHI, iM16761a, this.f32916b));
        } else if (i11 > 1024) {
            c8479i.m17593d(new C0371k(i11, 256, iM16761a, this.f32916b));
        } else {
            c8479i.m17592c(i11, iM16761a, this.f32916b);
        }
        C1372o c1372oM17591a = c8479i.m17591a();
        try {
            AlgorithmParameters algorithmParameters = AlgorithmParameters.getInstance("DSA", (Provider) this.f33302a.f21320b);
            algorithmParameters.init(new DSAParameterSpec(c1372oM17591a.f5585c, c1372oM17591a.f5584b, c1372oM17591a.f5583a));
            return algorithmParameters;
        } catch (Exception e2) {
            throw new RuntimeException(e2.getMessage());
        }
    }

    @Override // java.security.AlgorithmParameterGeneratorSpi
    public final void engineInit(int i11, SecureRandom secureRandom) {
        if (i11 < 512 || i11 > 3072) {
            throw new InvalidParameterException("strength must be from 512 - 3072");
        }
        if (i11 <= 1024 && i11 % 64 != 0) {
            throw new InvalidParameterException("strength must be a multiple of 64 below 1024 bits.");
        }
        if (i11 > 1024 && i11 % SpenSettingSelectionInfo.FIND_TYPE_FORMULA != 0) {
            throw new InvalidParameterException("strength must be a multiple of 1024 above 1024 bits.");
        }
        this.f32917c = i11;
        this.f32916b = secureRandom;
    }

    @Override // java.security.AlgorithmParameterGeneratorSpi
    public final void engineInit(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
        throw new InvalidAlgorithmParameterException("No supported AlgorithmParameterSpec for DSA parameter generation.");
    }
}
