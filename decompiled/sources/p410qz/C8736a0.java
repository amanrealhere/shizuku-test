package p410qz;

import b50.AbstractC1064d;
import b50.AbstractC1068h;
import b50.AbstractC1071k;
import java.io.IOException;
import java.security.AccessControlException;
import java.util.Arrays;
import p334o2.C7783n;
import p545x9.AbstractC11745h7;

/* JADX INFO: renamed from: qz.a0 */
/* JADX INFO: loaded from: classes2.dex */
public class C8736a0 extends AbstractC8792t {

    /* JADX INFO: renamed from: b */
    public static final C8735a f36614b = new C8735a(20, C8736a0.class);

    /* JADX INFO: renamed from: a */
    public final byte[] f36615a;

    public C8736a0(byte[] bArr) {
        byte b9;
        byte b11;
        if (bArr.length < 2) {
            throw new IllegalArgumentException("UTCTime string too short");
        }
        this.f36615a = bArr;
        if (bArr.length <= 0 || (b9 = bArr[0]) < 48 || b9 > 57 || bArr.length <= 1 || (b11 = bArr[1]) < 48 || b11 > 57) {
            throw new IllegalArgumentException("illegal characters in UTCTime string");
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x004d  */
    /* JADX INFO: renamed from: B */
    public static C8736a0 m17937B(byte[] bArr) {
        int length = bArr.length;
        boolean zM21051c = false;
        if ((length == 11 || length == 13 || length == 15 || length == 17) && AbstractC11745h7.m21050b(0, 10, bArr) && AbstractC11745h7.m21054f(2, bArr) && AbstractC11745h7.m21052d(8, bArr) <= 59) {
            if (length != 11) {
                if (length != 13) {
                    if (length == 15) {
                        zM21051c = AbstractC11745h7.m21051c(10, bArr);
                    } else if (length == 17 && AbstractC11745h7.m21053e(10, bArr) && AbstractC11745h7.m21052d(10, bArr) <= 59 && AbstractC11745h7.m21051c(12, bArr)) {
                        zM21051c = true;
                    }
                } else if (AbstractC11745h7.m21053e(10, bArr) && AbstractC11745h7.m21052d(10, bArr) <= 59 && bArr[12] == 90) {
                    zM21051c = true;
                }
            } else if (bArr[10] == 90) {
                zM21051c = true;
            }
        }
        if (zM21051c) {
            return new C8736a0(bArr);
        }
        throw new IllegalArgumentException("invalid UTCTime format");
    }

    /* JADX INFO: renamed from: C */
    public final String m17938C() {
        StringBuilder sb2;
        String strSubstring;
        String strM2673a = AbstractC1071k.m2673a(this.f36615a);
        if (strM2673a.indexOf(45) >= 0 || strM2673a.indexOf(43) >= 0) {
            int iIndexOf = strM2673a.indexOf(45);
            if (iIndexOf < 0) {
                iIndexOf = strM2673a.indexOf(43);
            }
            if (iIndexOf == strM2673a.length() - 3) {
                strM2673a = strM2673a.concat("00");
            }
            if (iIndexOf == 10) {
                sb2 = new StringBuilder();
                sb2.append(strM2673a.substring(0, 10));
                sb2.append("00GMT");
                sb2.append(strM2673a.substring(10, 13));
                sb2.append(":");
                strSubstring = strM2673a.substring(13, 15);
            } else {
                sb2 = new StringBuilder();
                sb2.append(strM2673a.substring(0, 12));
                sb2.append("GMT");
                sb2.append(strM2673a.substring(12, 15));
                sb2.append(":");
                strSubstring = strM2673a.substring(15, 17);
            }
        } else if (strM2673a.length() == 11) {
            sb2 = new StringBuilder();
            sb2.append(strM2673a.substring(0, 10));
            strSubstring = "00GMT+00:00";
        } else {
            sb2 = new StringBuilder();
            sb2.append(strM2673a.substring(0, 12));
            strSubstring = "GMT+00:00";
        }
        sb2.append(strSubstring);
        return sb2.toString();
    }

    @Override // p410qz.AbstractC8792t, p410qz.AbstractC8774n
    public final int hashCode() {
        return AbstractC1064d.m2664y(this.f36615a);
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: q */
    public final boolean mo17939q(AbstractC8792t abstractC8792t) {
        if (!(abstractC8792t instanceof C8736a0)) {
            return false;
        }
        return Arrays.equals(this.f36615a, ((C8736a0) abstractC8792t).f36615a);
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: r */
    public final void mo17940r(C7783n c7783n, boolean z9) throws IOException {
        c7783n.m16465H(23, z9, this.f36615a);
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: s */
    public final boolean mo17941s() {
        return false;
    }

    public final String toString() {
        return AbstractC1071k.m2673a(this.f36615a);
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: v */
    public final int mo17942v(boolean z9) {
        return C7783n.m16457t(this.f36615a.length, z9);
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: z */
    public final AbstractC8792t mo17943z() {
        boolean zM2671e;
        try {
            String strM2668b = AbstractC1068h.m2668b("org.bouncycastle.asn1.allow_non_der_time");
            zM2671e = strM2668b == null ? true : AbstractC1068h.m2671e(strM2668b);
        } catch (AccessControlException unused) {
            zM2671e = false;
        }
        if (!zM2671e) {
            byte[] bArr = this.f36615a;
            if (bArr.length == 13 && bArr[12] == 90) {
                for (int i11 = 0; i11 != 12; i11++) {
                    byte b9 = bArr[i11];
                    if (b9 >= 48 && b9 <= 57) {
                    }
                }
            }
            throw new C8781p0("cannot emit UTCTime as DER: not in DER format (see Properties.ASN1_ALLOW_NON_DER_TIME)");
        }
        return this;
    }
}
