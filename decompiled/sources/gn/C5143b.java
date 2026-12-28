package gn;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.util.Log;
import java.util.ArrayList;
import p522w9.AbstractC11168la;

/* JADX INFO: renamed from: gn.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5143b {

    /* JADX INFO: renamed from: a */
    public PointF f24088a = null;

    /* JADX INFO: renamed from: b */
    public float f24089b = -1.0f;

    /* JADX INFO: renamed from: c */
    public float f24090c = -1.0f;

    /* JADX INFO: renamed from: d */
    public float f24091d = 0.0f;

    /* JADX INFO: renamed from: e */
    public float f24092e = 0.0f;

    /* JADX INFO: renamed from: f */
    public float f24093f = 0.0f;

    /* JADX WARN: Code duplicated, block: B:21:0x00b9 A[PHI: r3 r5
      0x00b9: PHI (r3v3 int) = (r3v2 int), (r3v9 int) binds: [B:15:0x0095, B:20:0x00b7] A[DONT_GENERATE, DONT_INLINE]
      0x00b9: PHI (r5v1 float) = (r5v0 float), (r5v7 float) binds: [B:15:0x0095, B:20:0x00b7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: a */
    public final void m12607a(float f11, float f12, PointF pointF, float f13, ArrayList arrayList) {
        int size;
        float fM20468e;
        ArrayList arrayList2;
        float fAbs;
        int size2;
        float f14 = 0.0f;
        if (f11 <= 0.0f || f12 <= 0.0f || (size = arrayList.size()) < 2) {
            return;
        }
        this.f24089b = f11;
        this.f24090c = f12;
        this.f24088a = new PointF(pointF.x, pointF.y);
        this.f24091d = f13;
        int size3 = arrayList.size();
        int i11 = 0;
        if (size3 < 5) {
            fM20468e = 0.0f;
        } else {
            PointF pointF2 = (PointF) arrayList.get(0);
            PointF pointF3 = (PointF) arrayList.get(size3 / 4);
            PointF pointF4 = (PointF) arrayList.get(size3 / 2);
            PointF pointF5 = (PointF) arrayList.get((size3 * 3) / 4);
            fM20468e = AbstractC11168la.m20468e(pointF5, this.f24088a, (PointF) arrayList.get(size3 - 1)) + AbstractC11168la.m20468e(pointF4, this.f24088a, pointF5) + AbstractC11168la.m20468e(pointF3, this.f24088a, pointF4) + AbstractC11168la.m20468e(pointF2, this.f24088a, pointF3) + 0.0f;
        }
        this.f24093f = Math.abs(fM20468e / 360.0f);
        float f15 = this.f24091d;
        PointF pointF6 = this.f24088a;
        float f16 = this.f24089b;
        float f17 = this.f24090c;
        int size4 = arrayList.size();
        if (size4 == 0) {
            arrayList2 = null;
        } else {
            int i12 = size4 * 2;
            float[] fArr = new float[i12];
            int i13 = 0;
            int i14 = 0;
            while (i13 < size4) {
                fArr[i14] = ((PointF) arrayList.get(i13)).x;
                fArr[i14 + 1] = ((PointF) arrayList.get(i13)).y;
                i14 += 2;
                i13++;
                i11 = 0;
                f14 = 0.0f;
            }
            float[] fArr2 = new float[i12];
            Matrix matrix = new Matrix();
            matrix.setRotate(f15, pointF6.x, pointF6.y);
            matrix.mapPoints(fArr2, fArr);
            arrayList2 = new ArrayList();
            if (i12 == 0) {
                arrayList2 = null;
            } else {
                for (int i15 = 0; i15 < i12 - 1; i15 += 2) {
                    arrayList2.add(new PointF(fArr2[i15], fArr2[i15 + 1]));
                }
            }
        }
        ArrayList arrayList3 = arrayList2;
        if (arrayList3 == null || (size2 = arrayList3.size()) == 0) {
            fAbs = Float.MAX_VALUE;
        } else {
            fAbs = f14;
            while (i11 < size2) {
                PointF pointF7 = (PointF) arrayList3.get(i11);
                float f18 = pointF7.x - pointF6.x;
                float f19 = f17 * f17 * f18 * f18;
                float f21 = f16 * f16;
                float f22 = pointF7.y - pointF6.y;
                float f23 = f22 * f21 * f22;
                float f24 = f21 * f17 * f17;
                fAbs += Math.abs(((f19 + f23) - f24) / f24);
                i11++;
            }
        }
        this.f24092e = fAbs / size;
        if (fM20468e < f14) {
            Log.i("EllipseInfo", "Ellipse Error: " + this.f24092e + ", Completness: " + this.f24093f + ", Range(Anti-clockwise): " + (-fM20468e));
            return;
        }
        Log.i("EllipseInfo", "Ellipse[RANSAC] Error: " + this.f24092e + ", Completness: " + this.f24093f + ", Range(Clockwise): " + fM20468e);
    }
}
