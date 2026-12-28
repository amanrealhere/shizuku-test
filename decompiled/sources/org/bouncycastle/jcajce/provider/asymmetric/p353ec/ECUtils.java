package org.bouncycastle.jcajce.provider.asymmetric.p353ec;

import c10.AbstractC1333b;
import g00.AbstractC5006j;
import g00.C5003g;
import g00.C5005i;
import g00.C5007k;
import h20.C5287d;
import j20.AbstractC6005h;
import java.math.BigInteger;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.ECParameterSpec;
import m00.AbstractC7036b;
import org.bouncycastle.jcajce.provider.asymmetric.util.EC5Util;
import org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil;
import org.bouncycastle.jcajce.provider.config.ProviderConfiguration;
import p410qz.C8783q;
import p522w9.AbstractC11327u0;

/* JADX INFO: loaded from: classes2.dex */
class ECUtils {
    /* JADX INFO: renamed from: a */
    public static AbstractC1333b m16675a(PrivateKey privateKey) {
        return privateKey instanceof BCECPrivateKey ? ((BCECPrivateKey) privateKey).f32955H : ECUtil.m16742b(privateKey);
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC1333b m16676b(PublicKey publicKey) {
        return publicKey instanceof BCECPublicKey ? ((BCECPublicKey) publicKey).f32965b : ECUtil.m16743c(publicKey);
    }

    /* JADX INFO: renamed from: c */
    public static C5003g m16677c(ECParameterSpec eCParameterSpec, boolean z9) {
        if (!(eCParameterSpec instanceof C5287d)) {
            if (eCParameterSpec == null) {
                return new C5003g();
            }
            AbstractC6005h abstractC6005hM16730a = EC5Util.m16730a(eCParameterSpec.getCurve());
            return new C5003g(new C5005i(abstractC6005hM16730a, new C5007k(EC5Util.m16732c(abstractC6005hM16730a, eCParameterSpec.getGenerator()), z9), eCParameterSpec.getOrder(), BigInteger.valueOf(eCParameterSpec.getCofactor()), eCParameterSpec.getCurve().getSeed()));
        }
        String str = ((C5287d) eCParameterSpec).f24520a;
        C8783q c8783qM16747g = ECUtil.m16747g(str);
        if (c8783qM16747g == null) {
            c8783qM16747g = new C8783q(str);
        }
        return new C5003g(c8783qM16747g);
    }

    /* JADX INFO: renamed from: d */
    public static C5005i m16678d(String str, ProviderConfiguration providerConfiguration) {
        if (str == null || str.length() < 1) {
            return null;
        }
        int iIndexOf = str.indexOf(32);
        if (iIndexOf > 0) {
            str = str.substring(iIndexOf + 1);
        }
        C8783q c8783qM18016L = C8783q.m18016L(str);
        if (c8783qM18016L != null) {
            C5005i c5005iM16746f = ECUtil.m16746f(c8783qM18016L);
            return (c5005iM16746f != null || providerConfiguration == null) ? c5005iM16746f : (C5005i) providerConfiguration.mo16806a().get(c8783qM18016L);
        }
        AbstractC5006j abstractC5006jM15242e = AbstractC7036b.m15242e(str);
        C5005i c5005iM12422d = abstractC5006jM15242e != null ? abstractC5006jM15242e.m12422d() : null;
        return c5005iM12422d == null ? AbstractC11327u0.m20573b(str) : c5005iM12422d;
    }
}
