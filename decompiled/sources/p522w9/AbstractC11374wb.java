package p522w9;

import com.samsung.android.sdk.cover.ScoverState;
import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import java.util.BitSet;
import nc.C7531k;
import nc.C7532l;
import p240jc.AbstractC6130g;
import p240jc.AbstractC6134k;
import p240jc.C6129f;
import p240jc.C6145v;
import p262kc.C6358b;
import p342oc.AbstractC7853a;
import p342oc.AbstractC7865m;
import p342oc.AbstractC7866n;
import p342oc.C7863k;
import p342oc.C7872t;
import p392qc.C8561b;
import p545x9.AbstractC11828o6;

/* JADX INFO: renamed from: w9.wb */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11374wb {
    /* JADX INFO: renamed from: a */
    public static String m20617a(AbstractC6134k abstractC6134k) {
        int iM13921l = ((C6145v) abstractC6134k).m13921l();
        int i11 = 0;
        if (iM13921l == ((short) iM13921l)) {
            char[] cArr = new char[5];
            if (iM13921l < 0) {
                cArr[0] = '-';
                iM13921l = -iM13921l;
            } else {
                cArr[0] = '+';
            }
            while (i11 < 4) {
                cArr[4 - i11] = Character.forDigit(iM13921l & 15, 16);
                iM13921l >>= 4;
                i11++;
            }
            return new String(cArr);
        }
        char[] cArr2 = new char[9];
        if (iM13921l < 0) {
            cArr2[0] = '-';
            iM13921l = -iM13921l;
        } else {
            cArr2[0] = '+';
        }
        while (i11 < 8) {
            cArr2[8 - i11] = Character.forDigit(iM13921l & 15, 16);
            iM13921l >>= 4;
            i11++;
        }
        return new String(cArr2);
    }

    /* JADX INFO: renamed from: c */
    public static String m20618c(AbstractC6134k abstractC6134k) {
        int iM13909c = ((C6145v) abstractC6134k).f27436f.m13909c();
        return iM13909c == ((char) iM13909c) ? AbstractC11828o6.m21129b(iM13909c) : AbstractC11828o6.m21130c(iM13909c);
    }

    /* JADX INFO: renamed from: e */
    public static short m20619e(int i11, int i12) {
        if ((i11 & ScoverState.TYPE_NFC_SMART_COVER) != i11) {
            throw new IllegalArgumentException("low out of range 0..255");
        }
        if ((i12 & ScoverState.TYPE_NFC_SMART_COVER) == i12) {
            return (short) (i11 | (i12 << 8));
        }
        throw new IllegalArgumentException("high out of range 0..255");
    }

    /* JADX INFO: renamed from: g */
    public static String m20620g(AbstractC6134k abstractC6134k) {
        C6129f c6129f = (C6129f) abstractC6134k;
        if (c6129f.f27247g < 0) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder(20);
        int iM13904l = c6129f.m13904l();
        sb2.append(c6129f.f27246f.mo16606e());
        sb2.append('@');
        if (iM13904l < 65536) {
            sb2.append(AbstractC11828o6.m21129b(iM13904l));
        } else {
            sb2.append(AbstractC11828o6.m21130c(iM13904l));
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: h */
    public static String m20621h(AbstractC6134k abstractC6134k) {
        AbstractC7853a abstractC7853a = ((C6129f) abstractC6134k).f27246f;
        return abstractC7853a instanceof C7872t ? ((C7872t) abstractC7853a).m16613f() : abstractC7853a.mo13896a();
    }

    /* JADX INFO: renamed from: l */
    public static boolean m20622l(C7532l c7532l) {
        int length = c7532l.f36185b.length;
        if (length < 2) {
            return true;
        }
        int iM16058c = ((C7531k) c7532l.m17672d(0)).f31435a;
        for (int i11 = 0; i11 < length; i11++) {
            C7531k c7531k = (C7531k) c7532l.m17672d(i11);
            if (c7531k.f31435a != iM16058c) {
                return false;
            }
            iM16058c += c7531k.m16058c();
        }
        return true;
    }

    /* JADX INFO: renamed from: m */
    public static String m20623m(AbstractC7866n abstractC7866n, int i11) {
        StringBuffer stringBuffer = new StringBuffer(20);
        stringBuffer.append("#");
        long jMo16610g = abstractC7866n instanceof AbstractC7865m ? ((AbstractC7865m) abstractC7866n).f32735a : abstractC7866n.mo16610g();
        if (i11 == 4) {
            stringBuffer.append(new String(new char[]{Character.forDigit(((int) jMo16610g) & 15, 16)}));
        } else if (i11 == 8) {
            stringBuffer.append(AbstractC11828o6.m21128a((int) jMo16610g));
        } else if (i11 == 16) {
            stringBuffer.append(AbstractC11828o6.m21129b((int) jMo16610g));
        } else if (i11 == 32) {
            stringBuffer.append(AbstractC11828o6.m21130c((int) jMo16610g));
        } else {
            if (i11 != 64) {
                throw new RuntimeException("shouldn't happen");
            }
            stringBuffer.append(AbstractC11828o6.m21131d(jMo16610g));
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: n */
    public static String m20624n(AbstractC7866n abstractC7866n) {
        StringBuffer stringBuffer = new StringBuffer(100);
        stringBuffer.append('#');
        if (abstractC7866n instanceof C7863k) {
            stringBuffer.append("null");
        } else {
            stringBuffer.append(abstractC7866n.mo16606e());
            stringBuffer.append(' ');
            stringBuffer.append(abstractC7866n.mo13896a());
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: o */
    public static int m20625o(int i11, int i12) {
        if ((i11 & 15) != i11) {
            throw new IllegalArgumentException("low out of range 0..15");
        }
        if ((i12 & 15) == i12) {
            return i11 | (i12 << 4);
        }
        throw new IllegalArgumentException("high out of range 0..15");
    }

    /* JADX INFO: renamed from: p */
    public static short m20626p(AbstractC6130g abstractC6130g, int i11) {
        if ((i11 & ScoverState.TYPE_NFC_SMART_COVER) != i11) {
            throw new IllegalArgumentException("arg out of range 0..255");
        }
        int i12 = abstractC6130g.f27250b.f27254a;
        if ((i12 & ScoverState.TYPE_NFC_SMART_COVER) == i12) {
            return (short) (i12 | (i11 << 8));
        }
        throw new IllegalArgumentException("opcode out of range 0..255");
    }

    /* JADX INFO: renamed from: q */
    public static short m20627q(AbstractC6134k abstractC6134k) {
        int i11 = abstractC6134k.f27250b.f27254a;
        if (i11 < 255 || i11 > 65535) {
            throw new IllegalArgumentException("extended opcode out of range 255..65535");
        }
        return (short) i11;
    }

    /* JADX INFO: renamed from: r */
    public static String m20628r(C7532l c7532l) {
        int i11;
        int i12;
        int length = c7532l.f36185b.length;
        StringBuilder sb2 = new StringBuilder(30);
        sb2.append("{");
        if (length != 0) {
            if (length != 1) {
                C7531k c7531kM16056d = (C7531k) c7532l.m17672d(length - 1);
                if (c7531kM16056d.m16058c() == 2 && i11 != (i12 = (i11 = c7531kM16056d.f31435a) + 1)) {
                    c7531kM16056d = C7531k.m16056d(i12, c7531kM16056d.f31436b);
                }
                sb2.append(((C7531k) c7532l.m17672d(0)).m16059e());
                sb2.append("..");
                sb2.append(c7531kM16056d.m16059e());
            } else {
                sb2.append(((C7531k) c7532l.m17672d(0)).m16059e());
            }
        }
        sb2.append(ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: s */
    public static boolean m20629s(int i11) {
        return i11 == (i11 & ScoverState.TYPE_NFC_SMART_COVER);
    }

    /* JADX INFO: renamed from: t */
    public static boolean m20630t(int i11) {
        return i11 == (i11 & 15);
    }

    /* JADX INFO: renamed from: u */
    public static boolean m20631u(int i11) {
        return i11 == (65535 & i11);
    }

    /* JADX INFO: renamed from: b */
    public boolean mo14214b(C6145v c6145v) {
        return this instanceof C6358b;
    }

    /* JADX INFO: renamed from: d */
    public abstract int mo14215d();

    /* JADX INFO: renamed from: f */
    public BitSet mo14216f(AbstractC6130g abstractC6130g) {
        return new BitSet();
    }

    /* JADX INFO: renamed from: i */
    public abstract String mo14217i(AbstractC6134k abstractC6134k);

    /* JADX INFO: renamed from: j */
    public abstract String mo14218j(AbstractC6134k abstractC6134k);

    /* JADX INFO: renamed from: k */
    public abstract boolean mo14219k(AbstractC6130g abstractC6130g);

    /* JADX INFO: renamed from: v */
    public abstract void mo14220v(C8561b c8561b, AbstractC6134k abstractC6134k);
}
