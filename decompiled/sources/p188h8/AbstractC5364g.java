package p188h8;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import az.C0948c;
import java.io.Closeable;
import p498v7.AbstractC10693d;
import p498v7.EnumC10687a;

/* JADX INFO: renamed from: h8.g */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5364g {

    /* JADX INFO: renamed from: a */
    public static final C0948c f24836a = new C0948c(3);

    /* JADX INFO: renamed from: b */
    public static final C0948c f24837b = new C0948c(4);

    /* JADX INFO: renamed from: c */
    public static final C0948c f24838c = new C0948c(5);

    /* JADX INFO: renamed from: d */
    public static final C0948c f24839d = new C0948c(6);

    /* JADX INFO: renamed from: e */
    public static final float f24840e = (float) (Math.sqrt(2.0d) / 2.0d);

    /* JADX INFO: renamed from: a */
    public static void m12854a(float f11, float f12, float f13, Path path) {
        EnumC10687a enumC10687a = AbstractC10693d.f42680a;
        PathMeasure pathMeasure = (PathMeasure) f24836a.get();
        Path path2 = (Path) f24837b.get();
        Path path3 = (Path) f24838c.get();
        pathMeasure.setPath(path, false);
        float length = pathMeasure.getLength();
        if (!(f11 == 1.0f && f12 == 0.0f) && length >= 1.0f && Math.abs((f12 - f11) - 1.0f) >= 0.01d) {
            float f14 = f11 * length;
            float f15 = f12 * length;
            float f16 = f13 * length;
            float fMin = Math.min(f14, f15) + f16;
            float fMax = Math.max(f14, f15) + f16;
            if (fMin >= length && fMax >= length) {
                fMin = AbstractC5363f.m12850c(fMin, length);
                fMax = AbstractC5363f.m12850c(fMax, length);
            }
            if (fMin < 0.0f) {
                fMin = AbstractC5363f.m12850c(fMin, length);
            }
            if (fMax < 0.0f) {
                fMax = AbstractC5363f.m12850c(fMax, length);
            }
            if (fMin == fMax) {
                path.reset();
                return;
            }
            if (fMin >= fMax) {
                fMin -= length;
            }
            path2.reset();
            pathMeasure.getSegment(fMin, fMax, path2, true);
            if (fMax > length) {
                path3.reset();
                pathMeasure.getSegment(0.0f, fMax % length, path3, true);
                path2.addPath(path3);
            } else if (fMin < 0.0f) {
                path3.reset();
                pathMeasure.getSegment(fMin + length, length, path3, true);
                path2.addPath(path3);
            }
            path.set(path2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m12855b(Closeable closeable) {
        try {
            closeable.close();
        } catch (RuntimeException e2) {
            throw e2;
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    public static float m12856c() {
        return Resources.getSystem().getDisplayMetrics().density;
    }

    /* JADX INFO: renamed from: d */
    public static float m12857d(Matrix matrix) {
        float[] fArr = (float[]) f24839d.get();
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        float f11 = f24840e;
        fArr[2] = f11;
        fArr[3] = f11;
        matrix.mapPoints(fArr);
        return (float) Math.hypot(fArr[2] - fArr[0], fArr[3] - fArr[1]);
    }

    /* JADX INFO: renamed from: e */
    public static void m12858e(Canvas canvas, RectF rectF, Paint paint) {
        EnumC10687a enumC10687a = AbstractC10693d.f42680a;
        canvas.saveLayer(rectF, paint);
    }
}
