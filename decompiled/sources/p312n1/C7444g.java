package p312n1;

import java.util.Arrays;
import kotlin.jvm.internal.AbstractC6405j;
import p299m1.AbstractC7044d0;
import p299m1.C7064p;

/* JADX INFO: renamed from: n1.g */
/* JADX INFO: loaded from: classes.dex */
public final class C7444g extends C7445h {

    /* JADX INFO: renamed from: e */
    public final C7455r f31163e;

    /* JADX INFO: renamed from: f */
    public final C7455r f31164f;

    /* JADX INFO: renamed from: g */
    public final float[] f31165g;

    public C7444g(C7455r c7455r, C7455r c7455r2) {
        float[] fArrM15984h;
        super(c7455r2, c7455r, c7455r2, null);
        this.f31163e = c7455r;
        this.f31164f = c7455r2;
        float[] fArr = C7438a.f31131b.f31132a;
        C7457t c7457t = c7455r.f31190d;
        float[] fArrM15984h2 = c7455r.f31195i;
        C7457t c7457t2 = c7455r2.f31190d;
        float[] fArrM15983g = c7455r2.f31196j;
        if (AbstractC7448k.m15980d(c7457t, c7457t2)) {
            fArrM15984h = AbstractC7448k.m15984h(fArrM15983g, fArrM15984h2);
        } else {
            float[] fArrM15986a = c7457t.m15986a();
            float[] fArrM15986a2 = c7457t2.m15986a();
            C7457t c7457t3 = AbstractC7448k.f31172b;
            boolean zM15980d = AbstractC7448k.m15980d(c7457t, c7457t3);
            float[] fArr2 = AbstractC7448k.f31175e;
            if (!zM15980d) {
                float[] fArrCopyOf = Arrays.copyOf(fArr2, 3);
                AbstractC6405j.m14277e(fArrCopyOf, "copyOf(this, size)");
                fArrM15984h2 = AbstractC7448k.m15984h(AbstractC7448k.m15979c(fArr, fArrM15986a, fArrCopyOf), fArrM15984h2);
            }
            if (!AbstractC7448k.m15980d(c7457t2, c7457t3)) {
                float[] fArrCopyOf2 = Arrays.copyOf(fArr2, 3);
                AbstractC6405j.m14277e(fArrCopyOf2, "copyOf(this, size)");
                fArrM15983g = AbstractC7448k.m15983g(AbstractC7448k.m15984h(AbstractC7448k.m15979c(fArr, fArrM15986a2, fArrCopyOf2), c7455r2.f31195i));
            }
            fArrM15984h = AbstractC7448k.m15984h(fArrM15983g, fArrM15984h2);
        }
        this.f31165g = fArrM15984h;
    }

    @Override // p312n1.C7445h
    /* JADX INFO: renamed from: a */
    public final long mo15976a(long j11) {
        float fM15312h = C7064p.m15312h(j11);
        float fM15311g = C7064p.m15311g(j11);
        float fM15309e = C7064p.m15309e(j11);
        float fM15308d = C7064p.m15308d(j11);
        C7451n c7451n = this.f31163e.f31202p;
        float fMo15314g = (float) c7451n.mo15314g(fM15312h);
        float fMo15314g2 = (float) c7451n.mo15314g(fM15311g);
        float fMo15314g3 = (float) c7451n.mo15314g(fM15309e);
        float[] fArr = this.f31165g;
        float f11 = (fArr[6] * fMo15314g3) + (fArr[3] * fMo15314g2) + (fArr[0] * fMo15314g);
        float f12 = (fArr[7] * fMo15314g3) + (fArr[4] * fMo15314g2) + (fArr[1] * fMo15314g);
        float f13 = (fArr[8] * fMo15314g3) + (fArr[5] * fMo15314g2) + (fArr[2] * fMo15314g);
        C7455r c7455r = this.f31164f;
        float fMo15314g4 = (float) c7455r.f31199m.mo15314g(f11);
        C7451n c7451n2 = c7455r.f31199m;
        return AbstractC7044d0.m15262a(fMo15314g4, (float) c7451n2.mo15314g(f12), (float) c7451n2.mo15314g(f13), fM15308d, c7455r);
    }
}
