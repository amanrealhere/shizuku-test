package p191hb;

import android.graphics.RectF;
import la.C6666d;
import p234j5.C6099a;
import p522w9.AbstractC11042eg;

/* JADX INFO: renamed from: hb.h */
/* JADX INFO: loaded from: classes.dex */
public final class C5376h extends AbstractC11042eg {

    /* JADX INFO: renamed from: a */
    public final int f24920a;

    public C5376h(int i11) {
        this.f24920a = i11;
    }

    @Override // p522w9.AbstractC11042eg
    /* JADX INFO: renamed from: a */
    public final float mo7268a(Object obj) {
        float[] fArr = ((C5377i) obj).f24948s2;
        if (fArr != null) {
            return fArr[this.f24920a];
        }
        return 0.0f;
    }

    @Override // p522w9.AbstractC11042eg
    /* JADX INFO: renamed from: b */
    public final void mo7269b(Object obj, float f11) {
        float fMo12868a;
        C5377i c5377i = (C5377i) obj;
        float[] fArr = c5377i.f24948s2;
        if (fArr != null) {
            int i11 = this.f24920a;
            if (fArr[i11] != f11) {
                fArr[i11] = f11;
                C6099a c6099a = c5377i.f24950u2;
                if (c6099a != null) {
                    C5383o c5383o = c5377i.f24938j2;
                    if (fArr != null) {
                        fMo12868a = (((fArr[3] + fArr[2]) - fArr[1]) - fArr[0]) / 2.0f;
                    } else {
                        RectF rectFM12876d = c5377i.m12876d();
                        C5381m c5381m = c5377i.f24931b.f24903a;
                        c5383o.getClass();
                        fMo12868a = (((c5377i.f24931b.f24903a.f24971h.mo12868a(rectFM12876d) + c5381m.f24968e.mo12868a(rectFM12876d)) - c5377i.f24931b.f24903a.f24970g.mo12868a(rectFM12876d)) - c5377i.f24931b.f24903a.f24969f.mo12868a(rectFM12876d)) / 2.0f;
                    }
                    C6666d c6666d = (C6666d) c6099a.f27184b;
                    int i12 = (int) (fMo12868a * 0.11f);
                    if (c6666d.f29082r2 != i12) {
                        c6666d.f29082r2 = i12;
                        c6666d.m14757i();
                        c6666d.invalidate();
                    }
                }
                c5377i.invalidateSelf();
            }
        }
    }
}
