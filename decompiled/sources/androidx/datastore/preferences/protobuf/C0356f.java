package androidx.datastore.preferences.protobuf;

import ac.C0225k;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import p004a3.AbstractC0073a;
import p192hc.AbstractC5394a;
import p257k3.AbstractC6317a;
import p474u9.AbstractC10177l0;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.f */
/* JADX INFO: loaded from: classes.dex */
public class C0356f implements Iterable, Serializable {

    /* JADX INFO: renamed from: c */
    public static final C0356f f1633c = new C0356f(AbstractC0348c0.f1621b);

    /* JADX INFO: renamed from: d */
    public static final C0350d f1634d;

    /* JADX INFO: renamed from: a */
    public int f1635a = 0;

    /* JADX INFO: renamed from: b */
    public final byte[] f1636b;

    static {
        f1634d = AbstractC0347c.m901a() ? new C0350d(1) : new C0350d(0);
    }

    public C0356f(byte[] bArr) {
        bArr.getClass();
        this.f1636b = bArr;
    }

    /* JADX INFO: renamed from: f */
    public static int m953f(int i11, int i12, int i13) {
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
    public static C0356f m954h(int i11, int i12, byte[] bArr) {
        byte[] bArrCopyOfRange;
        m953f(i11, i11 + i12, bArr.length);
        switch (f1634d.f1626a) {
            case 0:
                bArrCopyOfRange = Arrays.copyOfRange(bArr, i11, i12 + i11);
                break;
            default:
                bArrCopyOfRange = new byte[i12];
                System.arraycopy(bArr, i11, bArrCopyOfRange, 0, i12);
                break;
        }
        return new C0356f(bArrCopyOfRange);
    }

    /* JADX INFO: renamed from: e */
    public byte mo914e(int i11) {
        return this.f1636b[i11];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0356f) || size() != ((C0356f) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (!(obj instanceof C0356f)) {
            return obj.equals(this);
        }
        C0356f c0356f = (C0356f) obj;
        int i11 = this.f1635a;
        int i12 = c0356f.f1635a;
        if (i11 != 0 && i12 != 0 && i11 != i12) {
            return false;
        }
        int size = size();
        if (size > c0356f.size()) {
            throw new IllegalArgumentException("Length too large: " + size + size());
        }
        if (size > c0356f.size()) {
            StringBuilder sbM19444j = AbstractC10177l0.m19444j(size, "Ran off end of other: 0, ", ArcCommonLog.TAG_COMMA);
            sbM19444j.append(c0356f.size());
            throw new IllegalArgumentException(sbM19444j.toString());
        }
        byte[] bArr = c0356f.f1636b;
        int iMo916k = mo916k() + size;
        int iMo916k2 = mo916k();
        int iMo916k3 = c0356f.mo916k();
        while (iMo916k2 < iMo916k) {
            if (this.f1636b[iMo916k2] != bArr[iMo916k3]) {
                return false;
            }
            iMo916k2++;
            iMo916k3++;
        }
        return true;
    }

    public final int hashCode() {
        int i11 = this.f1635a;
        if (i11 != 0) {
            return i11;
        }
        int size = size();
        int iMo916k = mo916k();
        int i12 = size;
        for (int i13 = iMo916k; i13 < iMo916k + size; i13++) {
            i12 = (i12 * 31) + this.f1636b[i13];
        }
        if (i12 == 0) {
            i12 = 1;
        }
        this.f1635a = i12;
        return i12;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C0225k(this);
    }

    /* JADX INFO: renamed from: j */
    public void mo915j(int i11, byte[] bArr) {
        System.arraycopy(this.f1636b, 0, bArr, 0, i11);
    }

    /* JADX INFO: renamed from: k */
    public int mo916k() {
        return 0;
    }

    /* JADX INFO: renamed from: l */
    public byte mo917l(int i11) {
        return this.f1636b[i11];
    }

    public int size() {
        return this.f1636b.length;
    }

    public final String toString() {
        C0356f c0353e;
        String string;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            string = AbstractC5394a.m12912a(this);
        } else {
            StringBuilder sb2 = new StringBuilder();
            int iM953f = m953f(0, 47, size());
            if (iM953f == 0) {
                c0353e = f1633c;
            } else {
                c0353e = new C0353e(mo916k(), iM953f, this.f1636b);
            }
            sb2.append(AbstractC5394a.m12912a(c0353e));
            sb2.append("...");
            string = sb2.toString();
        }
        return AbstractC0073a.m167s(AbstractC0073a.m171w("<ByteString@", size, hexString, " size=", " contents=\""), string, "\">");
    }
}
