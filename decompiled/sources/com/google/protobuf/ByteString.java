package com.google.protobuf;

import ac.AbstractC0239y;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import p474u9.AbstractC10149i5;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
public abstract class ByteString implements Iterable, Serializable {

    /* JADX INFO: renamed from: b */
    public static final C1897m f7388b = new C1897m(AbstractC2048y6.f8320c);

    /* JADX INFO: renamed from: c */
    public static final C2035x5 f7389c;

    /* JADX INFO: renamed from: a */
    public int f7390a = 0;

    static {
        f7389c = AbstractC1837h.m4065a() ? new C2035x5(2) : new C2035x5(1);
    }

    /* JADX INFO: renamed from: f */
    public static ByteString m3829f(int i11, Iterator it) {
        if (i11 < 1) {
            throw new IllegalArgumentException(AbstractC8471a.m17546g(i11, "length (", ") must be >= 1"));
        }
        if (i11 == 1) {
            return (ByteString) it.next();
        }
        int i12 = i11 >>> 1;
        ByteString byteStringM3829f = m3829f(i12, it);
        ByteString byteStringM3829f2 = m3829f(i11 - i12, it);
        if (EnumC1814f0.EDITION_MAX_VALUE - byteStringM3829f.size() < byteStringM3829f2.size()) {
            throw new IllegalArgumentException("ByteString would be too long: " + byteStringM3829f.size() + "+" + byteStringM3829f2.size());
        }
        if (byteStringM3829f2.size() == 0) {
            return byteStringM3829f;
        }
        if (byteStringM3829f.size() == 0) {
            return byteStringM3829f2;
        }
        int size = byteStringM3829f2.size() + byteStringM3829f.size();
        if (size < 128) {
            int size2 = byteStringM3829f.size();
            int size3 = byteStringM3829f2.size();
            int i13 = size2 + size3;
            byte[] bArr = new byte[i13];
            m3831k(0, size2, byteStringM3829f.size());
            m3831k(0, size2, i13);
            if (size2 > 0) {
                byteStringM3829f.mo3841q(bArr, 0, 0, size2);
            }
            m3831k(0, size3, byteStringM3829f2.size());
            m3831k(size2, i13, i13);
            if (size3 > 0) {
                byteStringM3829f2.mo3841q(bArr, 0, size2, size3);
            }
            return new C1897m(bArr);
        }
        if (byteStringM3829f instanceof C1799d9) {
            C1799d9 c1799d9 = (C1799d9) byteStringM3829f;
            ByteString byteString = c1799d9.f7522e;
            ByteString byteString2 = c1799d9.f7523f;
            if (byteStringM3829f2.size() + byteString2.size() < 128) {
                int size4 = byteString2.size();
                int size5 = byteStringM3829f2.size();
                int i14 = size4 + size5;
                byte[] bArr2 = new byte[i14];
                m3831k(0, size4, byteString2.size());
                m3831k(0, size4, i14);
                if (size4 > 0) {
                    byteString2.mo3841q(bArr2, 0, 0, size4);
                }
                m3831k(0, size5, byteStringM3829f2.size());
                m3831k(size4, i14, i14);
                if (size5 > 0) {
                    byteStringM3829f2.mo3841q(bArr2, 0, size4, size5);
                }
                return new C1799d9(byteString, new C1897m(bArr2));
            }
            if (byteString.mo3842r() > byteString2.mo3842r() && c1799d9.f7520H > byteStringM3829f2.mo3842r()) {
                return new C1799d9(byteString, new C1799d9(byteString2, byteStringM3829f2));
            }
        }
        if (size >= C1799d9.m3992G(Math.max(byteStringM3829f.mo3842r(), byteStringM3829f2.mo3842r()) + 1)) {
            return new C1799d9(byteStringM3829f, byteStringM3829f2);
        }
        C2001u7 c2001u7 = new C2001u7(6);
        c2001u7.m4669d(byteStringM3829f);
        c2001u7.m4669d(byteStringM3829f2);
        ArrayDeque arrayDeque = (ArrayDeque) c2001u7.f8139b;
        ByteString c1799d10 = (ByteString) arrayDeque.pop();
        while (!arrayDeque.isEmpty()) {
            c1799d10 = new C1799d9((ByteString) arrayDeque.pop(), c1799d10);
        }
        return c1799d10;
    }

    /* JADX INFO: renamed from: j */
    public static void m3830j(int i11, int i12) {
        if (((i12 - (i11 + 1)) | i11) < 0) {
            if (i11 >= 0) {
                throw new ArrayIndexOutOfBoundsException(AbstractC6317a.m14163g(i11, i12, "Index > length: ", ArcCommonLog.TAG_COMMA));
            }
            throw new ArrayIndexOutOfBoundsException(AbstractC8471a.m17545f(i11, "Index < 0: "));
        }
    }

    /* JADX INFO: renamed from: k */
    public static int m3831k(int i11, int i12, int i13) {
        int i14 = i12 - i11;
        if ((i11 | i12 | i14 | (i13 - i12)) >= 0) {
            return i14;
        }
        if (i11 < 0) {
            throw new IndexOutOfBoundsException(AbstractC8471a.m17546g(i11, "Beginning index: ", " < 0"));
        }
        if (i12 < i11) {
            throw new IndexOutOfBoundsException(AbstractC6317a.m14163g(i11, i12, "Beginning index larger than ending index: ", ArcCommonLog.TAG_COMMA));
        }
        throw new IndexOutOfBoundsException(AbstractC6317a.m14163g(i12, i13, "End index: ", " >= "));
    }

    /* JADX INFO: renamed from: l */
    public static C1897m m3832l(int i11, int i12, byte[] bArr) {
        byte[] bArrCopyOfRange;
        m3831k(i11, i11 + i12, bArr.length);
        switch (f7389c.f8244a) {
            case 1:
                bArrCopyOfRange = Arrays.copyOfRange(bArr, i11, i12 + i11);
                break;
            default:
                bArrCopyOfRange = new byte[i12];
                System.arraycopy(bArr, i11, bArrCopyOfRange, 0, i12);
                break;
        }
        return new C1897m(bArrCopyOfRange);
    }

    /* JADX INFO: renamed from: A */
    public abstract ByteString mo3833A(int i11, int i12);

    /* JADX INFO: renamed from: B */
    public final byte[] m3834B() {
        int size = size();
        if (size == 0) {
            return AbstractC2048y6.f8320c;
        }
        byte[] bArr = new byte[size];
        mo3841q(bArr, 0, 0, size);
        return bArr;
    }

    /* JADX INFO: renamed from: C */
    public abstract String mo3835C(Charset charset);

    /* JADX INFO: renamed from: D */
    public final String m3836D() {
        return size() == 0 ? "" : mo3835C(AbstractC2048y6.f8318a);
    }

    /* JADX INFO: renamed from: E */
    public abstract void mo3837E(C1909n c1909n);

    /* JADX INFO: renamed from: F */
    public abstract void mo3838F(AbstractC1993u abstractC1993u);

    /* JADX INFO: renamed from: e */
    public abstract ByteBuffer mo3839e();

    public abstract boolean equals(Object obj);

    /* JADX INFO: renamed from: h */
    public abstract byte mo3840h(int i11);

    public final int hashCode() {
        int iMo3848y = this.f7390a;
        if (iMo3848y == 0) {
            int size = size();
            iMo3848y = mo3848y(size, 0, size);
            if (iMo3848y == 0) {
                iMo3848y = 1;
            }
            this.f7390a = iMo3848y;
        }
        return iMo3848y;
    }

    /* JADX INFO: renamed from: q */
    public abstract void mo3841q(byte[] bArr, int i11, int i12, int i13);

    /* JADX INFO: renamed from: r */
    public abstract int mo3842r();

    /* JADX INFO: renamed from: s */
    public abstract byte mo3843s(int i11);

    public abstract int size();

    /* JADX INFO: renamed from: t */
    public abstract boolean mo3844t();

    public final String toString() {
        String strM19392a;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            strM19392a = AbstractC10149i5.m19392a(this);
        } else {
            strM19392a = AbstractC10149i5.m19392a(mo3833A(0, 47)) + "...";
        }
        return AbstractC0073a.m167s(AbstractC0073a.m171w("<ByteString@", size, hexString, " size=", " contents=\""), strM19392a, "\">");
    }

    /* JADX INFO: renamed from: v */
    public abstract boolean mo3845v();

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public AbstractC0239y iterator() {
        return new C1873k(this);
    }

    /* JADX INFO: renamed from: x */
    public abstract AbstractC1957r mo3847x();

    /* JADX INFO: renamed from: y */
    public abstract int mo3848y(int i11, int i12, int i13);

    /* JADX INFO: renamed from: z */
    public abstract int mo3849z(int i11, int i12, int i13);
}
