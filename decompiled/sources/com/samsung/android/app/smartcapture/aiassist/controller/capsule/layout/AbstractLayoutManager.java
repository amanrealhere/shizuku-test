package com.samsung.android.app.smartcapture.aiassist.controller.capsule.layout;

import android.content.Context;
import android.graphics.RectF;
import com.samsung.android.app.smartcapture.aiassist.model.ScreenBoundaryInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/layout/AbstractLayoutManager;", "", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public abstract class AbstractLayoutManager {
    /* JADX INFO: renamed from: a */
    public static int m5772a(int i11, RectF boundaryRect, Context context, int i12) {
        AbstractC6405j.m14278f(boundaryRect, "boundaryRect");
        AbstractC6405j.m14278f(context, "context");
        float f11 = (boundaryRect.left + boundaryRect.right) / 2;
        ScreenBoundaryInfo screenBoundaryInfoM5981a = ScreenBoundaryInfo.Companion.m5981a(ScreenBoundaryInfo.f11993o, context);
        float f12 = i11 / 2;
        int i13 = (int) (f11 - f12);
        int i14 = (int) (f11 + f12);
        int iM5975e = (int) screenBoundaryInfoM5981a.m5975e();
        if (iM5975e < i12) {
            iM5975e = i12;
        }
        int iM5976f = (int) screenBoundaryInfoM5981a.m5976f();
        int i15 = screenBoundaryInfoM5981a.m5977g().x - i12;
        if (iM5976f > i15) {
            iM5976f = i15;
        }
        if (i13 <= iM5975e) {
            i14 = iM5975e + i11;
            i13 = iM5975e;
        } else if (i14 >= iM5976f) {
            i13 = iM5976f - i11;
            i14 = iM5976f;
        }
        return screenBoundaryInfoM5981a.m5974d() == 0 ? i13 : screenBoundaryInfoM5981a.m5977g().x - i14;
    }
}
