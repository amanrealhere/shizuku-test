package p312n1;

import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import p299m1.C7064p;

/* JADX INFO: renamed from: n1.h */
/* JADX INFO: loaded from: classes.dex */
public class C7445h {

    /* JADX INFO: renamed from: a */
    public final AbstractC7440c f31166a;

    /* JADX INFO: renamed from: b */
    public final AbstractC7440c f31167b;

    /* JADX INFO: renamed from: c */
    public final AbstractC7440c f31168c;

    /* JADX INFO: renamed from: d */
    public final float[] f31169d;

    public C7445h(AbstractC7440c abstractC7440c, AbstractC7440c abstractC7440c2, AbstractC7440c abstractC7440c3, float[] fArr) {
        this.f31166a = abstractC7440c;
        this.f31167b = abstractC7440c2;
        this.f31168c = abstractC7440c3;
        this.f31169d = fArr;
    }

    /* JADX INFO: renamed from: a */
    public long mo15976a(long j11) {
        float fM15312h = C7064p.m15312h(j11);
        float fM15311g = C7064p.m15311g(j11);
        float fM15309e = C7064p.m15309e(j11);
        float fM15308d = C7064p.m15308d(j11);
        AbstractC7440c abstractC7440c = this.f31167b;
        long jMo15969d = abstractC7440c.mo15969d(fM15312h, fM15311g, fM15309e);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jMo15969d >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jMo15969d & SeslTokenColorPrimitives.basic_token_gray_white));
        float fMo15970e = abstractC7440c.mo15970e(fM15312h, fM15311g, fM15309e);
        float[] fArr = this.f31169d;
        if (fArr != null) {
            fIntBitsToFloat *= fArr[0];
            fIntBitsToFloat2 *= fArr[1];
            fMo15970e *= fArr[2];
        }
        float f11 = fIntBitsToFloat;
        float f12 = fIntBitsToFloat2;
        return this.f31168c.mo15971f(f11, f12, fMo15970e, fM15308d, this.f31166a);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0069  */
    /* JADX WARN: Illegal instructions before constructor call */
    public C7445h(AbstractC7440c abstractC7440c, AbstractC7440c abstractC7440c2, int i11) {
        float[] fArr;
        long j11 = abstractC7440c.f31139b;
        long j12 = AbstractC7439b.f31133a;
        AbstractC7440c abstractC7440cM15977a = AbstractC7439b.m15964a(j11, j12) ? AbstractC7448k.m15977a(abstractC7440c) : abstractC7440c;
        AbstractC7440c abstractC7440cM15977a2 = AbstractC7439b.m15964a(abstractC7440c2.f31139b, j12) ? AbstractC7448k.m15977a(abstractC7440c2) : abstractC7440c2;
        if (i11 == 3) {
            boolean zM15964a = AbstractC7439b.m15964a(abstractC7440c.f31139b, j12);
            boolean zM15964a2 = AbstractC7439b.m15964a(abstractC7440c2.f31139b, j12);
            if (!(zM15964a && zM15964a2) && (zM15964a || zM15964a2)) {
                C7457t c7457t = ((C7455r) (zM15964a ? abstractC7440c : abstractC7440c2)).f31190d;
                float[] fArrM15986a = AbstractC7448k.f31175e;
                float[] fArrM15986a2 = zM15964a ? c7457t.m15986a() : fArrM15986a;
                fArrM15986a = zM15964a2 ? c7457t.m15986a() : fArrM15986a;
                fArr = new float[]{fArrM15986a2[0] / fArrM15986a[0], fArrM15986a2[1] / fArrM15986a[1], fArrM15986a2[2] / fArrM15986a[2]};
            } else {
                fArr = null;
            }
        } else {
            fArr = null;
        }
        this(abstractC7440c2, abstractC7440cM15977a, abstractC7440cM15977a2, fArr);
    }
}
