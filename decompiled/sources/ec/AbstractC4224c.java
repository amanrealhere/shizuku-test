package ec;

import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.nio.ByteBuffer;
import java.util.Locale;
import p578y9.AbstractC12580pf;
import p609zb.C13075b;

/* JADX INFO: renamed from: ec.c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4224c {

    /* JADX INFO: renamed from: a */
    public static final C13075b f21351a = new C13075b('.');

    /* JADX INFO: renamed from: b */
    public static final C13075b f21352b = new C13075b(':');

    static {
        C4223b c4223b = new C4223b();
        byte[] bArrM11693b = m11693b("127.0.0.1", c4223b);
        if (bArrM11693b == null) {
            Locale locale = Locale.ROOT;
            throw new IllegalArgumentException("'127.0.0.1' is not an IP string literal.");
        }
        C4223b c4223b2 = new C4223b();
        byte[] bArrM11693b2 = m11693b("0.0.0.0", c4223b2);
        if (bArrM11693b2 != null) {
        } else {
            Locale locale2 = Locale.ROOT;
            throw new IllegalArgumentException("'0.0.0.0' is not an IP string literal.");
        }
    }

    /* JADX INFO: renamed from: a */
    public static InetAddress m11692a(String str, byte[] bArr) {
        try {
            InetAddress byAddress = InetAddress.getByAddress(bArr);
            if (str == null) {
                return byAddress;
            }
            AbstractC12580pf.m22108e(byAddress instanceof Inet6Address, "Unexpected state, scope should only appear for ipv6");
            Inet6Address inet6Address = (Inet6Address) byAddress;
            int length = str.length();
            int i11 = 0;
            for (int i12 = 0; i12 < length; i12++) {
                if (i11 <= 214748364) {
                    int i13 = i11 * 10;
                    int iDigit = Character.digit(str.charAt(i12), 10);
                    if (iDigit >= 0) {
                        i11 = i13 + iDigit;
                    }
                }
                i11 = -1;
            }
            if (i11 != -1) {
                return Inet6Address.getByAddress(inet6Address.getHostAddress(), inet6Address.getAddress(), i11);
            }
            try {
                NetworkInterface byName = NetworkInterface.getByName(str);
                if (byName != null) {
                    return Inet6Address.getByAddress(inet6Address.getHostAddress(), inet6Address.getAddress(), byName);
                }
                Locale locale = Locale.ROOT;
                throw new IllegalArgumentException("No such interface: '" + str + "'");
            } catch (SocketException | UnknownHostException e2) {
                throw new IllegalArgumentException("No such interface: " + str, e2);
            }
        } catch (UnknownHostException e11) {
            throw new AssertionError(e11);
        }
    }

    /* JADX WARN: Code duplicated, block: B:120:0x0151 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0088 A[PHI: r13
      0x0088: PHI (r13v2 java.lang.String) = (r13v0 java.lang.String), (r13v14 java.lang.String) binds: [B:22:0x0039, B:27:0x0084] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:30:0x008a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x008c  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:73:0x0111  */
    /* JADX WARN: Code duplicated, block: B:74:0x0112  */
    /* JADX WARN: Code duplicated, block: B:77:0x0119 A[Catch: NumberFormatException -> 0x0166, TryCatch #0 {NumberFormatException -> 0x0166, blocks: (B:71:0x010b, B:75:0x0113, B:77:0x0119, B:79:0x011f, B:80:0x0123, B:84:0x012c, B:93:0x014e, B:85:0x0132, B:91:0x013c, B:92:0x014a, B:94:0x0151, B:95:0x0156), top: B:105:0x010b }] */
    /* JADX WARN: Code duplicated, block: B:79:0x011f A[Catch: NumberFormatException -> 0x0166, TryCatch #0 {NumberFormatException -> 0x0166, blocks: (B:71:0x010b, B:75:0x0113, B:77:0x0119, B:79:0x011f, B:80:0x0123, B:84:0x012c, B:93:0x014e, B:85:0x0132, B:91:0x013c, B:92:0x014a, B:94:0x0151, B:95:0x0156), top: B:105:0x010b }] */
    /* JADX WARN: Code duplicated, block: B:82:0x0129  */
    /* JADX WARN: Code duplicated, block: B:84:0x012c A[Catch: NumberFormatException -> 0x0166, LOOP:3: B:83:0x012a->B:84:0x012c, LOOP_END, TryCatch #0 {NumberFormatException -> 0x0166, blocks: (B:71:0x010b, B:75:0x0113, B:77:0x0119, B:79:0x011f, B:80:0x0123, B:84:0x012c, B:93:0x014e, B:85:0x0132, B:91:0x013c, B:92:0x014a, B:94:0x0151, B:95:0x0156), top: B:105:0x010b }] */
    /* JADX WARN: Code duplicated, block: B:85:0x0132 A[Catch: NumberFormatException -> 0x0166, TryCatch #0 {NumberFormatException -> 0x0166, blocks: (B:71:0x010b, B:75:0x0113, B:77:0x0119, B:79:0x011f, B:80:0x0123, B:84:0x012c, B:93:0x014e, B:85:0x0132, B:91:0x013c, B:92:0x014a, B:94:0x0151, B:95:0x0156), top: B:105:0x010b }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0136  */
    /* JADX INFO: renamed from: b */
    public static byte[] m11693b(String str, C4223b c4223b) {
        int i11;
        int iMo22045a;
        int i12;
        int i13;
        ByteBuffer byteBufferAllocate;
        int iIndexOf;
        int i14;
        int i15;
        int i16 = 0;
        boolean z9 = false;
        boolean z11 = false;
        while (true) {
            i11 = 1;
            if (i16 >= str.length()) {
                i16 = -1;
                break;
            }
            char cCharAt = str.charAt(i16);
            if (cCharAt == '.') {
                z9 = true;
            } else {
                if (cCharAt != ':') {
                    if (cCharAt == '%') {
                        break;
                    }
                    if (Character.digit(cCharAt, 16) == -1) {
                    }
                    return null;
                }
                if (z9) {
                    return null;
                }
                z11 = true;
            }
            i16++;
        }
        if (z11) {
            if (z9) {
                int iLastIndexOf = str.lastIndexOf(58) + 1;
                String strSubstring = str.substring(0, iLastIndexOf);
                byte[] bArrM11695d = m11695d(str.substring(iLastIndexOf));
                str = bArrM11695d == null ? null : strSubstring + Integer.toHexString(((bArrM11695d[0] & 255) << 8) | (bArrM11695d[1] & 255)) + ":" + Integer.toHexString((bArrM11695d[3] & 255) | ((bArrM11695d[2] & 255) << 8));
                if (str != null) {
                    if (i16 != -1) {
                        if (c4223b != null) {
                            c4223b.f21350b = str.substring(i16 + 1);
                        }
                        str = str.substring(0, i16);
                    }
                    iMo22045a = f21352b.mo22045a(str);
                    if (iMo22045a >= 2 && iMo22045a <= 8) {
                        int i17 = iMo22045a + 1;
                        i12 = 8 - i17;
                        boolean z12 = false;
                        for (i13 = 0; i13 < str.length() - 1; i13++) {
                            if (str.charAt(i13) != ':' && str.charAt(i13 + 1) == ':') {
                                if (!z12) {
                                    int i18 = i12 + 1;
                                    if (i13 == 0) {
                                        i18 = i12 + 2;
                                    }
                                    if (i13 == str.length() - 2) {
                                        i18++;
                                    }
                                    i12 = i18;
                                    z12 = true;
                                }
                            }
                        }
                        if ((str.charAt(0) == ':' || str.charAt(1) == ':') && ((str.charAt(str.length() - 1) != ':' || str.charAt(str.length() - 2) == ':') && ((!z12 || i12 > 0) && (z12 || i17 == 8)))) {
                            byteBufferAllocate = ByteBuffer.allocate(16);
                            try {
                                if (str.charAt(0) != ':') {
                                    i11 = 0;
                                }
                                while (i11 < str.length()) {
                                    iIndexOf = str.indexOf(58, i11);
                                    if (iIndexOf == -1) {
                                        iIndexOf = str.length();
                                    }
                                    if (str.charAt(i11) == ':') {
                                        for (i15 = 0; i15 < i12; i15++) {
                                            byteBufferAllocate.putShort((short) 0);
                                        }
                                    } else {
                                        i14 = iIndexOf - i11;
                                        if (i14 > 0 || i14 > 4) {
                                            throw new NumberFormatException();
                                        }
                                        int iDigit = 0;
                                        while (i11 < iIndexOf) {
                                            iDigit = (iDigit << 4) | Character.digit(str.charAt(i11), 16);
                                            i11++;
                                        }
                                        byteBufferAllocate.putShort((short) iDigit);
                                    }
                                    i11 = iIndexOf + 1;
                                }
                                return byteBufferAllocate.array();
                            } catch (NumberFormatException unused) {
                            }
                        }
                    }
                }
            } else {
                if (i16 != -1) {
                    if (c4223b != null) {
                        c4223b.f21350b = str.substring(i16 + 1);
                    }
                    str = str.substring(0, i16);
                }
                iMo22045a = f21352b.mo22045a(str);
                if (iMo22045a >= 2) {
                    int i19 = iMo22045a + 1;
                    i12 = 8 - i19;
                    boolean z13 = false;
                    while (i13 < str.length() - 1) {
                        if (str.charAt(i13) != ':') {
                        }
                    }
                    if (str.charAt(0) == ':') {
                        byteBufferAllocate = ByteBuffer.allocate(16);
                        if (str.charAt(0) != ':') {
                            i11 = 0;
                        }
                        while (i11 < str.length()) {
                            iIndexOf = str.indexOf(58, i11);
                            if (iIndexOf == -1) {
                                iIndexOf = str.length();
                            }
                            if (str.charAt(i11) == ':') {
                                i14 = iIndexOf - i11;
                                if (i14 > 0) {
                                }
                                throw new NumberFormatException();
                            }
                            while (i15 < i12) {
                                byteBufferAllocate.putShort((short) 0);
                            }
                            i11 = iIndexOf + 1;
                        }
                        return byteBufferAllocate.array();
                    }
                    byteBufferAllocate = ByteBuffer.allocate(16);
                    if (str.charAt(0) != ':') {
                        i11 = 0;
                    }
                    while (i11 < str.length()) {
                        iIndexOf = str.indexOf(58, i11);
                        if (iIndexOf == -1) {
                            iIndexOf = str.length();
                        }
                        if (str.charAt(i11) == ':') {
                            i14 = iIndexOf - i11;
                            if (i14 > 0) {
                            }
                            throw new NumberFormatException();
                        }
                        while (i15 < i12) {
                            byteBufferAllocate.putShort((short) 0);
                        }
                        i11 = iIndexOf + 1;
                    }
                    return byteBufferAllocate.array();
                }
            }
        } else if (z9 && i16 == -1) {
            return m11695d(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static byte m11694c(int i11, int i12, String str) {
        int i13 = i12 - i11;
        if (i13 <= 0 || i13 > 3) {
            throw new NumberFormatException();
        }
        if (i13 > 1 && str.charAt(i11) == '0') {
            throw new NumberFormatException();
        }
        int i14 = 0;
        while (i11 < i12) {
            int i15 = i14 * 10;
            int iDigit = Character.digit(str.charAt(i11), 10);
            if (iDigit < 0) {
                throw new NumberFormatException();
            }
            i14 = i15 + iDigit;
            i11++;
        }
        if (i14 <= 255) {
            return (byte) i14;
        }
        throw new NumberFormatException();
    }

    /* JADX INFO: renamed from: d */
    public static byte[] m11695d(String str) {
        if (f21351a.mo22045a(str) + 1 != 4) {
            return null;
        }
        byte[] bArr = new byte[4];
        int i11 = 0;
        for (int i12 = 0; i12 < 4; i12++) {
            int iIndexOf = str.indexOf(46, i11);
            if (iIndexOf == -1) {
                iIndexOf = str.length();
            }
            try {
                bArr[i12] = m11694c(i11, iIndexOf, str);
                i11 = iIndexOf + 1;
            } catch (NumberFormatException unused) {
                return null;
            }
        }
        return bArr;
    }
}
