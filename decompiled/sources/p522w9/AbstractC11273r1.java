package p522w9;

import android.graphics.PointF;
import java.util.ArrayList;

/* JADX INFO: renamed from: w9.r1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11273r1 {
    /* JADX INFO: renamed from: a */
    public static boolean m20544a(ArrayList arrayList, PointF pointF) {
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            PointF pointF2 = (PointF) arrayList.get(i11);
            if (pointF2.x == pointF.x && pointF2.y == pointF.y) {
                return true;
            }
        }
        return false;
    }
}
