package p193hd;

import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Objects;
import p004a3.AbstractC0073a;
import p321nd.C7539a;
import p610zc.EnumC13122z;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: hd.a */
/* JADX INFO: loaded from: classes.dex */
public class C5412a implements Closeable {

    /* JADX INFO: renamed from: L */
    public long f25078L;

    /* JADX INFO: renamed from: M */
    public int f25079M;

    /* JADX INFO: renamed from: Q */
    public String f25080Q;

    /* JADX INFO: renamed from: V1 */
    public int[] f25081V1;

    /* JADX INFO: renamed from: X */
    public int[] f25082X;

    /* JADX INFO: renamed from: Z */
    public String[] f25084Z;

    /* JADX INFO: renamed from: a */
    public final Reader f25085a;

    /* JADX INFO: renamed from: b */
    public EnumC13122z f25086b = EnumC13122z.LEGACY_STRICT;

    /* JADX INFO: renamed from: c */
    public final char[] f25087c = new char[SpenSettingSelectionInfo.FIND_TYPE_FORMULA];

    /* JADX INFO: renamed from: d */
    public int f25088d = 0;

    /* JADX INFO: renamed from: e */
    public int f25089e = 0;

    /* JADX INFO: renamed from: f */
    public int f25090f = 0;

    /* JADX INFO: renamed from: s */
    public int f25091s = 0;

    /* JADX INFO: renamed from: H */
    public int f25077H = 0;

    /* JADX INFO: renamed from: Y */
    public int f25083Y = 1;

    static {
        C7539a.f31619b = new C7539a(5);
    }

    public C5412a(Reader reader) {
        int[] iArr = new int[32];
        this.f25082X = iArr;
        iArr[0] = 6;
        this.f25084Z = new String[32];
        this.f25081V1 = new int[32];
        Objects.requireNonNull(reader, "in == null");
        this.f25085a = reader;
    }

    /* JADX INFO: renamed from: D */
    public final boolean m12933D(char c11) throws C5415d {
        if (c11 == '\t' || c11 == '\n' || c11 == '\f' || c11 == '\r' || c11 == ' ') {
            return false;
        }
        if (c11 != '#') {
            if (c11 == ',') {
                return false;
            }
            if (c11 != '/' && c11 != '=') {
                if (c11 == '{' || c11 == '}' || c11 == ':') {
                    return false;
                }
                if (c11 != ';') {
                    switch (c11) {
                        case MOCRLang.HINDI /* 91 */:
                        case MOCRLang.NEPALI /* 93 */:
                            return false;
                        case MOCRLang.MARATHI /* 92 */:
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        m12937e();
        return false;
    }

    /* JADX INFO: renamed from: F */
    final String m12934F() {
        StringBuilder sbM8502s = AbstractC2834b.m8502s(" at line ", " column ", " path ", this.f25090f + 1, (this.f25088d - this.f25091s) + 1);
        sbM8502s.append(mo3514s());
        return sbM8502s.toString();
    }

    /* JADX INFO: renamed from: J */
    public boolean mo3500J() throws IOException {
        int iM12939h = this.f25077H;
        if (iM12939h == 0) {
            iM12939h = m12939h();
        }
        if (iM12939h == 5) {
            this.f25077H = 0;
            int[] iArr = this.f25081V1;
            int i11 = this.f25083Y - 1;
            iArr[i11] = iArr[i11] + 1;
            return true;
        }
        if (iM12939h != 6) {
            throw m12947p0("a boolean");
        }
        this.f25077H = 0;
        int[] iArr2 = this.f25081V1;
        int i12 = this.f25083Y - 1;
        iArr2[i12] = iArr2[i12] + 1;
        return false;
    }

    /* JADX INFO: renamed from: L */
    public double mo3501L() throws IOException {
        int iM12939h = this.f25077H;
        if (iM12939h == 0) {
            iM12939h = m12939h();
        }
        if (iM12939h == 15) {
            this.f25077H = 0;
            int[] iArr = this.f25081V1;
            int i11 = this.f25083Y - 1;
            iArr[i11] = iArr[i11] + 1;
            return this.f25078L;
        }
        if (iM12939h == 16) {
            this.f25080Q = new String(this.f25087c, this.f25088d, this.f25079M);
            this.f25088d += this.f25079M;
        } else if (iM12939h == 8 || iM12939h == 9) {
            this.f25080Q = m12936X(iM12939h == 8 ? '\'' : '\"');
        } else if (iM12939h == 10) {
            this.f25080Q = m12938f0();
        } else if (iM12939h != 11) {
            throw m12947p0("a double");
        }
        this.f25077H = 11;
        double d11 = Double.parseDouble(this.f25080Q);
        if (this.f25086b != EnumC13122z.LENIENT && (Double.isNaN(d11) || Double.isInfinite(d11))) {
            m12946o0("JSON forbids NaN and infinities: " + d11);
            throw null;
        }
        this.f25080Q = null;
        this.f25077H = 0;
        int[] iArr2 = this.f25081V1;
        int i12 = this.f25083Y - 1;
        iArr2[i12] = iArr2[i12] + 1;
        return d11;
    }

    /* JADX INFO: renamed from: M */
    public int mo3502M() throws IOException {
        int iM12939h = this.f25077H;
        if (iM12939h == 0) {
            iM12939h = m12939h();
        }
        if (iM12939h == 15) {
            long j11 = this.f25078L;
            int i11 = (int) j11;
            if (j11 != i11) {
                throw new NumberFormatException("Expected an int but was " + this.f25078L + m12934F());
            }
            this.f25077H = 0;
            int[] iArr = this.f25081V1;
            int i12 = this.f25083Y - 1;
            iArr[i12] = iArr[i12] + 1;
            return i11;
        }
        if (iM12939h == 16) {
            this.f25080Q = new String(this.f25087c, this.f25088d, this.f25079M);
            this.f25088d += this.f25079M;
        } else {
            if (iM12939h != 8 && iM12939h != 9 && iM12939h != 10) {
                throw m12947p0("an int");
            }
            if (iM12939h == 10) {
                this.f25080Q = m12938f0();
            } else {
                this.f25080Q = m12936X(iM12939h == 8 ? '\'' : '\"');
            }
            m12948q0(this.f25080Q);
            try {
                int i13 = Integer.parseInt(this.f25080Q);
                this.f25077H = 0;
                int[] iArr2 = this.f25081V1;
                int i14 = this.f25083Y - 1;
                iArr2[i14] = iArr2[i14] + 1;
                return i13;
            } catch (NumberFormatException unused) {
            }
        }
        this.f25077H = 11;
        double d11 = Double.parseDouble(this.f25080Q);
        int i15 = (int) d11;
        if (i15 != d11) {
            throw new NumberFormatException("Expected an int but was " + this.f25080Q + m12934F());
        }
        this.f25080Q = null;
        this.f25077H = 0;
        int[] iArr3 = this.f25081V1;
        int i16 = this.f25083Y - 1;
        iArr3[i16] = iArr3[i16] + 1;
        return i15;
    }

    /* JADX INFO: renamed from: P */
    public long mo3503P() throws IOException {
        int iM12939h = this.f25077H;
        if (iM12939h == 0) {
            iM12939h = m12939h();
        }
        if (iM12939h == 15) {
            this.f25077H = 0;
            int[] iArr = this.f25081V1;
            int i11 = this.f25083Y - 1;
            iArr[i11] = iArr[i11] + 1;
            return this.f25078L;
        }
        if (iM12939h == 16) {
            this.f25080Q = new String(this.f25087c, this.f25088d, this.f25079M);
            this.f25088d += this.f25079M;
        } else {
            if (iM12939h != 8 && iM12939h != 9 && iM12939h != 10) {
                throw m12947p0("a long");
            }
            if (iM12939h == 10) {
                this.f25080Q = m12938f0();
            } else {
                this.f25080Q = m12936X(iM12939h == 8 ? '\'' : '\"');
            }
            m12948q0(this.f25080Q);
            try {
                long j11 = Long.parseLong(this.f25080Q);
                this.f25077H = 0;
                int[] iArr2 = this.f25081V1;
                int i12 = this.f25083Y - 1;
                iArr2[i12] = iArr2[i12] + 1;
                return j11;
            } catch (NumberFormatException unused) {
            }
        }
        this.f25077H = 11;
        double d11 = Double.parseDouble(this.f25080Q);
        long j12 = (long) d11;
        if (j12 != d11) {
            throw new NumberFormatException("Expected a long but was " + this.f25080Q + m12934F());
        }
        this.f25080Q = null;
        this.f25077H = 0;
        int[] iArr3 = this.f25081V1;
        int i13 = this.f25083Y - 1;
        iArr3[i13] = iArr3[i13] + 1;
        return j12;
    }

    /* JADX INFO: renamed from: T */
    public String mo3504T() throws IOException {
        String strM12936X;
        int iM12939h = this.f25077H;
        if (iM12939h == 0) {
            iM12939h = m12939h();
        }
        if (iM12939h == 14) {
            strM12936X = m12938f0();
        } else if (iM12939h == 12) {
            strM12936X = m12936X('\'');
        } else {
            if (iM12939h != 13) {
                throw m12947p0("a name");
            }
            strM12936X = m12936X('\"');
        }
        this.f25077H = 0;
        this.f25084Z[this.f25083Y - 1] = strM12936X;
        return strM12936X;
    }

    /* JADX INFO: renamed from: U */
    public final int m12935U(boolean z9) throws IOException {
        int i11 = this.f25088d;
        int i12 = this.f25089e;
        while (true) {
            if (i11 == i12) {
                this.f25088d = i11;
                if (!m12949r(1)) {
                    if (!z9) {
                        return -1;
                    }
                    throw new EOFException("End of input" + m12934F());
                }
                i11 = this.f25088d;
                i12 = this.f25089e;
            }
            int i13 = i11 + 1;
            char[] cArr = this.f25087c;
            char c11 = cArr[i11];
            if (c11 == '\n') {
                this.f25090f++;
                this.f25091s = i13;
            } else if (c11 != ' ' && c11 != '\r' && c11 != '\t') {
                if (c11 == '/') {
                    this.f25088d = i13;
                    if (i13 == i12) {
                        this.f25088d = i11;
                        boolean zM12949r = m12949r(2);
                        this.f25088d++;
                        if (!zM12949r) {
                        }
                        return c11;
                    }
                    m12937e();
                    int i14 = this.f25088d;
                    char c12 = cArr[i14];
                    if (c12 == '*') {
                        this.f25088d = i14 + 1;
                        while (true) {
                            if (this.f25088d + 2 > this.f25089e && !m12949r(2)) {
                                m12946o0("Unterminated comment");
                                throw null;
                            }
                            int i15 = this.f25088d;
                            if (cArr[i15] != '\n') {
                                int i16 = 0;
                                while (true) {
                                    if (i16 >= 2) {
                                        i11 = this.f25088d + 2;
                                        i12 = this.f25089e;
                                        break;
                                    }
                                    if (cArr[this.f25088d + i16] != "*/".charAt(i16)) {
                                        break;
                                    }
                                    i16++;
                                }
                            } else {
                                this.f25090f++;
                                this.f25091s = i15 + 1;
                            }
                            this.f25088d++;
                        }
                    } else {
                        if (c12 != '/') {
                            return c11;
                        }
                        this.f25088d = i14 + 1;
                        m12944l0();
                        i11 = this.f25088d;
                        i12 = this.f25089e;
                    }
                } else {
                    if (c11 != '#') {
                        this.f25088d = i13;
                        return c11;
                    }
                    this.f25088d = i13;
                    m12937e();
                    m12944l0();
                    i11 = this.f25088d;
                    i12 = this.f25089e;
                }
            }
            i11 = i13;
        }
    }

    /* JADX INFO: renamed from: W */
    public void mo3505W() throws IOException {
        int iM12939h = this.f25077H;
        if (iM12939h == 0) {
            iM12939h = m12939h();
        }
        if (iM12939h != 7) {
            throw m12947p0("null");
        }
        this.f25077H = 0;
        int[] iArr = this.f25081V1;
        int i11 = this.f25083Y - 1;
        iArr[i11] = iArr[i11] + 1;
    }

    /* JADX INFO: renamed from: X */
    public final String m12936X(char c11) throws C5415d {
        int i11;
        char[] cArr;
        StringBuilder sb2 = null;
        do {
            int i12 = this.f25088d;
            int i13 = this.f25089e;
            while (true) {
                int i14 = i13;
                i11 = i12;
                while (true) {
                    cArr = this.f25087c;
                    if (i12 < i14) {
                        int i15 = i12 + 1;
                        char c12 = cArr[i12];
                        if (this.f25086b == EnumC13122z.STRICT && c12 < ' ') {
                            m12946o0("Unescaped control characters (\\u0000-\\u001F) are not allowed in strict mode");
                            throw null;
                        }
                        if (c12 == c11) {
                            this.f25088d = i15;
                            int i16 = (i15 - i11) - 1;
                            if (sb2 == null) {
                                return new String(cArr, i11, i16);
                            }
                            sb2.append(cArr, i11, i16);
                            return sb2.toString();
                        }
                        if (c12 == '\\') {
                            this.f25088d = i15;
                            int i17 = i15 - i11;
                            int i18 = i17 - 1;
                            if (sb2 == null) {
                                sb2 = new StringBuilder(Math.max(i17 * 2, 16));
                            }
                            sb2.append(cArr, i11, i18);
                            sb2.append(m12941i0());
                            i12 = this.f25088d;
                            i13 = this.f25089e;
                        } else {
                            if (c12 == '\n') {
                                this.f25090f++;
                                this.f25091s = i15;
                            }
                            i12 = i15;
                        }
                    }
                }
            }
            if (sb2 == null) {
                sb2 = new StringBuilder(Math.max((i12 - i11) * 2, 16));
            }
            sb2.append(cArr, i11, i12 - i11);
            this.f25088d = i12;
        } while (m12949r(1));
        m12946o0("Unterminated string");
        throw null;
    }

    /* JADX INFO: renamed from: a */
    public void mo3506a() throws IOException {
        int iM12939h = this.f25077H;
        if (iM12939h == 0) {
            iM12939h = m12939h();
        }
        if (iM12939h != 3) {
            throw m12947p0("BEGIN_ARRAY");
        }
        m12940h0(1);
        this.f25081V1[this.f25083Y - 1] = 0;
        this.f25077H = 0;
    }

    /* JADX INFO: renamed from: a0 */
    public String mo3507a0() throws IOException {
        String str;
        int iM12939h = this.f25077H;
        if (iM12939h == 0) {
            iM12939h = m12939h();
        }
        if (iM12939h == 10) {
            str = m12938f0();
        } else if (iM12939h == 8) {
            str = m12936X('\'');
        } else if (iM12939h == 9) {
            str = m12936X('\"');
        } else if (iM12939h == 11) {
            str = this.f25080Q;
            this.f25080Q = null;
        } else if (iM12939h == 15) {
            str = Long.toString(this.f25078L);
        } else {
            if (iM12939h != 16) {
                throw m12947p0("a string");
            }
            str = new String(this.f25087c, this.f25088d, this.f25079M);
            this.f25088d += this.f25079M;
        }
        this.f25077H = 0;
        int[] iArr = this.f25081V1;
        int i11 = this.f25083Y - 1;
        iArr[i11] = iArr[i11] + 1;
        return str;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f25077H = 0;
        this.f25082X[0] = 8;
        this.f25083Y = 1;
        this.f25085a.close();
    }

    /* JADX INFO: renamed from: d */
    public void mo3508d() throws IOException {
        int iM12939h = this.f25077H;
        if (iM12939h == 0) {
            iM12939h = m12939h();
        }
        if (iM12939h != 1) {
            throw m12947p0("BEGIN_OBJECT");
        }
        m12940h0(3);
        this.f25077H = 0;
    }

    /* JADX INFO: renamed from: e */
    public final void m12937e() throws C5415d {
        if (this.f25086b == EnumC13122z.LENIENT) {
            return;
        }
        m12946o0("Use JsonReader.setStrictness(Strictness.LENIENT) to accept malformed JSON");
        throw null;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x0044. Please report as an issue. */
    /* JADX INFO: renamed from: f0 */
    public final String m12938f0() throws C5415d {
        String string;
        StringBuilder sb2 = null;
        int i11 = 0;
        while (true) {
            int i12 = 0;
            while (true) {
                int i13 = this.f25088d;
                int i14 = i13 + i12;
                int i15 = this.f25089e;
                char[] cArr = this.f25087c;
                if (i14 < i15) {
                    char c11 = cArr[i13 + i12];
                    if (c11 != '\t' && c11 != '\n' && c11 != '\f' && c11 != '\r' && c11 != ' ') {
                        if (c11 != '#') {
                            if (c11 != ',') {
                                if (c11 != '/' && c11 != '=') {
                                    if (c11 != '{' && c11 != '}' && c11 != ':') {
                                        if (c11 != ';') {
                                            switch (c11) {
                                                case MOCRLang.HINDI /* 91 */:
                                                case MOCRLang.NEPALI /* 93 */:
                                                    break;
                                                case MOCRLang.MARATHI /* 92 */:
                                                    break;
                                                default:
                                                    i12++;
                                                    break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        m12937e();
                    }
                    i11 = i12;
                } else if (i12 >= cArr.length) {
                    if (sb2 == null) {
                        sb2 = new StringBuilder(Math.max(i12, 16));
                    }
                    sb2.append(cArr, this.f25088d, i12);
                    this.f25088d += i12;
                    if (!m12949r(1)) {
                    }
                } else if (!m12949r(i12 + 1)) {
                    i11 = i12;
                }
                if (sb2 == null) {
                    string = new String(cArr, this.f25088d, i11);
                } else {
                    sb2.append(cArr, this.f25088d, i11);
                    string = sb2.toString();
                }
                this.f25088d += i11;
                return string;
            }
        }
    }

    /* JADX INFO: renamed from: g0 */
    public EnumC5413b mo3509g0() throws IOException {
        int iM12939h = this.f25077H;
        if (iM12939h == 0) {
            iM12939h = m12939h();
        }
        switch (iM12939h) {
            case 1:
                return EnumC5413b.BEGIN_OBJECT;
            case 2:
                return EnumC5413b.END_OBJECT;
            case 3:
                return EnumC5413b.BEGIN_ARRAY;
            case 4:
                return EnumC5413b.END_ARRAY;
            case 5:
            case 6:
                return EnumC5413b.BOOLEAN;
            case 7:
                return EnumC5413b.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return EnumC5413b.STRING;
            case 12:
            case 13:
            case 14:
                return EnumC5413b.NAME;
            case 15:
            case 16:
                return EnumC5413b.NUMBER;
            case 17:
                return EnumC5413b.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0149  */
    /* JADX WARN: Code duplicated, block: B:104:0x0152  */
    /* JADX WARN: Code duplicated, block: B:112:0x016f  */
    /* JADX WARN: Code duplicated, block: B:114:0x0177  */
    /* JADX WARN: Code duplicated, block: B:119:0x018c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:120:0x018d  */
    /* JADX WARN: Code duplicated, block: B:123:0x019f  */
    /* JADX WARN: Code duplicated, block: B:126:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:129:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:130:0x01b6 A[PHI: r4 r14
      0x01b6: PHI (r4v10 int) = (r4v9 int), (r4v15 int) binds: [B:122:0x019d, B:129:0x01b0] A[DONT_GENERATE, DONT_INLINE]
      0x01b6: PHI (r14v6 int) = (r14v5 int), (r14v7 int) binds: [B:122:0x019d, B:129:0x01b0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:132:0x01be  */
    /* JADX WARN: Code duplicated, block: B:134:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:172:0x0221  */
    /* JADX WARN: Code duplicated, block: B:173:0x0223  */
    /* JADX WARN: Code duplicated, block: B:185:0x0244 A[DONT_INVERT, PHI: r13
      0x0244: PHI (r13v24 int) = (r13v23 int), (r13v25 int) binds: [B:171:0x021f, B:177:0x022c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:186:0x0246  */
    /* JADX WARN: Code duplicated, block: B:199:0x0263  */
    /* JADX WARN: Code duplicated, block: B:201:0x0266  */
    /* JADX WARN: Code duplicated, block: B:204:0x026b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:208:0x0274 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:209:0x0275  */
    /* JADX WARN: Code duplicated, block: B:211:0x027f  */
    /* JADX WARN: Code duplicated, block: B:213:0x0285  */
    /* JADX WARN: Code duplicated, block: B:215:0x028b  */
    /* JADX WARN: Code duplicated, block: B:217:0x028e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:218:0x0290  */
    /* JADX WARN: Code duplicated, block: B:220:0x0294  */
    /* JADX WARN: Code duplicated, block: B:230:0x02af  */
    /* JADX WARN: Code duplicated, block: B:232:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:273:0x01a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:274:0x01a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:275:0x01ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:285:0x0168 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x00ec A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:71:0x00f6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:74:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:92:0x012d  */
    /* JADX WARN: Code duplicated, block: B:95:0x0138  */
    /* JADX WARN: Code duplicated, block: B:96:0x013a  */
    /* JADX WARN: Code duplicated, block: B:99:0x0142  */
    /* JADX INFO: renamed from: h */
    public final int m12939h() throws IOException {
        int iM12935U;
        int i11;
        int iM12935U2;
        char c11;
        String str;
        String str2;
        int i12;
        int i13;
        int length;
        int i14;
        char c12;
        int i15;
        int i16;
        int i17;
        int i18;
        boolean z9;
        char c13;
        int i19;
        int i21;
        int[] iArr = this.f25082X;
        int i22 = this.f25083Y - 1;
        int i23 = iArr[i22];
        char[] cArr = this.f25087c;
        if (i23 == 1) {
            iArr[i22] = 2;
        } else if (i23 == 2) {
            int iM12935U3 = m12935U(true);
            if (iM12935U3 != 44) {
                if (iM12935U3 != 59) {
                    if (iM12935U3 == 93) {
                        this.f25077H = 4;
                        return 4;
                    }
                    m12946o0("Unterminated array");
                    throw null;
                }
                m12937e();
            }
        } else {
            if (i23 == 3 || i23 == 5) {
                iArr[i22] = 4;
                if (i23 == 5 && (iM12935U = m12935U(true)) != 44) {
                    if (iM12935U != 59) {
                        if (iM12935U == 125) {
                            this.f25077H = 2;
                            return 2;
                        }
                        m12946o0("Unterminated object");
                        throw null;
                    }
                    m12937e();
                }
                int iM12935U4 = m12935U(true);
                if (iM12935U4 == 34) {
                    this.f25077H = 13;
                    return 13;
                }
                if (iM12935U4 == 39) {
                    m12937e();
                    this.f25077H = 12;
                    return 12;
                }
                if (iM12935U4 == 125) {
                    if (i23 != 5) {
                        this.f25077H = 2;
                        return 2;
                    }
                    m12946o0("Expected name");
                    throw null;
                }
                m12937e();
                this.f25088d--;
                if (m12933D((char) iM12935U4)) {
                    this.f25077H = 14;
                    return 14;
                }
                m12946o0("Expected name");
                throw null;
            }
            if (i23 != 4) {
                if (i23 == 6) {
                    if (this.f25086b == EnumC13122z.LENIENT) {
                        m12935U(true);
                        int i24 = this.f25088d;
                        this.f25088d = i24 - 1;
                        if (i24 + 4 <= this.f25089e || m12949r(5)) {
                            int i25 = this.f25088d;
                            if (cArr[i25] == ')' && cArr[i25 + 1] == ']' && cArr[i25 + 2] == '}' && cArr[i25 + 3] == '\'' && cArr[i25 + 4] == '\n') {
                                this.f25088d = i25 + 5;
                            }
                        }
                    }
                    this.f25082X[this.f25083Y - 1] = 7;
                } else if (i23 == 7) {
                    i11 = 0;
                    if (m12935U(false) == -1) {
                        this.f25077H = 17;
                        return 17;
                    }
                    m12937e();
                    this.f25088d--;
                } else {
                    i11 = 0;
                    if (i23 == 8) {
                        throw new IllegalStateException("JsonReader is closed");
                    }
                }
                iM12935U2 = m12935U(true);
                if (iM12935U2 != 34) {
                    this.f25077H = 9;
                    return 9;
                }
                if (iM12935U2 != 39) {
                    m12937e();
                    this.f25077H = 8;
                    return 8;
                }
                if (iM12935U2 != 44 && iM12935U2 != 59) {
                    if (iM12935U2 != 91) {
                        this.f25077H = 3;
                        return 3;
                    }
                    if (iM12935U2 != 93) {
                        if (iM12935U2 != 123) {
                            this.f25077H = 1;
                            return 1;
                        }
                        int i26 = this.f25088d - 1;
                        this.f25088d = i26;
                        c11 = cArr[i26];
                        if (c11 != 't' || c11 == 'T') {
                            str = "true";
                            str2 = "TRUE";
                            i12 = 5;
                        } else {
                            if (c11 != 'f' && c11 != 'F') {
                                if (c11 != 'n' && c11 != 'N') {
                                    i12 = i11;
                                    break;
                                }
                                str = "null";
                                str2 = "NULL";
                                i12 = 7;
                                if (i12 != 0) {
                                    return i12;
                                }
                                int i27 = this.f25088d;
                                i15 = this.f25089e;
                                i16 = i11;
                                i17 = i16;
                                int i28 = i17;
                                i18 = i27;
                                z9 = true;
                                long j11 = 0;
                                while (true) {
                                    if (i18 + i17 != i15) {
                                        c13 = cArr[i18 + i17];
                                        if (c13 != '+') {
                                            if (c13 != 'E' || c13 == 'e') {
                                                if (i16 != 2 || i16 == 4) {
                                                    i16 = 5;
                                                    i17++;
                                                }
                                            } else if (c13 == '-') {
                                                if (i16 == 0) {
                                                    i16 = 1;
                                                    i28 = 1;
                                                } else {
                                                    if (i16 != 5) {
                                                    }
                                                    i16 = 6;
                                                }
                                                i17++;
                                            } else if (c13 != '.') {
                                                if (c13 >= '0' && c13 <= '9') {
                                                    if (i16 == 1 || i16 == 0) {
                                                        j11 = -(c13 - '0');
                                                        i16 = 2;
                                                    } else if (i16 == 2) {
                                                        if (j11 != 0) {
                                                            long j12 = (10 * j11) - ((long) (c13 - '0'));
                                                            z9 &= j11 > -922337203685477580L || (j11 == -922337203685477580L && j12 < j11);
                                                            j11 = j12;
                                                        }
                                                    } else if (i16 == 3) {
                                                        i16 = 4;
                                                    } else if (i16 == 5 || i16 == 6) {
                                                        i16 = 7;
                                                    }
                                                    i17++;
                                                } else if (!m12933D(c13)) {
                                                    i21 = 2;
                                                    if (i16 != 2) {
                                                        if (i16 != i21 || i16 == 4 || i16 == 7) {
                                                            this.f25079M = i17;
                                                            i19 = 16;
                                                            this.f25077H = 16;
                                                        }
                                                    } else if (z9 || ((j11 == Long.MIN_VALUE && i28 == 0) || (j11 == 0 && i28 != 0))) {
                                                        i21 = 2;
                                                        if (i16 != i21) {
                                                        }
                                                        this.f25079M = i17;
                                                        i19 = 16;
                                                        this.f25077H = 16;
                                                    } else {
                                                        if (i28 == 0) {
                                                            j11 = -j11;
                                                        }
                                                        this.f25078L = j11;
                                                        this.f25088d += i17;
                                                        i19 = 15;
                                                        this.f25077H = 15;
                                                    }
                                                }
                                            } else if (i16 == 2) {
                                                i16 = 3;
                                                i17++;
                                            }
                                            if (i19 != 0) {
                                                return i19;
                                            }
                                            if (m12933D(cArr[this.f25088d])) {
                                                m12946o0("Expected value");
                                                throw null;
                                            }
                                            m12937e();
                                            this.f25077H = 10;
                                            return 10;
                                        }
                                        if (i16 != 5) {
                                        }
                                        i16 = 6;
                                        i17++;
                                    } else if (i17 != cArr.length) {
                                        if (m12949r(i17 + 1)) {
                                            i18 = this.f25088d;
                                            i15 = this.f25089e;
                                            c13 = cArr[i18 + i17];
                                            if (c13 != '+') {
                                                if (c13 != 'E') {
                                                    if (i16 != 2) {
                                                    }
                                                    i16 = 5;
                                                    i17++;
                                                } else {
                                                    if (i16 != 2) {
                                                    }
                                                    i16 = 5;
                                                    i17++;
                                                }
                                                if (i19 != 0) {
                                                    return i19;
                                                }
                                                if (m12933D(cArr[this.f25088d])) {
                                                    m12946o0("Expected value");
                                                    throw null;
                                                }
                                                m12937e();
                                                this.f25077H = 10;
                                                return 10;
                                            }
                                            if (i16 != 5) {
                                            }
                                            i16 = 6;
                                            i17++;
                                        }
                                        i21 = 2;
                                        if (i16 != 2) {
                                            if (i16 != i21) {
                                            }
                                            this.f25079M = i17;
                                            i19 = 16;
                                            this.f25077H = 16;
                                        } else {
                                            if (z9) {
                                            }
                                            i21 = 2;
                                            if (i16 != i21) {
                                            }
                                            this.f25079M = i17;
                                            i19 = 16;
                                            this.f25077H = 16;
                                        }
                                        if (i19 != 0) {
                                            return i19;
                                        }
                                        if (m12933D(cArr[this.f25088d])) {
                                            m12946o0("Expected value");
                                            throw null;
                                        }
                                        m12937e();
                                        this.f25077H = 10;
                                        return 10;
                                    }
                                    i19 = 0;
                                    if (i19 != 0) {
                                        return i19;
                                    }
                                    if (m12933D(cArr[this.f25088d])) {
                                        m12946o0("Expected value");
                                        throw null;
                                    }
                                    m12937e();
                                    this.f25077H = 10;
                                    return 10;
                                }
                            }
                            str = "false";
                            str2 = "FALSE";
                            i12 = 6;
                        }
                        if (this.f25086b != EnumC13122z.STRICT) {
                            i13 = 1;
                        } else {
                            i13 = i11;
                        }
                        length = str.length();
                        i14 = i11;
                        while (true) {
                            if (i14 >= length) {
                                if ((this.f25088d + length < this.f25089e && !m12949r(length + 1)) || !m12933D(cArr[this.f25088d + length])) {
                                    this.f25088d += length;
                                    this.f25077H = i12;
                                    break;
                                }
                                break;
                            }
                            if ((this.f25088d + i14 >= this.f25089e || m12949r(i14 + 1)) && ((c12 = cArr[this.f25088d + i14]) == str.charAt(i14) || (i13 != 0 && c12 == str2.charAt(i14)))) {
                            }
                            i12 = i11;
                            break;
                        }
                        if (i12 != 0) {
                            return i12;
                        }
                        int i29 = this.f25088d;
                        i15 = this.f25089e;
                        i16 = i11;
                        i17 = i16;
                        int i210 = i17;
                        i18 = i29;
                        z9 = true;
                        long j13 = 0;
                        while (true) {
                            if (i18 + i17 != i15) {
                                c13 = cArr[i18 + i17];
                                if (c13 != '+') {
                                    if (c13 != 'E') {
                                        if (i16 != 2) {
                                        }
                                        i16 = 5;
                                        i17++;
                                    } else {
                                        if (i16 != 2) {
                                        }
                                        i16 = 5;
                                        i17++;
                                    }
                                    if (i19 != 0) {
                                        return i19;
                                    }
                                    if (m12933D(cArr[this.f25088d])) {
                                        m12946o0("Expected value");
                                        throw null;
                                    }
                                    m12937e();
                                    this.f25077H = 10;
                                    return 10;
                                }
                                if (i16 != 5) {
                                }
                                i16 = 6;
                                i17++;
                            } else if (i17 != cArr.length) {
                                if (m12949r(i17 + 1)) {
                                    i18 = this.f25088d;
                                    i15 = this.f25089e;
                                    c13 = cArr[i18 + i17];
                                    if (c13 != '+') {
                                        if (c13 != 'E') {
                                            if (i16 != 2) {
                                            }
                                            i16 = 5;
                                            i17++;
                                        } else {
                                            if (i16 != 2) {
                                            }
                                            i16 = 5;
                                            i17++;
                                        }
                                        if (i19 != 0) {
                                            return i19;
                                        }
                                        if (m12933D(cArr[this.f25088d])) {
                                            m12946o0("Expected value");
                                            throw null;
                                        }
                                        m12937e();
                                        this.f25077H = 10;
                                        return 10;
                                    }
                                    if (i16 != 5) {
                                    }
                                    i16 = 6;
                                    i17++;
                                }
                                i21 = 2;
                                if (i16 != 2) {
                                    if (i16 != i21) {
                                    }
                                    this.f25079M = i17;
                                    i19 = 16;
                                    this.f25077H = 16;
                                } else {
                                    if (z9) {
                                    }
                                    i21 = 2;
                                    if (i16 != i21) {
                                    }
                                    this.f25079M = i17;
                                    i19 = 16;
                                    this.f25077H = 16;
                                }
                                if (i19 != 0) {
                                    return i19;
                                }
                                if (m12933D(cArr[this.f25088d])) {
                                    m12946o0("Expected value");
                                    throw null;
                                }
                                m12937e();
                                this.f25077H = 10;
                                return 10;
                            }
                            i19 = 0;
                            if (i19 != 0) {
                                return i19;
                            }
                            if (m12933D(cArr[this.f25088d])) {
                                m12946o0("Expected value");
                                throw null;
                            }
                            m12937e();
                            this.f25077H = 10;
                            return 10;
                        }
                    }
                    if (i23 == 1) {
                        this.f25077H = 4;
                        return 4;
                    }
                }
                if (i23 == 1 && i23 != 2) {
                    m12946o0("Unexpected value");
                    throw null;
                }
                m12937e();
                this.f25088d--;
                this.f25077H = 7;
                return 7;
            }
            iArr[i22] = 5;
            int iM12935U5 = m12935U(true);
            if (iM12935U5 != 58) {
                if (iM12935U5 != 61) {
                    m12946o0("Expected ':'");
                    throw null;
                }
                m12937e();
                if (this.f25088d < this.f25089e || m12949r(1)) {
                    int i31 = this.f25088d;
                    if (cArr[i31] == '>') {
                        this.f25088d = i31 + 1;
                    }
                }
            }
        }
        i11 = 0;
        iM12935U2 = m12935U(true);
        if (iM12935U2 != 34) {
            this.f25077H = 9;
            return 9;
        }
        if (iM12935U2 != 39) {
            m12937e();
            this.f25077H = 8;
            return 8;
        }
        if (iM12935U2 != 44) {
            if (iM12935U2 != 91) {
                this.f25077H = 3;
                return 3;
            }
            if (iM12935U2 != 93) {
                if (iM12935U2 != 123) {
                    this.f25077H = 1;
                    return 1;
                }
                int i211 = this.f25088d - 1;
                this.f25088d = i211;
                c11 = cArr[i211];
                if (c11 != 't') {
                    str = "true";
                    str2 = "TRUE";
                    i12 = 5;
                    if (this.f25086b != EnumC13122z.STRICT) {
                        i13 = 1;
                    } else {
                        i13 = i11;
                    }
                    length = str.length();
                    i14 = i11;
                    while (true) {
                        if (i14 >= length) {
                            if (this.f25088d + length < this.f25089e) {
                            }
                            this.f25088d += length;
                            this.f25077H = i12;
                            break;
                        }
                        i14 = this.f25088d + i14 >= this.f25089e ? i14 + 1 : i14 + 1;
                    }
                    if (i12 != 0) {
                        return i12;
                    }
                    int i212 = this.f25088d;
                    i15 = this.f25089e;
                    i16 = i11;
                    i17 = i16;
                    int i213 = i17;
                    i18 = i212;
                    z9 = true;
                    long j14 = 0;
                    while (true) {
                        if (i18 + i17 != i15) {
                            c13 = cArr[i18 + i17];
                            if (c13 != '+') {
                                if (c13 != 'E') {
                                    if (i16 != 2) {
                                    }
                                    i16 = 5;
                                    i17++;
                                } else {
                                    if (i16 != 2) {
                                    }
                                    i16 = 5;
                                    i17++;
                                }
                                if (i19 != 0) {
                                    return i19;
                                }
                                if (m12933D(cArr[this.f25088d])) {
                                    m12946o0("Expected value");
                                    throw null;
                                }
                                m12937e();
                                this.f25077H = 10;
                                return 10;
                            }
                            if (i16 != 5) {
                            }
                            i16 = 6;
                            i17++;
                        } else if (i17 != cArr.length) {
                            if (m12949r(i17 + 1)) {
                                i18 = this.f25088d;
                                i15 = this.f25089e;
                                c13 = cArr[i18 + i17];
                                if (c13 != '+') {
                                    if (c13 != 'E') {
                                        if (i16 != 2) {
                                        }
                                        i16 = 5;
                                        i17++;
                                    } else {
                                        if (i16 != 2) {
                                        }
                                        i16 = 5;
                                        i17++;
                                    }
                                    if (i19 != 0) {
                                        return i19;
                                    }
                                    if (m12933D(cArr[this.f25088d])) {
                                        m12946o0("Expected value");
                                        throw null;
                                    }
                                    m12937e();
                                    this.f25077H = 10;
                                    return 10;
                                }
                                if (i16 != 5) {
                                }
                                i16 = 6;
                                i17++;
                            }
                            i21 = 2;
                            if (i16 != 2) {
                                if (i16 != i21) {
                                }
                                this.f25079M = i17;
                                i19 = 16;
                                this.f25077H = 16;
                            } else {
                                if (z9) {
                                }
                                i21 = 2;
                                if (i16 != i21) {
                                }
                                this.f25079M = i17;
                                i19 = 16;
                                this.f25077H = 16;
                            }
                            if (i19 != 0) {
                                return i19;
                            }
                            if (m12933D(cArr[this.f25088d])) {
                                m12946o0("Expected value");
                                throw null;
                            }
                            m12937e();
                            this.f25077H = 10;
                            return 10;
                        }
                        i19 = 0;
                        if (i19 != 0) {
                            return i19;
                        }
                        if (m12933D(cArr[this.f25088d])) {
                            m12946o0("Expected value");
                            throw null;
                        }
                        m12937e();
                        this.f25077H = 10;
                        return 10;
                    }
                }
                str = "true";
                str2 = "TRUE";
                i12 = 5;
                if (this.f25086b != EnumC13122z.STRICT) {
                    i13 = 1;
                } else {
                    i13 = i11;
                }
                length = str.length();
                i14 = i11;
                while (true) {
                    if (i14 >= length) {
                        if (this.f25088d + length < this.f25089e) {
                        }
                        this.f25088d += length;
                        this.f25077H = i12;
                        break;
                    }
                    if (this.f25088d + i14 >= this.f25089e) {
                    }
                }
                if (i12 != 0) {
                    return i12;
                }
                int i214 = this.f25088d;
                i15 = this.f25089e;
                i16 = i11;
                i17 = i16;
                int i215 = i17;
                i18 = i214;
                z9 = true;
                long j15 = 0;
                while (true) {
                    if (i18 + i17 != i15) {
                        c13 = cArr[i18 + i17];
                        if (c13 != '+') {
                            if (c13 != 'E') {
                                if (i16 != 2) {
                                }
                                i16 = 5;
                                i17++;
                            } else {
                                if (i16 != 2) {
                                }
                                i16 = 5;
                                i17++;
                            }
                            if (i19 != 0) {
                                return i19;
                            }
                            if (m12933D(cArr[this.f25088d])) {
                                m12946o0("Expected value");
                                throw null;
                            }
                            m12937e();
                            this.f25077H = 10;
                            return 10;
                        }
                        if (i16 != 5) {
                        }
                        i16 = 6;
                        i17++;
                    } else if (i17 != cArr.length) {
                        if (m12949r(i17 + 1)) {
                            i18 = this.f25088d;
                            i15 = this.f25089e;
                            c13 = cArr[i18 + i17];
                            if (c13 != '+') {
                                if (c13 != 'E') {
                                    if (i16 != 2) {
                                    }
                                    i16 = 5;
                                    i17++;
                                } else {
                                    if (i16 != 2) {
                                    }
                                    i16 = 5;
                                    i17++;
                                }
                                if (i19 != 0) {
                                    return i19;
                                }
                                if (m12933D(cArr[this.f25088d])) {
                                    m12946o0("Expected value");
                                    throw null;
                                }
                                m12937e();
                                this.f25077H = 10;
                                return 10;
                            }
                            if (i16 != 5) {
                            }
                            i16 = 6;
                            i17++;
                        }
                        i21 = 2;
                        if (i16 != 2) {
                            if (i16 != i21) {
                            }
                            this.f25079M = i17;
                            i19 = 16;
                            this.f25077H = 16;
                        } else {
                            if (z9) {
                            }
                            i21 = 2;
                            if (i16 != i21) {
                            }
                            this.f25079M = i17;
                            i19 = 16;
                            this.f25077H = 16;
                        }
                        if (i19 != 0) {
                            return i19;
                        }
                        if (m12933D(cArr[this.f25088d])) {
                            m12946o0("Expected value");
                            throw null;
                        }
                        m12937e();
                        this.f25077H = 10;
                        return 10;
                    }
                    i19 = 0;
                    if (i19 != 0) {
                        return i19;
                    }
                    if (m12933D(cArr[this.f25088d])) {
                        m12946o0("Expected value");
                        throw null;
                    }
                    m12937e();
                    this.f25077H = 10;
                    return 10;
                }
                i12 = i11;
                if (i12 != 0) {
                    return i12;
                }
                int i216 = this.f25088d;
                i15 = this.f25089e;
                i16 = i11;
                i17 = i16;
                int i217 = i17;
                i18 = i216;
                z9 = true;
                long j16 = 0;
                while (true) {
                    if (i18 + i17 != i15) {
                        c13 = cArr[i18 + i17];
                        if (c13 != '+') {
                            if (c13 != 'E') {
                                if (i16 != 2) {
                                }
                                i16 = 5;
                                i17++;
                            } else {
                                if (i16 != 2) {
                                }
                                i16 = 5;
                                i17++;
                            }
                            if (i19 != 0) {
                                return i19;
                            }
                            if (m12933D(cArr[this.f25088d])) {
                                m12946o0("Expected value");
                                throw null;
                            }
                            m12937e();
                            this.f25077H = 10;
                            return 10;
                        }
                        if (i16 != 5) {
                        }
                        i16 = 6;
                        i17++;
                    } else if (i17 != cArr.length) {
                        if (m12949r(i17 + 1)) {
                            i18 = this.f25088d;
                            i15 = this.f25089e;
                            c13 = cArr[i18 + i17];
                            if (c13 != '+') {
                                if (c13 != 'E') {
                                    if (i16 != 2) {
                                    }
                                    i16 = 5;
                                    i17++;
                                } else {
                                    if (i16 != 2) {
                                    }
                                    i16 = 5;
                                    i17++;
                                }
                                if (i19 != 0) {
                                    return i19;
                                }
                                if (m12933D(cArr[this.f25088d])) {
                                    m12946o0("Expected value");
                                    throw null;
                                }
                                m12937e();
                                this.f25077H = 10;
                                return 10;
                            }
                            if (i16 != 5) {
                            }
                            i16 = 6;
                            i17++;
                        }
                        i21 = 2;
                        if (i16 != 2) {
                            if (i16 != i21) {
                            }
                            this.f25079M = i17;
                            i19 = 16;
                            this.f25077H = 16;
                        } else {
                            if (z9) {
                            }
                            i21 = 2;
                            if (i16 != i21) {
                            }
                            this.f25079M = i17;
                            i19 = 16;
                            this.f25077H = 16;
                        }
                        if (i19 != 0) {
                            return i19;
                        }
                        if (m12933D(cArr[this.f25088d])) {
                            m12946o0("Expected value");
                            throw null;
                        }
                        m12937e();
                        this.f25077H = 10;
                        return 10;
                    }
                    i19 = 0;
                    if (i19 != 0) {
                        return i19;
                    }
                    if (m12933D(cArr[this.f25088d])) {
                        m12946o0("Expected value");
                        throw null;
                    }
                    m12937e();
                    this.f25077H = 10;
                    return 10;
                }
            }
            if (i23 == 1) {
                this.f25077H = 4;
                return 4;
            }
        }
        if (i23 == 1) {
        }
        m12937e();
        this.f25088d--;
        this.f25077H = 7;
        return 7;
    }

    /* JADX INFO: renamed from: h0 */
    public final void m12940h0(int i11) throws C5415d {
        int i12 = this.f25083Y;
        if (i12 - 1 >= 255) {
            throw new C5415d("Nesting limit 255 reached" + m12934F());
        }
        int[] iArr = this.f25082X;
        if (i12 == iArr.length) {
            int i13 = i12 * 2;
            this.f25082X = Arrays.copyOf(iArr, i13);
            this.f25081V1 = Arrays.copyOf(this.f25081V1, i13);
            this.f25084Z = (String[]) Arrays.copyOf(this.f25084Z, i13);
        }
        int[] iArr2 = this.f25082X;
        int i14 = this.f25083Y;
        this.f25083Y = i14 + 1;
        iArr2[i14] = i11;
    }

    /* JADX INFO: renamed from: i0 */
    public final char m12941i0() throws C5415d {
        int i11;
        if (this.f25088d == this.f25089e && !m12949r(1)) {
            m12946o0("Unterminated escape sequence");
            throw null;
        }
        int i12 = this.f25088d;
        int i13 = i12 + 1;
        this.f25088d = i13;
        char[] cArr = this.f25087c;
        char c11 = cArr[i12];
        if (c11 != '\n') {
            if (c11 != '\"') {
                if (c11 != '\'') {
                    if (c11 != '/' && c11 != '\\') {
                        if (c11 == 'b') {
                            return '\b';
                        }
                        if (c11 == 'f') {
                            return '\f';
                        }
                        if (c11 == 'n') {
                            return '\n';
                        }
                        if (c11 == 'r') {
                            return '\r';
                        }
                        if (c11 == 't') {
                            return '\t';
                        }
                        if (c11 != 'u') {
                            m12946o0("Invalid escape sequence");
                            throw null;
                        }
                        if (i12 + 5 > this.f25089e && !m12949r(4)) {
                            m12946o0("Unterminated escape sequence");
                            throw null;
                        }
                        int i14 = this.f25088d;
                        int i15 = i14 + 4;
                        int i16 = 0;
                        while (i14 < i15) {
                            char c12 = cArr[i14];
                            int i17 = i16 << 4;
                            if (c12 >= '0' && c12 <= '9') {
                                i11 = c12 - '0';
                            } else if (c12 >= 'a' && c12 <= 'f') {
                                i11 = c12 - 'W';
                            } else {
                                if (c12 < 'A' || c12 > 'F') {
                                    m12946o0("Malformed Unicode escape \\u".concat(new String(cArr, this.f25088d, 4)));
                                    throw null;
                                }
                                i11 = c12 - '7';
                            }
                            i16 = i11 + i17;
                            i14++;
                        }
                        this.f25088d += 4;
                        return (char) i16;
                    }
                }
            }
            return c11;
        }
        if (this.f25086b == EnumC13122z.STRICT) {
            m12946o0("Cannot escape a newline character in strict mode");
            throw null;
        }
        this.f25090f++;
        this.f25091s = i13;
        if (this.f25086b == EnumC13122z.STRICT) {
            m12946o0("Invalid escaped character \"'\" in strict mode");
            throw null;
        }
        return c11;
    }

    /* JADX INFO: renamed from: j */
    public void mo3510j() throws IOException {
        int iM12939h = this.f25077H;
        if (iM12939h == 0) {
            iM12939h = m12939h();
        }
        if (iM12939h != 4) {
            throw m12947p0("END_ARRAY");
        }
        int i11 = this.f25083Y;
        this.f25083Y = i11 - 1;
        int[] iArr = this.f25081V1;
        int i12 = i11 - 2;
        iArr[i12] = iArr[i12] + 1;
        this.f25077H = 0;
    }

    /* JADX INFO: renamed from: j0 */
    public final void m12942j0(EnumC13122z enumC13122z) {
        Objects.requireNonNull(enumC13122z);
        this.f25086b = enumC13122z;
    }

    /* JADX INFO: renamed from: k0 */
    public final void m12943k0(char c11) throws C5415d {
        do {
            int i11 = this.f25088d;
            int i12 = this.f25089e;
            while (i11 < i12) {
                int i13 = i11 + 1;
                char c12 = this.f25087c[i11];
                if (c12 == c11) {
                    this.f25088d = i13;
                    return;
                }
                if (c12 == '\\') {
                    this.f25088d = i13;
                    m12941i0();
                    i11 = this.f25088d;
                    i12 = this.f25089e;
                } else {
                    if (c12 == '\n') {
                        this.f25090f++;
                        this.f25091s = i13;
                    }
                    i11 = i13;
                }
            }
            this.f25088d = i11;
        } while (m12949r(1));
        m12946o0("Unterminated string");
        throw null;
    }

    /* JADX INFO: renamed from: l */
    public void mo3511l() throws IOException {
        int iM12939h = this.f25077H;
        if (iM12939h == 0) {
            iM12939h = m12939h();
        }
        if (iM12939h != 2) {
            throw m12947p0("END_OBJECT");
        }
        int i11 = this.f25083Y;
        int i12 = i11 - 1;
        this.f25083Y = i12;
        this.f25084Z[i12] = null;
        int[] iArr = this.f25081V1;
        int i13 = i11 - 2;
        iArr[i13] = iArr[i13] + 1;
        this.f25077H = 0;
    }

    /* JADX INFO: renamed from: l0 */
    public final void m12944l0() {
        char c11;
        do {
            if (this.f25088d >= this.f25089e && !m12949r(1)) {
                return;
            }
            int i11 = this.f25088d;
            int i12 = i11 + 1;
            this.f25088d = i12;
            c11 = this.f25087c[i11];
            if (c11 == '\n') {
                this.f25090f++;
                this.f25091s = i12;
                return;
            }
        } while (c11 != '\r');
    }

    /* JADX INFO: renamed from: m0 */
    public final void m12945m0() throws C5415d {
        do {
            int i11 = 0;
            while (true) {
                int i12 = this.f25088d;
                if (i12 + i11 < this.f25089e) {
                    char c11 = this.f25087c[i12 + i11];
                    if (c11 != '\t' && c11 != '\n' && c11 != '\f' && c11 != '\r' && c11 != ' ') {
                        if (c11 != '#') {
                            if (c11 != ',') {
                                if (c11 != '/' && c11 != '=') {
                                    if (c11 != '{' && c11 != '}' && c11 != ':') {
                                        if (c11 != ';') {
                                            switch (c11) {
                                                case MOCRLang.HINDI /* 91 */:
                                                case MOCRLang.NEPALI /* 93 */:
                                                    break;
                                                case MOCRLang.MARATHI /* 92 */:
                                                    break;
                                                default:
                                                    i11++;
                                                    break;
                                            }
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                        m12937e();
                    }
                    this.f25088d += i11;
                    return;
                }
                this.f25088d = i12 + i11;
            }
        } while (m12949r(1));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX INFO: renamed from: n0 */
    public void mo3512n0() throws IOException {
        int i11 = 0;
        do {
            int iM12939h = this.f25077H;
            if (iM12939h == 0) {
                iM12939h = m12939h();
            }
            switch (iM12939h) {
                case 1:
                    m12940h0(3);
                    i11++;
                    this.f25077H = 0;
                    break;
                case 2:
                    if (i11 == 0) {
                        this.f25084Z[this.f25083Y - 1] = null;
                    }
                    this.f25083Y--;
                    i11--;
                    this.f25077H = 0;
                    break;
                case 3:
                    m12940h0(1);
                    i11++;
                    this.f25077H = 0;
                    break;
                case 4:
                    this.f25083Y--;
                    i11--;
                    this.f25077H = 0;
                    break;
                case 5:
                case 6:
                case 7:
                case 11:
                case 15:
                default:
                    this.f25077H = 0;
                    break;
                case 8:
                    m12943k0('\'');
                    this.f25077H = 0;
                    break;
                case 9:
                    m12943k0('\"');
                    this.f25077H = 0;
                    break;
                case 10:
                    m12945m0();
                    this.f25077H = 0;
                    break;
                case 12:
                    m12943k0('\'');
                    if (i11 == 0) {
                        this.f25084Z[this.f25083Y - 1] = "<skipped>";
                    }
                    this.f25077H = 0;
                    break;
                case 13:
                    m12943k0('\"');
                    if (i11 == 0) {
                        this.f25084Z[this.f25083Y - 1] = "<skipped>";
                    }
                    this.f25077H = 0;
                    break;
                case 14:
                    m12945m0();
                    if (i11 == 0) {
                        this.f25084Z[this.f25083Y - 1] = "<skipped>";
                    }
                    this.f25077H = 0;
                    break;
                case 16:
                    this.f25088d += this.f25079M;
                    this.f25077H = 0;
                    break;
                case 17:
                    break;
            }
            return;
        } while (i11 > 0);
        int[] iArr = this.f25081V1;
        int i12 = this.f25083Y - 1;
        iArr[i12] = iArr[i12] + 1;
    }

    /* JADX INFO: renamed from: o0 */
    public final void m12946o0(String str) throws C5415d {
        StringBuilder sbM170v = AbstractC0073a.m170v(str);
        sbM170v.append(m12934F());
        sbM170v.append("\nSee ");
        sbM170v.append("https://github.com/google/gson/blob/main/Troubleshooting.md#".concat("malformed-json"));
        throw new C5415d(sbM170v.toString());
    }

    /* JADX INFO: renamed from: p0 */
    public final IllegalStateException m12947p0(String str) {
        String str2 = mo3509g0() == EnumC5413b.NULL ? "adapter-not-null-safe" : "unexpected-json-structure";
        StringBuilder sbM8501r = AbstractC2834b.m8501r("Expected ", str, " but was ");
        sbM8501r.append(mo3509g0());
        sbM8501r.append(m12934F());
        sbM8501r.append("\nSee ");
        sbM8501r.append("https://github.com/google/gson/blob/main/Troubleshooting.md#".concat(str2));
        return new IllegalStateException(sbM8501r.toString());
    }

    /* JADX INFO: renamed from: q0 */
    public final void m12948q0(String str) throws C5415d {
        for (int i11 = 0; i11 < str.length(); i11++) {
            if (str.charAt(i11) > 127) {
                m12946o0("String contains non-ASCII characters: ".concat(str));
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public final boolean m12949r(int i11) throws IOException {
        int i12;
        int i13;
        int i14 = this.f25091s;
        int i15 = this.f25088d;
        this.f25091s = i14 - i15;
        int i16 = this.f25089e;
        char[] cArr = this.f25087c;
        if (i16 != i15) {
            int i17 = i16 - i15;
            this.f25089e = i17;
            System.arraycopy(cArr, i15, cArr, 0, i17);
        } else {
            this.f25089e = 0;
        }
        this.f25088d = 0;
        do {
            int i18 = this.f25089e;
            int i19 = this.f25085a.read(cArr, i18, cArr.length - i18);
            if (i19 == -1) {
                return false;
            }
            i12 = this.f25089e + i19;
            this.f25089e = i12;
            if (this.f25090f == 0 && (i13 = this.f25091s) == 0 && i12 > 0 && cArr[0] == 65279) {
                this.f25088d++;
                this.f25091s = i13 + 1;
                i11++;
            }
        } while (i12 < i11);
        return true;
    }

    /* JADX INFO: renamed from: s */
    public String mo3514s() {
        return m12950t(false);
    }

    /* JADX INFO: renamed from: t */
    public final String m12950t(boolean z9) {
        StringBuilder sb2 = new StringBuilder("$");
        int i11 = 0;
        while (true) {
            int i12 = this.f25083Y;
            if (i11 >= i12) {
                return sb2.toString();
            }
            int i13 = this.f25082X[i11];
            switch (i13) {
                case 1:
                case 2:
                    int i14 = this.f25081V1[i11];
                    if (z9 && i14 > 0 && i11 == i12 - 1) {
                        i14--;
                    }
                    sb2.append('[');
                    sb2.append(i14);
                    sb2.append(']');
                    break;
                case 3:
                case 4:
                case 5:
                    sb2.append('.');
                    String str = this.f25084Z[i11];
                    if (str != null) {
                        sb2.append(str);
                    }
                    break;
                case 6:
                case 7:
                case 8:
                    break;
                default:
                    throw new AssertionError(AbstractC8471a.m17545f(i13, "Unknown scope value: "));
            }
            i11++;
        }
    }

    public String toString() {
        return getClass().getSimpleName() + m12934F();
    }

    /* JADX INFO: renamed from: x */
    public String mo3520x() {
        return m12950t(true);
    }

    /* JADX INFO: renamed from: y */
    public boolean mo3522y() throws IOException {
        int iM12939h = this.f25077H;
        if (iM12939h == 0) {
            iM12939h = m12939h();
        }
        return (iM12939h == 2 || iM12939h == 4 || iM12939h == 17) ? false : true;
    }
}
