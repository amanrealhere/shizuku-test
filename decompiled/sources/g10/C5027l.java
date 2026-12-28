package g10;

import b50.AbstractC1062b;
import b50.AbstractC1064d;
import java.math.BigInteger;
import java.util.Arrays;
import p410qz.AbstractC8801w;
import p410qz.C8737a1;
import p410qz.C8768l;

/* JADX INFO: renamed from: g10.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C5027l implements InterfaceC5016a {

    /* JADX INFO: renamed from: b */
    public static final C5027l f23720b = new C5027l(0);

    /* JADX INFO: renamed from: c */
    public static final C5027l f23721c = new C5027l(1);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f23722a;

    public /* synthetic */ C5027l(int i11) {
        this.f23722a = i11;
    }

    @Override // g10.InterfaceC5016a
    /* JADX INFO: renamed from: a */
    public final BigInteger[] mo12439a(BigInteger bigInteger, byte[] bArr) {
        switch (this.f23722a) {
            case 0:
                int iM2609g = AbstractC1062b.m2609g(bigInteger);
                if (bArr.length != iM2609g * 2) {
                    throw new IllegalArgumentException("Encoding has incorrect length");
                }
                BigInteger bigInteger2 = new BigInteger(1, AbstractC1064d.m2659t(0, iM2609g, bArr));
                if (bigInteger2.signum() < 0 || bigInteger2.compareTo(bigInteger) >= 0) {
                    throw new IllegalArgumentException("Value out of range");
                }
                BigInteger bigInteger3 = new BigInteger(1, AbstractC1064d.m2659t(iM2609g, iM2609g + iM2609g, bArr));
                if (bigInteger3.signum() < 0 || bigInteger3.compareTo(bigInteger) >= 0) {
                    throw new IllegalArgumentException("Value out of range");
                }
                return new BigInteger[]{bigInteger2, bigInteger3};
            default:
                AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(bArr);
                if (abstractC8801wM18046D.size() == 2) {
                    BigInteger bigIntegerM17999D = ((C8768l) abstractC8801wM18046D.mo18042F(0)).m17999D();
                    if (bigIntegerM17999D.signum() < 0 || (bigInteger != null && bigIntegerM17999D.compareTo(bigInteger) >= 0)) {
                        throw new IllegalArgumentException("Value out of range");
                    }
                    BigInteger bigIntegerM17999D2 = ((C8768l) abstractC8801wM18046D.mo18042F(1)).m17999D();
                    if (bigIntegerM17999D2.signum() < 0 || (bigInteger != null && bigIntegerM17999D2.compareTo(bigInteger) >= 0)) {
                        throw new IllegalArgumentException("Value out of range");
                    }
                    if (Arrays.equals(mo12440b(bigInteger, bigIntegerM17999D, bigIntegerM17999D2), bArr)) {
                        return new BigInteger[]{bigIntegerM17999D, bigIntegerM17999D2};
                    }
                }
                throw new IllegalArgumentException("Malformed signature");
        }
    }

    @Override // g10.InterfaceC5016a
    /* JADX INFO: renamed from: b */
    public final byte[] mo12440b(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        switch (this.f23722a) {
            case 0:
                int iM2609g = AbstractC1062b.m2609g(bigInteger);
                byte[] bArr = new byte[iM2609g * 2];
                if (bigInteger2.signum() < 0 || bigInteger2.compareTo(bigInteger) >= 0) {
                    throw new IllegalArgumentException("Value out of range");
                }
                byte[] byteArray = bigInteger2.toByteArray();
                int iMax = Math.max(0, byteArray.length - iM2609g);
                int length = byteArray.length - iMax;
                int i11 = iM2609g - length;
                Arrays.fill(bArr, 0, i11, (byte) 0);
                System.arraycopy(byteArray, iMax, bArr, i11, length);
                if (bigInteger3.signum() < 0 || bigInteger3.compareTo(bigInteger) >= 0) {
                    throw new IllegalArgumentException("Value out of range");
                }
                byte[] byteArray2 = bigInteger3.toByteArray();
                int iMax2 = Math.max(0, byteArray2.length - iM2609g);
                int length2 = byteArray2.length - iMax2;
                int i12 = (iM2609g - length2) + iM2609g;
                Arrays.fill(bArr, iM2609g, i12, (byte) 0);
                System.arraycopy(byteArray2, iMax2, bArr, i12, length2);
                return bArr;
            default:
                if (bigInteger2.signum() < 0 || (bigInteger != null && bigInteger2.compareTo(bigInteger) >= 0)) {
                    throw new IllegalArgumentException("Value out of range");
                }
                C8768l c8768l = new C8768l(bigInteger2);
                if (bigInteger3.signum() < 0 || (bigInteger != null && bigInteger3.compareTo(bigInteger) >= 0)) {
                    throw new IllegalArgumentException("Value out of range");
                }
                C8737a1 c8737a1 = new C8737a1(c8768l, new C8768l(bigInteger3));
                c8737a1.f36616c = -1;
                return c8737a1.m18007m("DER");
        }
    }
}
