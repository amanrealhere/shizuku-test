package p604z4;

import androidx.fragment.app.C0453i1;
import androidx.lifecycle.AbstractC0522b1;
import p600z.C12940g0;

/* JADX INFO: renamed from: z4.a */
/* JADX INFO: loaded from: classes.dex */
public class C12990a extends AbstractC0522b1 {

    /* JADX INFO: renamed from: c */
    public static final C0453i1 f48002c = new C0453i1(1);

    /* JADX INFO: renamed from: b */
    public final C12940g0 f48003b = new C12940g0(0);

    @Override // androidx.lifecycle.AbstractC0522b1
    /* JADX INFO: renamed from: d */
    public final void mo1339d() {
        C12940g0 c12940g0 = this.f48003b;
        int i11 = c12940g0.f47862c;
        if (i11 > 0) {
            c12940g0.m22440d(0).getClass();
            throw new ClassCastException();
        }
        Object[] objArr = c12940g0.f47861b;
        for (int i12 = 0; i12 < i11; i12++) {
            objArr[i12] = null;
        }
        c12940g0.f47862c = 0;
    }
}
