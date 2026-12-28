package p522w9;

import android.graphics.PointF;
import android.graphics.RectF;
import java.util.ArrayList;

/* JADX INFO: renamed from: w9.ma */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11187ma {
    /* JADX INFO: renamed from: a */
    public static RectF m20485a(ArrayList arrayList) {
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        if (size < 1) {
            return null;
        }
        PointF pointF = (PointF) arrayList.get(0);
        float f11 = pointF.x;
        float f12 = pointF.y;
        RectF rectF = new RectF(f11, f12, f11, f12);
        for (int i11 = 1; i11 < size; i11++) {
            PointF pointF2 = (PointF) arrayList.get(i11);
            float f13 = pointF2.x;
            if (f13 < rectF.left) {
                rectF.left = f13;
            }
            if (f13 > rectF.right) {
                rectF.right = f13;
            }
            float f14 = pointF2.y;
            if (f14 < rectF.top) {
                rectF.top = f14;
            }
            if (f14 > rectF.bottom) {
                rectF.bottom = f14;
            }
        }
        return rectF;
    }
}
