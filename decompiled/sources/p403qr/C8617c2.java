package p403qr;

import ac.C0218d;
import androidx.fragment.app.C0436e0;
import bw.C1219i;
import com.samsung.android.ocr.AbstractC2834b;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CodingErrorAction;
import java.nio.charset.MalformedInputException;
import java.nio.charset.StandardCharsets;
import java.util.BitSet;
import java.util.Objects;
import p004a3.AbstractC0073a;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: qr.c2 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8617c2 {

    /* JADX INFO: renamed from: h */
    public static final BitSet f36317h = BitSet.valueOf(new long[]{287948901175001088L});

    /* JADX INFO: renamed from: i */
    public static final BitSet f36318i = BitSet.valueOf(new long[]{0, 576460743847706622L});

    /* JADX INFO: renamed from: j */
    public static final BitSet f36319j = BitSet.valueOf(new long[]{288063250384289792L, 576460743847706622L});

    /* JADX INFO: renamed from: k */
    public static final BitSet f36320k = BitSet.valueOf(new long[]{288054454291267584L, 5188146764422578174L});

    /* JADX INFO: renamed from: l */
    public static final BitSet f36321l;

    /* JADX INFO: renamed from: m */
    public static final BitSet f36322m;

    /* JADX INFO: renamed from: n */
    public static final BitSet f36323n;

    /* JADX INFO: renamed from: o */
    public static final BitSet f36324o;

    /* JADX INFO: renamed from: p */
    public static final BitSet f36325p;

    /* JADX INFO: renamed from: q */
    public static final BitSet f36326q;

    /* JADX INFO: renamed from: r */
    public static final char[] f36327r;

    /* JADX INFO: renamed from: a */
    public final String f36328a;

    /* JADX INFO: renamed from: b */
    public final String f36329b;

    /* JADX INFO: renamed from: c */
    public final String f36330c;

    /* JADX INFO: renamed from: d */
    public final String f36331d;

    /* JADX INFO: renamed from: e */
    public final String f36332e;

    /* JADX INFO: renamed from: f */
    public final String f36333f;

    /* JADX INFO: renamed from: g */
    public final String f36334g;

    static {
        BitSet.valueOf(new long[]{-8935000888854970368L, 671088641});
        BitSet.valueOf(new long[]{2882338748320710656L});
        BitSet.valueOf(new long[]{-6052662140534259712L, 671088641});
        f36321l = BitSet.valueOf(new long[]{3170393202611978240L, 5188146764422578174L});
        f36322m = BitSet.valueOf(new long[]{3458623578763689984L, 5188146764422578174L});
        f36323n = BitSet.valueOf(new long[]{3458623578763689984L, 5188146764422578175L});
        f36324o = BitSet.valueOf(new long[]{3458764316252045312L, 5188146764422578175L});
        BitSet bitSetValueOf = BitSet.valueOf(new long[]{-5764607720602730496L, 5188146764422578175L});
        f36325p = bitSetValueOf;
        f36326q = bitSetValueOf;
        f36327r = "0123456789ABCDEF".toCharArray();
    }

    public C8617c2(C1219i c1219i) {
        String str = (String) c1219i.f5119b;
        AbstractC12580pf.m22112i(str, "scheme");
        this.f36328a = str;
        this.f36329b = (String) c1219i.f5123f;
        String str2 = (String) c1219i.f5124s;
        this.f36330c = str2;
        this.f36331d = (String) c1219i.f5117H;
        String str3 = (String) c1219i.f5120c;
        this.f36332e = str3;
        this.f36333f = (String) c1219i.f5121d;
        this.f36334g = (String) c1219i.f5122e;
        if (str2 == null) {
            if (str3.startsWith("//")) {
                throw new IllegalArgumentException("No authority -- Path cannot start with '//'");
            }
        } else if (!str3.isEmpty() && !str3.startsWith("/")) {
            throw new IllegalArgumentException("Has authority -- Non-empty path must start with '/'");
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m17690a(String str, BitSet bitSet) {
        if (str == null) {
            return null;
        }
        CharsetEncoder charsetEncoderNewEncoder = StandardCharsets.UTF_8.newEncoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPORT;
        try {
            ByteBuffer byteBufferEncode = charsetEncoderNewEncoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction).encode(CharBuffer.wrap(str));
            StringBuilder sb2 = new StringBuilder();
            while (byteBufferEncode.hasRemaining()) {
                byte b9 = byteBufferEncode.get();
                int i11 = b9 & 255;
                if (bitSet.get(i11)) {
                    sb2.append((char) i11);
                } else {
                    sb2.append('%');
                    char[] cArr = f36327r;
                    sb2.append(cArr[(b9 & 240) >> 4]);
                    sb2.append(cArr[b9 & 15]);
                }
            }
            return sb2.toString();
        } catch (MalformedInputException e2) {
            throw new IllegalArgumentException("Malformed input", e2);
        } catch (CharacterCodingException e11) {
            throw new C0436e0(e11, 16);
        }
    }

    /* JADX INFO: renamed from: c */
    public static C8617c2 m17691c(String str) {
        int i11;
        C1219i c1219i = new C1219i(7);
        int length = str.length();
        int i12 = 0;
        while (true) {
            i11 = -1;
            if (i12 < length) {
                char cCharAt = str.charAt(i12);
                if (cCharAt == ':') {
                    break;
                }
                if (cCharAt != '/' && cCharAt != '?' && cCharAt != '#') {
                    i12++;
                }
            }
            i12 = -1;
            break;
        }
        if (i12 < 0) {
            throw new IllegalArgumentException("Missing required scheme.");
        }
        c1219i.m2934v(str.substring(0, i12));
        int i13 = i12 + 1;
        int i14 = i12 + 2;
        if (i14 < length && str.charAt(i13) == '/' && str.charAt(i14) == '/') {
            int i15 = i12 + 3;
            i13 = i15;
            while (i13 < length) {
                char cCharAt2 = str.charAt(i13);
                if (cCharAt2 == '/' || cCharAt2 == '?' || cCharAt2 == '#') {
                    break;
                }
                i13++;
            }
            String strSubstring = str.substring(i15, i13);
            if (strSubstring == null) {
                c1219i.f5123f = null;
                c1219i.f5124s = null;
                c1219i.f5117H = null;
            } else {
                int iIndexOf = strSubstring.indexOf(64);
                if (iIndexOf >= 0) {
                    String strSubstring2 = strSubstring.substring(0, iIndexOf);
                    m17693e(strSubstring2, "userInfo", f36322m, null);
                    c1219i.f5123f = strSubstring2;
                } else {
                    c1219i.f5123f = null;
                }
                int i16 = iIndexOf >= 0 ? iIndexOf + 1 : 0;
                for (int length2 = strSubstring.length() - 1; length2 >= i16; length2--) {
                    char cCharAt3 = strSubstring.charAt(length2);
                    if (cCharAt3 == ':') {
                        i11 = length2;
                        break;
                    }
                    if (cCharAt3 == ']' || !f36317h.get(cCharAt3)) {
                        break;
                    }
                }
                if (i11 < 0) {
                    c1219i.m2933u(strSubstring.substring(i16));
                    c1219i.f5117H = null;
                } else {
                    c1219i.m2933u(strSubstring.substring(i16, i11));
                    String strSubstring3 = strSubstring.substring(i11 + 1);
                    if (strSubstring3 != null && !strSubstring3.isEmpty()) {
                        try {
                            Integer.parseInt(strSubstring3);
                        } catch (NumberFormatException e2) {
                            throw new IllegalArgumentException("Invalid port", e2);
                        }
                    }
                    c1219i.f5117H = strSubstring3;
                }
            }
        }
        int i17 = i13;
        while (i17 < length) {
            char cCharAt4 = str.charAt(i17);
            if (cCharAt4 == '?' || cCharAt4 == '#') {
                break;
            }
            i17++;
        }
        String strSubstring4 = str.substring(i13, i17);
        AbstractC12580pf.m22108e(strSubstring4 != null, "Path can be empty but not null");
        m17692d(strSubstring4, null);
        c1219i.f5120c = strSubstring4;
        if (i17 < length && str.charAt(i17) == '?') {
            int i18 = i17 + 1;
            int i19 = i18;
            while (i19 < length && str.charAt(i19) != '#') {
                i19++;
            }
            String strSubstring5 = str.substring(i18, i19);
            if (strSubstring5 != null) {
                m17693e(strSubstring5, "query", f36325p, null);
            }
            c1219i.f5121d = strSubstring5;
            i17 = i19;
        }
        if (i17 < length && str.charAt(i17) == '#') {
            String strSubstring6 = str.substring(i17 + 1);
            if (strSubstring6 != null) {
                m17693e(strSubstring6, "fragment", f36326q, null);
            }
            c1219i.f5122e = strSubstring6;
        }
        return c1219i.m2926c();
    }

    /* JADX INFO: renamed from: d */
    public static void m17692d(String str, C0218d c0218d) {
        String strSubstring;
        int length;
        int iStartsWith = str.startsWith("/");
        while (iStartsWith < str.length()) {
            int iIndexOf = str.indexOf(47, iStartsWith);
            if (iIndexOf >= 0) {
                strSubstring = str.substring(iStartsWith, iIndexOf);
                length = iIndexOf + 1;
            } else {
                strSubstring = str.substring(iStartsWith);
                length = str.length();
            }
            if (c0218d != null) {
                c0218d.m513a(m17694f(strSubstring));
            } else {
                m17693e(strSubstring, "path segment", f36323n, null);
            }
            iStartsWith = length;
        }
        if (!str.endsWith("/") || c0218d == null) {
            return;
        }
        c0218d.m513a("");
    }

    /* JADX INFO: renamed from: e */
    public static void m17693e(String str, String str2, BitSet bitSet, ByteBuffer byteBuffer) {
        int i11 = 0;
        while (i11 < str.length()) {
            char cCharAt = str.charAt(i11);
            if (cCharAt == '%') {
                int i12 = i11 + 2;
                if (i12 >= str.length()) {
                    StringBuilder sbM8499p = AbstractC2834b.m8499p("Invalid percent-encoding at index ", i11, " of ", str2, ": ");
                    sbM8499p.append((Object) str);
                    throw new IllegalArgumentException(sbM8499p.toString());
                }
                int iDigit = Character.digit(str.charAt(i11 + 1), 16);
                int iDigit2 = Character.digit(str.charAt(i12), 16);
                if (iDigit == -1 || iDigit2 == -1) {
                    StringBuilder sbM171w = AbstractC0073a.m171w("Invalid hex digit in ", i11, str2, " at index ", " of: ");
                    sbM171w.append((Object) str);
                    throw new IllegalArgumentException(sbM171w.toString());
                }
                if (byteBuffer != null) {
                    byteBuffer.put((byte) ((iDigit << 4) | iDigit2));
                }
                i11 = i12;
            } else {
                if (bitSet != null && !bitSet.get(cCharAt)) {
                    throw new IllegalArgumentException("Invalid character in " + str2 + " at index " + i11);
                }
                if (byteBuffer != null) {
                    byteBuffer.put((byte) cCharAt);
                }
            }
            i11++;
        }
    }

    /* JADX INFO: renamed from: f */
    public static String m17694f(String str) {
        if (str == null || str.indexOf(37) == -1) {
            return str;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(str.length());
        m17693e(str, "input", null, byteBufferAllocate);
        byteBufferAllocate.flip();
        try {
            CharsetDecoder charsetDecoderNewDecoder = StandardCharsets.UTF_8.newDecoder();
            CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
            return charsetDecoderNewDecoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction).decode(byteBufferAllocate).toString();
        } catch (CharacterCodingException e2) {
            throw new C0436e0(e2, 16);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m17695b(StringBuilder sb2) {
        String str = this.f36329b;
        if (str != null) {
            sb2.append(str);
            sb2.append('@');
        }
        String str2 = this.f36330c;
        if (str2 != null) {
            sb2.append(str2);
        }
        String str3 = this.f36331d;
        if (str3 != null) {
            sb2.append(':');
            sb2.append(str3);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C8617c2)) {
            return false;
        }
        C8617c2 c8617c2 = (C8617c2) obj;
        return Objects.equals(this.f36328a, c8617c2.f36328a) && Objects.equals(this.f36329b, c8617c2.f36329b) && Objects.equals(this.f36330c, c8617c2.f36330c) && Objects.equals(this.f36331d, c8617c2.f36331d) && Objects.equals(this.f36332e, c8617c2.f36332e) && Objects.equals(this.f36333f, c8617c2.f36333f) && Objects.equals(this.f36334g, c8617c2.f36334g);
    }

    public final int hashCode() {
        return Objects.hash(this.f36328a, this.f36329b, this.f36330c, this.f36331d, this.f36332e, this.f36333f, this.f36334g);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f36328a);
        sb2.append(':');
        if (this.f36330c != null) {
            sb2.append("//");
            m17695b(sb2);
        }
        sb2.append(this.f36332e);
        String str = this.f36333f;
        if (str != null) {
            sb2.append('?');
            sb2.append(str);
        }
        String str2 = this.f36334g;
        if (str2 != null) {
            sb2.append('#');
            sb2.append(str2);
        }
        return sb2.toString();
    }
}
