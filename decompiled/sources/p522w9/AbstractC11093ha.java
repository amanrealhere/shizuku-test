package p522w9;

import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import p042c2.AbstractC1426f;
import p042c2.C1471u;
import p207i1.C5597e;
import p274l1.C6518c;

/* JADX INFO: renamed from: w9.ha */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11093ha {
    /* JADX INFO: renamed from: a */
    public static final boolean m20397a(C5597e c5597e, long j11) {
        if (!c5597e.f22174a.f22173Y) {
            return false;
        }
        C1471u c1471u = (C1471u) AbstractC1426f.m3137v(c5597e).f5763p2.f386c;
        if (!c1471u.f5944A2.f22173Y) {
            return false;
        }
        long j12 = c1471u.f106c;
        int i11 = (int) (j12 >> 32);
        int i12 = (int) (j12 & SeslTokenColorPrimitives.basic_token_gray_white);
        long jM3219K0 = c1471u.m3219K0(0L);
        float fM14522d = C6518c.m14522d(jM3219K0);
        float fM14523e = C6518c.m14523e(jM3219K0);
        float f11 = i11 + fM14522d;
        float f12 = i12 + fM14523e;
        float fM14522d2 = C6518c.m14522d(j11);
        if (fM14522d > fM14522d2 || fM14522d2 > f11) {
            return false;
        }
        float fM14523e2 = C6518c.m14523e(j11);
        return fM14523e <= fM14523e2 && fM14523e2 <= f12;
    }
}
