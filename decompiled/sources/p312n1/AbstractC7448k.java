package p312n1;

/* JADX INFO: renamed from: n1.k */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7448k {

    /* JADX INFO: renamed from: a */
    public static final C7457t f31171a = new C7457t(0.31006f, 0.31616f);

    /* JADX INFO: renamed from: b */
    public static final C7457t f31172b = new C7457t(0.34567f, 0.3585f);

    /* JADX INFO: renamed from: c */
    public static final C7457t f31173c = new C7457t(0.32168f, 0.33767f);

    /* JADX INFO: renamed from: d */
    public static final C7457t f31174d = new C7457t(0.31271f, 0.32902f);

    /* JADX INFO: renamed from: e */
    public static final float[] f31175e = {0.964212f, 1.0f, 0.825188f};

    /* JADX INFO: renamed from: a */
    public static AbstractC7440c m15977a(AbstractC7440c abstractC7440c) {
        if (AbstractC7439b.m15964a(abstractC7440c.f31139b, AbstractC7439b.f31133a)) {
            C7455r c7455r = (C7455r) abstractC7440c;
            C7457t c7457t = c7455r.f31190d;
            C7457t c7457t2 = f31172b;
            if (!m15980d(c7457t, c7457t2)) {
                return new C7455r(c7455r.f31138a, c7455r.f31194h, c7457t2, m15984h(m15979c(C7438a.f31131b.f31132a, c7457t.m15986a(), c7457t2.m15986a()), c7455r.f31195i), c7455r.f31197k, c7455r.f31200n, c7455r.f31191e, c7455r.f31192f, c7455r.f31193g, -1);
            }
        }
        return abstractC7440c;
    }

    /* JADX INFO: renamed from: b */
    public static float m15978b(float[] fArr) {
        float f11 = fArr[0];
        float f12 = fArr[1];
        float f13 = fArr[2];
        float f14 = fArr[3];
        float f15 = fArr[4];
        float f16 = fArr[5];
        float f17 = (((((f13 * f16) + ((f12 * f15) + (f11 * f14))) - (f14 * f15)) - (f12 * f13)) - (f11 * f16)) * 0.5f;
        return f17 < 0.0f ? -f17 : f17;
    }

    /* JADX INFO: renamed from: c */
    public static final float[] m15979c(float[] fArr, float[] fArr2, float[] fArr3) {
        m15985i(fArr, fArr2);
        m15985i(fArr, fArr3);
        float[] fArr4 = {fArr3[0] / fArr2[0], fArr3[1] / fArr2[1], fArr3[2] / fArr2[2]};
        float[] fArrM15983g = m15983g(fArr);
        float f11 = fArr4[0];
        float f12 = fArr[0] * f11;
        float f13 = fArr4[1];
        float f14 = fArr[1] * f13;
        float f15 = fArr4[2];
        return m15984h(fArrM15983g, new float[]{f12, f14, fArr[2] * f15, fArr[3] * f11, fArr[4] * f13, fArr[5] * f15, f11 * fArr[6], f13 * fArr[7], f15 * fArr[8]});
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m15980d(C7457t c7457t, C7457t c7457t2) {
        if (c7457t == c7457t2) {
            return true;
        }
        return Math.abs(c7457t.f31211a - c7457t2.f31211a) < 0.001f && Math.abs(c7457t.f31212b - c7457t2.f31212b) < 0.001f;
    }

    /* JADX INFO: renamed from: e */
    public static final C7445h m15981e(AbstractC7440c abstractC7440c, AbstractC7440c abstractC7440c2) {
        if (abstractC7440c == abstractC7440c2) {
            return new C7443f(abstractC7440c, abstractC7440c, 1);
        }
        long j11 = abstractC7440c.f31139b;
        long j12 = AbstractC7439b.f31133a;
        return (AbstractC7439b.m15964a(j11, j12) && AbstractC7439b.m15964a(abstractC7440c2.f31139b, j12)) ? new C7444g((C7455r) abstractC7440c, (C7455r) abstractC7440c2) : new C7445h(abstractC7440c, abstractC7440c2, 0);
    }

    /* JADX INFO: renamed from: f */
    public static float m15982f(float f11, float f12, float f13, float f14) {
        return (f11 * f14) - (f12 * f13);
    }

    /* JADX INFO: renamed from: g */
    public static final float[] m15983g(float[] fArr) {
        float f11 = fArr[0];
        float f12 = fArr[3];
        float f13 = fArr[6];
        float f14 = fArr[1];
        float f15 = fArr[4];
        float f16 = fArr[7];
        float f17 = fArr[2];
        float f18 = fArr[5];
        float f19 = fArr[8];
        float f21 = (f15 * f19) - (f16 * f18);
        float f22 = (f16 * f17) - (f14 * f19);
        float f23 = (f14 * f18) - (f15 * f17);
        float f24 = (f13 * f23) + (f12 * f22) + (f11 * f21);
        float[] fArr2 = new float[fArr.length];
        fArr2[0] = f21 / f24;
        fArr2[1] = f22 / f24;
        fArr2[2] = f23 / f24;
        fArr2[3] = ((f13 * f18) - (f12 * f19)) / f24;
        fArr2[4] = ((f19 * f11) - (f13 * f17)) / f24;
        fArr2[5] = ((f17 * f12) - (f18 * f11)) / f24;
        fArr2[6] = ((f12 * f16) - (f13 * f15)) / f24;
        fArr2[7] = ((f13 * f14) - (f16 * f11)) / f24;
        fArr2[8] = ((f11 * f15) - (f12 * f14)) / f24;
        return fArr2;
    }

    /* JADX INFO: renamed from: h */
    public static final float[] m15984h(float[] fArr, float[] fArr2) {
        float f11 = fArr[0];
        float f12 = fArr2[0];
        float f13 = fArr[3];
        float f14 = fArr2[1];
        float f15 = fArr[6];
        float f16 = fArr2[2];
        float f17 = (f15 * f16) + (f13 * f14) + (f11 * f12);
        float f18 = fArr[1];
        float f19 = fArr[4];
        float f21 = fArr[7];
        float f22 = (f21 * f16) + (f19 * f14) + (f18 * f12);
        float f23 = fArr[2];
        float f24 = fArr[5];
        float f25 = fArr[8];
        float f26 = (f16 * f25) + (f14 * f24) + (f12 * f23);
        float f27 = fArr2[3];
        float f28 = fArr2[4];
        float f29 = fArr2[5];
        float f31 = (f15 * f29) + (f13 * f28) + (f11 * f27);
        float f32 = (f21 * f29) + (f19 * f28) + (f18 * f27);
        float f33 = (f29 * f25) + (f28 * f24) + (f27 * f23);
        float f34 = fArr2[6];
        float f35 = fArr2[7];
        float f36 = (f13 * f35) + (f11 * f34);
        float f37 = fArr2[8];
        return new float[]{f17, f22, f26, f31, f32, f33, (f15 * f37) + f36, (f21 * f37) + (f19 * f35) + (f18 * f34), (f25 * f37) + (f24 * f35) + (f23 * f34)};
    }

    /* JADX INFO: renamed from: i */
    public static final void m15985i(float[] fArr, float[] fArr2) {
        float f11 = fArr2[0];
        float f12 = fArr2[1];
        float f13 = fArr2[2];
        fArr2[0] = (fArr[6] * f13) + (fArr[3] * f12) + (fArr[0] * f11);
        fArr2[1] = (fArr[7] * f13) + (fArr[4] * f12) + (fArr[1] * f11);
        fArr2[2] = (fArr[8] * f13) + (fArr[5] * f12) + (fArr[2] * f11);
    }
}
