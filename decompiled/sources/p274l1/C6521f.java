package p274l1;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import p522w9.AbstractC11228od;

/* JADX INFO: renamed from: l1.f */
/* JADX INFO: loaded from: classes.dex */
public final class C6521f {

    /* JADX INFO: renamed from: a */
    public final long f28610a;

    /* JADX INFO: renamed from: a */
    public static final boolean m14536a(long j11, long j12) {
        return j11 == j12;
    }

    /* JADX INFO: renamed from: b */
    public static final float m14537b(long j11) {
        if (j11 != 9205357640488583168L) {
            return Float.intBitsToFloat((int) (j11 & SeslTokenColorPrimitives.basic_token_gray_white));
        }
        throw new IllegalStateException("Size is unspecified");
    }

    /* JADX INFO: renamed from: c */
    public static final float m14538c(long j11) {
        if (j11 != 9205357640488583168L) {
            return Math.min(Float.intBitsToFloat((int) ((j11 >> 32) & 2147483647L)), Float.intBitsToFloat((int) (j11 & 2147483647L)));
        }
        throw new IllegalStateException("Size is unspecified");
    }

    /* JADX INFO: renamed from: d */
    public static final float m14539d(long j11) {
        if (j11 != 9205357640488583168L) {
            return Float.intBitsToFloat((int) (j11 >> 32));
        }
        throw new IllegalStateException("Size is unspecified");
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m14540e(long j11) {
        if (j11 == 9205357640488583168L) {
            throw new IllegalStateException("Size is unspecified");
        }
        long j12 = j11 & (~((((-9223372034707292160L) & j11) >>> 31) * ((long) (-1))));
        return ((j12 & SeslTokenColorPrimitives.basic_token_gray_white) & (j12 >>> 32)) == 0;
    }

    /* JADX INFO: renamed from: f */
    public static String m14541f(long j11) {
        if (j11 == 9205357640488583168L) {
            return "Size.Unspecified";
        }
        return "Size(" + AbstractC11228od.m20517a(m14539d(j11)) + ArcCommonLog.TAG_COMMA + AbstractC11228od.m20517a(m14537b(j11)) + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C6521f) {
            return this.f28610a == ((C6521f) obj).f28610a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f28610a);
    }

    public final String toString() {
        return m14541f(this.f28610a);
    }
}
