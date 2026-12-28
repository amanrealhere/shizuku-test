package p157fv;

import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import p177gv.C5189a;
import p474u9.AbstractC10298w8;
import p531wu.AbstractC11522a;

/* JADX INFO: renamed from: fv.d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4894d {

    /* JADX INFO: renamed from: a */
    public static final AbstractC4891a f23327a;

    static {
        Integer num = AbstractC11522a.f44554a;
        f23327a = (num == null || num.intValue() >= 34) ? new C5189a() : new C4892b();
    }

    /* JADX INFO: renamed from: a */
    public abstract int mo12347a(int i11);

    /* JADX INFO: renamed from: b */
    public abstract int mo12348b();

    /* JADX INFO: renamed from: c */
    public int mo12352c(int i11, int i12) {
        int iMo12348b;
        int i13;
        int iMo12347a;
        if (i12 <= i11) {
            throw new IllegalArgumentException(AbstractC10298w8.m19556a(Integer.valueOf(i11), Integer.valueOf(i12)).toString());
        }
        int i14 = i12 - i11;
        if (i14 > 0 || i14 == Integer.MIN_VALUE) {
            if (((-i14) & i14) == i14) {
                iMo12347a = mo12347a(31 - Integer.numberOfLeadingZeros(i14));
            } else {
                do {
                    iMo12348b = mo12348b() >>> 1;
                    i13 = iMo12348b % i14;
                } while ((i14 - 1) + (iMo12348b - i13) < 0);
                iMo12347a = i13;
            }
            return i11 + iMo12347a;
        }
        while (true) {
            int iMo12348b2 = mo12348b();
            if (i11 <= iMo12348b2 && iMo12348b2 < i12) {
                return iMo12348b2;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public abstract long mo12349d();

    /* JADX INFO: renamed from: e */
    public long mo12353e(long j11) {
        long jMo12349d;
        long j12;
        int iMo12348b;
        if (j11 <= 0) {
            throw new IllegalArgumentException(AbstractC10298w8.m19556a(0L, Long.valueOf(j11)).toString());
        }
        if (j11 > 0) {
            if (((-j11) & j11) != j11) {
                do {
                    jMo12349d = mo12349d() >>> 1;
                    j12 = jMo12349d % j11;
                } while ((j11 - 1) + (jMo12349d - j12) < 0);
                return j12;
            }
            int i11 = (int) j11;
            int i12 = (int) (j11 >>> 32);
            if (i11 != 0) {
                iMo12348b = mo12347a(31 - Integer.numberOfLeadingZeros(i11));
            } else {
                if (i12 != 1) {
                    return (((long) mo12347a(31 - Integer.numberOfLeadingZeros(i12))) << 32) + (((long) mo12348b()) & SeslTokenColorPrimitives.basic_token_gray_white);
                }
                iMo12348b = mo12348b();
            }
            return ((long) iMo12348b) & SeslTokenColorPrimitives.basic_token_gray_white;
        }
        while (true) {
            long jMo12349d2 = mo12349d();
            if (0 <= jMo12349d2 && jMo12349d2 < j11) {
                return jMo12349d2;
            }
        }
    }
}
