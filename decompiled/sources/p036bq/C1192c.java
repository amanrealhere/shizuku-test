package p036bq;

import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.util.Log;
import android.util.SparseArray;
import androidx.datastore.preferences.protobuf.C0374l;
import com.samsung.android.sdk.cover.ScoverState;
import java.io.EOFException;
import java.io.IOException;
import java.io.OutputStream;
import lb.C6679l;
import mu.AbstractC7329l;
import o50.EnumC7827i;
import o50.InterfaceC7828j;
import org.tensorflow.lite.EnumC7962a;
import p233j4.C6095z;
import p306m8.C7238b;
import p410qz.AbstractC8745d0;
import p410qz.AbstractC8800v1;
import p410qz.C8742c0;
import p410qz.C8751f0;
import p410qz.C8754g0;
import p410qz.C8756h;
import p410qz.C8757h0;
import p410qz.C8763j0;
import p410qz.C8764j1;
import p410qz.C8765k;
import p410qz.C8766k0;
import p410qz.C8782p1;
import p410qz.C8785q1;
import p410qz.C8791s1;
import p410qz.InterfaceC8753g;
import p410qz.InterfaceC8788r1;
import p511vw.AbstractC10811a;
import p511vw.AbstractC10817d;
import p522w9.AbstractC11135jf;
import p545x9.AbstractC11793l7;
import q50.AbstractC8519b;

/* JADX INFO: renamed from: bq.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C1192c implements InterfaceC7828j {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ int f5071f = 0;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5072a;

    /* JADX INFO: renamed from: b */
    public int f5073b;

    /* JADX INFO: renamed from: c */
    public int f5074c;

    /* JADX INFO: renamed from: d */
    public Object f5075d;

    /* JADX INFO: renamed from: e */
    public Object f5076e;

    public C1192c(AbstractC8800v1 abstractC8800v1, int i11, int i12, byte[] bArr) {
        this.f5072a = 3;
        this.f5076e = abstractC8800v1;
        this.f5073b = i11;
        this.f5074c = i12;
        this.f5075d = bArr;
    }

    /* JADX INFO: renamed from: b */
    public static int m2863b(int i11, int i12) {
        return m2865d(i12) + m2870k(i11);
    }

    /* JADX INFO: renamed from: c */
    public static int m2864c(int i11, int i12) {
        return m2865d(i12) + m2870k(i11);
    }

    /* JADX INFO: renamed from: d */
    public static int m2865d(int i11) {
        if (i11 >= 0) {
            return m2868h(i11);
        }
        return 10;
    }

    /* JADX INFO: renamed from: e */
    public static int m2866e(int i11, AbstractC10811a abstractC10811a) {
        return m2867g(abstractC10811a) + m2870k(i11);
    }

    /* JADX INFO: renamed from: g */
    public static int m2867g(AbstractC10811a abstractC10811a) {
        int iMo17392c = abstractC10811a.mo17392c();
        return m2868h(iMo17392c) + iMo17392c;
    }

    /* JADX INFO: renamed from: h */
    public static int m2868h(int i11) {
        if ((i11 & (-128)) == 0) {
            return 1;
        }
        if ((i11 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i11) == 0) {
            return 3;
        }
        return (i11 & (-268435456)) == 0 ? 4 : 5;
    }

    /* JADX INFO: renamed from: i */
    public static int m2869i(long j11) {
        if (((-128) & j11) == 0) {
            return 1;
        }
        if (((-16384) & j11) == 0) {
            return 2;
        }
        if (((-2097152) & j11) == 0) {
            return 3;
        }
        if (((-268435456) & j11) == 0) {
            return 4;
        }
        if (((-34359738368L) & j11) == 0) {
            return 5;
        }
        if (((-4398046511104L) & j11) == 0) {
            return 6;
        }
        if (((-562949953421312L) & j11) == 0) {
            return 7;
        }
        if (((-72057594037927936L) & j11) == 0) {
            return 8;
        }
        return (j11 & Long.MIN_VALUE) == 0 ? 9 : 10;
    }

    /* JADX INFO: renamed from: k */
    public static int m2870k(int i11) {
        return m2868h(i11 << 3);
    }

    /* JADX INFO: renamed from: p */
    public static C1192c m2871p(OutputStream outputStream, int i11) {
        return new C1192c(outputStream, new byte[i11]);
    }

    /* JADX INFO: renamed from: A */
    public void m2872A(int i11) throws IOException {
        m2891x(i11 & ScoverState.TYPE_NFC_SMART_COVER);
        m2891x((i11 >> 8) & ScoverState.TYPE_NFC_SMART_COVER);
        m2891x((i11 >> 16) & ScoverState.TYPE_NFC_SMART_COVER);
        m2891x((i11 >> 24) & ScoverState.TYPE_NFC_SMART_COVER);
    }

    /* JADX INFO: renamed from: B */
    public void m2873B(long j11) throws IOException {
        m2891x(((int) j11) & ScoverState.TYPE_NFC_SMART_COVER);
        m2891x(((int) (j11 >> 8)) & ScoverState.TYPE_NFC_SMART_COVER);
        m2891x(((int) (j11 >> 16)) & ScoverState.TYPE_NFC_SMART_COVER);
        m2891x(((int) (j11 >> 24)) & ScoverState.TYPE_NFC_SMART_COVER);
        m2891x(((int) (j11 >> 32)) & ScoverState.TYPE_NFC_SMART_COVER);
        m2891x(((int) (j11 >> 40)) & ScoverState.TYPE_NFC_SMART_COVER);
        m2891x(((int) (j11 >> 48)) & ScoverState.TYPE_NFC_SMART_COVER);
        m2891x(((int) (j11 >> 56)) & ScoverState.TYPE_NFC_SMART_COVER);
    }

    /* JADX INFO: renamed from: C */
    public void m2874C(int i11) throws IOException {
        while ((i11 & (-128)) != 0) {
            m2891x((i11 & 127) | 128);
            i11 >>>= 7;
        }
        m2891x(i11);
    }

    /* JADX INFO: renamed from: D */
    public void m2875D(long j11) throws IOException {
        while (((-128) & j11) != 0) {
            m2891x((((int) j11) & 127) | 128);
            j11 >>>= 7;
        }
        m2891x((int) j11);
    }

    /* JADX INFO: renamed from: E */
    public void m2876E(int i11, int i12) throws IOException {
        m2874C((i11 << 3) | i12);
    }

    /* JADX INFO: renamed from: a */
    public void m2877a() {
        int i11 = this.f5073b;
        if (i11 == 0) {
            return;
        }
        byte[] bArr = (byte[]) this.f5075d;
        if (i11 == bArr.length) {
            this.f5075d = new byte[0];
            this.f5073b = 0;
        } else if (i11 >= bArr.length / 2) {
            this.f5075d = AbstractC7329l.m15697n(i11, bArr.length, bArr);
            this.f5073b = 0;
        }
    }

    public Object clone() {
        switch (this.f5072a) {
            case 2:
                AbstractC8519b abstractC8519b = (AbstractC8519b) this.f5075d;
                AbstractC8519b abstractC8519bM17620g = AbstractC8519b.m17620g(abstractC8519b, abstractC8519b.mo17624h());
                EnumC7827i enumC7827i = (EnumC7827i) this.f5076e;
                abstractC8519b.m17622b();
                int i11 = abstractC8519b.f36097c;
                int i12 = this.f5073b;
                int i13 = this.f5074c;
                enumC7827i.m16559c(i11, i12, i13);
                abstractC8519b.m17622b();
                enumC7827i.m16559c(abstractC8519b.f36097c, i12, i13);
                return new C1192c(abstractC8519bM17620g, enumC7827i, i12, i13);
            default:
                return super.clone();
        }
    }

    @Override // o50.InterfaceC7828j
    /* JADX INFO: renamed from: f */
    public AbstractC8519b mo2878f(EnumC7962a enumC7962a) {
        AbstractC8519b abstractC8519b = (AbstractC8519b) this.f5075d;
        return abstractC8519b.mo17624h() == enumC7962a ? abstractC8519b : AbstractC8519b.m17620g(abstractC8519b, enumC7962a);
    }

    @Override // o50.InterfaceC7828j
    /* JADX INFO: renamed from: j */
    public Bitmap mo2879j() {
        AbstractC8519b abstractC8519b = (AbstractC8519b) this.f5075d;
        if (abstractC8519b.mo17624h() != EnumC7962a.UINT8) {
            Log.w("c", "<Warning> TensorBufferContainer is holding a non-uint8 image. The conversion to Bitmap will cause numeric casting and clamping on the data value.");
        }
        return ((EnumC7827i) this.f5076e).mo16551f(abstractC8519b);
    }

    /* JADX INFO: renamed from: l */
    public void m2880l() throws IOException {
        if (((OutputStream) this.f5076e) != null) {
            m2885r();
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0185  */
    /* JADX WARN: Code duplicated, block: B:103:0x018b  */
    /* JADX WARN: Code duplicated, block: B:105:0x0191  */
    /* JADX WARN: Code duplicated, block: B:107:0x0197  */
    /* JADX WARN: Code duplicated, block: B:25:0x006a  */
    /* JADX WARN: Code duplicated, block: B:27:0x006e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0077  */
    /* JADX WARN: Code duplicated, block: B:31:0x0080  */
    /* JADX WARN: Code duplicated, block: B:33:0x0086 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x0088 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x008a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x008c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x008e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x0090  */
    /* JADX WARN: Code duplicated, block: B:40:0x0099  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:50:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:54:0x00da  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x00eb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:69:0x010e  */
    /* JADX WARN: Code duplicated, block: B:71:0x0116  */
    /* JADX WARN: Code duplicated, block: B:73:0x011e  */
    /* JADX WARN: Code duplicated, block: B:75:0x0126  */
    /* JADX WARN: Code duplicated, block: B:77:0x012e  */
    /* JADX WARN: Code duplicated, block: B:79:0x0134  */
    /* JADX WARN: Code duplicated, block: B:81:0x0138  */
    /* JADX WARN: Code duplicated, block: B:83:0x0141  */
    /* JADX WARN: Code duplicated, block: B:85:0x0145  */
    /* JADX WARN: Code duplicated, block: B:88:0x014d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x014f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x0151  */
    /* JADX WARN: Code duplicated, block: B:92:0x0155 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x0157  */
    /* JADX WARN: Code duplicated, block: B:95:0x015b  */
    /* JADX WARN: Code duplicated, block: B:97:0x0164  */
    /* JADX WARN: Code duplicated, block: B:99:0x017c  */
    /* JADX WARN: Instruction removed from duplicated block: B:40:0x0099, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:97:0x0164, please report this as an issue */
    /* JADX INFO: renamed from: m */
    public InterfaceC8753g m2881m(int i11) throws IOException {
        long j11;
        boolean z9;
        long j12;
        int iMin;
        C8785q1 c8785q1;
        C1192c c1192c;
        int i12;
        C8791s1 c8791s1;
        C1192c c1192c2;
        int i13;
        int i14 = this.f5073b;
        byte[] bArr = (byte[]) this.f5075d;
        int i15 = this.f5074c;
        AbstractC8800v1 abstractC8800v1 = (AbstractC8800v1) this.f5076e;
        if (abstractC8800v1 instanceof C8791s1) {
            C8791s1 c8791s2 = (C8791s1) abstractC8800v1;
            c8791s2.f36720f = false;
            c8791s2.m18029d();
        }
        int iM17988h = C8765k.m17988h(abstractC8800v1, i11);
        int i16 = abstractC8800v1.read();
        long j13 = 0;
        if ((i16 >>> 7) != 0) {
            if (128 == i16) {
                j12 = -1;
            } else {
                if (i16 < 0) {
                    throw new EOFException("EOF found when length expected");
                }
                if (255 == i16) {
                    throw new IOException("invalid long form definite-length 0xFF");
                }
                int i17 = i16 & 127;
                int i18 = 0;
                long j14 = 0;
                while (true) {
                    int i19 = abstractC8800v1.read();
                    if (i19 < 0) {
                        throw new EOFException("EOF found reading length");
                    }
                    if ((j14 >>> 55) != j13) {
                        throw new IOException("long form definite-length more than 63 bits");
                    }
                    j11 = j13;
                    z9 = true;
                    j14 = (j14 << 8) + ((long) i19);
                    i18++;
                    if (i18 >= i17) {
                        j12 = j14;
                        break;
                    }
                    j13 = j11;
                }
            }
            if (j12 < j11) {
                if ((i11 & 32) != 0) {
                    throw new IOException("indefinite-length primitive encoding encountered");
                }
                c8791s1 = new C8791s1(abstractC8800v1, i15);
                if (i14 > 0) {
                    throw new C6095z("maximum nested construction level reached");
                }
                c1192c2 = new C1192c(c8791s1, i14 - 1, i15, bArr);
                i13 = i11 & 192;
                if (i13 != 0) {
                    return new C8766k0(i13, iM17988h, c1192c2);
                }
                if (iM17988h != 3) {
                    return new C8742c0(c1192c2);
                }
                if (iM17988h != 4) {
                    return new C8751f0(c1192c2);
                }
                if (iM17988h != 8) {
                    return new C8757h0(c1192c2);
                }
                if (iM17988h != 16) {
                    C8757h0 c8757h0 = new C8757h0(0);
                    c8757h0.f36652b = c1192c2;
                    return c8757h0;
                }
                if (iM17988h == 17) {
                    C8757h0 c8757h1 = new C8757h0(1);
                    c8757h1.f36652b = c1192c2;
                    return c8757h1;
                }
                throw new C6095z("unknown BER object encountered: 0x" + Integer.toHexString(iM17988h));
            }
            iMin = (int) Math.min(i15, j12);
            c8785q1 = new C8785q1(abstractC8800v1, j12, iMin);
            if ((i11 & 224) == 0) {
                if (iM17988h != 3) {
                    return new C8764j1(c8785q1);
                }
                if (iM17988h != 4) {
                    C8751f0 c8751f0 = new C8751f0();
                    c8751f0.f36641b = c8785q1;
                    return c8751f0;
                }
                if (iM17988h != 8) {
                    throw new C6095z("externals must use constructed encoding (see X.690 8.18)");
                }
                if (iM17988h != 16) {
                    throw new C6095z("sets must use constructed encoding (see X.690 8.11.1/8.12.1)");
                }
                if (iM17988h != 17) {
                    throw new C6095z("sequences must use constructed encoding (see X.690 8.9.1/8.10.1)");
                }
                AbstractC11793l7.m21098a(c8785q1.f36711d, c8785q1.f36738b);
                try {
                    return C8765k.m17987d(iM17988h, c8785q1, bArr);
                } catch (IllegalArgumentException e2) {
                    throw new C6095z(1, e2, "corrupted stream detected");
                }
            }
            if (i14 > 0) {
                throw new C6095z("maximum nested construction level reached");
            }
            c1192c = new C1192c(c8785q1, i14 - 1, iMin, bArr);
            i12 = i11 & 192;
            if (i12 != 0) {
                return new C8782p1(i12, iM17988h, (i11 & 32) != 0 ? z9 : false, c1192c);
            }
            if (iM17988h != 3) {
                return new C8742c0(c1192c);
            }
            if (iM17988h != 4) {
                return new C8751f0(c1192c);
            }
            if (iM17988h != 8) {
                return new C8757h0(c1192c);
            }
            if (iM17988h != 16) {
                C8757h0 c8757h2 = new C8757h0(3);
                c8757h2.f36652b = c1192c;
                return c8757h2;
            }
            if (iM17988h == 17) {
                C8757h0 c8757h3 = new C8757h0(4);
                c8757h3.f36652b = c1192c;
                return c8757h3;
            }
            throw new C6095z("unknown DL object encountered: 0x" + Integer.toHexString(iM17988h));
        }
        j12 = i16;
        j11 = 0;
        z9 = true;
        if (j12 < j11) {
            if ((i11 & 32) != 0) {
                throw new IOException("indefinite-length primitive encoding encountered");
            }
            c8791s1 = new C8791s1(abstractC8800v1, i15);
            if (i14 > 0) {
                throw new C6095z("maximum nested construction level reached");
            }
            c1192c2 = new C1192c(c8791s1, i14 - 1, i15, bArr);
            i13 = i11 & 192;
            if (i13 != 0) {
                return new C8766k0(i13, iM17988h, c1192c2);
            }
            if (iM17988h != 3) {
                return new C8742c0(c1192c2);
            }
            if (iM17988h != 4) {
                return new C8751f0(c1192c2);
            }
            if (iM17988h != 8) {
                return new C8757h0(c1192c2);
            }
            if (iM17988h != 16) {
                C8757h0 c8757h4 = new C8757h0(0);
                c8757h4.f36652b = c1192c2;
                return c8757h4;
            }
            if (iM17988h == 17) {
                C8757h0 c8757h5 = new C8757h0(1);
                c8757h5.f36652b = c1192c2;
                return c8757h5;
            }
            throw new C6095z("unknown BER object encountered: 0x" + Integer.toHexString(iM17988h));
        }
        iMin = (int) Math.min(i15, j12);
        c8785q1 = new C8785q1(abstractC8800v1, j12, iMin);
        if ((i11 & 224) == 0) {
            if (iM17988h != 3) {
                return new C8764j1(c8785q1);
            }
            if (iM17988h != 4) {
                C8751f0 c8751f1 = new C8751f0();
                c8751f1.f36641b = c8785q1;
                return c8751f1;
            }
            if (iM17988h != 8) {
                throw new C6095z("externals must use constructed encoding (see X.690 8.18)");
            }
            if (iM17988h != 16) {
                throw new C6095z("sets must use constructed encoding (see X.690 8.11.1/8.12.1)");
            }
            if (iM17988h != 17) {
                throw new C6095z("sequences must use constructed encoding (see X.690 8.9.1/8.10.1)");
            }
            AbstractC11793l7.m21098a(c8785q1.f36711d, c8785q1.f36738b);
            return C8765k.m17987d(iM17988h, c8785q1, bArr);
        }
        if (i14 > 0) {
            throw new C6095z("maximum nested construction level reached");
        }
        c1192c = new C1192c(c8785q1, i14 - 1, iMin, bArr);
        i12 = i11 & 192;
        if (i12 != 0) {
            return new C8782p1(i12, iM17988h, (i11 & 32) != 0 ? z9 : false, c1192c);
        }
        if (iM17988h != 3) {
            return new C8742c0(c1192c);
        }
        if (iM17988h != 4) {
            return new C8751f0(c1192c);
        }
        if (iM17988h != 8) {
            return new C8757h0(c1192c);
        }
        if (iM17988h != 16) {
            C8757h0 c8757h6 = new C8757h0(3);
            c8757h6.f36652b = c1192c;
            return c8757h6;
        }
        if (iM17988h == 17) {
            C8757h0 c8757h7 = new C8757h0(4);
            c8757h7.f36652b = c1192c;
            return c8757h7;
        }
        throw new C6095z("unknown DL object encountered: 0x" + Integer.toHexString(iM17988h));
    }

    /* JADX INFO: renamed from: n */
    public C8763j0 m2882n(int i11, int i12) throws IOException {
        C8756h c8756hM2884q = m2884q();
        int i13 = c8756hM2884q.f36649b;
        if (i13 == 1) {
            return new C8763j0(3, i11, i12, c8756hM2884q.m17970c(0));
        }
        C8754g0 c8754g0 = AbstractC8745d0.f36631a;
        return new C8763j0(4, i11, i12, i13 < 1 ? AbstractC8745d0.f36631a : new C8754g0(c8756hM2884q));
    }

    @Override // o50.InterfaceC7828j
    /* JADX INFO: renamed from: o */
    public EnumC7827i mo2883o() {
        return (EnumC7827i) this.f5076e;
    }

    /* JADX INFO: renamed from: q */
    public C8756h m2884q() throws IOException {
        AbstractC8800v1 abstractC8800v1 = (AbstractC8800v1) this.f5076e;
        int i11 = abstractC8800v1.read();
        if (i11 < 0) {
            return new C8756h(0);
        }
        C8756h c8756h = new C8756h();
        do {
            InterfaceC8753g interfaceC8753gM2881m = m2881m(i11);
            c8756h.m17969a(interfaceC8753gM2881m instanceof InterfaceC8788r1 ? ((InterfaceC8788r1) interfaceC8753gM2881m).mo17959l() : interfaceC8753gM2881m.mo2505f());
            i11 = abstractC8800v1.read();
        } while (i11 >= 0);
        return c8756h;
    }

    /* JADX INFO: renamed from: r */
    public void m2885r() throws IOException {
        OutputStream outputStream = (OutputStream) this.f5076e;
        if (outputStream == null) {
            throw new C0374l("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }
        outputStream.write((byte[]) this.f5075d, 0, this.f5074c);
        this.f5074c = 0;
    }

    /* JADX INFO: renamed from: s */
    public void m2886s(int i11, int i12) throws IOException {
        m2876E(i11, 0);
        m2888u(i12);
    }

    /* JADX INFO: renamed from: t */
    public void m2887t(int i11, int i12) throws IOException {
        m2876E(i11, 0);
        m2888u(i12);
    }

    /* JADX INFO: renamed from: u */
    public void m2888u(int i11) throws IOException {
        if (i11 >= 0) {
            m2874C(i11);
        } else {
            m2875D(i11);
        }
    }

    /* JADX INFO: renamed from: v */
    public void m2889v(int i11, AbstractC10811a abstractC10811a) throws IOException {
        m2876E(i11, 2);
        m2890w(abstractC10811a);
    }

    /* JADX INFO: renamed from: w */
    public void m2890w(AbstractC10811a abstractC10811a) throws IOException {
        m2874C(abstractC10811a.mo17392c());
        abstractC10811a.mo17395f(this);
    }

    /* JADX INFO: renamed from: x */
    public void m2891x(int i11) throws IOException {
        byte b9 = (byte) i11;
        if (this.f5074c == this.f5073b) {
            m2885r();
        }
        byte[] bArr = (byte[]) this.f5075d;
        int i12 = this.f5074c;
        this.f5074c = i12 + 1;
        bArr[i12] = b9;
    }

    /* JADX INFO: renamed from: y */
    public void m2892y(AbstractC10817d abstractC10817d) throws IOException {
        int size = abstractC10817d.size();
        byte[] bArr = (byte[]) this.f5075d;
        int i11 = this.f5073b;
        int i12 = this.f5074c;
        int i13 = i11 - i12;
        if (i13 >= size) {
            abstractC10817d.m20158h(bArr, 0, i12, size);
            this.f5074c += size;
            return;
        }
        abstractC10817d.m20158h(bArr, 0, i12, i13);
        int i14 = size - i13;
        this.f5074c = i11;
        m2885r();
        if (i14 <= i11) {
            abstractC10817d.m20158h(bArr, i13, 0, i14);
            this.f5074c = i14;
            return;
        }
        OutputStream outputStream = (OutputStream) this.f5076e;
        if (i13 < 0) {
            StringBuilder sb2 = new StringBuilder(30);
            sb2.append("Source offset < 0: ");
            sb2.append(i13);
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        if (i14 < 0) {
            StringBuilder sb3 = new StringBuilder(23);
            sb3.append("Length < 0: ");
            sb3.append(i14);
            throw new IndexOutOfBoundsException(sb3.toString());
        }
        int i15 = i13 + i14;
        if (i15 <= abstractC10817d.size()) {
            if (i14 > 0) {
                abstractC10817d.mo20168x(outputStream, i13, i14);
            }
        } else {
            StringBuilder sb4 = new StringBuilder(39);
            sb4.append("Source end offset exceeded: ");
            sb4.append(i15);
            throw new IndexOutOfBoundsException(sb4.toString());
        }
    }

    /* JADX INFO: renamed from: z */
    public void m2893z(byte[] bArr) throws IOException {
        int length = bArr.length;
        byte[] bArr2 = (byte[]) this.f5075d;
        int i11 = this.f5073b;
        int i12 = this.f5074c;
        int i13 = i11 - i12;
        if (i13 >= length) {
            System.arraycopy(bArr, 0, bArr2, i12, length);
            this.f5074c += length;
            return;
        }
        System.arraycopy(bArr, 0, bArr2, i12, i13);
        int i14 = length - i13;
        this.f5074c = i11;
        m2885r();
        if (i14 > i11) {
            ((OutputStream) this.f5076e).write(bArr, i13, i14);
        } else {
            System.arraycopy(bArr, i13, bArr2, 0, i14);
            this.f5074c = i14;
        }
    }

    public C1192c() {
        this.f5072a = 0;
        this.f5075d = new byte[0];
        this.f5076e = EnumC1190a.f5066a;
    }

    public C1192c(AbstractC8519b abstractC8519b, EnumC7827i enumC7827i, int i11, int i12) {
        this.f5072a = 2;
        AbstractC11135jf.m20432a("The actual encoding format of YUV420 is required. Choose a ColorSpaceType from: NV12, NV21, YV12, YV21. Use YUV_420_888 only when loading an android.media.Image.", enumC7827i != EnumC7827i.YUV_420_888);
        abstractC8519b.m17622b();
        enumC7827i.m16559c(abstractC8519b.f36097c, i11, i12);
        this.f5075d = abstractC8519b;
        this.f5076e = enumC7827i;
        this.f5073b = i11;
        this.f5074c = i12;
    }

    public C1192c(OutputStream outputStream, byte[] bArr) {
        this.f5072a = 4;
        this.f5076e = outputStream;
        this.f5075d = bArr;
        this.f5074c = 0;
        this.f5073b = bArr.length;
    }

    public C1192c(C6679l c6679l, C7238b c7238b) {
        this.f5072a = 1;
        this.f5075d = new SparseArray();
        this.f5076e = c6679l;
        TypedArray typedArray = (TypedArray) c7238b.f30698c;
        this.f5073b = typedArray.getResourceId(28, 0);
        this.f5074c = typedArray.getResourceId(53, 0);
    }
}
