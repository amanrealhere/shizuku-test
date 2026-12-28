package p299m1;

import android.graphics.Path;
import android.graphics.RectF;
import androidx.fragment.app.C0436e0;
import kotlin.jvm.internal.AbstractC6405j;
import p274l1.AbstractC6516a;
import p274l1.C6519d;
import p274l1.C6520e;

/* JADX INFO: renamed from: m1.c0 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC7042c0 {
    /* JADX INFO: renamed from: a */
    static void m15259a(InterfaceC7042c0 interfaceC7042c0, C6519d c6519d) {
        Path.Direction direction;
        EnumC7040b0 enumC7040b0 = EnumC7040b0.CounterClockwise;
        C7051h c7051h = (C7051h) interfaceC7042c0;
        float f11 = c6519d.f28598a;
        float f12 = c6519d.f28601d;
        float f13 = c6519d.f28600c;
        float f14 = c6519d.f28599b;
        if (Float.isNaN(f11) || Float.isNaN(f14) || Float.isNaN(f13) || Float.isNaN(f12)) {
            throw new IllegalStateException("Invalid rectangle, make sure no value is NaN");
        }
        if (c7051h.f30181b == null) {
            c7051h.f30181b = new RectF();
        }
        RectF rectF = c7051h.f30181b;
        AbstractC6405j.m14275c(rectF);
        rectF.set(f11, f14, f13, f12);
        Path path = c7051h.f30180a;
        RectF rectF2 = c7051h.f30181b;
        AbstractC6405j.m14275c(rectF2);
        int i11 = AbstractC7053i.f30183a[enumC7040b0.ordinal()];
        if (i11 == 1) {
            direction = Path.Direction.CCW;
        } else {
            if (i11 != 2) {
                throw new C0436e0(7);
            }
            direction = Path.Direction.CW;
        }
        path.addRect(rectF2, direction);
    }

    /* JADX INFO: renamed from: b */
    static void m15260b(InterfaceC7042c0 interfaceC7042c0, C6520e c6520e) {
        Path.Direction direction;
        EnumC7040b0 enumC7040b0 = EnumC7040b0.CounterClockwise;
        C7051h c7051h = (C7051h) interfaceC7042c0;
        if (c7051h.f30181b == null) {
            c7051h.f30181b = new RectF();
        }
        RectF rectF = c7051h.f30181b;
        AbstractC6405j.m14275c(rectF);
        float f11 = c6520e.f28602a;
        long j11 = c6520e.f28609h;
        long j12 = c6520e.f28608g;
        long j13 = c6520e.f28607f;
        long j14 = c6520e.f28606e;
        rectF.set(f11, c6520e.f28603b, c6520e.f28604c, c6520e.f28605d);
        if (c7051h.f30182c == null) {
            c7051h.f30182c = new float[8];
        }
        float[] fArr = c7051h.f30182c;
        AbstractC6405j.m14275c(fArr);
        fArr[0] = AbstractC6516a.m14514b(j14);
        fArr[1] = AbstractC6516a.m14515c(j14);
        fArr[2] = AbstractC6516a.m14514b(j13);
        fArr[3] = AbstractC6516a.m14515c(j13);
        fArr[4] = AbstractC6516a.m14514b(j12);
        fArr[5] = AbstractC6516a.m14515c(j12);
        fArr[6] = AbstractC6516a.m14514b(j11);
        fArr[7] = AbstractC6516a.m14515c(j11);
        Path path = c7051h.f30180a;
        RectF rectF2 = c7051h.f30181b;
        AbstractC6405j.m14275c(rectF2);
        float[] fArr2 = c7051h.f30182c;
        AbstractC6405j.m14275c(fArr2);
        int i11 = AbstractC7053i.f30183a[enumC7040b0.ordinal()];
        if (i11 == 1) {
            direction = Path.Direction.CCW;
        } else {
            if (i11 != 2) {
                throw new C0436e0(7);
            }
            direction = Path.Direction.CW;
        }
        path.addRoundRect(rectF2, fArr2, direction);
    }
}
