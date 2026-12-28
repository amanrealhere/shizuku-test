package p355os;

import at.C0776a;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import lt.C6846d;
import mt.AbstractC7309c;
import mt.C7308b;
import mu.AbstractC7325h0;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p200hv.C5474c;
import p522w9.AbstractC11096hd;
import p566xx.AbstractC12151a;

/* JADX INFO: renamed from: os.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7972b {

    /* JADX INFO: renamed from: a */
    public static final Set f33844a;

    /* JADX INFO: renamed from: b */
    public static final Set f33845b;

    /* JADX INFO: renamed from: c */
    public static final ArrayList f33846c;

    /* JADX INFO: renamed from: d */
    public static final ArrayList f33847d;

    static {
        ArrayList arrayListM15744f0 = AbstractC7332o.m15744f0(AbstractC7332o.m15742d0(new C5474c('a', 'z'), new C5474c('A', 'Z')), new C5474c('0', '9'));
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(arrayListM15744f0, 10));
        Iterator it = arrayListM15744f0.iterator();
        while (it.hasNext()) {
            arrayList.add(Byte.valueOf((byte) ((Character) it.next()).charValue()));
        }
        f33844a = AbstractC7332o.m15711A0(arrayList);
        f33845b = AbstractC7332o.m15711A0(AbstractC7332o.m15744f0(AbstractC7332o.m15742d0(new C5474c('a', 'z'), new C5474c('A', 'Z')), new C5474c('0', '9')));
        AbstractC7332o.m15711A0(AbstractC7332o.m15744f0(AbstractC7332o.m15742d0(new C5474c('a', 'f'), new C5474c('A', 'F')), new C5474c('0', '9')));
        Set setM15683Q = AbstractC7329l.m15683Q(new Character[]{':', '/', '?', '#', '[', ']', '@', '!', '$', '&', '\'', '(', ')', '*', ',', ';', '=', '-', '.', '_', '~', '+'});
        ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(setM15683Q, 10));
        Iterator it2 = setM15683Q.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Byte.valueOf((byte) ((Character) it2.next()).charValue()));
        }
        f33846c = arrayList2;
        AbstractC7329l.m15683Q(new Character[]{':', '@', '!', '$', '&', '\'', '(', ')', '*', '+', ',', ';', '=', '-', '.', '_', '~'});
        AbstractC7325h0.m15657e(f33845b, AbstractC7329l.m15683Q(new Character[]{'!', '#', '$', '&', '+', '-', '.', '^', '_', '`', '|', '~'}));
        List listM15780j = AbstractC7333p.m15780j('-', '.', '_', '~');
        ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(listM15780j, 10));
        Iterator it3 = listM15780j.iterator();
        while (it3.hasNext()) {
            arrayList3.add(Byte.valueOf((byte) ((Character) it3.next()).charValue()));
        }
        f33847d = arrayList3;
    }

    /* JADX INFO: renamed from: a */
    public static final String m17038a(byte b9) {
        int i11 = (b9 & 255) >> 4;
        int i12 = b9 & 15;
        return new String(new char[]{'%', (char) ((i11 < 0 || i11 >= 10) ? ((char) (i11 + 65)) - '\n' : i11 + 48), (char) ((i12 < 0 || i12 >= 10) ? ((char) (i12 + 65)) - '\n' : i12 + 48)});
    }

    /* JADX INFO: renamed from: b */
    public static final int m17039b(char c11) {
        if ('0' <= c11 && c11 < ':') {
            return c11 - '0';
        }
        if ('A' <= c11 && c11 < 'G') {
            return c11 - '7';
        }
        if ('a' > c11 || c11 >= 'g') {
            return -1;
        }
        return c11 - 'W';
    }

    /* JADX INFO: renamed from: c */
    public static final String m17040c(String str, int i11, int i12, boolean z9, Charset charset) throws C0776a {
        int i13 = i11;
        while (i13 < i12) {
            char cCharAt = str.charAt(i13);
            if (cCharAt == '%' || (z9 && cCharAt == '+')) {
                int i14 = i12 - i11;
                if (i14 > 255) {
                    i14 /= 3;
                }
                StringBuilder sb2 = new StringBuilder(i14);
                if (i13 > i11) {
                    sb2.append((CharSequence) str, i11, i13);
                }
                byte[] bArr = null;
                while (i13 < i12) {
                    char cCharAt2 = str.charAt(i13);
                    if (z9 && cCharAt2 == '+') {
                        sb2.append(' ');
                    } else if (cCharAt2 == '%') {
                        if (bArr == null) {
                            bArr = new byte[(i12 - i13) / 3];
                        }
                        int i15 = 0;
                        while (i13 < i12 && str.charAt(i13) == '%') {
                            int i16 = i13 + 2;
                            if (i16 >= i12) {
                                throw new C0776a("Incomplete trailing HEX escape: " + str.subSequence(i13, str.length()).toString() + ", in " + ((Object) str) + " at " + i13, 8);
                            }
                            int i17 = i13 + 1;
                            int iM17039b = m17039b(str.charAt(i17));
                            int iM17039b2 = m17039b(str.charAt(i16));
                            if (iM17039b == -1 || iM17039b2 == -1) {
                                throw new C0776a("Wrong HEX escape: %" + str.charAt(i17) + str.charAt(i16) + ", in " + ((Object) str) + ", at " + i13, 8);
                            }
                            bArr[i15] = (byte) ((iM17039b * 16) + iM17039b2);
                            i13 += 3;
                            i15++;
                        }
                        sb2.append(new String(bArr, 0, i15, charset));
                    } else {
                        sb2.append(cCharAt2);
                    }
                    i13++;
                }
                String string = sb2.toString();
                AbstractC6405j.m14277e(string, "sb.toString()");
                return string;
            }
            i13++;
        }
        if (i11 == 0 && i12 == str.length()) {
            return str.toString();
        }
        String strSubstring = str.substring(i11, i12);
        AbstractC6405j.m14277e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: d */
    public static String m17041d(String str) {
        int length = str.length();
        Charset charset = AbstractC12151a.f46090a;
        AbstractC6405j.m14278f(str, "<this>");
        AbstractC6405j.m14278f(charset, "charset");
        return m17040c(str, 0, length, false, charset);
    }

    /* JADX INFO: renamed from: e */
    public static String m17042e(String str, int i11, int i12, int i13) {
        if ((i13 & 1) != 0) {
            i11 = 0;
        }
        if ((i13 & 2) != 0) {
            i12 = str.length();
        }
        boolean z9 = (i13 & 4) == 0;
        Charset charset = AbstractC12151a.f46090a;
        AbstractC6405j.m14278f(str, "<this>");
        AbstractC6405j.m14278f(charset, "charset");
        return m17040c(str, i11, i12, z9, charset);
    }

    /* JADX INFO: renamed from: f */
    public static final String m17043f(String str, boolean z9) {
        AbstractC6405j.m14278f(str, "<this>");
        StringBuilder sb2 = new StringBuilder();
        CharsetEncoder charsetEncoderNewEncoder = AbstractC12151a.f46090a.newEncoder();
        AbstractC6405j.m14277e(charsetEncoderNewEncoder, "UTF_8.newEncoder()");
        m17044g(AbstractC11096hd.m20400b(charsetEncoderNewEncoder, str, 0, str.length()), new C7970a(sb2, z9));
        String string = sb2.toString();
        AbstractC6405j.m14277e(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    /* JADX INFO: renamed from: g */
    public static final void m17044g(C6846d c6846d, Function1 function1) {
        boolean z9 = true;
        C7308b c7308bM15633d = AbstractC7309c.m15633d(c6846d, 1);
        if (c7308bM15633d == null) {
            return;
        }
        while (true) {
            try {
                if (c7308bM15633d.f29796c > c7308bM15633d.f29795b) {
                    function1.invoke(Byte.valueOf(c7308bM15633d.m15023d()));
                } else {
                    try {
                        c7308bM15633d = AbstractC7309c.m15634e(c6846d, c7308bM15633d);
                        if (c7308bM15633d == null) {
                            return;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        z9 = false;
                        if (z9) {
                            AbstractC7309c.m15630a(c6846d, c7308bM15633d);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }
}
