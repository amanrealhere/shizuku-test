package androidx.lifecycle;

import java.io.Closeable;
import kotlin.jvm.internal.AbstractC6405j;
import p085d6.C3939e;

/* JADX INFO: renamed from: androidx.lifecycle.t0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0564t0 implements InterfaceC0567v, Closeable {

    /* JADX INFO: renamed from: a */
    public final String f2201a;

    /* JADX INFO: renamed from: b */
    public final SavedStateHandle f2202b;

    /* JADX INFO: renamed from: c */
    public boolean f2203c;

    public C0564t0(String str, SavedStateHandle savedStateHandle) {
        this.f2201a = str;
        this.f2202b = savedStateHandle;
    }

    /* JADX INFO: renamed from: a */
    public final void m1515a(AbstractC0557q lifecycle, C3939e registry) {
        AbstractC6405j.m14278f(registry, "registry");
        AbstractC6405j.m14278f(lifecycle, "lifecycle");
        if (this.f2203c) {
            throw new IllegalStateException("Already attached to lifecycleOwner");
        }
        this.f2203c = true;
        lifecycle.mo1512a(this);
        registry.m11372c(this.f2201a, this.f2202b.f2112e);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // androidx.lifecycle.InterfaceC0567v
    /* JADX INFO: renamed from: e */
    public final void mo1258e(LifecycleOwner lifecycleOwner, EnumC0553o enumC0553o) {
        if (enumC0553o == EnumC0553o.ON_DESTROY) {
            this.f2203c = false;
            lifecycleOwner.getLifecycle().mo1513b(this);
        }
    }
}
