package androidx.fragment.app;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import androidx.lifecycle.AbstractC0557q;
import androidx.lifecycle.AbstractC0568v0;
import androidx.lifecycle.C0525c1;
import androidx.lifecycle.C0534f1;
import androidx.lifecycle.C0573y;
import androidx.lifecycle.EnumC0553o;
import androidx.lifecycle.InterfaceC0537g1;
import androidx.lifecycle.InterfaceC0543j;
import java.util.LinkedHashMap;
import p085d6.C3939e;
import p085d6.C3940f;
import p085d6.InterfaceC3941g;
import p541x4.AbstractC11612b;
import p541x4.C11613c;

/* JADX INFO: renamed from: androidx.fragment.app.z1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0516z1 implements InterfaceC0543j, InterfaceC3941g, InterfaceC0537g1 {

    /* JADX INFO: renamed from: a */
    public final Fragment f2102a;

    /* JADX INFO: renamed from: b */
    public final C0534f1 f2103b;

    /* JADX INFO: renamed from: c */
    public final RunnableC0502v f2104c;

    /* JADX INFO: renamed from: d */
    public C0573y f2105d = null;

    /* JADX INFO: renamed from: e */
    public C3940f f2106e = null;

    public C0516z1(Fragment fragment, C0534f1 c0534f1, RunnableC0502v runnableC0502v) {
        this.f2102a = fragment;
        this.f2103b = c0534f1;
        this.f2104c = runnableC0502v;
    }

    /* JADX INFO: renamed from: a */
    public final void m1481a(EnumC0553o enumC0553o) {
        this.f2105d.m1531e(enumC0553o);
    }

    /* JADX INFO: renamed from: b */
    public final void m1482b() {
        if (this.f2105d == null) {
            this.f2105d = new C0573y(this);
            C3940f c3940f = new C3940f(this);
            this.f2106e = c3940f;
            c3940f.m11374a();
            this.f2104c.run();
        }
    }

    @Override // androidx.lifecycle.InterfaceC0543j
    public final AbstractC11612b getDefaultViewModelCreationExtras() {
        Application application;
        Fragment fragment = this.f2102a;
        Context applicationContext = fragment.requireContext().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        C11613c c11613c = new C11613c(0);
        LinkedHashMap linkedHashMap = c11613c.f44981a;
        if (application != null) {
            linkedHashMap.put(C0525c1.f2125d, application);
        }
        linkedHashMap.put(AbstractC0568v0.f2205a, fragment);
        linkedHashMap.put(AbstractC0568v0.f2206b, this);
        if (fragment.getArguments() != null) {
            linkedHashMap.put(AbstractC0568v0.f2207c, fragment.getArguments());
        }
        return c11613c;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final AbstractC0557q getLifecycle() {
        m1482b();
        return this.f2105d;
    }

    @Override // p085d6.InterfaceC3941g
    public final C3939e getSavedStateRegistry() {
        m1482b();
        return this.f2106e.f20548b;
    }

    @Override // androidx.lifecycle.InterfaceC0537g1
    public final C0534f1 getViewModelStore() {
        m1482b();
        return this.f2103b;
    }
}
