package p048c8;

import android.graphics.PointF;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: c8.q */
/* JADX INFO: loaded from: classes.dex */
public final class C1593q {

    /* JADX INFO: renamed from: a */
    public final ArrayList f6501a;

    /* JADX INFO: renamed from: b */
    public PointF f6502b;

    /* JADX INFO: renamed from: c */
    public boolean f6503c;

    public C1593q(PointF pointF, boolean z9, List list) {
        this.f6502b = pointF;
        this.f6503c = z9;
        this.f6501a = new ArrayList(list);
    }

    /* JADX INFO: renamed from: a */
    public final void m3451a(float f11, float f12) {
        if (this.f6502b == null) {
            this.f6502b = new PointF();
        }
        this.f6502b.set(f11, f12);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ShapeData{numCurves=");
        sb2.append(this.f6501a.size());
        sb2.append("closed=");
        return AbstractC2834b.m8497n(sb2, this.f6503c, '}');
    }

    public C1593q() {
        this.f6501a = new ArrayList();
    }
}
