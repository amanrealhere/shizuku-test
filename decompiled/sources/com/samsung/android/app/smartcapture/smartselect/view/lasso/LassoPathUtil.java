package com.samsung.android.app.smartcapture.smartselect.view.lasso;

import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public abstract class LassoPathUtil {
    /* JADX INFO: renamed from: a */
    public static Rect m7814a(boolean z9, Path path, Path path2) {
        int i11;
        int i12;
        int i13;
        RectF rectF = new RectF();
        new RectF();
        int i14 = LassoConstants.f16366b + LassoConstants.f16365a;
        int i15 = 0;
        if (z9) {
            path.computeBounds(rectF, false);
            Log.d("LassoPathUtil", "getBoundsOfPath() : boundsOfPath = " + rectF);
            i15 = (int) rectF.right;
            i11 = (int) rectF.left;
            i12 = (int) rectF.bottom;
            i13 = (int) rectF.top;
        } else {
            i11 = 0;
            i12 = 0;
            i13 = 0;
        }
        Log.d("LassoPathUtil", "getBoundsOfPath() : maxCoordX = " + i15 + ", minCoordX = " + i11);
        Log.d("LassoPathUtil", "getBoundsOfPath() : maxCoordY = " + i12 + ", minCoordY = " + i13);
        return new Rect(i11 - i14, i13 - i14, i15 + i14, i12 + i14);
    }
}
