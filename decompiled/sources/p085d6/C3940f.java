package p085d6;

import android.os.Bundle;
import androidx.lifecycle.AbstractC0557q;
import androidx.lifecycle.C0573y;
import androidx.lifecycle.EnumC0555p;
import java.util.Map;
import p039c.C1241d;
import p537x.C11579d;
import p537x.C11581f;

/* JADX INFO: renamed from: d6.f */
/* JADX INFO: loaded from: classes.dex */
public final class C3940f {

    /* JADX INFO: renamed from: a */
    public final InterfaceC3941g f20547a;

    /* JADX INFO: renamed from: b */
    public final C3939e f20548b = new C3939e();

    /* JADX INFO: renamed from: c */
    public boolean f20549c;

    public C3940f(InterfaceC3941g interfaceC3941g) {
        this.f20547a = interfaceC3941g;
    }

    /* JADX INFO: renamed from: a */
    public final void m11374a() {
        InterfaceC3941g interfaceC3941g = this.f20547a;
        AbstractC0557q lifecycle = interfaceC3941g.getLifecycle();
        if (((C0573y) lifecycle).f2218d != EnumC0555p.INITIALIZED) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
        }
        lifecycle.mo1512a(new C3936b(0, interfaceC3941g));
        C3939e c3939e = this.f20548b;
        c3939e.getClass();
        if (c3939e.f20542b) {
            throw new IllegalStateException("SavedStateRegistry was already attached.");
        }
        lifecycle.mo1512a(new C1241d(2, c3939e));
        c3939e.f20542b = true;
        this.f20549c = true;
    }

    /* JADX INFO: renamed from: b */
    public final void m11375b(Bundle bundle) {
        if (!this.f20549c) {
            m11374a();
        }
        C0573y c0573y = (C0573y) this.f20547a.getLifecycle();
        if (c0573y.f2218d.m1509a(EnumC0555p.STARTED)) {
            throw new IllegalStateException(("performRestore cannot be called when owner is " + c0573y.f2218d).toString());
        }
        C3939e c3939e = this.f20548b;
        if (!c3939e.f20542b) {
            throw new IllegalStateException("You must call performAttach() before calling performRestore(Bundle).");
        }
        if (c3939e.f20544d) {
            throw new IllegalStateException("SavedStateRegistry was already restored.");
        }
        c3939e.f20543c = bundle != null ? bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key") : null;
        c3939e.f20544d = true;
    }

    /* JADX INFO: renamed from: c */
    public final void m11376c(Bundle bundle) {
        C3939e c3939e = this.f20548b;
        c3939e.getClass();
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = c3939e.f20543c;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        C11581f c11581f = c3939e.f20541a;
        c11581f.getClass();
        C11579d c11579d = new C11579d(c11581f);
        c11581f.f44816c.put(c11579d, Boolean.FALSE);
        while (c11579d.hasNext()) {
            Map.Entry entry = (Map.Entry) c11579d.next();
            bundle2.putBundle((String) entry.getKey(), ((InterfaceC3938d) entry.getValue()).mo1335a());
        }
        if (bundle2.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
    }
}
