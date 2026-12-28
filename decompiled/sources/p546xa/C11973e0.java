package p546xa;

import androidx.lifecycle.InterfaceC0529e;
import androidx.lifecycle.LifecycleOwner;

/* JADX INFO: renamed from: xa.e0 */
/* JADX INFO: loaded from: classes.dex */
public final class C11973e0 implements InterfaceC0529e {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC11977g0 f45529a;

    public C11973e0(AbstractC11977g0 abstractC11977g0) {
        this.f45529a = abstractC11977g0;
    }

    @Override // androidx.lifecycle.InterfaceC0529e
    public final void onDestroy(LifecycleOwner lifecycleOwner) {
        this.f45529a.m21389h();
        lifecycleOwner.getLifecycle().mo1513b(this);
    }
}
