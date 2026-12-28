package com.sec.spac.shaded.google.protobuf;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Locale;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: com.sec.spac.shaded.google.protobuf.i */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3458i implements Iterable, Serializable {

    /* JADX INFO: renamed from: b */
    public static final C3454h f19210b = new C3454h(AbstractC3487p0.f19263a);

    /* JADX INFO: renamed from: c */
    public static final C3439d0 f19211c;

    /* JADX INFO: renamed from: a */
    public int f19212a;

    static {
        f19211c = AbstractC3434c.m10446a() ? new C3439d0(3) : new C3439d0(2);
    }

    /* JADX INFO: renamed from: e */
    public static boolean m10580e(byte[] bArr, int i11, int i12, byte[] bArr2, int i13) {
        int i14 = i11 + i13;
        m10581f(i11, i14, bArr.length);
        m10581f(i12, i13 + i12, bArr2.length);
        while (i11 < i14) {
            if (bArr[i11] != bArr2[i12]) {
                return false;
            }
            i11++;
            i12++;
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public static int m10581f(int i11, int i12, int i13) {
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

    /* JADX INFO: renamed from: h */
    public static C3454h m10582h(int i11, int i12, byte[] bArr) {
        try {
            return m10583j(i11, i12, bArr);
        } catch (C3499s0 e2) {
            throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e2);
        }
    }

    /* JADX INFO: renamed from: j */
    public static C3454h m10583j(int i11, int i12, byte[] bArr) {
        byte[] bArrCopyOfRange;
        if (i12 == 0) {
            return f19210b;
        }
        m10581f(i11, i11 + i12, bArr.length);
        switch (f19211c.f19178a) {
            case 2:
                bArrCopyOfRange = Arrays.copyOfRange(bArr, i11, i12 + i11);
                break;
            default:
                bArrCopyOfRange = new byte[i12];
                System.arraycopy(bArr, i11, bArrCopyOfRange, 0, i12);
                break;
        }
        return new C3454h(bArrCopyOfRange);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC3458i)) {
            return false;
        }
        AbstractC3458i abstractC3458i = (AbstractC3458i) obj;
        int size = size();
        if (size != abstractC3458i.size()) {
            return false;
        }
        if (size == 0) {
            return true;
        }
        int i11 = this.f19212a;
        int i12 = abstractC3458i.f19212a;
        if (i11 == 0 || i12 == 0 || i11 == i12) {
            return mo10525l(abstractC3458i);
        }
        return false;
    }

    public final int hashCode() {
        int iMo10528s = this.f19212a;
        if (iMo10528s == 0) {
            int size = size();
            iMo10528s = mo10528s(size, size);
            if (iMo10528s == 0) {
                iMo10528s = 1;
            }
            this.f19212a = iMo10528s;
        }
        return iMo10528s;
    }

    /* JADX INFO: renamed from: k */
    public abstract void mo10524k(int i11, byte[] bArr);

    /* JADX INFO: renamed from: l */
    public abstract boolean mo10525l(AbstractC3458i abstractC3458i);

    /* JADX INFO: renamed from: q */
    public abstract byte mo10526q(int i11);

    /* JADX INFO: renamed from: r */
    public abstract C3462j mo10527r();

    /* JADX INFO: renamed from: s */
    public abstract int mo10528s(int i11, int i12);

    public abstract int size();

    /* JADX INFO: renamed from: t */
    public abstract AbstractC3450g mo10529t(int i11, int i12);

    public final String toString() {
        String strM10557o;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            strM10557o = C3453g2.m10557o(m10584v());
        } else {
            strM10557o = C3453g2.m10557o(mo10529t(0, 47).m10584v()) + "...";
        }
        return AbstractC0073a.m167s(AbstractC0073a.m171w("<ByteString@", size, hexString, " size=", " contents=\""), strM10557o, "\">");
    }

    /* JADX INFO: renamed from: v */
    public final byte[] m10584v() {
        int size = size();
        if (size == 0) {
            return AbstractC3487p0.f19263a;
        }
        byte[] bArr = new byte[size];
        mo10524k(size, bArr);
        return bArr;
    }

    /* JADX INFO: renamed from: w */
    public abstract void mo10530w(AbstractC3490q abstractC3490q);
}
