package p410qz;

import b50.AbstractC1064d;
import com.samsung.android.ocr.AbstractC2834b;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;
import p334o2.C7783n;
import p474u9.AbstractC10177l0;

/* JADX INFO: renamed from: qz.q */
/* JADX INFO: loaded from: classes2.dex */
public final class C8783q extends AbstractC8792t {

    /* JADX INFO: renamed from: c */
    public static final C8735a f36698c = new C8735a(13, C8783q.class);

    /* JADX INFO: renamed from: d */
    public static final ConcurrentHashMap f36699d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public final byte[] f36700a;

    /* JADX INFO: renamed from: b */
    public String f36701b;

    public C8783q(String str) {
        if (str == null) {
            throw new NullPointerException("'identifier' cannot be null");
        }
        if (str.length() > 16385) {
            throw new IllegalArgumentException("exceeded OID contents length limit");
        }
        if (!m18013H(str)) {
            throw new IllegalArgumentException(AbstractC2834b.m8493j("string ", str, " not a valid OID"));
        }
        byte[] bArrM18015K = m18015K(str);
        m18010C(bArrM18015K.length);
        this.f36700a = bArrM18015K;
        this.f36701b = str;
    }

    /* JADX INFO: renamed from: C */
    public static void m18010C(int i11) {
        if (i11 > 4096) {
            throw new IllegalArgumentException("exceeded OID contents length limit");
        }
    }

    /* JADX INFO: renamed from: D */
    public static C8783q m18011D(int i11, boolean z9, byte[] bArr) {
        C8783q c8783q = (C8783q) f36699d.get(new C8780p(bArr, i11));
        if (c8783q != null) {
            return c8783q;
        }
        if (!C8795u.m18036D(i11, bArr)) {
            throw new IllegalArgumentException("invalid OID contents");
        }
        if (z9) {
            bArr = AbstractC1064d.m2659t(0, i11, bArr);
        }
        return new C8783q(null, bArr);
    }

    /* JADX INFO: renamed from: F */
    public static C8783q m18012F(Object obj) {
        if (obj == null || (obj instanceof C8783q)) {
            return (C8783q) obj;
        }
        if (obj instanceof InterfaceC8753g) {
            AbstractC8792t abstractC8792tMo2505f = ((InterfaceC8753g) obj).mo2505f();
            if (abstractC8792tMo2505f instanceof C8783q) {
                return (C8783q) abstractC8792tMo2505f;
            }
        } else if (obj instanceof byte[]) {
            try {
                return (C8783q) f36698c.m2702L0((byte[]) obj);
            } catch (IOException e2) {
                throw AbstractC1064d.m2613A(e2, "failed to construct object identifier from byte[]");
            }
        }
        throw new IllegalArgumentException("illegal object in getInstance: ".concat(obj.getClass().getName()));
    }

    /* JADX INFO: renamed from: H */
    public static boolean m18013H(String str) {
        char cCharAt;
        if (str.length() < 3 || str.charAt(1) != '.' || (cCharAt = str.charAt(0)) < '0' || cCharAt > '2' || !C8795u.m18037E(2, str)) {
            return false;
        }
        if (cCharAt == '2' || str.length() == 3 || str.charAt(3) == '.') {
            return true;
        }
        return (str.length() == 4 || str.charAt(4) == '.') && str.charAt(2) < '4';
    }

    /* JADX INFO: renamed from: J */
    public static String m18014J(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder();
        boolean z9 = true;
        BigInteger bigIntegerShiftLeft = null;
        long j11 = 0;
        for (int i11 = 0; i11 != bArr.length; i11++) {
            byte b9 = bArr[i11];
            if (j11 <= 72057594037927808L) {
                long j12 = j11 + ((long) (b9 & 127));
                if ((b9 & 128) == 0) {
                    if (z9) {
                        if (j12 < 40) {
                            sb2.append('0');
                        } else if (j12 < 80) {
                            sb2.append('1');
                            j12 -= 40;
                        } else {
                            sb2.append('2');
                            j12 -= 80;
                        }
                        z9 = false;
                    }
                    sb2.append('.');
                    sb2.append(j12);
                    j11 = 0;
                } else {
                    j11 = j12 << 7;
                }
            } else {
                if (bigIntegerShiftLeft == null) {
                    bigIntegerShiftLeft = BigInteger.valueOf(j11);
                }
                BigInteger bigIntegerOr = bigIntegerShiftLeft.or(BigInteger.valueOf(b9 & 127));
                if ((b9 & 128) == 0) {
                    if (z9) {
                        sb2.append('2');
                        bigIntegerOr = bigIntegerOr.subtract(BigInteger.valueOf(80L));
                        z9 = false;
                    }
                    sb2.append('.');
                    sb2.append(bigIntegerOr);
                    bigIntegerShiftLeft = null;
                    j11 = 0;
                } else {
                    bigIntegerShiftLeft = bigIntegerOr.shiftLeft(7);
                }
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: K */
    public static byte[] m18015K(String str) {
        int i11 = 2;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(str.length() / 2);
        int iCharAt = (str.charAt(0) - '0') * 40;
        int i12 = 2;
        while (true) {
            int i13 = i11 + 1;
            if (i13 >= str.length()) {
                m18017M(byteArrayOutputStream, str, i12, i13, iCharAt);
                return byteArrayOutputStream.toByteArray();
            }
            if (str.charAt(i13) == '.') {
                m18017M(byteArrayOutputStream, str, i12, i13, iCharAt);
                i12 = i11 + 2;
                iCharAt = 0;
                i11 = i12;
            } else {
                i11 = i13;
            }
        }
    }

    /* JADX INFO: renamed from: L */
    public static C8783q m18016L(String str) {
        if (str == null) {
            throw new NullPointerException("'identifier' cannot be null");
        }
        if (str.length() > 16385 || !m18013H(str)) {
            return null;
        }
        byte[] bArrM18015K = m18015K(str);
        if (bArrM18015K.length <= 4096) {
            return new C8783q(str, bArrM18015K);
        }
        return null;
    }

    /* JADX INFO: renamed from: M */
    public static void m18017M(ByteArrayOutputStream byteArrayOutputStream, String str, int i11, int i12, int i13) {
        String strSubstring = str.substring(i11, i12);
        if (strSubstring.length() <= 18) {
            C8795u.m18038F(byteArrayOutputStream, Long.parseLong(strSubstring) + ((long) i13));
        } else {
            C8795u.m18039G(byteArrayOutputStream, new BigInteger(strSubstring).add(BigInteger.valueOf(i13)));
        }
    }

    /* JADX INFO: renamed from: B */
    public final C8783q m18018B(String str) {
        int i11;
        byte[] bArrM2652m;
        C8735a c8735a = C8795u.f36725c;
        if (str == null) {
            throw new NullPointerException("'identifier' cannot be null");
        }
        if (str.length() > 16383) {
            throw new IllegalArgumentException("exceeded relative OID contents length limit");
        }
        int i12 = 0;
        if (!C8795u.m18037E(0, str)) {
            throw new IllegalArgumentException(AbstractC2834b.m8493j("string ", str, " not a valid relative OID"));
        }
        int length = str.length();
        byte[] bArr = this.f36700a;
        if (length <= 2) {
            m18010C(bArr.length + 1);
            int iCharAt = str.charAt(0) - '0';
            if (str.length() == 2) {
                iCharAt = (iCharAt * 10) + (str.charAt(1) - '0');
            }
            bArrM2652m = AbstractC1064d.m2639a(bArr, (byte) iCharAt);
        } else {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((str.length() + 1) / 2);
            int i13 = 0;
            while (true) {
                i11 = i12 + 1;
                if (i11 >= str.length()) {
                    break;
                }
                if (str.charAt(i11) == '.') {
                    String strSubstring = str.substring(i13, i11);
                    if (strSubstring.length() <= 18) {
                        C8795u.m18038F(byteArrayOutputStream, Long.parseLong(strSubstring));
                    } else {
                        C8795u.m18039G(byteArrayOutputStream, new BigInteger(strSubstring));
                    }
                    i13 = i12 + 2;
                    i12 = i13;
                } else {
                    i12 = i11;
                }
            }
            String strSubstring2 = str.substring(i13, i11);
            if (strSubstring2.length() <= 18) {
                C8795u.m18038F(byteArrayOutputStream, Long.parseLong(strSubstring2));
            } else {
                C8795u.m18039G(byteArrayOutputStream, new BigInteger(strSubstring2));
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            m18010C(bArr.length + byteArray.length);
            bArrM2652m = AbstractC1064d.m2652m(bArr, byteArray);
        }
        return new C8783q(AbstractC10177l0.m19442h(m18019E(), ".", str), bArrM2652m);
    }

    /* JADX INFO: renamed from: E */
    public final synchronized String m18019E() {
        try {
            if (this.f36701b == null) {
                this.f36701b = m18014J(this.f36700a);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f36701b;
    }

    /* JADX INFO: renamed from: G */
    public final C8783q m18020G() {
        byte[] bArr = this.f36700a;
        C8780p c8780p = new C8780p(bArr, bArr.length);
        ConcurrentHashMap concurrentHashMap = f36699d;
        C8783q c8783q = (C8783q) concurrentHashMap.get(c8780p);
        if (c8783q != null) {
            return c8783q;
        }
        synchronized (concurrentHashMap) {
            try {
                if (concurrentHashMap.containsKey(c8780p)) {
                    this = (C8783q) concurrentHashMap.get(c8780p);
                } else {
                    concurrentHashMap.put(c8780p, this);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: I */
    public final boolean m18021I(C8783q c8783q) {
        byte[] bArr = c8783q.f36700a;
        int length = bArr.length;
        byte[] bArr2 = this.f36700a;
        return bArr2.length > length && AbstractC1064d.m2642c(bArr2, bArr, length, length);
    }

    @Override // p410qz.AbstractC8792t, p410qz.AbstractC8774n
    public final int hashCode() {
        return AbstractC1064d.m2664y(this.f36700a);
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: q */
    public final boolean mo17939q(AbstractC8792t abstractC8792t) {
        if (this == abstractC8792t) {
            return true;
        }
        if (abstractC8792t instanceof C8783q) {
            return Arrays.equals(this.f36700a, ((C8783q) abstractC8792t).f36700a);
        }
        return false;
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: r */
    public final void mo17940r(C7783n c7783n, boolean z9) throws IOException {
        c7783n.m16465H(6, z9, this.f36700a);
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: s */
    public final boolean mo17941s() {
        return false;
    }

    public final String toString() {
        return m18019E();
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: v */
    public final int mo17942v(boolean z9) {
        return C7783n.m16457t(this.f36700a.length, z9);
    }

    public C8783q(String str, byte[] bArr) {
        this.f36700a = bArr;
        this.f36701b = str;
    }
}
