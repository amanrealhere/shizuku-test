package com.samsung.android.app.smartcapture.smartselect.view;

import android.content.Context;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.widget.FrameLayout;
import com.samsung.android.app.smartcapture.baseutil.device.DexUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.magnifier.MagnifierViewController;
import com.samsung.android.app.smartcapture.smartselect.SmartClipMainService;
import com.samsung.android.app.smartcapture.smartselect.env.SmartSelectEnv;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class CropView extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public final Context f16144a;

    /* JADX INFO: renamed from: b */
    public final SmartSelectEnv f16145b;

    /* JADX INFO: renamed from: c */
    public MagnifierViewController f16146c;

    public CropView(Context context, SmartSelectEnv smartSelectEnv) {
        super(context);
        this.f16146c = null;
        this.f16144a = context;
        if (((SmartClipMainService) smartSelectEnv).f15726n2 > 0) {
            StringBuilder sb2 = new StringBuilder("Env DisplayId: ");
            SmartClipMainService smartClipMainService = (SmartClipMainService) smartSelectEnv;
            sb2.append(smartClipMainService.f15726n2);
            Log.m6504d("CropView", sb2.toString());
            if (DexUtils.m6352a(context, smartClipMainService.f15726n2) != null) {
                this.f16144a = context;
            }
        }
        this.f16145b = smartSelectEnv;
    }

    /* JADX INFO: renamed from: a */
    public static ArrayList m7754a(Rect rect) {
        Log.m6501a("CropView", "convertCropAreaToPointList()");
        Path path = new Path();
        path.addRect(new RectF(rect.left, rect.top, rect.right, rect.bottom), Path.Direction.CW);
        ArrayList arrayList = new ArrayList();
        PathMeasure pathMeasure = new PathMeasure(path, false);
        float length = pathMeasure.getLength();
        float[] fArr = new float[2];
        for (float f11 = 0.0f; f11 < length; f11 += 4.0f) {
            pathMeasure.getPosTan(f11, fArr, null);
            Point point = new Point();
            point.set((int) fArr[0], (int) fArr[1]);
            arrayList.add(point);
        }
        return arrayList;
    }

    public SmartSelectEnv getSmartSelectEnv() {
        return this.f16145b;
    }
}
