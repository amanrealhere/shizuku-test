package p518w2;

import p001a0.AbstractC0001a;
import p600z.C12940g0;

/* JADX INFO: renamed from: w2.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10922b {

    /* JADX INFO: renamed from: a */
    public static final float[] f43530a = {8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f};

    /* JADX INFO: renamed from: b */
    public static volatile C12940g0 f43531b = new C12940g0(0);

    /* JADX INFO: renamed from: c */
    public static final Object[] f43532c;

    static {
        Object[] objArr = new Object[0];
        f43532c = objArr;
        synchronized (objArr) {
            f43531b.m22439c((int) 115.0f, new C10923c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{9.2f, 11.5f, 13.8f, 16.4f, 19.8f, 21.8f, 25.2f, 30.0f, 100.0f}));
            f43531b.m22439c((int) 130.0f, new C10923c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{10.4f, 13.0f, 15.6f, 18.8f, 21.6f, 23.6f, 26.4f, 30.0f, 100.0f}));
            f43531b.m22439c((int) 150.0f, new C10923c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{12.0f, 15.0f, 18.0f, 22.0f, 24.0f, 26.0f, 28.0f, 30.0f, 100.0f}));
            f43531b.m22439c((int) 180.0f, new C10923c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{14.4f, 18.0f, 21.6f, 24.4f, 27.6f, 30.8f, 32.8f, 34.8f, 100.0f}));
            f43531b.m22439c((int) 200.0f, new C10923c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{16.0f, 20.0f, 24.0f, 26.0f, 30.0f, 34.0f, 36.0f, 38.0f, 100.0f}));
        }
        if ((f43531b.f47860a[0] / 100.0f) - 0.01f <= 1.03f) {
            throw new IllegalStateException("You should only apply non-linear scaling to font scales > 1");
        }
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC10921a m20310a(float f11) {
        float f12;
        InterfaceC10921a c10923c;
        float[] fArr = f43530a;
        if (f11 < 1.03f) {
            return null;
        }
        int i11 = (int) (f11 * 100.0f);
        InterfaceC10921a interfaceC10921a = (InterfaceC10921a) f43531b.m22438b(i11);
        if (interfaceC10921a != null) {
            return interfaceC10921a;
        }
        C12940g0 c12940g0 = f43531b;
        int iM3a = AbstractC0001a.m3a(c12940g0.f47862c, i11, c12940g0.f47860a);
        if (iM3a >= 0) {
            return (InterfaceC10921a) f43531b.m22440d(iM3a);
        }
        int i12 = -(iM3a + 1);
        int i13 = i12 - 1;
        if (i12 >= f43531b.f47862c) {
            C10923c c10923c2 = new C10923c(new float[]{1.0f}, new float[]{f11});
            m20311b(f11, c10923c2);
            return c10923c2;
        }
        if (i13 < 0) {
            c10923c = new C10923c(fArr, fArr);
            f12 = 1.0f;
        } else {
            f12 = f43531b.f47860a[i13] / 100.0f;
            c10923c = (InterfaceC10921a) f43531b.m22440d(i13);
        }
        float f13 = f43531b.f47860a[i12] / 100.0f;
        float fMax = (Math.max(0.0f, Math.min(1.0f, f12 == f13 ? 0.0f : (f11 - f12) / (f13 - f12))) * 1.0f) + 0.0f;
        InterfaceC10921a interfaceC10921a2 = (InterfaceC10921a) f43531b.m22440d(i12);
        float[] fArr2 = new float[9];
        for (int i14 = 0; i14 < 9; i14++) {
            float f14 = fArr[i14];
            float fMo19978b = c10923c.mo19978b(f14);
            fArr2[i14] = ((interfaceC10921a2.mo19978b(f14) - fMo19978b) * fMax) + fMo19978b;
        }
        C10923c c10923c3 = new C10923c(fArr, fArr2);
        m20311b(f11, c10923c3);
        return c10923c3;
    }

    /* JADX INFO: renamed from: b */
    public static void m20311b(float f11, C10923c c10923c) {
        synchronized (f43532c) {
            C12940g0 c12940g0M22437a = f43531b.clone();
            c12940g0M22437a.m22439c((int) (f11 * 100.0f), c10923c);
            f43531b = c12940g0M22437a;
        }
    }
}
