package p578y9;

import com.samsung.android.sdk.cover.ScoverState;
import java.net.IDN;
import java.net.InetAddress;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p227iz.C5906g;
import p535wy.AbstractC11571b;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12172v;

/* JADX INFO: renamed from: y9.qc */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12595qc {
    /* JADX WARN: Code duplicated, block: B:55:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ac A[LOOP:1: B:54:0x00a0->B:57:0x00ac, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:79:0x00b2 A[EDGE_INSN: B:79:0x00b2->B:58:0x00b2 BREAK  A[LOOP:1: B:54:0x00a0->B:57:0x00ac], SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static final InetAddress m22124a(int i11, int i12, String str) {
        int i13;
        int i14;
        int iM20838r;
        byte[] bArr = new byte[16];
        int i15 = i11;
        int i16 = 0;
        int i17 = -1;
        int i18 = -1;
        while (i15 < i12) {
            if (i16 == 16) {
                return null;
            }
            int i19 = i15 + 2;
            if (i19 <= i12 && AbstractC12172v.m21693n(i15, str, "::", false)) {
                if (i17 != -1) {
                    return null;
                }
                i16 += 2;
                i17 = i16;
                if (i19 == i12) {
                    break;
                }
                i18 = i19;
                i13 = 0;
                i15 = i18;
                while (i15 < i12) {
                    iM20838r = AbstractC11571b.m20838r(str.charAt(i15));
                    if (iM20838r != -1) {
                        break;
                        break;
                    }
                    i13 = (i13 << 4) + iM20838r;
                    i15++;
                }
                i14 = i15 - i18;
                return i14 == 0 ? null : null;
            }
            if (i16 != 0) {
                if (!AbstractC12172v.m21693n(i15, str, ":", false)) {
                    if (!AbstractC12172v.m21693n(i15, str, ".", false)) {
                        return null;
                    }
                    int i21 = i16 - 2;
                    int i22 = i21;
                    while (i18 < i12) {
                        if (i22 == 16) {
                            return null;
                        }
                        if (i22 != i21) {
                            if (str.charAt(i18) != '.') {
                                return null;
                            }
                            i18++;
                        }
                        int i23 = 0;
                        int i24 = i18;
                        while (i24 < i12) {
                            char cCharAt = str.charAt(i24);
                            if (AbstractC6405j.m14279g(cCharAt, 48) < 0 || AbstractC6405j.m14279g(cCharAt, 57) > 0) {
                                break;
                            }
                            if ((i23 == 0 && i18 != i24) || (i23 = ((i23 * 10) + cCharAt) - 48) > 255) {
                                return null;
                            }
                            i24++;
                        }
                        if (i24 - i18 == 0) {
                            return null;
                        }
                        bArr[i22] = (byte) i23;
                        i22++;
                        i18 = i24;
                    }
                    if (i22 != i16 + 2) {
                        return null;
                    }
                    i16 += 2;
                    break;
                }
                i15++;
            }
            i18 = i15;
            i13 = 0;
            i15 = i18;
            while (i15 < i12) {
                iM20838r = AbstractC11571b.m20838r(str.charAt(i15));
                if (iM20838r != -1) {
                    break;
                }
                i13 = (i13 << 4) + iM20838r;
                i15++;
            }
            i14 = i15 - i18;
            if (i14 == 0 && i14 <= 4) {
                int i25 = i16 + 1;
                bArr[i16] = (byte) (255 & (i13 >>> 8));
                i16 += 2;
                bArr[i25] = (byte) (i13 & ScoverState.TYPE_NFC_SMART_COVER);
            }
        }
        if (i16 != 16) {
            if (i17 == -1) {
                return null;
            }
            int i26 = i16 - i17;
            System.arraycopy(bArr, i17, bArr, 16 - i26, i26);
            Arrays.fill(bArr, i17, (16 - i16) + i17, (byte) 0);
        }
        return InetAddress.getByAddress(bArr);
    }

    /* JADX INFO: renamed from: b */
    public static final String m22125b(String str) {
        AbstractC6405j.m14278f(str, "<this>");
        int i11 = 0;
        int i12 = -1;
        if (!AbstractC12165o.m21672s(str, ":", false)) {
            try {
                String ascii = IDN.toASCII(str);
                AbstractC6405j.m14277e(ascii, "toASCII(host)");
                Locale US = Locale.US;
                AbstractC6405j.m14277e(US, "US");
                String lowerCase = ascii.toLowerCase(US);
                AbstractC6405j.m14277e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                if (lowerCase.length() == 0) {
                    return null;
                }
                int length = lowerCase.length();
                for (int i13 = 0; i13 < length; i13++) {
                    char cCharAt = lowerCase.charAt(i13);
                    if (AbstractC6405j.m14279g(cCharAt, 31) <= 0 || AbstractC6405j.m14279g(cCharAt, 127) >= 0 || AbstractC12165o.m21679z(" #%/:?@[\\]", cCharAt, 0, 6) != -1) {
                        return null;
                    }
                }
                return lowerCase;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
        InetAddress inetAddressM22124a = (AbstractC12172v.m21694o(str, "[", false) && AbstractC12172v.m21686g(str, "]", false)) ? m22124a(1, str.length() - 1, str) : m22124a(0, str.length(), str);
        if (inetAddressM22124a == null) {
            return null;
        }
        byte[] address = inetAddressM22124a.getAddress();
        if (address.length != 16) {
            if (address.length == 4) {
                return inetAddressM22124a.getHostAddress();
            }
            throw new AssertionError(AbstractC0073a.m155g('\'', "Invalid IPv6 address: '", str));
        }
        int i14 = 0;
        int i15 = 0;
        while (i14 < address.length) {
            int i16 = i14;
            while (i16 < 16 && address[i16] == 0 && address[i16 + 1] == 0) {
                i16 += 2;
            }
            int i17 = i16 - i14;
            if (i17 > i15 && i17 >= 4) {
                i12 = i14;
                i15 = i17;
            }
            i14 = i16 + 2;
        }
        C5906g c5906g = new C5906g();
        while (i11 < address.length) {
            if (i11 == i12) {
                c5906g.m13524a0(58);
                i11 += i15;
                if (i11 == 16) {
                    c5906g.m13524a0(58);
                }
            } else {
                if (i11 > 0) {
                    c5906g.m13524a0(58);
                }
                byte b9 = address[i11];
                byte[] bArr = AbstractC11571b.f44690a;
                c5906g.m13532g0(((b9 & 255) << 8) | (address[i11 + 1] & 255));
                i11 += 2;
            }
        }
        return c5906g.m13513M();
    }
}
