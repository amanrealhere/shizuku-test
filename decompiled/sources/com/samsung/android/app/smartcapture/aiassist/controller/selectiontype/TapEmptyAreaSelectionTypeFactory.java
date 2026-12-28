package com.samsung.android.app.smartcapture.aiassist.controller.selectiontype;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import aq.C0731e;
import com.samsung.android.app.smartcapture.aiassist.SelectionInfoData;
import com.samsung.android.app.smartcapture.aiassist.model.ScreenBoundaryInfo;
import com.samsung.android.app.smartcapture.aiassist.model.datacollector.DataCollector;
import com.samsung.android.app.smartcapture.aiassist.p061vi.util.DimensionUtilsKt;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/selectiontype/TapEmptyAreaSelectionTypeFactory;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/selectiontype/BaseSelectionTypeFactory;", "<init>", "()V", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class TapEmptyAreaSelectionTypeFactory extends BaseSelectionTypeFactory {

    /* JADX INFO: renamed from: o */
    public static final float f11756o;

    /* JADX INFO: renamed from: p */
    public static final float f11757p;

    @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/selectiontype/TapEmptyAreaSelectionTypeFactory$Companion;", "", "<init>", "()V", "TAP_BASE_WIDTH", "", "TAP_BASE_HEIGHT", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
        f11756o = DimensionUtilsKt.m6136a(100.0f);
        f11757p = DimensionUtilsKt.m6136a(120.0f);
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.selectiontype.BaseSelectionTypeFactory
    /* JADX INFO: renamed from: f */
    public final SelectionInfoData mo5916f(MotionEvent event, C0731e c0731e) {
        AbstractC6405j.m14278f(event, "event");
        RectF rectF = new RectF(event.getX() - DimensionUtilsKt.m6136a(50.0f), event.getY() - DimensionUtilsKt.m6136a(60.0f), DimensionUtilsKt.m6136a(50.0f) + event.getX(), DimensionUtilsKt.m6136a(60.0f) + event.getY());
        this.f11746i = rectF;
        ScreenBoundaryInfo screenBoundaryInfoM5915e = m5915e();
        float f11 = rectF.left;
        float fM5975e = screenBoundaryInfoM5915e.m5975e();
        float f12 = f11756o;
        if (f11 < fM5975e) {
            rectF.right = screenBoundaryInfoM5915e.m5975e() + f12;
            rectF.left = screenBoundaryInfoM5915e.m5975e();
        }
        if (rectF.right > screenBoundaryInfoM5915e.m5976f()) {
            rectF.left = screenBoundaryInfoM5915e.m5976f() - f12;
            rectF.right = screenBoundaryInfoM5915e.m5976f();
        }
        float f13 = rectF.top;
        float f14 = f11757p;
        if (f13 < 0.0f) {
            rectF.bottom = f14;
            rectF.top = 0.0f;
        }
        if (rectF.bottom >= screenBoundaryInfoM5915e.m5971a()) {
            rectF.top = screenBoundaryInfoM5915e.m5971a() - f14;
            rectF.bottom = screenBoundaryInfoM5915e.m5971a();
        }
        this.f11748k = rectF;
        DataCollector dataCollectorM5913c = m5913c();
        RectF rectF2 = this.f11748k;
        Rect rect = new Rect();
        rectF2.roundOut(rect);
        ArrayList arrayListM5991c = dataCollectorM5913c.m5991c(rect);
        ArrayList arrayList = new ArrayList();
        AbstractC7332o.m15757s0(arrayListM5991c, arrayList);
        this.f11747j = arrayList;
        return new SelectionInfoData(this.f11746i, arrayList, this.f11748k, this.f11749l, null, null, 192);
    }
}
