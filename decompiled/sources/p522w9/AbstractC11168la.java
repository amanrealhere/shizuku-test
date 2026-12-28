package p522w9;

import android.graphics.PointF;

/* JADX INFO: renamed from: w9.la */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11168la {
    /* JADX INFO: renamed from: a */
    public static float m20464a(float f11, float f12, float f13, float f14) {
        double d11;
        double degrees = Math.toDegrees(Math.atan2(f11, f12));
        double degrees2 = Math.toDegrees(Math.atan2(f13, f14));
        if (degrees2 * degrees < 0.0d) {
            d11 = degrees2 - degrees;
            if (d11 <= -180.0d) {
                d11 += 360.0d;
            }
            if (d11 > 180.0d) {
                d11 -= 360.0d;
            }
        } else {
            d11 = degrees2 - degrees;
        }
        return (float) d11;
    }

    /* JADX INFO: renamed from: b */
    public static float m20465b(PointF pointF, PointF pointF2, PointF pointF3) {
        float f11 = pointF.y;
        float f12 = pointF2.y;
        float f13 = (f11 - f12) * pointF3.x;
        float f14 = pointF2.x;
        float f15 = pointF.x;
        return (float) Math.abs(((double) (((f12 * f15) - (f11 * f14)) + (((f14 - f15) * pointF3.y) + f13))) / Math.sqrt(Math.pow(pointF2.y - pointF.y, 2.0d) + Math.pow(f14 - f15, 2.0d)));
    }

    /* JADX INFO: renamed from: c */
    public static float m20466c(PointF pointF, PointF pointF2, boolean z9) {
        float f11 = pointF.x - pointF2.x;
        float f12 = pointF.y - pointF2.y;
        float f13 = (f12 * f12) + (f11 * f11);
        return z9 ? f13 : (float) Math.sqrt(f13);
    }

    /* JADX INFO: renamed from: d */
    public static float m20467d(PointF pointF, PointF pointF2) {
        float degrees = (float) Math.toDegrees(Math.atan2(pointF2.y - pointF.y, pointF2.x - pointF.x));
        return degrees < 0.0f ? degrees + 360.0f : degrees;
    }

    /* JADX INFO: renamed from: e */
    public static float m20468e(PointF pointF, PointF pointF2, PointF pointF3) {
        if (pointF == null || pointF2 == null || pointF3 == null) {
            return 0.0f;
        }
        float f11 = pointF2.x;
        float f12 = f11 - pointF3.x;
        float f13 = pointF2.y;
        return m20464a(f12, f13 - pointF3.y, f11 - pointF.x, f13 - pointF.y);
    }
}
