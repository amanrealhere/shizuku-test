package p578y9;

import com.samsung.android.sdk.cover.ScoverState;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import p257k3.AbstractC6317a;
import p494v2.C10640a;
import p522w9.AbstractC11346v1;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: y9.ba */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12324ba {
    /* JADX INFO: renamed from: a */
    public static final long m21846a(int i11, int i12, int i13, int i14) {
        boolean z9 = false;
        if (!(i12 >= i11)) {
            AbstractC12360da.m21885a("maxWidth(" + i12 + ") must be >= than minWidth(" + i11 + ')');
            throw null;
        }
        if (!(i14 >= i13)) {
            AbstractC12360da.m21885a("maxHeight(" + i14 + ") must be >= than minHeight(" + i13 + ')');
            throw null;
        }
        if (i11 >= 0 && i13 >= 0) {
            z9 = true;
        }
        if (z9) {
            return m21854i(i11, i12, i13, i14);
        }
        AbstractC12360da.m21885a("minWidth(" + i11 + ") and minHeight(" + i13 + ") must be >= 0");
        throw null;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ long m21847b(int i11, int i12, int i13) {
        if ((i13 & 2) != 0) {
            i11 = Integer.MAX_VALUE;
        }
        if ((i13 & 8) != 0) {
            i12 = Integer.MAX_VALUE;
        }
        return m21846a(0, i11, 0, i12);
    }

    /* JADX INFO: renamed from: c */
    public static final int m21848c(int i11) {
        if (i11 < 8191) {
            return 262142;
        }
        if (i11 < 32767) {
            return 65534;
        }
        if (i11 < 65535) {
            return 32766;
        }
        if (i11 < 262143) {
            return 8190;
        }
        throw new IllegalArgumentException(AbstractC8471a.m17546g(i11, "Can't represent a size of ", " in Constraints"));
    }

    /* JADX INFO: renamed from: d */
    public static final int m21849d(int i11) {
        if (i11 < 8191) {
            return 13;
        }
        if (i11 < 32767) {
            return 15;
        }
        if (i11 < 65535) {
            return 16;
        }
        if (i11 < 262143) {
            return 18;
        }
        return ScoverState.TYPE_NFC_SMART_COVER;
    }

    /* JADX INFO: renamed from: e */
    public static final long m21850e(long j11, long j12) {
        return AbstractC12396fa.m21909a(AbstractC11346v1.m20596c((int) (j12 >> 32), C10640a.m19967j(j11), C10640a.m19965h(j11)), AbstractC11346v1.m20596c((int) (j12 & SeslTokenColorPrimitives.basic_token_gray_white), C10640a.m19966i(j11), C10640a.m19964g(j11)));
    }

    /* JADX INFO: renamed from: f */
    public static final long m21851f(long j11, long j12) {
        return m21846a(AbstractC11346v1.m20596c(C10640a.m19967j(j12), C10640a.m19967j(j11), C10640a.m19965h(j11)), AbstractC11346v1.m20596c(C10640a.m19965h(j12), C10640a.m19967j(j11), C10640a.m19965h(j11)), AbstractC11346v1.m20596c(C10640a.m19966i(j12), C10640a.m19966i(j11), C10640a.m19964g(j11)), AbstractC11346v1.m20596c(C10640a.m19964g(j12), C10640a.m19966i(j11), C10640a.m19964g(j11)));
    }

    /* JADX INFO: renamed from: g */
    public static final int m21852g(int i11, long j11) {
        return AbstractC11346v1.m20596c(i11, C10640a.m19966i(j11), C10640a.m19964g(j11));
    }

    /* JADX INFO: renamed from: h */
    public static final int m21853h(int i11, long j11) {
        return AbstractC11346v1.m20596c(i11, C10640a.m19967j(j11), C10640a.m19965h(j11));
    }

    /* JADX INFO: renamed from: i */
    public static final long m21854i(int i11, int i12, int i13, int i14) {
        int i15 = i14 == Integer.MAX_VALUE ? i13 : i14;
        int iM21849d = m21849d(i15);
        int i16 = i12 == Integer.MAX_VALUE ? i11 : i12;
        int iM21849d2 = m21849d(i16);
        if (iM21849d + iM21849d2 > 31) {
            throw new IllegalArgumentException(AbstractC6317a.m14167k("Can't represent a width of ", " and height of ", " in Constraints", i16, i15));
        }
        int i17 = i12 + 1;
        int i18 = i17 & (~(i17 >> 31));
        int i19 = i14 + 1;
        int i21 = i19 & (~(i19 >> 31));
        int i22 = 0;
        if (iM21849d2 != 13) {
            if (iM21849d2 == 18) {
                i22 = 3;
            } else if (iM21849d2 == 15) {
                i22 = 1;
            } else if (iM21849d2 == 16) {
                i22 = 2;
            }
        }
        int i23 = (((i22 & 2) >> 1) * 3) + ((i22 & 1) << 1);
        return (((long) i18) << 33) | ((long) i22) | (((long) i11) << 2) | (((long) i13) << (i23 + 15)) | (((long) i21) << (i23 + 46));
    }

    /* JADX INFO: renamed from: j */
    public static final long m21855j(int i11, long j11, int i12) {
        int iM19967j = C10640a.m19967j(j11) + i11;
        if (iM19967j < 0) {
            iM19967j = 0;
        }
        int iM19965h = C10640a.m19965h(j11);
        if (iM19965h != Integer.MAX_VALUE && (iM19965h = iM19965h + i11) < 0) {
            iM19965h = 0;
        }
        int iM19966i = C10640a.m19966i(j11) + i12;
        if (iM19966i < 0) {
            iM19966i = 0;
        }
        int iM19964g = C10640a.m19964g(j11);
        return m21846a(iM19967j, iM19965h, iM19966i, (iM19964g == Integer.MAX_VALUE || (iM19964g = iM19964g + i12) >= 0) ? iM19964g : 0);
    }
}
