package org.bouncycastle.jcajce.provider.asymmetric.dsa;

import b50.AbstractC1064d;
import c10.C1372o;
import com.samsung.android.ocr.MOCRLang;
import g00.InterfaceC5009m;
import java.math.BigInteger;
import java.security.interfaces.DSAParams;
import l00.C6489h0;
import p410qz.C8783q;
import w10.InterfaceC10920b;

/* JADX INFO: loaded from: classes2.dex */
public class DSAUtil {

    /* JADX INFO: renamed from: a */
    public static final C8783q[] f32929a = {InterfaceC5009m.f23635o0, InterfaceC10920b.f43527g, InterfaceC5009m.f23636p0};

    /* JADX INFO: renamed from: a */
    public static String m16664a(BigInteger bigInteger, DSAParams dSAParams) {
        byte[] bArrM2654o = AbstractC1064d.m2654o(bigInteger.toByteArray(), dSAParams.getP().toByteArray(), dSAParams.getQ().toByteArray(), dSAParams.getG().toByteArray());
        if (MOCRLang.GURMUKHI % 8 != 0) {
            throw new IllegalArgumentException("bitLength must be a multiple of 8");
        }
        C6489h0 c6489h0 = new C6489h0(256);
        c6489h0.m14448k(0, bArrM2654o.length, bArrM2654o);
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

    /* JADX INFO: renamed from: b */
    public static C1372o m16665b(DSAParams dSAParams) {
        if (dSAParams != null) {
            return new C1372o(dSAParams.getP(), dSAParams.getQ(), dSAParams.getG());
        }
        return null;
    }
}
