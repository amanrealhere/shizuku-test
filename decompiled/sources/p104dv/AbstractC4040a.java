package p104dv;

import com.google.protobuf.EnumC1814f0;

/* JADX INFO: renamed from: dv.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4040a {
    /* JADX INFO: renamed from: a */
    public static int m11464a(double d11) {
        if (Double.isNaN(d11)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        if (d11 > 2.147483647E9d) {
            return EnumC1814f0.EDITION_MAX_VALUE;
        }
        if (d11 < -2.147483648E9d) {
            return Integer.MIN_VALUE;
        }
        return (int) Math.round(d11);
    }

    /* JADX INFO: renamed from: b */
    public static int m11465b(float f11) {
        if (Float.isNaN(f11)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        return Math.round(f11);
    }

    /* JADX INFO: renamed from: c */
    public static long m11466c(double d11) {
        if (Double.isNaN(d11)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        return Math.round(d11);
    }

    /* JADX INFO: renamed from: d */
    public static int m11467d(int i11) {
        return (int) (((long) Integer.rotateLeft((int) (((long) i11) * (-862048943)), 15)) * 461845907);
    }
}
