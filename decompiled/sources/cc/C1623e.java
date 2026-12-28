package cc;

import java.io.IOException;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Objects;
import p004a3.AbstractC0073a;
import p474u9.AbstractC10286v6;
import p578y9.AbstractC12508lf;
import p578y9.AbstractC12580pf;
import p578y9.AbstractC12598qf;

/* JADX INFO: renamed from: cc.e */
/* JADX INFO: loaded from: classes.dex */
public class C1623e {

    /* JADX INFO: renamed from: d */
    public static final C1621c f6569d = new C1621c("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");

    /* JADX INFO: renamed from: e */
    public static final C1621c f6570e = new C1621c("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");

    /* JADX INFO: renamed from: f */
    public static final C1620b f6571f;

    /* JADX INFO: renamed from: a */
    public final C1619a f6572a;

    /* JADX INFO: renamed from: b */
    public final Character f6573b;

    /* JADX INFO: renamed from: c */
    public volatile C1623e f6574c;

    static {
        new C1623e("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
        new C1623e("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV");
        f6571f = new C1620b(new C1619a("base16()", "0123456789ABCDEF".toCharArray()));
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001a  */
    public C1623e(C1619a c1619a, Character ch2) {
        boolean z9;
        c1619a.getClass();
        this.f6572a = c1619a;
        if (ch2 != null) {
            char cCharValue = ch2.charValue();
            byte[] bArr = c1619a.f6565g;
            if (cCharValue >= bArr.length || bArr[cCharValue] == -1) {
                z9 = true;
            } else {
                z9 = false;
            }
        } else {
            z9 = true;
        }
        AbstractC12580pf.m22106c("Padding character %s was already in alphabet", ch2, z9);
        this.f6573b = ch2;
    }

    /* JADX INFO: renamed from: a */
    public final byte[] m3472a(String str) {
        try {
            CharSequence charSequenceM3476h = m3476h(str);
            int length = (int) (((((long) this.f6572a.f6562d) * ((long) charSequenceM3476h.length())) + 7) / 8);
            byte[] bArr = new byte[length];
            int iMo3469b = mo3469b(bArr, charSequenceM3476h);
            if (iMo3469b == length) {
                return bArr;
            }
            byte[] bArr2 = new byte[iMo3469b];
            System.arraycopy(bArr, 0, bArr2, 0, iMo3469b);
            return bArr2;
        } catch (C1622d e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    /* JADX INFO: renamed from: b */
    public int mo3469b(byte[] bArr, CharSequence charSequence) throws C1622d {
        CharSequence charSequenceM3476h = m3476h(charSequence);
        int length = charSequenceM3476h.length();
        C1619a c1619a = this.f6572a;
        boolean[] zArr = c1619a.f6566h;
        int i11 = c1619a.f6562d;
        int i12 = c1619a.f6563e;
        if (!zArr[length % i12]) {
            throw new C1622d("Invalid input length " + charSequenceM3476h.length());
        }
        int i13 = 0;
        for (int i14 = 0; i14 < charSequenceM3476h.length(); i14 += i12) {
            long jM3468a = 0;
            int i15 = 0;
            for (int i16 = 0; i16 < i12; i16++) {
                jM3468a <<= i11;
                if (i14 + i16 < charSequenceM3476h.length()) {
                    jM3468a |= (long) c1619a.m3468a(charSequenceM3476h.charAt(i15 + i14));
                    i15++;
                }
            }
            int i17 = c1619a.f6564f;
            int i18 = (i17 * 8) - (i15 * i11);
            int i19 = (i17 - 1) * 8;
            while (i19 >= i18) {
                bArr[i13] = (byte) ((jM3468a >>> i19) & 255);
                i19 -= 8;
                i13++;
            }
        }
        return i13;
    }

    /* JADX INFO: renamed from: c */
    public final String m3473c(byte[] bArr) {
        int length = bArr.length;
        AbstractC12580pf.m22114k(0, length, bArr.length);
        C1619a c1619a = this.f6572a;
        int i11 = c1619a.f6563e;
        int i12 = c1619a.f6564f;
        RoundingMode roundingMode = RoundingMode.CEILING;
        StringBuilder sb2 = new StringBuilder(AbstractC10286v6.m19548a(length, i12) * i11);
        try {
            mo3470e(sb2, bArr, length);
            return sb2.toString();
        } catch (IOException e2) {
            throw new AssertionError(e2);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m3474d(StringBuilder sb2, byte[] bArr, int i11, int i12) {
        AbstractC12580pf.m22114k(i11, i11 + i12, bArr.length);
        C1619a c1619a = this.f6572a;
        int i13 = c1619a.f6564f;
        int i14 = c1619a.f6562d;
        int i15 = 0;
        AbstractC12580pf.m22107d(i12 <= i13);
        long j11 = 0;
        for (int i16 = 0; i16 < i12; i16++) {
            j11 = (j11 | ((long) (bArr[i11 + i16] & 255))) << 8;
        }
        int i17 = ((i12 + 1) * 8) - i14;
        while (i15 < i12 * 8) {
            sb2.append(c1619a.f6560b[((int) (j11 >>> (i17 - i15))) & c1619a.f6561c]);
            i15 += i14;
        }
        Character ch2 = this.f6573b;
        if (ch2 != null) {
            while (i15 < c1619a.f6564f * 8) {
                sb2.append(ch2.charValue());
                i15 += i14;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public void mo3470e(StringBuilder sb2, byte[] bArr, int i11) {
        int i12 = 0;
        AbstractC12580pf.m22114k(0, i11, bArr.length);
        while (i12 < i11) {
            C1619a c1619a = this.f6572a;
            m3474d(sb2, bArr, i12, Math.min(c1619a.f6564f, i11 - i12));
            i12 += c1619a.f6564f;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1623e) {
            C1623e c1623e = (C1623e) obj;
            if (this.f6572a.equals(c1623e.f6572a) && Objects.equals(this.f6573b, c1623e.f6573b)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00b6 A[EDGE_INSN: B:46:0x00b6->B:48:0x00bc BREAK  A[LOOP:0: B:5:0x000b->B:47:0x00b8]] */
    /* JADX INFO: renamed from: f */
    public final C1623e m3475f() {
        boolean z9;
        C1623e c1623eMo3471g = this.f6574c;
        if (c1623eMo3471g == null) {
            C1619a c1619a = this.f6572a;
            char[] cArr = c1619a.f6560b;
            for (char c11 : cArr) {
                if (AbstractC12508lf.m22024a(c11)) {
                    int length = cArr.length;
                    int i11 = 0;
                    while (true) {
                        if (i11 >= length) {
                            z9 = false;
                            break;
                        }
                        char c12 = cArr[i11];
                        if (c12 >= 'a' && c12 <= 'z') {
                            z9 = true;
                            break;
                        }
                        i11++;
                    }
                    AbstractC12580pf.m22117n("Cannot call lowerCase() on a mixed-case alphabet", !z9);
                    char[] cArr2 = new char[cArr.length];
                    for (int i12 = 0; i12 < cArr.length; i12++) {
                        char c13 = cArr[i12];
                        if (AbstractC12508lf.m22024a(c13)) {
                            c13 = (char) (c13 ^ ' ');
                        }
                        cArr2[i12] = c13;
                    }
                    C1619a c1619a2 = new C1619a(AbstractC0073a.m167s(new StringBuilder(), c1619a.f6559a, ".lowerCase()"), cArr2);
                    if (!c1619a.f6567i) {
                        c1619a = c1619a2;
                        break;
                    }
                    byte[] bArr = c1619a2.f6565g;
                    if (!c1619a2.f6567i) {
                        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                        for (int i13 = 65; i13 <= 90; i13++) {
                            int i14 = i13 | 32;
                            byte b9 = bArr[i13];
                            byte b11 = bArr[i14];
                            if (b9 == -1) {
                                bArrCopyOf[i13] = b11;
                            } else {
                                char c14 = (char) i13;
                                char c15 = (char) i14;
                                if (!(b11 == -1)) {
                                    throw new IllegalStateException(AbstractC12598qf.m22132a("Can't ignoreCase() since '%s' and '%s' encode different values", Character.valueOf(c14), Character.valueOf(c15)));
                                }
                                bArrCopyOf[i14] = b9;
                            }
                        }
                        c1619a = new C1619a(AbstractC0073a.m167s(new StringBuilder(), c1619a2.f6559a, ".ignoreCase()"), c1619a2.f6560b, bArrCopyOf, true);
                        break;
                    }
                    c1619a = c1619a2;
                    break;
                }
            }
            c1623eMo3471g = c1619a == this.f6572a ? this : mo3471g(c1619a, this.f6573b);
            this.f6574c = c1623eMo3471g;
        }
        return c1623eMo3471g;
    }

    /* JADX INFO: renamed from: g */
    public C1623e mo3471g(C1619a c1619a, Character ch2) {
        return new C1623e(c1619a, ch2);
    }

    /* JADX INFO: renamed from: h */
    public final CharSequence m3476h(CharSequence charSequence) {
        charSequence.getClass();
        Character ch2 = this.f6573b;
        if (ch2 == null) {
            return charSequence;
        }
        char cCharValue = ch2.charValue();
        int length = charSequence.length() - 1;
        while (length >= 0 && charSequence.charAt(length) == cCharValue) {
            length--;
        }
        return charSequence.subSequence(0, length + 1);
    }

    public final int hashCode() {
        return Objects.hashCode(this.f6573b) ^ this.f6572a.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BaseEncoding.");
        C1619a c1619a = this.f6572a;
        sb2.append(c1619a);
        if (8 % c1619a.f6562d != 0) {
            Character ch2 = this.f6573b;
            if (ch2 == null) {
                sb2.append(".omitPadding()");
            } else {
                sb2.append(".withPadChar('");
                sb2.append(ch2);
                sb2.append("')");
            }
        }
        return sb2.toString();
    }

    public C1623e(String str, String str2) {
        this(new C1619a(str, str2.toCharArray()), (Character) '=');
    }
}
