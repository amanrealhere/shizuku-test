package com.samsung.android.app.smartcapture.aiassist.model.selectionrect;

import android.graphics.RectF;
import com.samsung.android.app.smartcapture.aiassist.model.ScreenBoundaryInfo;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/model/selectionrect/CropBoundaryRectData;", "", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class CropBoundaryRectData {

    /* JADX INFO: renamed from: a */
    public RectF f12082a;

    /* JADX INFO: renamed from: b */
    public final RectF f12083b;

    public CropBoundaryRectData() {
        Logger.f13199a.getClass();
        Logger.Companion.m6513b("CropBoundaryRectData");
        this.f12082a = new RectF();
        this.f12083b = new RectF();
    }

    /* JADX INFO: renamed from: a */
    public final void m5995a(RectF validRect, RectF drawingRect, ScreenBoundaryInfo screenBoundaryInfo) {
        AbstractC6405j.m14278f(validRect, "validRect");
        AbstractC6405j.m14278f(drawingRect, "drawingRect");
        AbstractC6405j.m14278f(screenBoundaryInfo, "screenBoundaryInfo");
        this.f12082a.set(validRect);
        RectF rectF = this.f12083b;
        rectF.set(drawingRect);
        RectF rectF2 = new RectF(screenBoundaryInfo.m5975e(), screenBoundaryInfo.m5980j(), screenBoundaryInfo.m5976f(), screenBoundaryInfo.m5971a());
        if (rectF2.contains(rectF)) {
            return;
        }
        rectF.intersect(rectF2);
    }
}
