package p494v2;

import com.google.protobuf.EnumC1814f0;
import p474u9.AbstractC10177l0;
import p578y9.AbstractC12324ba;
import p578y9.AbstractC12360da;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: v2.a */
/* JADX INFO: loaded from: classes.dex */
public final class C10640a {

    /* JADX INFO: renamed from: a */
    public final long f42514a;

    public /* synthetic */ C10640a(long j11) {
        this.f42514a = j11;
    }

    /* JADX INFO: renamed from: a */
    public static long m19958a(long j11, int i11, int i12, int i13, int i14, int i15) {
        if ((i15 & 1) != 0) {
            i11 = m19967j(j11);
        }
        if ((i15 & 2) != 0) {
            i12 = m19965h(j11);
        }
        if ((i15 & 4) != 0) {
            i13 = m19966i(j11);
        }
        if ((i15 & 8) != 0) {
            i14 = m19964g(j11);
        }
        if (i13 < 0 || i11 < 0) {
            AbstractC12360da.m21885a("minHeight(" + i13 + ") and minWidth(" + i11 + ") must be >= 0");
            throw null;
        }
        if (i12 < i11) {
            AbstractC12360da.m21885a("maxWidth(" + i12 + ") must be >= minWidth(" + i11 + ')');
            throw null;
        }
        if (i14 >= i13) {
            return AbstractC12324ba.m21854i(i11, i12, i13, i14);
        }
        AbstractC12360da.m21885a("maxHeight(" + i14 + ") must be >= minHeight(" + i13 + ')');
        throw null;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m19959b(long j11, long j12) {
        return j11 == j12;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m19960c(long j11) {
        int i11 = (int) (3 & j11);
        int i12 = (((i11 & 2) >> 1) * 3) + ((i11 & 1) << 1);
        return (((int) (j11 >> (i12 + 46))) & ((1 << (18 - i12)) - 1)) != 0;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m19961d(long j11) {
        int i11 = (int) (3 & j11);
        return (((int) (j11 >> 33)) & ((1 << AbstractC10177l0.m19434B((i11 & 2) >> 1, 3, (i11 & 1) << 1, 13)) - 1)) != 0;
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m19962e(long j11) {
        int i11 = (int) (3 & j11);
        int i12 = (((i11 & 2) >> 1) * 3) + ((i11 & 1) << 1);
        int i13 = (1 << (18 - i12)) - 1;
        int i14 = ((int) (j11 >> (i12 + 15))) & i13;
        int i15 = ((int) (j11 >> (i12 + 46))) & i13;
        return i14 == (i15 == 0 ? EnumC1814f0.EDITION_MAX_VALUE : i15 - 1);
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m19963f(long j11) {
        int i11 = (int) (3 & j11);
        int iM19434B = (1 << AbstractC10177l0.m19434B((i11 & 2) >> 1, 3, (i11 & 1) << 1, 13)) - 1;
        int i12 = ((int) (j11 >> 2)) & iM19434B;
        int i13 = ((int) (j11 >> 33)) & iM19434B;
        return i12 == (i13 == 0 ? EnumC1814f0.EDITION_MAX_VALUE : i13 - 1);
    }

    /* JADX INFO: renamed from: g */
    public static final int m19964g(long j11) {
        int i11 = (int) (3 & j11);
        int i12 = (((i11 & 2) >> 1) * 3) + ((i11 & 1) << 1);
        int i13 = ((int) (j11 >> (i12 + 46))) & ((1 << (18 - i12)) - 1);
        return i13 == 0 ? EnumC1814f0.EDITION_MAX_VALUE : i13 - 1;
    }

    /* JADX INFO: renamed from: h */
    public static final int m19965h(long j11) {
        int i11 = (int) (3 & j11);
        int iM19434B = ((int) (j11 >> 33)) & ((1 << AbstractC10177l0.m19434B((i11 & 2) >> 1, 3, (i11 & 1) << 1, 13)) - 1);
        return iM19434B == 0 ? EnumC1814f0.EDITION_MAX_VALUE : iM19434B - 1;
    }

    /* JADX INFO: renamed from: i */
    public static final int m19966i(long j11) {
        int i11 = (int) (3 & j11);
        int i12 = (((i11 & 2) >> 1) * 3) + ((i11 & 1) << 1);
        return ((int) (j11 >> (i12 + 15))) & ((1 << (18 - i12)) - 1);
    }

    /* JADX INFO: renamed from: j */
    public static final int m19967j(long j11) {
        int i11 = (int) (3 & j11);
        return ((int) (j11 >> 2)) & ((1 << AbstractC10177l0.m19434B((i11 & 2) >> 1, 3, (i11 & 1) << 1, 13)) - 1);
    }

    /* JADX INFO: renamed from: k */
    public static String m19968k(long j11) {
        int iM19965h = m19965h(j11);
        String strValueOf = iM19965h == Integer.MAX_VALUE ? "Infinity" : String.valueOf(iM19965h);
        int iM19964g = m19964g(j11);
        String strValueOf2 = iM19964g != Integer.MAX_VALUE ? String.valueOf(iM19964g) : "Infinity";
        StringBuilder sb2 = new StringBuilder("Constraints(minWidth = ");
        sb2.append(m19967j(j11));
        sb2.append(", maxWidth = ");
        sb2.append(strValueOf);
        sb2.append(", minHeight = ");
        sb2.append(m19966i(j11));
        sb2.append(", maxHeight = ");
        return AbstractC8471a.m17550k(sb2, strValueOf2, ')');
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C10640a) {
            return this.f42514a == ((C10640a) obj).f42514a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f42514a);
    }

    public final String toString() {
        return m19968k(this.f42514a);
    }
}
