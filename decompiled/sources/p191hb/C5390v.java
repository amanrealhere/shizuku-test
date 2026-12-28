package p191hb;

import android.graphics.Matrix;
import android.graphics.Path;
import java.util.ArrayList;

/* JADX INFO: renamed from: hb.v */
/* JADX INFO: loaded from: classes.dex */
public final class C5390v {

    /* JADX INFO: renamed from: a */
    public float f25002a;

    /* JADX INFO: renamed from: b */
    public float f25003b;

    /* JADX INFO: renamed from: c */
    public float f25004c;

    /* JADX INFO: renamed from: d */
    public float f25005d;

    /* JADX INFO: renamed from: e */
    public float f25006e;

    /* JADX INFO: renamed from: f */
    public Object f25007f = new ArrayList();

    /* JADX INFO: renamed from: g */
    public Object f25008g = new ArrayList();

    public C5390v() {
        m12910d(0.0f, 270.0f, 0.0f);
    }

    /* JADX INFO: renamed from: a */
    public void m12907a(float f11) {
        float f12 = this.f25005d;
        if (f12 == f11) {
            return;
        }
        float f13 = ((f11 - f12) + 360.0f) % 360.0f;
        if (f13 > 180.0f) {
            return;
        }
        float f14 = this.f25003b;
        float f15 = this.f25004c;
        C5386r c5386r = new C5386r(f14, f15, f14, f15);
        c5386r.f24997f = this.f25005d;
        c5386r.f24998g = f13;
        ((ArrayList) this.f25008g).add(new C5384p(c5386r));
        this.f25005d = f11;
    }

    /* JADX INFO: renamed from: b */
    public void m12908b(Matrix matrix, Path path) {
        ArrayList arrayList = (ArrayList) this.f25007f;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            ((AbstractC5388t) arrayList.get(i11)).mo12906a(matrix, path);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m12909c(float f11, float f12) {
        C5387s c5387s = new C5387s();
        c5387s.f24999b = f11;
        c5387s.f25000c = f12;
        ((ArrayList) this.f25007f).add(c5387s);
        C5385q c5385q = new C5385q(c5387s, this.f25003b, this.f25004c);
        float fM12905a = c5385q.m12905a() + 270.0f;
        float fM12905a2 = c5385q.m12905a() + 270.0f;
        m12907a(fM12905a);
        ((ArrayList) this.f25008g).add(c5385q);
        this.f25005d = fM12905a2;
        this.f25003b = f11;
        this.f25004c = f12;
    }

    /* JADX INFO: renamed from: d */
    public void m12910d(float f11, float f12, float f13) {
        this.f25002a = f11;
        this.f25003b = 0.0f;
        this.f25004c = f11;
        this.f25005d = f12;
        this.f25006e = (f12 + f13) % 360.0f;
        ((ArrayList) this.f25007f).clear();
        ((ArrayList) this.f25008g).clear();
    }
}
