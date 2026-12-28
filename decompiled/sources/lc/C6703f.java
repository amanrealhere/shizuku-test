package lc;

import java.security.DigestException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.zip.Adler32;
import p088d9.C3977g;
import p342oc.AbstractC7853a;
import p342oc.C7860h;
import p342oc.C7869q;
import p342oc.C7872t;
import p342oc.C7873u;
import p392qc.C8561b;
import p392qc.C8563d;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: lc.f */
/* JADX INFO: loaded from: classes.dex */
public final class C6703f {

    /* JADX INFO: renamed from: a */
    public final C6726y f29273a;

    /* JADX INFO: renamed from: b */
    public final C6726y f29274b;

    /* JADX INFO: renamed from: c */
    public final C6726y f29275c;

    /* JADX INFO: renamed from: d */
    public final C6726y f29276d;

    /* JADX INFO: renamed from: e */
    public final C6696b0 f29277e;

    /* JADX INFO: renamed from: f */
    public final C6696b0 f29278f;

    /* JADX INFO: renamed from: g */
    public final C6696b0 f29279g;

    /* JADX INFO: renamed from: h */
    public final C6713l f29280h;

    /* JADX INFO: renamed from: i */
    public final C6723v f29281i;

    /* JADX INFO: renamed from: j */
    public final C6699d f29282j;

    /* JADX INFO: renamed from: k */
    public final C6726y f29283k;

    /* JADX INFO: renamed from: l */
    public final C6726y f29284l;

    /* JADX INFO: renamed from: m */
    public final C6696b0 f29285m;

    /* JADX INFO: renamed from: n */
    public final AbstractC6698c0[] f29286n;

    /* JADX INFO: renamed from: o */
    public int f29287o;

    public C6703f(C3977g c3977g) {
        C6696b0 c6696b0 = new C6696b0(this, 3);
        this.f29285m = c6696b0;
        EnumC6725x enumC6725x = EnumC6725x.NONE;
        C6726y c6726y = new C6726y(null, this, 4, enumC6725x);
        this.f29274b = c6726y;
        EnumC6725x enumC6725x2 = EnumC6725x.TYPE;
        C6726y c6726y2 = new C6726y("word_data", this, 4, enumC6725x2);
        this.f29273a = c6726y2;
        C6726y c6726y3 = new C6726y("string_data", this, 1, EnumC6725x.INSTANCE);
        this.f29276d = c6726y3;
        C6726y c6726y4 = new C6726y(null, this, 1, enumC6725x);
        this.f29283k = c6726y4;
        C6726y c6726y5 = new C6726y("byte_data", this, 1, enumC6725x2);
        this.f29284l = c6726y5;
        C6696b0 c6696b1 = new C6696b0(this, 1);
        this.f29277e = c6696b1;
        C6696b0 c6696b2 = new C6696b0(this, 2);
        this.f29278f = c6696b2;
        C6696b0 c6696b3 = new C6696b0(this, 0);
        this.f29279g = c6696b3;
        C6713l c6713l = new C6713l(this);
        this.f29280h = c6713l;
        C6723v c6723v = new C6723v(this);
        this.f29281i = c6723v;
        C6699d c6699d = new C6699d(this);
        this.f29282j = c6699d;
        C6726y c6726y6 = new C6726y("map", this, 4, enumC6725x);
        this.f29275c = c6726y6;
        this.f29286n = new AbstractC6698c0[]{c6696b0, c6696b1, c6696b2, c6696b3, c6713l, c6723v, c6699d, c6726y2, c6726y, c6726y3, c6726y5, c6726y4, c6726y6};
        this.f29287o = -1;
    }

    /* JADX INFO: renamed from: a */
    public final void m14849a(AbstractC7853a abstractC7853a) {
        if (abstractC7853a instanceof C7872t) {
            this.f29277e.m14836o((C7872t) abstractC7853a);
            return;
        }
        if (abstractC7853a instanceof C7873u) {
            this.f29278f.m14837p((C7873u) abstractC7853a);
            return;
        }
        if (abstractC7853a instanceof C7869q) {
            this.f29281i.m14864m((C7869q) abstractC7853a);
        } else if (abstractC7853a instanceof C7860h) {
            this.f29280h.m14856m((C7860h) abstractC7853a);
        } else if (abstractC7853a == null) {
            throw new NullPointerException("cst == null");
        }
    }

    /* JADX INFO: renamed from: b */
    public final byte[] m14850b() {
        this.f29282j.m14841d();
        this.f29283k.m14841d();
        this.f29273a.m14841d();
        this.f29284l.m14841d();
        this.f29281i.m14841d();
        this.f29280h.m14841d();
        this.f29279g.m14841d();
        this.f29274b.m14841d();
        this.f29278f.m14841d();
        this.f29277e.m14841d();
        this.f29276d.m14841d();
        this.f29285m.m14841d();
        AbstractC6698c0[] abstractC6698c0Arr = this.f29286n;
        int length = abstractC6698c0Arr.length;
        int iMo14845h = 0;
        for (int i11 = 0; i11 < length; i11++) {
            AbstractC6698c0 abstractC6698c0 = abstractC6698c0Arr[i11];
            if (iMo14845h < 0) {
                abstractC6698c0.getClass();
                throw new IllegalArgumentException("fileOffset < 0");
            }
            if (abstractC6698c0.f29261d >= 0) {
                throw new RuntimeException("fileOffset already set");
            }
            int i12 = abstractC6698c0.f29260c - 1;
            int i13 = (~i12) & (iMo14845h + i12);
            abstractC6698c0.f29261d = i13;
            if (i13 < iMo14845h) {
                throw new RuntimeException(AbstractC8471a.m17545f(i11, "bogus placement for section "));
            }
            C6726y c6726y = this.f29275c;
            if (abstractC6698c0 == c6726y) {
                try {
                    C6719r.m14862l(abstractC6698c0Arr, c6726y);
                    c6726y.m14841d();
                } catch (RuntimeException e2) {
                    throw C8563d.m17671a(e2, "...while writing section " + i11);
                }
            }
            if (abstractC6698c0 instanceof C6726y) {
                ((C6726y) abstractC6698c0).m14867m();
            }
            iMo14845h = abstractC6698c0.mo14845h() + i13;
        }
        this.f29287o = iMo14845h;
        byte[] bArr = new byte[iMo14845h];
        C8561b c8561b = new C8561b(bArr, false);
        for (int i14 = 0; i14 < length; i14++) {
            try {
                AbstractC6698c0 abstractC6698c1 = abstractC6698c0Arr[i14];
                int iM14840b = abstractC6698c1.m14840b() - c8561b.f36180c;
                if (iM14840b < 0) {
                    throw new C8563d(null, "excess write of " + (-iM14840b));
                }
                c8561b.m17670n(abstractC6698c1.m14840b() - c8561b.f36180c);
                abstractC6698c1.m14846i(c8561b);
            } catch (RuntimeException e11) {
                C8563d c8563d = e11 instanceof C8563d ? (C8563d) e11 : new C8563d(e11, null);
                String strM17545f = AbstractC8471a.m17545f(i14, "...while writing section ");
                if (strM17545f == null) {
                    throw new NullPointerException("str == null");
                }
                StringBuffer stringBuffer = c8563d.f36184a;
                stringBuffer.append(strM17545f);
                if (!strM17545f.endsWith("\n")) {
                    stringBuffer.append('\n');
                }
                throw c8563d;
            }
        }
        if (c8561b.f36180c != this.f29287o) {
            throw new RuntimeException("foreshortened write");
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
            messageDigest.update(bArr, 32, iMo14845h - 32);
            try {
                int iDigest = messageDigest.digest(bArr, 12, 20);
                if (iDigest != 20) {
                    throw new RuntimeException("unexpected digest write: " + iDigest + " bytes");
                }
                Adler32 adler32 = new Adler32();
                adler32.update(bArr, 12, iMo14845h - 12);
                int value = (int) adler32.getValue();
                bArr[8] = (byte) value;
                bArr[9] = (byte) (value >> 8);
                bArr[10] = (byte) (value >> 16);
                bArr[11] = (byte) (value >> 24);
                return c8561b.f36179b;
            } catch (DigestException e12) {
                throw new RuntimeException(e12);
            }
        } catch (NoSuchAlgorithmException e13) {
            throw new RuntimeException(e13);
        }
    }
}
