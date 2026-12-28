package p171g8;

import androidx.datastore.preferences.protobuf.C0374l;
import androidx.fragment.app.C0436e0;
import com.samsung.android.ocr.MOCRLang;
import java.io.EOFException;
import md.C7247b;
import p143f9.C4679l;
import p227iz.C5906g;
import p227iz.C5909j;
import p227iz.C5915p;
import p227iz.C5918s;
import p566xx.AbstractC12151a;

/* JADX INFO: renamed from: g8.c */
/* JADX INFO: loaded from: classes.dex */
public final class C5093c extends AbstractC5092b {

    /* JADX INFO: renamed from: X */
    public static final C5909j f23941X;

    /* JADX INFO: renamed from: Y */
    public static final C5909j f23942Y;

    /* JADX INFO: renamed from: Z */
    public static final C5909j f23943Z;

    /* JADX INFO: renamed from: H */
    public int f23944H;

    /* JADX INFO: renamed from: L */
    public long f23945L;

    /* JADX INFO: renamed from: M */
    public int f23946M;

    /* JADX INFO: renamed from: Q */
    public String f23947Q;

    /* JADX INFO: renamed from: f */
    public final C5918s f23948f;

    /* JADX INFO: renamed from: s */
    public final C5906g f23949s;

    static {
        C5909j c5909j = C5909j.f26513d;
        f23941X = C7247b.m15586B("'\\");
        f23942Y = C7247b.m15586B("\"\\");
        f23943Z = C7247b.m15586B("{}[]:, \n\t\r\f/\\;#=");
        C7247b.m15586B("\n\r");
        C7247b.m15586B("*/");
    }

    public C5093c(C5918s c5918s) {
        this.f23938b = new int[32];
        this.f23939c = new String[32];
        this.f23940d = new int[32];
        this.f23944H = 0;
        this.f23948f = c5918s;
        this.f23949s = c5918s.f26541b;
        m12550D(6);
    }

    @Override // p171g8.AbstractC5092b
    /* JADX INFO: renamed from: F */
    public final int mo12551F(C4679l c4679l) {
        int iM12567T = this.f23944H;
        if (iM12567T == 0) {
            iM12567T = m12567T();
        }
        if (iM12567T < 12 || iM12567T > 15) {
            return -1;
        }
        if (iM12567T == 15) {
            return m12568U(this.f23947Q, c4679l);
        }
        int iMo13526b0 = this.f23948f.mo13526b0((C5915p) c4679l.f22898c);
        if (iMo13526b0 != -1) {
            this.f23944H = 0;
            this.f23939c[this.f23937a - 1] = ((String[]) c4679l.f22897b)[iMo13526b0];
            return iMo13526b0;
        }
        String str = this.f23939c[this.f23937a - 1];
        String strM12570X = m12570X();
        int iM12568U = m12568U(strM12570X, c4679l);
        if (iM12568U == -1) {
            this.f23944H = 15;
            this.f23947Q = strM12570X;
            this.f23939c[this.f23937a - 1] = str;
        }
        return iM12568U;
    }

    @Override // p171g8.AbstractC5092b
    /* JADX INFO: renamed from: J */
    public final void mo12552J() {
        int iM12567T = this.f23944H;
        if (iM12567T == 0) {
            iM12567T = m12567T();
        }
        if (iM12567T == 14) {
            long jM13561d = this.f23948f.m13561d(f23943Z);
            C5906g c5906g = this.f23949s;
            if (jM13561d == -1) {
                jM13561d = c5906g.f26512b;
            }
            c5906g.skip(jM13561d);
        } else if (iM12567T == 13) {
            m12575i0(f23942Y);
        } else if (iM12567T == 12) {
            m12575i0(f23941X);
        } else if (iM12567T != 15) {
            throw new C0436e0("Expected a name but was " + mo12565y() + " at path " + m12559j(), 3);
        }
        this.f23944H = 0;
        this.f23939c[this.f23937a - 1] = "null";
    }

    @Override // p171g8.AbstractC5092b
    /* JADX INFO: renamed from: L */
    public final void mo12553L() {
        int i11 = 0;
        do {
            int iM12567T = this.f23944H;
            if (iM12567T == 0) {
                iM12567T = m12567T();
            }
            if (iM12567T == 3) {
                m12550D(1);
            } else {
                if (iM12567T == 1) {
                    m12550D(3);
                } else if (iM12567T == 4) {
                    i11--;
                    if (i11 < 0) {
                        throw new C0436e0("Expected a value but was " + mo12565y() + " at path " + m12559j(), 3);
                    }
                    this.f23937a--;
                } else if (iM12567T == 2) {
                    i11--;
                    if (i11 < 0) {
                        throw new C0436e0("Expected a value but was " + mo12565y() + " at path " + m12559j(), 3);
                    }
                    this.f23937a--;
                } else {
                    C5906g c5906g = this.f23949s;
                    if (iM12567T == 14 || iM12567T == 10) {
                        long jM13561d = this.f23948f.m13561d(f23943Z);
                        if (jM13561d == -1) {
                            jM13561d = c5906g.f26512b;
                        }
                        c5906g.skip(jM13561d);
                    } else if (iM12567T == 9 || iM12567T == 13) {
                        m12575i0(f23942Y);
                    } else if (iM12567T == 8 || iM12567T == 12) {
                        m12575i0(f23941X);
                    } else if (iM12567T == 17) {
                        c5906g.skip(this.f23946M);
                    } else if (iM12567T == 18) {
                        throw new C0436e0("Expected a value but was " + mo12565y() + " at path " + m12559j(), 3);
                    }
                }
                this.f23944H = 0;
            }
            i11++;
            this.f23944H = 0;
        } while (i11 != 0);
        int[] iArr = this.f23940d;
        int i12 = this.f23937a - 1;
        iArr[i12] = iArr[i12] + 1;
        this.f23939c[i12] = "null";
    }

    /* JADX INFO: renamed from: P */
    public final void m12566P() throws C0374l {
        m12554M("Use JsonReader.setLenient(true) to accept malformed JSON");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:148:0x01b8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:149:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:162:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:164:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:167:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:172:0x01ed A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:173:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:175:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:177:0x0200  */
    /* JADX WARN: Code duplicated, block: B:230:0x0155 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:231:0x0197 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x0115 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:88:0x0116  */
    /* JADX WARN: Code duplicated, block: B:92:0x0127  */
    /* JADX WARN: Code duplicated, block: B:94:0x0130  */
    /* JADX INFO: renamed from: T */
    public final int m12567T() throws C0374l, EOFException {
        int i11;
        String str;
        String str2;
        long j11;
        char cM13507F;
        char c11;
        int i12;
        int i13;
        int i14;
        byte bM13507F;
        char c12;
        int[] iArr = this.f23938b;
        int i15 = this.f23937a - 1;
        int i16 = iArr[i15];
        C5906g c5906g = this.f23949s;
        if (i16 == 1) {
            iArr[i15] = 2;
        } else if (i16 == 2) {
            int iM12571a0 = m12571a0(true);
            c5906g.readByte();
            if (iM12571a0 != 44) {
                if (iM12571a0 == 59) {
                    m12566P();
                    throw null;
                }
                if (iM12571a0 == 93) {
                    this.f23944H = 4;
                    return 4;
                }
                m12554M("Unterminated array");
                throw null;
            }
        } else {
            if (i16 == 3 || i16 == 5) {
                iArr[i15] = 4;
                if (i16 == 5) {
                    int iM12571a1 = m12571a0(true);
                    c5906g.readByte();
                    if (iM12571a1 != 44) {
                        if (iM12571a1 == 59) {
                            m12566P();
                            throw null;
                        }
                        if (iM12571a1 == 125) {
                            this.f23944H = 2;
                            return 2;
                        }
                        m12554M("Unterminated object");
                        throw null;
                    }
                }
                int iM12571a2 = m12571a0(true);
                if (iM12571a2 == 34) {
                    c5906g.readByte();
                    this.f23944H = 13;
                    return 13;
                }
                if (iM12571a2 == 39) {
                    c5906g.readByte();
                    m12566P();
                    throw null;
                }
                if (iM12571a2 != 125) {
                    m12566P();
                    throw null;
                }
                if (i16 == 5) {
                    m12554M("Expected name");
                    throw null;
                }
                c5906g.readByte();
                this.f23944H = 2;
                return 2;
            }
            if (i16 == 4) {
                iArr[i15] = 5;
                int iM12571a3 = m12571a0(true);
                c5906g.readByte();
                if (iM12571a3 != 58) {
                    if (iM12571a3 != 61) {
                        m12554M("Expected ':'");
                        throw null;
                    }
                    m12566P();
                    throw null;
                }
            } else if (i16 == 6) {
                iArr[i15] = 7;
            } else {
                if (i16 == 7) {
                    if (m12571a0(false) == -1) {
                        this.f23944H = 18;
                        return 18;
                    }
                    m12566P();
                    throw null;
                }
                if (i16 == 8) {
                    throw new IllegalStateException("JsonReader is closed");
                }
            }
        }
        int iM12571a4 = m12571a0(true);
        if (iM12571a4 == 34) {
            c5906g.readByte();
            this.f23944H = 9;
            return 9;
        }
        if (iM12571a4 == 39) {
            m12566P();
            throw null;
        }
        if (iM12571a4 != 44 && iM12571a4 != 59) {
            if (iM12571a4 == 91) {
                c5906g.readByte();
                this.f23944H = 3;
                return 3;
            }
            if (iM12571a4 != 93) {
                if (iM12571a4 == 123) {
                    c5906g.readByte();
                    this.f23944H = 1;
                    return 1;
                }
                byte bM13507F2 = c5906g.m13507F(0L);
                C5918s c5918s = this.f23948f;
                if (bM13507F2 == 116 || bM13507F2 == 84) {
                    i11 = 5;
                    str2 = "true";
                    str = "TRUE";
                } else {
                    if (bM13507F2 != 102 && bM13507F2 != 70) {
                        if (bM13507F2 == 110 || bM13507F2 == 78) {
                            i11 = 7;
                            str2 = "null";
                            str = "NULL";
                        } else {
                            j11 = 0;
                            i11 = 0;
                        }
                        if (i11 != 0) {
                            return i11;
                        }
                        boolean z9 = true;
                        long j12 = j11;
                        c11 = 0;
                        i12 = 0;
                        boolean z11 = false;
                        while (true) {
                            i13 = i12 + 1;
                            if (c5918s.mo13509I(i13)) {
                                bM13507F = c5906g.m13507F(i12);
                                if (bM13507F != 43) {
                                    if (bM13507F != 69 || bM13507F == 101) {
                                        c12 = 6;
                                        if (c11 != 2 || c11 == 4) {
                                            c11 = 5;
                                            i12 = i13;
                                        } else {
                                            i14 = 0;
                                        }
                                    } else if (bM13507F == 45) {
                                        c12 = 6;
                                        if (c11 == 0) {
                                            c11 = 1;
                                            z11 = true;
                                        } else {
                                            if (c11 != 5) {
                                                i14 = 0;
                                            }
                                            c11 = c12;
                                        }
                                        i12 = i13;
                                    } else if (bM13507F != 46) {
                                        if (bM13507F >= 48 && bM13507F <= 57) {
                                            if (c11 == 1 || c11 == 0) {
                                                c12 = 6;
                                                j12 = -(bM13507F - 48);
                                                c11 = 2;
                                            } else {
                                                if (c11 == 2) {
                                                    if (j12 != j11) {
                                                        long j13 = (10 * j12) - ((long) (bM13507F - 48));
                                                        z9 &= j12 > -922337203685477580L || (j12 == -922337203685477580L && j13 < j12);
                                                        j12 = j13;
                                                    }
                                                } else if (c11 == 3) {
                                                    c11 = 4;
                                                } else {
                                                    c12 = 6;
                                                    if (c11 == 5 || c11 == 6) {
                                                        c11 = 7;
                                                    }
                                                }
                                                c12 = 6;
                                                i12 = i13;
                                            }
                                            i12 = i13;
                                        } else if (!m12569W(bM13507F)) {
                                        }
                                        i14 = 0;
                                    } else {
                                        c12 = 6;
                                        if (c11 == 2) {
                                            c11 = 3;
                                            i12 = i13;
                                        } else {
                                            i14 = 0;
                                        }
                                    }
                                    if (i14 != 0) {
                                        return i14;
                                    }
                                    if (m12569W(c5906g.m13507F(j11))) {
                                        m12566P();
                                        throw null;
                                    }
                                    m12554M("Expected value");
                                    throw null;
                                }
                                c12 = 6;
                                if (c11 != 5) {
                                    i14 = 0;
                                    if (i14 != 0) {
                                        return i14;
                                    }
                                    if (m12569W(c5906g.m13507F(j11))) {
                                        m12554M("Expected value");
                                        throw null;
                                    }
                                    m12566P();
                                    throw null;
                                }
                                c11 = c12;
                                i12 = i13;
                            }
                            if (c11 != 2 && z9 && ((j12 != Long.MIN_VALUE || z11) && (j12 != j11 || !z11))) {
                                if (!z11) {
                                    j12 = -j12;
                                }
                                this.f23945L = j12;
                                c5906g.skip(i12);
                                i14 = 16;
                                this.f23944H = 16;
                            } else if (c11 != 2 || c11 == 4 || c11 == 7) {
                                this.f23946M = i12;
                                i14 = 17;
                                this.f23944H = 17;
                            } else {
                                i14 = 0;
                            }
                            if (i14 != 0) {
                                return i14;
                            }
                            if (m12569W(c5906g.m13507F(j11))) {
                                m12554M("Expected value");
                                throw null;
                            }
                            m12566P();
                            throw null;
                        }
                    }
                    i11 = 6;
                    str2 = "false";
                    str = "FALSE";
                }
                int length = str2.length();
                j11 = 0;
                int i17 = 1;
                while (true) {
                    if (i17 >= length) {
                        if (!c5918s.mo13509I(length + 1) || !m12569W(c5906g.m13507F(length))) {
                            c5906g.skip(length);
                            this.f23944H = i11;
                            break;
                        }
                    } else {
                        int i18 = i17 + 1;
                        if (c5918s.mo13509I(i18) && ((cM13507F = c5906g.m13507F(i17)) == str2.charAt(i17) || cM13507F == str.charAt(i17))) {
                            i17 = i18;
                        }
                    }
                    i11 = 0;
                    break;
                }
                if (i11 != 0) {
                    return i11;
                }
                boolean z12 = true;
                long j14 = j11;
                c11 = 0;
                i12 = 0;
                boolean z13 = false;
                while (true) {
                    i13 = i12 + 1;
                    if (c5918s.mo13509I(i13)) {
                        bM13507F = c5906g.m13507F(i12);
                        if (bM13507F != 43) {
                            if (bM13507F != 69) {
                                c12 = 6;
                                if (c11 != 2) {
                                }
                                c11 = 5;
                                i12 = i13;
                            } else {
                                c12 = 6;
                                if (c11 != 2) {
                                }
                                c11 = 5;
                                i12 = i13;
                            }
                            if (i14 != 0) {
                                return i14;
                            }
                            if (m12569W(c5906g.m13507F(j11))) {
                                m12554M("Expected value");
                                throw null;
                            }
                            m12566P();
                            throw null;
                        }
                        c12 = 6;
                        if (c11 != 5) {
                            i14 = 0;
                            if (i14 != 0) {
                                return i14;
                            }
                            if (m12569W(c5906g.m13507F(j11))) {
                                m12554M("Expected value");
                                throw null;
                            }
                            m12566P();
                            throw null;
                        }
                        c11 = c12;
                        i12 = i13;
                    }
                    if (c11 != 2) {
                        if (c11 != 2) {
                        }
                        this.f23946M = i12;
                        i14 = 17;
                        this.f23944H = 17;
                    } else {
                        if (c11 != 2) {
                        }
                        this.f23946M = i12;
                        i14 = 17;
                        this.f23944H = 17;
                    }
                    if (i14 != 0) {
                        return i14;
                    }
                    if (m12569W(c5906g.m13507F(j11))) {
                        m12554M("Expected value");
                        throw null;
                    }
                    m12566P();
                    throw null;
                }
            }
            if (i16 == 1) {
                c5906g.readByte();
                this.f23944H = 4;
                return 4;
            }
        }
        if (i16 == 1 || i16 == 2) {
            m12566P();
            throw null;
        }
        m12554M("Unexpected value");
        throw null;
    }

    /* JADX INFO: renamed from: U */
    public final int m12568U(String str, C4679l c4679l) {
        int length = ((String[]) c4679l.f22897b).length;
        for (int i11 = 0; i11 < length; i11++) {
            if (str.equals(((String[]) c4679l.f22897b)[i11])) {
                this.f23944H = 0;
                this.f23939c[this.f23937a - 1] = str;
                return i11;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: W */
    public final boolean m12569W(int i11) throws C0374l {
        if (i11 == 9 || i11 == 10 || i11 == 12 || i11 == 13 || i11 == 32) {
            return false;
        }
        if (i11 != 35) {
            if (i11 == 44) {
                return false;
            }
            if (i11 != 47 && i11 != 61) {
                if (i11 == 123 || i11 == 125 || i11 == 58) {
                    return false;
                }
                if (i11 != 59) {
                    switch (i11) {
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
        m12566P();
        throw null;
    }

    /* JADX INFO: renamed from: X */
    public final String m12570X() throws C0374l, EOFException {
        String strM12572f0;
        int iM12567T = this.f23944H;
        if (iM12567T == 0) {
            iM12567T = m12567T();
        }
        if (iM12567T == 14) {
            strM12572f0 = m12573g0();
        } else if (iM12567T == 13) {
            strM12572f0 = m12572f0(f23942Y);
        } else if (iM12567T == 12) {
            strM12572f0 = m12572f0(f23941X);
        } else {
            if (iM12567T != 15) {
                throw new C0436e0("Expected a name but was " + mo12565y() + " at path " + m12559j(), 3);
            }
            strM12572f0 = this.f23947Q;
        }
        this.f23944H = 0;
        this.f23939c[this.f23937a - 1] = strM12572f0;
        return strM12572f0;
    }

    @Override // p171g8.AbstractC5092b
    /* JADX INFO: renamed from: a */
    public final void mo12555a() {
        int iM12567T = this.f23944H;
        if (iM12567T == 0) {
            iM12567T = m12567T();
        }
        if (iM12567T == 3) {
            m12550D(1);
            this.f23940d[this.f23937a - 1] = 0;
            this.f23944H = 0;
        } else {
            throw new C0436e0("Expected BEGIN_ARRAY but was " + mo12565y() + " at path " + m12559j(), 3);
        }
    }

    /* JADX INFO: renamed from: a0 */
    public final int m12571a0(boolean z9) throws C0374l, EOFException {
        int i11 = 0;
        while (true) {
            int i12 = i11 + 1;
            C5918s c5918s = this.f23948f;
            if (!c5918s.mo13509I(i12)) {
                if (z9) {
                    throw new EOFException("End of input");
                }
                return -1;
            }
            long j11 = i11;
            C5906g c5906g = this.f23949s;
            byte bM13507F = c5906g.m13507F(j11);
            if (bM13507F != 10 && bM13507F != 32 && bM13507F != 13 && bM13507F != 9) {
                c5906g.skip(j11);
                if (bM13507F == 47) {
                    if (c5918s.mo13509I(2L)) {
                        m12566P();
                        throw null;
                    }
                } else if (bM13507F == 35) {
                    m12566P();
                    throw null;
                }
                return bM13507F;
            }
            i11 = i12;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws EOFException {
        this.f23944H = 0;
        this.f23938b[0] = 8;
        this.f23937a = 1;
        this.f23949s.m13523a();
        this.f23948f.close();
    }

    @Override // p171g8.AbstractC5092b
    /* JADX INFO: renamed from: d */
    public final void mo12556d() {
        int iM12567T = this.f23944H;
        if (iM12567T == 0) {
            iM12567T = m12567T();
        }
        if (iM12567T == 1) {
            m12550D(3);
            this.f23944H = 0;
        } else {
            throw new C0436e0("Expected BEGIN_OBJECT but was " + mo12565y() + " at path " + m12559j(), 3);
        }
    }

    @Override // p171g8.AbstractC5092b
    /* JADX INFO: renamed from: e */
    public final void mo12557e() {
        int iM12567T = this.f23944H;
        if (iM12567T == 0) {
            iM12567T = m12567T();
        }
        if (iM12567T != 4) {
            throw new C0436e0("Expected END_ARRAY but was " + mo12565y() + " at path " + m12559j(), 3);
        }
        int i11 = this.f23937a;
        this.f23937a = i11 - 1;
        int[] iArr = this.f23940d;
        int i12 = i11 - 2;
        iArr[i12] = iArr[i12] + 1;
        this.f23944H = 0;
    }

    /* JADX INFO: renamed from: f0 */
    public final String m12572f0(C5909j c5909j) throws C0374l, EOFException {
        StringBuilder sb2 = null;
        while (true) {
            long jM13561d = this.f23948f.m13561d(c5909j);
            if (jM13561d == -1) {
                m12554M("Unterminated string");
                throw null;
            }
            C5906g c5906g = this.f23949s;
            if (c5906g.m13507F(jM13561d) != 92) {
                if (sb2 == null) {
                    String strM13512L = c5906g.m13512L(jM13561d, AbstractC12151a.f46090a);
                    c5906g.readByte();
                    return strM13512L;
                }
                sb2.append(c5906g.m13512L(jM13561d, AbstractC12151a.f46090a));
                c5906g.readByte();
                return sb2.toString();
            }
            if (sb2 == null) {
                sb2 = new StringBuilder();
            }
            sb2.append(c5906g.m13512L(jM13561d, AbstractC12151a.f46090a));
            c5906g.readByte();
            sb2.append(m12574h0());
        }
    }

    /* JADX INFO: renamed from: g0 */
    public final String m12573g0() {
        long jM13561d = this.f23948f.m13561d(f23943Z);
        C5906g c5906g = this.f23949s;
        if (jM13561d == -1) {
            return c5906g.m13513M();
        }
        c5906g.getClass();
        return c5906g.m13512L(jM13561d, AbstractC12151a.f46090a);
    }

    @Override // p171g8.AbstractC5092b
    /* JADX INFO: renamed from: h */
    public final void mo12558h() {
        int iM12567T = this.f23944H;
        if (iM12567T == 0) {
            iM12567T = m12567T();
        }
        if (iM12567T != 2) {
            throw new C0436e0("Expected END_OBJECT but was " + mo12565y() + " at path " + m12559j(), 3);
        }
        int i11 = this.f23937a;
        int i12 = i11 - 1;
        this.f23937a = i12;
        this.f23939c[i12] = null;
        int[] iArr = this.f23940d;
        int i13 = i11 - 2;
        iArr[i13] = iArr[i13] + 1;
        this.f23944H = 0;
    }

    /* JADX INFO: renamed from: h0 */
    public final char m12574h0() throws C0374l, EOFException {
        int i11;
        C5918s c5918s = this.f23948f;
        if (!c5918s.mo13509I(1L)) {
            m12554M("Unterminated escape sequence");
            throw null;
        }
        C5906g c5906g = this.f23949s;
        byte b9 = c5906g.readByte();
        if (b9 == 10 || b9 == 34 || b9 == 39 || b9 == 47 || b9 == 92) {
            return (char) b9;
        }
        if (b9 == 98) {
            return '\b';
        }
        if (b9 == 102) {
            return '\f';
        }
        if (b9 == 110) {
            return '\n';
        }
        if (b9 == 114) {
            return '\r';
        }
        if (b9 == 116) {
            return '\t';
        }
        if (b9 != 117) {
            m12554M("Invalid escape sequence: \\" + ((char) b9));
            throw null;
        }
        if (!c5918s.mo13509I(4L)) {
            throw new EOFException("Unterminated escape sequence at path " + m12559j());
        }
        char c11 = 0;
        for (int i12 = 0; i12 < 4; i12++) {
            byte bM13507F = c5906g.m13507F(i12);
            char c12 = (char) (c11 << 4);
            if (bM13507F >= 48 && bM13507F <= 57) {
                i11 = bM13507F - 48;
            } else if (bM13507F >= 97 && bM13507F <= 102) {
                i11 = bM13507F - 87;
            } else {
                if (bM13507F < 65 || bM13507F > 70) {
                    m12554M("\\u".concat(c5906g.m13512L(4L, AbstractC12151a.f46090a)));
                    throw null;
                }
                i11 = bM13507F - 55;
            }
            c11 = (char) (i11 + c12);
        }
        c5906g.skip(4L);
        return c11;
    }

    /* JADX INFO: renamed from: i0 */
    public final void m12575i0(C5909j c5909j) throws C0374l, EOFException {
        while (true) {
            long jM13561d = this.f23948f.m13561d(c5909j);
            if (jM13561d == -1) {
                m12554M("Unterminated string");
                throw null;
            }
            C5906g c5906g = this.f23949s;
            if (c5906g.m13507F(jM13561d) != 92) {
                c5906g.skip(jM13561d + 1);
                return;
            } else {
                c5906g.skip(jM13561d + 1);
                m12574h0();
            }
        }
    }

    @Override // p171g8.AbstractC5092b
    /* JADX INFO: renamed from: l */
    public final boolean mo12560l() throws C0374l, EOFException {
        int iM12567T = this.f23944H;
        if (iM12567T == 0) {
            iM12567T = m12567T();
        }
        return (iM12567T == 2 || iM12567T == 4 || iM12567T == 18) ? false : true;
    }

    @Override // p171g8.AbstractC5092b
    /* JADX INFO: renamed from: r */
    public final boolean mo12561r() throws C0374l, EOFException {
        int iM12567T = this.f23944H;
        if (iM12567T == 0) {
            iM12567T = m12567T();
        }
        if (iM12567T == 5) {
            this.f23944H = 0;
            int[] iArr = this.f23940d;
            int i11 = this.f23937a - 1;
            iArr[i11] = iArr[i11] + 1;
            return true;
        }
        if (iM12567T == 6) {
            this.f23944H = 0;
            int[] iArr2 = this.f23940d;
            int i12 = this.f23937a - 1;
            iArr2[i12] = iArr2[i12] + 1;
            return false;
        }
        throw new C0436e0("Expected a boolean but was " + mo12565y() + " at path " + m12559j(), 3);
    }

    @Override // p171g8.AbstractC5092b
    /* JADX INFO: renamed from: s */
    public final double mo12562s() {
        int iM12567T = this.f23944H;
        if (iM12567T == 0) {
            iM12567T = m12567T();
        }
        if (iM12567T == 16) {
            this.f23944H = 0;
            int[] iArr = this.f23940d;
            int i11 = this.f23937a - 1;
            iArr[i11] = iArr[i11] + 1;
            return this.f23945L;
        }
        if (iM12567T == 17) {
            long j11 = this.f23946M;
            C5906g c5906g = this.f23949s;
            c5906g.getClass();
            this.f23947Q = c5906g.m13512L(j11, AbstractC12151a.f46090a);
        } else if (iM12567T == 9) {
            this.f23947Q = m12572f0(f23942Y);
        } else if (iM12567T == 8) {
            this.f23947Q = m12572f0(f23941X);
        } else if (iM12567T == 10) {
            this.f23947Q = m12573g0();
        } else if (iM12567T != 11) {
            throw new C0436e0("Expected a double but was " + mo12565y() + " at path " + m12559j(), 3);
        }
        this.f23944H = 11;
        try {
            double d11 = Double.parseDouble(this.f23947Q);
            if (Double.isNaN(d11) || Double.isInfinite(d11)) {
                throw new C0374l("JSON forbids NaN and infinities: " + d11 + " at path " + m12559j());
            }
            this.f23947Q = null;
            this.f23944H = 0;
            int[] iArr2 = this.f23940d;
            int i12 = this.f23937a - 1;
            iArr2[i12] = iArr2[i12] + 1;
            return d11;
        } catch (NumberFormatException unused) {
            throw new C0436e0("Expected a double but was " + this.f23947Q + " at path " + m12559j(), 3);
        }
    }

    @Override // p171g8.AbstractC5092b
    /* JADX INFO: renamed from: t */
    public final int mo12563t() {
        int iM12567T = this.f23944H;
        if (iM12567T == 0) {
            iM12567T = m12567T();
        }
        if (iM12567T == 16) {
            long j11 = this.f23945L;
            int i11 = (int) j11;
            if (j11 == i11) {
                this.f23944H = 0;
                int[] iArr = this.f23940d;
                int i12 = this.f23937a - 1;
                iArr[i12] = iArr[i12] + 1;
                return i11;
            }
            throw new C0436e0("Expected an int but was " + this.f23945L + " at path " + m12559j(), 3);
        }
        if (iM12567T == 17) {
            long j12 = this.f23946M;
            C5906g c5906g = this.f23949s;
            c5906g.getClass();
            this.f23947Q = c5906g.m13512L(j12, AbstractC12151a.f46090a);
        } else if (iM12567T == 9 || iM12567T == 8) {
            String strM12572f0 = iM12567T == 9 ? m12572f0(f23942Y) : m12572f0(f23941X);
            this.f23947Q = strM12572f0;
            try {
                int i13 = Integer.parseInt(strM12572f0);
                this.f23944H = 0;
                int[] iArr2 = this.f23940d;
                int i14 = this.f23937a - 1;
                iArr2[i14] = iArr2[i14] + 1;
                return i13;
            } catch (NumberFormatException unused) {
            }
        } else if (iM12567T != 11) {
            throw new C0436e0("Expected an int but was " + mo12565y() + " at path " + m12559j(), 3);
        }
        this.f23944H = 11;
        try {
            double d11 = Double.parseDouble(this.f23947Q);
            int i15 = (int) d11;
            if (i15 != d11) {
                throw new C0436e0("Expected an int but was " + this.f23947Q + " at path " + m12559j(), 3);
            }
            this.f23947Q = null;
            this.f23944H = 0;
            int[] iArr3 = this.f23940d;
            int i16 = this.f23937a - 1;
            iArr3[i16] = iArr3[i16] + 1;
            return i15;
        } catch (NumberFormatException unused2) {
            throw new C0436e0("Expected an int but was " + this.f23947Q + " at path " + m12559j(), 3);
        }
    }

    public final String toString() {
        return "JsonReader(" + this.f23948f + ")";
    }

    @Override // p171g8.AbstractC5092b
    /* JADX INFO: renamed from: x */
    public final String mo12564x() {
        String strM13512L;
        int iM12567T = this.f23944H;
        if (iM12567T == 0) {
            iM12567T = m12567T();
        }
        if (iM12567T == 10) {
            strM13512L = m12573g0();
        } else if (iM12567T == 9) {
            strM13512L = m12572f0(f23942Y);
        } else if (iM12567T == 8) {
            strM13512L = m12572f0(f23941X);
        } else if (iM12567T == 11) {
            strM13512L = this.f23947Q;
            this.f23947Q = null;
        } else if (iM12567T == 16) {
            strM13512L = Long.toString(this.f23945L);
        } else {
            if (iM12567T != 17) {
                throw new C0436e0("Expected a string but was " + mo12565y() + " at path " + m12559j(), 3);
            }
            long j11 = this.f23946M;
            C5906g c5906g = this.f23949s;
            c5906g.getClass();
            strM13512L = c5906g.m13512L(j11, AbstractC12151a.f46090a);
        }
        this.f23944H = 0;
        int[] iArr = this.f23940d;
        int i11 = this.f23937a - 1;
        iArr[i11] = iArr[i11] + 1;
        return strM13512L;
    }

    @Override // p171g8.AbstractC5092b
    /* JADX INFO: renamed from: y */
    public final EnumC5091a mo12565y() throws C0374l, EOFException {
        int iM12567T = this.f23944H;
        if (iM12567T == 0) {
            iM12567T = m12567T();
        }
        switch (iM12567T) {
            case 1:
                return EnumC5091a.BEGIN_OBJECT;
            case 2:
                return EnumC5091a.END_OBJECT;
            case 3:
                return EnumC5091a.BEGIN_ARRAY;
            case 4:
                return EnumC5091a.END_ARRAY;
            case 5:
            case 6:
                return EnumC5091a.BOOLEAN;
            case 7:
                return EnumC5091a.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return EnumC5091a.STRING;
            case 12:
            case 13:
            case 14:
            case 15:
                return EnumC5091a.NAME;
            case 16:
            case 17:
                return EnumC5091a.NUMBER;
            case 18:
                return EnumC5091a.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }
}
