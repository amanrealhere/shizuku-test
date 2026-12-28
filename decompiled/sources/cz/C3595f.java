package cz;

import com.google.protobuf.EnumC1814f0;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import p227iz.C5906g;
import p227iz.C5909j;
import p535wy.AbstractC11571b;

/* JADX INFO: renamed from: cz.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C3595f {

    /* JADX INFO: renamed from: a */
    public final C5906g f19460a;

    /* JADX INFO: renamed from: c */
    public boolean f19462c;

    /* JADX INFO: renamed from: g */
    public int f19466g;

    /* JADX INFO: renamed from: h */
    public int f19467h;

    /* JADX INFO: renamed from: b */
    public int f19461b = EnumC1814f0.EDITION_MAX_VALUE;

    /* JADX INFO: renamed from: d */
    public int f19463d = SpenSettingSelectionInfo.FIND_TYPE_WEB;

    /* JADX INFO: renamed from: e */
    public C3591d[] f19464e = new C3591d[8];

    /* JADX INFO: renamed from: f */
    public int f19465f = 7;

    public C3595f(C5906g c5906g) {
        this.f19460a = c5906g;
    }

    /* JADX INFO: renamed from: a */
    public final void m10829a(int i11) {
        int i12;
        if (i11 > 0) {
            int length = this.f19464e.length - 1;
            int i13 = 0;
            while (true) {
                i12 = this.f19465f;
                if (length < i12 || i11 <= 0) {
                    break;
                }
                C3591d c3591d = this.f19464e[length];
                AbstractC6405j.m14275c(c3591d);
                i11 -= c3591d.f19448c;
                int i14 = this.f19467h;
                C3591d c3591d2 = this.f19464e[length];
                AbstractC6405j.m14275c(c3591d2);
                this.f19467h = i14 - c3591d2.f19448c;
                this.f19466g--;
                i13++;
                length--;
            }
            C3591d[] c3591dArr = this.f19464e;
            int i15 = i12 + 1;
            System.arraycopy(c3591dArr, i15, c3591dArr, i15 + i13, this.f19466g);
            C3591d[] c3591dArr2 = this.f19464e;
            int i16 = this.f19465f + 1;
            Arrays.fill(c3591dArr2, i16, i16 + i13, (Object) null);
            this.f19465f += i13;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m10830b(C3591d c3591d) {
        int i11 = c3591d.f19448c;
        int i12 = this.f19463d;
        if (i11 > i12) {
            C3591d[] c3591dArr = this.f19464e;
            AbstractC7329l.m15700q(0, c3591dArr.length, null, c3591dArr);
            this.f19465f = this.f19464e.length - 1;
            this.f19466g = 0;
            this.f19467h = 0;
            return;
        }
        m10829a((this.f19467h + i11) - i12);
        int i13 = this.f19466g + 1;
        C3591d[] c3591dArr2 = this.f19464e;
        if (i13 > c3591dArr2.length) {
            C3591d[] c3591dArr3 = new C3591d[c3591dArr2.length * 2];
            System.arraycopy(c3591dArr2, 0, c3591dArr3, c3591dArr2.length, c3591dArr2.length);
            this.f19465f = this.f19464e.length - 1;
            this.f19464e = c3591dArr3;
        }
        int i14 = this.f19465f;
        this.f19465f = i14 - 1;
        this.f19464e[i14] = c3591d;
        this.f19466g++;
        this.f19467h += i11;
    }

    /* JADX INFO: renamed from: c */
    public final void m10831c(C5909j data) throws EOFException {
        AbstractC6405j.m14278f(data, "data");
        int[] iArr = AbstractC3592d0.f19449a;
        int iMo13546c = data.mo13546c();
        long j11 = 0;
        long j12 = 0;
        for (int i11 = 0; i11 < iMo13546c; i11++) {
            byte bMo13549f = data.mo13549f(i11);
            byte[] bArr = AbstractC11571b.f44690a;
            j12 += (long) AbstractC3592d0.f19450b[bMo13549f & 255];
        }
        int i12 = (int) ((j12 + ((long) 7)) >> 3);
        int iMo13546c2 = data.mo13546c();
        C5906g c5906g = this.f19460a;
        if (i12 >= iMo13546c2) {
            m10833e(data.mo13546c(), 127, 0);
            c5906g.m13519W(data);
            return;
        }
        C5906g c5906g2 = new C5906g();
        int[] iArr2 = AbstractC3592d0.f19449a;
        int iMo13546c3 = data.mo13546c();
        int i13 = 0;
        for (int i14 = 0; i14 < iMo13546c3; i14++) {
            byte bMo13549f2 = data.mo13549f(i14);
            byte[] bArr2 = AbstractC11571b.f44690a;
            int i15 = bMo13549f2 & 255;
            int i16 = AbstractC3592d0.f19449a[i15];
            byte b9 = AbstractC3592d0.f19450b[i15];
            j11 = (j11 << b9) | ((long) i16);
            i13 += b9;
            while (i13 >= 8) {
                i13 -= 8;
                c5906g2.m13524a0((int) (j11 >> i13));
            }
        }
        if (i13 > 0) {
            c5906g2.m13524a0((int) ((j11 << (8 - i13)) | (255 >>> i13)));
        }
        C5909j c5909jMo13534i = c5906g2.mo13534i(c5906g2.f26512b);
        m10833e(c5909jMo13534i.mo13546c(), 127, 128);
        c5906g.m13519W(c5909jMo13534i);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0069  */
    /* JADX INFO: renamed from: d */
    public final void m10832d(ArrayList arrayList) throws EOFException {
        int length;
        int length2;
        if (this.f19462c) {
            int i11 = this.f19461b;
            if (i11 < this.f19463d) {
                m10833e(i11, 31, 32);
            }
            this.f19462c = false;
            this.f19461b = EnumC1814f0.EDITION_MAX_VALUE;
            m10833e(this.f19463d, 31, 32);
        }
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            C3591d c3591d = (C3591d) arrayList.get(i12);
            C5909j c5909jMo13552j = c3591d.f19446a.mo13552j();
            C5909j c5909j = c3591d.f19447b;
            Integer num = (Integer) AbstractC3597g.f19471b.get(c5909jMo13552j);
            if (num != null) {
                int iIntValue = num.intValue();
                length2 = iIntValue + 1;
                if (2 > length2 || length2 >= 8) {
                    length = length2;
                    length2 = -1;
                } else {
                    C3591d[] c3591dArr = AbstractC3597g.f19470a;
                    if (AbstractC6405j.m14274b(c3591dArr[iIntValue].f19447b, c5909j)) {
                        length = length2;
                    } else if (AbstractC6405j.m14274b(c3591dArr[length2].f19447b, c5909j)) {
                        length2 = iIntValue + 2;
                        length = length2;
                    } else {
                        length = length2;
                        length2 = -1;
                    }
                }
            } else {
                length = -1;
                length2 = -1;
            }
            if (length2 == -1) {
                int length3 = this.f19464e.length;
                for (int i13 = this.f19465f + 1; i13 < length3; i13++) {
                    C3591d c3591d2 = this.f19464e[i13];
                    AbstractC6405j.m14275c(c3591d2);
                    if (AbstractC6405j.m14274b(c3591d2.f19446a, c5909jMo13552j)) {
                        C3591d c3591d3 = this.f19464e[i13];
                        AbstractC6405j.m14275c(c3591d3);
                        if (AbstractC6405j.m14274b(c3591d3.f19447b, c5909j)) {
                            length2 = AbstractC3597g.f19470a.length + (i13 - this.f19465f);
                            break;
                        } else if (length == -1) {
                            length = (i13 - this.f19465f) + AbstractC3597g.f19470a.length;
                        }
                    }
                }
            }
            if (length2 != -1) {
                m10833e(length2, 127, 128);
            } else if (length == -1) {
                this.f19460a.m13524a0(64);
                m10831c(c5909jMo13552j);
                m10831c(c5909j);
                m10830b(c3591d);
            } else {
                C5909j prefix = C3591d.f19440d;
                c5909jMo13552j.getClass();
                AbstractC6405j.m14278f(prefix, "prefix");
                if (!c5909jMo13552j.mo13550h(prefix, prefix.mo13546c()) || AbstractC6405j.m14274b(C3591d.f19445i, c5909jMo13552j)) {
                    m10833e(length, 63, 64);
                    m10831c(c5909j);
                    m10830b(c3591d);
                } else {
                    m10833e(length, 15, 0);
                    m10831c(c5909j);
                }
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m10833e(int i11, int i12, int i13) {
        C5906g c5906g = this.f19460a;
        if (i11 < i12) {
            c5906g.m13524a0(i11 | i13);
            return;
        }
        c5906g.m13524a0(i13 | i12);
        int i14 = i11 - i12;
        while (i14 >= 128) {
            c5906g.m13524a0(128 | (i14 & 127));
            i14 >>>= 7;
        }
        c5906g.m13524a0(i14);
    }
}
