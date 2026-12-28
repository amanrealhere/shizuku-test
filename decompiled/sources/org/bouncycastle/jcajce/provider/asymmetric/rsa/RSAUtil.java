package org.bouncycastle.jcajce.provider.asymmetric.rsa;

import b50.AbstractC1064d;
import c10.C1368m1;
import c10.C1371n1;
import com.samsung.android.ocr.MOCRLang;
import f00.InterfaceC4496o0;
import java.math.BigInteger;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import l00.C6489h0;
import p410qz.C8783q;
import p599yz.InterfaceC12916o;

/* JADX INFO: loaded from: classes2.dex */
public class RSAUtil {

    /* JADX INFO: renamed from: a */
    public static final C8783q[] f33280a = {InterfaceC12916o.f47729N0, InterfaceC4496o0.f22085m, InterfaceC12916o.f47739S0, InterfaceC12916o.f47745V0};

    /* JADX INFO: renamed from: a */
    public static String m16721a(BigInteger bigInteger) {
        byte[] byteArray = bigInteger.toByteArray();
        if (32 % 8 != 0) {
            throw new IllegalArgumentException("bitLength must be a multiple of 8");
        }
        C6489h0 c6489h0 = new C6489h0(256);
        c6489h0.m14448k(0, byteArray.length, byteArray);
        int i11 = 32 / 8;
        byte[] bArr = new byte[i11];
        c6489h0.mo12729h(0, i11, bArr);
        StringBuilder sb2 = new StringBuilder();
        for (int i12 = 0; i12 != bArr.length; i12++) {
            if (i12 > 0) {
                sb2.append(":");
            }
            int i13 = (bArr[i12] >>> 4) & 15;
            char[] cArr = AbstractC1064d.f4804a;
            sb2.append(cArr[i13]);
            sb2.append(cArr[bArr[i12] & 15]);
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: b */
    public static String m16722b(BigInteger bigInteger) {
        byte[] byteArray = bigInteger.toByteArray();
        if (MOCRLang.GURMUKHI % 8 != 0) {
            throw new IllegalArgumentException("bitLength must be a multiple of 8");
        }
        C6489h0 c6489h0 = new C6489h0(256);
        c6489h0.m14448k(0, byteArray.length, byteArray);
        int i11 = MOCRLang.GURMUKHI / 8;
        byte[] bArr = new byte[i11];
        c6489h0.mo12729h(0, i11, bArr);
        StringBuilder sb2 = new StringBuilder();
        for (int i12 = 0; i12 != bArr.length; i12++) {
            if (i12 > 0) {
                sb2.append(":");
            }
            int i13 = (bArr[i12] >>> 4) & 15;
            char[] cArr = AbstractC1064d.f4804a;
            sb2.append(cArr[i13]);
            sb2.append(cArr[bArr[i12] & 15]);
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: c */
    public static C1368m1 m16723c(RSAPrivateKey rSAPrivateKey) {
        if (rSAPrivateKey instanceof BCRSAPrivateKey) {
            return ((BCRSAPrivateKey) rSAPrivateKey).f33226d;
        }
        if (!(rSAPrivateKey instanceof RSAPrivateCrtKey)) {
            return new C1368m1(true, rSAPrivateKey.getModulus(), rSAPrivateKey.getPrivateExponent(), false);
        }
        RSAPrivateCrtKey rSAPrivateCrtKey = (RSAPrivateCrtKey) rSAPrivateKey;
        return new C1371n1(rSAPrivateCrtKey.getModulus(), rSAPrivateCrtKey.getPublicExponent(), rSAPrivateCrtKey.getPrivateExponent(), rSAPrivateCrtKey.getPrimeP(), rSAPrivateCrtKey.getPrimeQ(), rSAPrivateCrtKey.getPrimeExponentP(), rSAPrivateCrtKey.getPrimeExponentQ(), rSAPrivateCrtKey.getCrtCoefficient(), false);
    }

    /* JADX INFO: renamed from: d */
    public static C1368m1 m16724d(RSAPublicKey rSAPublicKey) {
        return rSAPublicKey instanceof BCRSAPublicKey ? ((BCRSAPublicKey) rSAPublicKey).f33232d : new C1368m1(false, rSAPublicKey.getModulus(), rSAPublicKey.getPublicExponent(), false);
    }
}
