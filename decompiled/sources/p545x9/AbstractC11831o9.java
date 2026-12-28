package p545x9;

import android.graphics.Canvas;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: x9.o9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11831o9 {
    /* JADX INFO: renamed from: a */
    public static int m21149a(Canvas canvas, int i11, int i12, int i13, int i14) {
        Class cls = Integer.TYPE;
        Method methodM21105d = AbstractC11804m6.m21105d(Canvas.class, "saveUnclippedLayer", cls, cls, cls, cls);
        if (methodM21105d == null) {
            return -1;
        }
        Object objM21109h = AbstractC11804m6.m21109h(canvas, methodM21105d, Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14));
        if (objM21109h instanceof Integer) {
            return ((Integer) objM21109h).intValue();
        }
        return -1;
    }
}
