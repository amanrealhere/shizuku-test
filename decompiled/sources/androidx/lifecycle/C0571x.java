package androidx.lifecycle;

import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: androidx.lifecycle.x */
/* JADX INFO: loaded from: classes.dex */
public final class C0571x {

    /* JADX INFO: renamed from: a */
    public EnumC0555p f2213a;

    /* JADX INFO: renamed from: b */
    public InterfaceC0567v f2214b;

    /* JADX INFO: renamed from: a */
    public final void m1528a(LifecycleOwner lifecycleOwner, EnumC0553o enumC0553o) {
        EnumC0555p enumC0555pM1508a = enumC0553o.m1508a();
        EnumC0555p state1 = this.f2213a;
        AbstractC6405j.m14278f(state1, "state1");
        if (enumC0555pM1508a != null && enumC0555pM1508a.compareTo(state1) < 0) {
            state1 = enumC0555pM1508a;
        }
        this.f2213a = state1;
        this.f2214b.mo1258e(lifecycleOwner, enumC0553o);
        this.f2213a = enumC0555pM1508a;
    }
}
