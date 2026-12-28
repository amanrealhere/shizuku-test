package h20;

import b50.AbstractC1064d;
import j20.AbstractC5996a0;
import j20.AbstractC6005h;
import j20.AbstractC6013p;
import java.math.BigInteger;
import java.security.spec.ECField;
import java.security.spec.ECFieldF2m;
import java.security.spec.ECFieldFp;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.EllipticCurve;
import org.bouncycastle.jcajce.provider.asymmetric.util.EC5Util;
import q20.C8498d;
import q20.InterfaceC8495a;

/* JADX INFO: renamed from: h20.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C5287d extends ECParameterSpec {

    /* JADX INFO: renamed from: a */
    public final String f24520a;

    public C5287d(String str, AbstractC6005h abstractC6005h, AbstractC6013p abstractC6013p, BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        ECField eCFieldF2m;
        InterfaceC8495a interfaceC8495a = abstractC6005h.f26890a;
        if (AbstractC5996a0.m13720r(interfaceC8495a)) {
            eCFieldF2m = new ECFieldFp(interfaceC8495a.mo17609b());
        } else {
            int[] iArr = ((C8498d) interfaceC8495a).f36015b.f36013a;
            int[] iArrM2648i = AbstractC1064d.m2648i(iArr);
            int[] iArrM2660u = AbstractC1064d.m2660u(1, iArrM2648i.length - 1, iArrM2648i);
            int length = iArrM2660u.length - 1;
            for (int i11 = 0; i11 < length; i11++) {
                int i12 = iArrM2660u[i11];
                iArrM2660u[i11] = iArrM2660u[length];
                iArrM2660u[length] = i12;
                length--;
            }
            eCFieldF2m = new ECFieldF2m(iArr[iArr.length - 1], iArrM2660u);
        }
        super(new EllipticCurve(eCFieldF2m, abstractC6005h.f26891b.mo13729L(), abstractC6005h.f26892c.mo13729L(), bArr), EC5Util.m16734e(abstractC6013p), bigInteger, bigInteger2.intValue());
        this.f24520a = str;
    }

    public C5287d(String str, EllipticCurve ellipticCurve, ECPoint eCPoint, BigInteger bigInteger, BigInteger bigInteger2) {
        super(ellipticCurve, eCPoint, bigInteger, bigInteger2.intValue());
        this.f24520a = str;
    }
}
