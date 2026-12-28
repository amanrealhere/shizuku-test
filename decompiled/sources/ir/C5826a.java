package ir;

import android.graphics.PointF;
import com.samsung.android.app.smartcapture.aiassist.model.ScreenBoundaryInfo;
import com.samsung.android.app.smartcapture.aiassist.p061vi.OverlayConfigs;
import com.samsung.android.app.smartcapture.aiassist.util.CommonUtil;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: ir.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5826a {

    /* JADX INFO: renamed from: a */
    public final PointF f26341a;

    /* JADX INFO: renamed from: b */
    public final PointF f26342b;

    /* JADX INFO: renamed from: c */
    public final PointF f26343c;

    /* JADX INFO: renamed from: d */
    public final PointF f26344d;

    public C5826a(PointF leftTop, PointF rightTop, PointF leftBottom, PointF rightBottom) {
        AbstractC6405j.m14278f(leftTop, "leftTop");
        AbstractC6405j.m14278f(rightTop, "rightTop");
        AbstractC6405j.m14278f(leftBottom, "leftBottom");
        AbstractC6405j.m14278f(rightBottom, "rightBottom");
        this.f26341a = leftTop;
        this.f26342b = rightTop;
        this.f26343c = leftBottom;
        this.f26344d = rightBottom;
    }

    /* JADX INFO: renamed from: a */
    public final void m13397a(ScreenBoundaryInfo screenBoundaryInfo) {
        AbstractC6405j.m14278f(screenBoundaryInfo, "screenBoundaryInfo");
        CommonUtil commonUtil = CommonUtil.f12429a;
        float fM5975e = screenBoundaryInfo.m5975e();
        OverlayConfigs overlayConfigs = OverlayConfigs.f12500a;
        overlayConfigs.getClass();
        float f11 = fM5975e + OverlayConfigs.f12508i;
        PointF pointF = this.f26341a;
        float f12 = pointF.x;
        commonUtil.getClass();
        if (f11 < f12) {
            f11 = f12;
        }
        pointF.x = f11;
        overlayConfigs.getClass();
        float f13 = OverlayConfigs.f12508i;
        float f14 = pointF.y;
        commonUtil.getClass();
        if (f13 < f14) {
            f13 = f14;
        }
        pointF.y = f13;
        float fM5976f = screenBoundaryInfo.m5976f();
        overlayConfigs.getClass();
        float f15 = fM5976f - OverlayConfigs.f12508i;
        PointF pointF2 = this.f26342b;
        float f16 = pointF2.x;
        commonUtil.getClass();
        if (f15 > f16) {
            f15 = f16;
        }
        pointF2.x = f15;
        overlayConfigs.getClass();
        float f17 = OverlayConfigs.f12508i;
        float f18 = pointF2.y;
        commonUtil.getClass();
        if (f17 < f18) {
            f17 = f18;
        }
        pointF2.y = f17;
        float fM5975e2 = screenBoundaryInfo.m5975e();
        overlayConfigs.getClass();
        float f19 = fM5975e2 + OverlayConfigs.f12508i;
        PointF pointF3 = this.f26343c;
        float f21 = pointF3.x;
        commonUtil.getClass();
        if (f19 < f21) {
            f19 = f21;
        }
        pointF3.x = f19;
        float fM5971a = screenBoundaryInfo.m5971a();
        overlayConfigs.getClass();
        float f22 = fM5971a - OverlayConfigs.f12508i;
        float f23 = pointF3.y;
        commonUtil.getClass();
        if (f22 > f23) {
            f22 = f23;
        }
        pointF3.y = f22;
        float fM5976f2 = screenBoundaryInfo.m5976f();
        overlayConfigs.getClass();
        float f24 = fM5976f2 - OverlayConfigs.f12508i;
        PointF pointF4 = this.f26344d;
        float f25 = pointF4.x;
        commonUtil.getClass();
        if (f24 > f25) {
            f24 = f25;
        }
        pointF4.x = f24;
        float fM5971a2 = screenBoundaryInfo.m5971a();
        overlayConfigs.getClass();
        float f26 = fM5971a2 - OverlayConfigs.f12508i;
        float f27 = pointF4.y;
        commonUtil.getClass();
        if (f26 > f27) {
            f26 = f27;
        }
        pointF4.y = f26;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5826a)) {
            return false;
        }
        C5826a c5826a = (C5826a) obj;
        return AbstractC6405j.m14274b(this.f26341a, c5826a.f26341a) && AbstractC6405j.m14274b(this.f26342b, c5826a.f26342b) && AbstractC6405j.m14274b(this.f26343c, c5826a.f26343c) && AbstractC6405j.m14274b(this.f26344d, c5826a.f26344d);
    }

    public final int hashCode() {
        return this.f26344d.hashCode() + ((this.f26343c.hashCode() + ((this.f26342b.hashCode() + (this.f26341a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "PolygonPoints(leftTop=" + this.f26341a + ", rightTop=" + this.f26342b + ", leftBottom=" + this.f26343c + ", rightBottom=" + this.f26344d + ")";
    }
}
