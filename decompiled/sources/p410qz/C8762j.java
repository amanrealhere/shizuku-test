package p410qz;

import b50.AbstractC1064d;
import b50.AbstractC1068h;
import b50.AbstractC1071k;
import com.samsung.android.lib.episode.EternalContract;
import java.io.IOException;
import java.security.AccessControlException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.SimpleTimeZone;
import java.util.TimeZone;
import p004a3.AbstractC0073a;
import p334o2.C7783n;
import p545x9.AbstractC11745h7;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: qz.j */
/* JADX INFO: loaded from: classes2.dex */
public class C8762j extends AbstractC8792t {

    /* JADX INFO: renamed from: b */
    public static final C8735a f36659b = new C8735a(6, C8762j.class);

    /* JADX INFO: renamed from: a */
    public final byte[] f36660a;

    public C8762j(Date date) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmss'Z'", AbstractC8803w1.f36743a);
        simpleDateFormat.setTimeZone(new SimpleTimeZone(0, "Z"));
        this.f36660a = AbstractC1071k.m2676d(simpleDateFormat.format(date));
    }

    /* JADX INFO: renamed from: C */
    public static String m17976C(int i11) {
        return i11 < 10 ? AbstractC8471a.m17545f(i11, "0") : Integer.toString(i11);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0032 A[PHI: r1
      0x0032: PHI (r1v1 int) = (r1v0 int), (r1v8 int), (r1v10 int) binds: [B:9:0x0019, B:13:0x0029, B:16:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:18:0x0034  */
    /* JADX WARN: Code duplicated, block: B:29:0x0051 A[PHI: r1
      0x0051: PHI (r1v2 int) = (r1v1 int), (r1v6 int), (r1v1 int) binds: [B:17:0x0032, B:28:0x0050, B:21:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:31:0x0054  */
    /* JADX WARN: Code duplicated, block: B:33:0x005a  */
    /* JADX WARN: Code duplicated, block: B:36:0x005f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0065  */
    /* JADX WARN: Code duplicated, block: B:40:0x006a  */
    /* JADX WARN: Code duplicated, block: B:46:0x007c  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x005c, code lost:
    
        if ((r1 + 1) == r0) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0080, code lost:
    
        if (p545x9.AbstractC11745h7.m21052d(r1, r5) <= 14) goto L48;
     */
    /* JADX INFO: renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C8762j m17977D(byte[] bArr) {
        byte b9;
        int i11;
        byte b11;
        int length = bArr.length;
        int i12 = 10;
        if (length >= 10 && AbstractC11745h7.m21050b(0, 10, bArr) && AbstractC11745h7.m21054f(4, bArr)) {
            if (AbstractC11745h7.m21053e(10, bArr)) {
                if (AbstractC11745h7.m21052d(10, bArr) <= 59) {
                    i12 = 12;
                    if (!AbstractC11745h7.m21053e(12, bArr)) {
                        if (i12 < length) {
                            if (i12 != length) {
                                if (bArr[i12] == 90) {
                                    if (!AbstractC11745h7.m21051c(i12, bArr)) {
                                        if (i12 + 3 == bArr.length) {
                                            i11 = i12 + 1;
                                            if (AbstractC11745h7.m21053e(i11, bArr)) {
                                            }
                                        }
                                    }
                                }
                            }
                            return new C8762j(bArr);
                        }
                        if (i12 != length) {
                            if (bArr[i12] == 90) {
                                if (!AbstractC11745h7.m21051c(i12, bArr)) {
                                    if (i12 + 3 == bArr.length) {
                                        i11 = i12 + 1;
                                        if (AbstractC11745h7.m21053e(i11, bArr)) {
                                        }
                                    }
                                }
                            }
                        }
                        return new C8762j(bArr);
                    }
                    if (AbstractC11745h7.m21052d(12, bArr) <= 59) {
                        i12 = 14;
                        if (i12 < length) {
                            if (i12 != length) {
                                if (bArr[i12] == 90) {
                                    if (!AbstractC11745h7.m21051c(i12, bArr)) {
                                        if (i12 + 3 == bArr.length) {
                                            i11 = i12 + 1;
                                            if (AbstractC11745h7.m21053e(i11, bArr)) {
                                            }
                                        }
                                    }
                                }
                            }
                            return new C8762j(bArr);
                        }
                        if (i12 != length) {
                            if (bArr[i12] == 90) {
                                if (!AbstractC11745h7.m21051c(i12, bArr)) {
                                    if (i12 + 3 == bArr.length) {
                                        i11 = i12 + 1;
                                        if (AbstractC11745h7.m21053e(i11, bArr)) {
                                        }
                                    }
                                }
                            }
                        }
                        return new C8762j(bArr);
                    }
                }
            } else {
                if (i12 < length || !((b11 = bArr[i12]) == 46 || b11 == 44)) {
                    if (i12 != length) {
                        if (bArr[i12] == 90) {
                            if (!AbstractC11745h7.m21051c(i12, bArr)) {
                                if (i12 + 3 == bArr.length && ((b9 = bArr[i12]) == 43 || b9 == 45)) {
                                    i11 = i12 + 1;
                                    if (AbstractC11745h7.m21053e(i11, bArr)) {
                                    }
                                }
                            }
                        }
                    }
                    return new C8762j(bArr);
                }
                int i13 = i12 + 1;
                int i14 = i13;
                while (i14 < length && AbstractC11745h7.m21049a(bArr[i14])) {
                    i14++;
                }
                if (i14 != i13) {
                    i12 = i14;
                    if (i12 != length) {
                        if (bArr[i12] == 90) {
                            if (!AbstractC11745h7.m21051c(i12, bArr)) {
                                if (i12 + 3 == bArr.length) {
                                    i11 = i12 + 1;
                                    if (AbstractC11745h7.m21053e(i11, bArr)) {
                                    }
                                }
                            }
                        }
                    }
                    return new C8762j(bArr);
                }
            }
        }
        throw new IllegalArgumentException("invalid GeneralizedTime format");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: F */
    public static C8762j m17978F(InterfaceC8753g interfaceC8753g) {
        if (interfaceC8753g == 0 || (interfaceC8753g instanceof C8762j)) {
            return (C8762j) interfaceC8753g;
        }
        AbstractC8792t abstractC8792tMo2505f = interfaceC8753g.mo2505f();
        if (abstractC8792tMo2505f instanceof C8762j) {
            return (C8762j) abstractC8792tMo2505f;
        }
        if (!(interfaceC8753g instanceof byte[])) {
            throw new IllegalArgumentException("illegal object in getInstance: ".concat(interfaceC8753g.getClass().getName()));
        }
        try {
            return (C8762j) f36659b.m2702L0((byte[]) interfaceC8753g);
        } catch (Exception e2) {
            throw new IllegalArgumentException(AbstractC8471a.m17548i(e2, new StringBuilder("encoding error in getInstance: ")));
        }
    }

    /* JADX INFO: renamed from: L */
    public static String m17979L(String str) {
        String str2;
        StringBuilder sb2;
        char cCharAt;
        String strSubstring = str.substring(14);
        int i11 = 1;
        while (i11 < strSubstring.length() && '0' <= (cCharAt = strSubstring.charAt(i11)) && cCharAt <= '9') {
            i11++;
        }
        int i12 = i11 - 1;
        if (i12 > 3) {
            str2 = strSubstring.substring(0, 4) + strSubstring.substring(i11);
            sb2 = new StringBuilder();
        } else if (i12 == 1) {
            str2 = strSubstring.substring(0, i11) + "00" + strSubstring.substring(i11);
            sb2 = new StringBuilder();
        } else {
            if (i12 != 2) {
                return str;
            }
            str2 = strSubstring.substring(0, i11) + "0" + strSubstring.substring(i11);
            sb2 = new StringBuilder();
        }
        sb2.append(str.substring(0, 14));
        sb2.append(str2);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: B */
    public final SimpleDateFormat m17980B() {
        SimpleDateFormat simpleDateFormat;
        if (m17983H()) {
            simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmss.SSSz", AbstractC8803w1.f36743a);
        } else if (m17985J()) {
            simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmssz", AbstractC8803w1.f36743a);
        } else {
            simpleDateFormat = m17984I() ? new SimpleDateFormat("yyyyMMddHHmmz", AbstractC8803w1.f36743a) : new SimpleDateFormat("yyyyMMddHHz", AbstractC8803w1.f36743a);
        }
        simpleDateFormat.setTimeZone(new SimpleTimeZone(0, "Z"));
        return simpleDateFormat;
    }

    /* JADX INFO: renamed from: E */
    public final Date m17981E() {
        SimpleDateFormat simpleDateFormatM17980B;
        SimpleDateFormat simpleDateFormat;
        String strM2673a = AbstractC1071k.m2673a(this.f36660a);
        if (strM2673a.endsWith("Z")) {
            if (m17983H()) {
                simpleDateFormatM17980B = new SimpleDateFormat("yyyyMMddHHmmss.SSS'Z'", AbstractC8803w1.f36743a);
            } else if (m17985J()) {
                simpleDateFormatM17980B = new SimpleDateFormat("yyyyMMddHHmmss'Z'", AbstractC8803w1.f36743a);
            } else {
                simpleDateFormatM17980B = m17984I() ? new SimpleDateFormat("yyyyMMddHHmm'Z'", AbstractC8803w1.f36743a) : new SimpleDateFormat("yyyyMMddHH'Z'", AbstractC8803w1.f36743a);
            }
            simpleDateFormatM17980B.setTimeZone(new SimpleTimeZone(0, "Z"));
        } else if (strM2673a.indexOf(45) > 0 || strM2673a.indexOf(43) > 0) {
            strM2673a = m17982G();
            simpleDateFormatM17980B = m17980B();
        } else {
            if (m17983H()) {
                simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmss.SSS", AbstractC8803w1.f36743a);
            } else if (m17985J()) {
                simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmss", AbstractC8803w1.f36743a);
            } else {
                simpleDateFormat = m17984I() ? new SimpleDateFormat("yyyyMMddHHmm", AbstractC8803w1.f36743a) : new SimpleDateFormat("yyyyMMddHH", AbstractC8803w1.f36743a);
            }
            simpleDateFormatM17980B = simpleDateFormat;
            simpleDateFormatM17980B.setTimeZone(new SimpleTimeZone(0, TimeZone.getDefault().getID()));
        }
        if (m17983H()) {
            strM2673a = m17979L(strM2673a);
        }
        return simpleDateFormatM17980B.parse(strM2673a);
    }

    /* JADX INFO: renamed from: G */
    public final String m17982G() {
        String str;
        String strM2673a = AbstractC1071k.m2673a(this.f36660a);
        if (strM2673a.charAt(strM2673a.length() - 1) == 'Z') {
            return strM2673a.substring(0, strM2673a.length() - 1) + "GMT+00:00";
        }
        int length = strM2673a.length();
        char cCharAt = strM2673a.charAt(length - 6);
        if ((cCharAt == '-' || cCharAt == '+') && strM2673a.indexOf("GMT") == length - 9) {
            return strM2673a;
        }
        int length2 = strM2673a.length();
        int i11 = length2 - 5;
        char cCharAt2 = strM2673a.charAt(i11);
        if (cCharAt2 == '-' || cCharAt2 == '+') {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(strM2673a.substring(0, i11));
            sb2.append("GMT");
            int i12 = length2 - 2;
            sb2.append(strM2673a.substring(i11, i12));
            sb2.append(":");
            sb2.append(strM2673a.substring(i12));
            return sb2.toString();
        }
        int length3 = strM2673a.length() - 3;
        char cCharAt3 = strM2673a.charAt(length3);
        if (cCharAt3 == '-' || cCharAt3 == '+') {
            return strM2673a.substring(0, length3) + "GMT" + strM2673a.substring(length3) + ":00";
        }
        StringBuilder sbM170v = AbstractC0073a.m170v(strM2673a);
        TimeZone timeZone = TimeZone.getDefault();
        int rawOffset = timeZone.getRawOffset();
        if (rawOffset < 0) {
            rawOffset = -rawOffset;
            str = "-";
        } else {
            str = "+";
        }
        int i13 = rawOffset / 3600000;
        int i14 = (rawOffset - (3600000 * i13)) / EternalContract.ONEUI_6_0_0;
        try {
            if (timeZone.useDaylightTime()) {
                if (m17983H()) {
                    strM2673a = m17979L(strM2673a);
                }
                if (timeZone.inDaylightTime(m17980B().parse(strM2673a + "GMT" + str + m17976C(i13) + ":" + m17976C(i14)))) {
                    i13 += str.equals("+") ? 1 : -1;
                }
            }
        } catch (ParseException unused) {
        }
        sbM170v.append("GMT" + str + m17976C(i13) + ":" + m17976C(i14));
        return sbM170v.toString();
    }

    /* JADX INFO: renamed from: H */
    public final boolean m17983H() {
        int i11 = 0;
        while (true) {
            byte[] bArr = this.f36660a;
            if (i11 == bArr.length) {
                return false;
            }
            if (bArr[i11] == 46 && i11 == 14) {
                return true;
            }
            i11++;
        }
    }

    /* JADX INFO: renamed from: I */
    public final boolean m17984I() {
        return m17986K(10) && m17986K(11);
    }

    /* JADX INFO: renamed from: J */
    public final boolean m17985J() {
        return m17986K(12) && m17986K(13);
    }

    /* JADX INFO: renamed from: K */
    public final boolean m17986K(int i11) {
        byte b9;
        byte[] bArr = this.f36660a;
        return bArr.length > i11 && (b9 = bArr[i11]) >= 48 && b9 <= 57;
    }

    @Override // p410qz.AbstractC8792t, p410qz.AbstractC8774n
    public final int hashCode() {
        return AbstractC1064d.m2664y(this.f36660a);
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: q */
    public final boolean mo17939q(AbstractC8792t abstractC8792t) {
        if (!(abstractC8792t instanceof C8762j)) {
            return false;
        }
        return Arrays.equals(this.f36660a, ((C8762j) abstractC8792t).f36660a);
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: r */
    public void mo17940r(C7783n c7783n, boolean z9) throws IOException {
        c7783n.m16465H(24, z9, this.f36660a);
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: s */
    public final boolean mo17941s() {
        return false;
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: v */
    public int mo17942v(boolean z9) {
        return C7783n.m16457t(this.f36660a.length, z9);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x004f, code lost:
    
        if (r7[r0 - 2] != 48) goto L37;
     */
    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AbstractC8792t mo17943z() {
        boolean zM2671e;
        try {
            String strM2668b = AbstractC1068h.m2668b("org.bouncycastle.asn1.allow_non_der_time");
            zM2671e = strM2668b == null ? true : AbstractC1068h.m2671e(strM2668b);
        } catch (AccessControlException unused) {
            zM2671e = false;
        }
        byte[] bArr = this.f36660a;
        if (!zM2671e) {
            int length = bArr.length;
            if (length >= 15) {
                int i11 = length - 1;
                if (bArr[i11] == 90) {
                    for (int i12 = 0; i12 != 14; i12++) {
                        byte b9 = bArr[i12];
                        if (b9 >= 48 && b9 <= 57) {
                        }
                    }
                    if (length != 15) {
                        if (bArr[14] == 46 && length >= 17) {
                            for (int i13 = 15; i13 != i11; i13++) {
                                byte b11 = bArr[i13];
                                if (b11 >= 48 && b11 <= 57) {
                                }
                            }
                        }
                    }
                }
            }
            throw new C8781p0("cannot emit GeneralizedTime as DER: not in DER format (see Properties.ASN1_ALLOW_NON_DER_TIME)");
        }
        return new C8790s0(bArr);
    }

    public C8762j(byte[] bArr) {
        if (bArr.length < 4) {
            throw new IllegalArgumentException("GeneralizedTime string too short");
        }
        this.f36660a = bArr;
        if (!m17986K(0) || !m17986K(1) || !m17986K(2) || !m17986K(3)) {
            throw new IllegalArgumentException("illegal characters in GeneralizedTime string");
        }
    }
}
