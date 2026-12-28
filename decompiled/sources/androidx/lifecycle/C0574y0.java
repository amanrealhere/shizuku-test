package androidx.lifecycle;

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.AbstractC6405j;
import p085d6.C3939e;
import p085d6.InterfaceC3941g;
import p541x4.C11613c;
import p574y4.C12268c;
import p578y9.AbstractC12632sd;

/* JADX INFO: renamed from: androidx.lifecycle.y0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0574y0 implements InterfaceC0528d1 {

    /* JADX INFO: renamed from: a */
    public final Application f2225a;

    /* JADX INFO: renamed from: b */
    public final C0525c1 f2226b;

    /* JADX INFO: renamed from: c */
    public final Bundle f2227c;

    /* JADX INFO: renamed from: d */
    public final AbstractC0557q f2228d;

    /* JADX INFO: renamed from: e */
    public final C3939e f2229e;

    public C0574y0(Application application, InterfaceC3941g interfaceC3941g, Bundle bundle) {
        C0525c1 c0525c1;
        this.f2229e = interfaceC3941g.getSavedStateRegistry();
        this.f2228d = interfaceC3941g.getLifecycle();
        this.f2227c = bundle;
        this.f2225a = application;
        if (application != null) {
            if (C0525c1.f2124c == null) {
                C0525c1.f2124c = new C0525c1(application);
            }
            c0525c1 = C0525c1.f2124c;
            AbstractC6405j.m14275c(c0525c1);
        } else {
            c0525c1 = new C0525c1(null);
        }
        this.f2226b = c0525c1;
    }

    @Override // androidx.lifecycle.InterfaceC0528d1
    /* JADX INFO: renamed from: a */
    public final AbstractC0522b1 mo1337a(Class cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return m1535d(canonicalName, cls);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @Override // androidx.lifecycle.InterfaceC0528d1
    /* JADX INFO: renamed from: c */
    public final AbstractC0522b1 mo1491c(Class cls, C11613c c11613c) {
        LinkedHashMap linkedHashMap = c11613c.f44981a;
        String str = (String) linkedHashMap.get(C12268c.f46492a);
        if (str == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        }
        if (linkedHashMap.get(AbstractC0568v0.f2205a) == null || linkedHashMap.get(AbstractC0568v0.f2206b) == null) {
            if (this.f2228d != null) {
                return m1535d(str, cls);
            }
            throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
        }
        Application application = (Application) linkedHashMap.get(C0525c1.f2125d);
        boolean zIsAssignableFrom = AbstractC0517a.class.isAssignableFrom(cls);
        Constructor constructorM1536a = (!zIsAssignableFrom || application == null) ? AbstractC0576z0.m1536a(cls, AbstractC0576z0.f2232b) : AbstractC0576z0.m1536a(cls, AbstractC0576z0.f2231a);
        if (constructorM1536a == null) {
            return this.f2226b.mo1491c(cls, c11613c);
        }
        return (!zIsAssignableFrom || application == null) ? AbstractC0576z0.m1537b(cls, constructorM1536a, AbstractC0568v0.m1518c(c11613c)) : AbstractC0576z0.m1537b(cls, constructorM1536a, application, AbstractC0568v0.m1518c(c11613c));
    }

    /* JADX INFO: renamed from: d */
    public final AbstractC0522b1 m1535d(String str, Class cls) {
        AbstractC0557q abstractC0557q = this.f2228d;
        if (abstractC0557q == null) {
            throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        boolean zIsAssignableFrom = AbstractC0517a.class.isAssignableFrom(cls);
        Application application = this.f2225a;
        Constructor constructorM1536a = (!zIsAssignableFrom || application == null) ? AbstractC0576z0.m1536a(cls, AbstractC0576z0.f2232b) : AbstractC0576z0.m1536a(cls, AbstractC0576z0.f2231a);
        if (constructorM1536a == null) {
            if (application != null) {
                return this.f2226b.mo1337a(cls);
            }
            if (C0531e1.f2145a == null) {
                C0531e1.f2145a = new C0531e1();
            }
            AbstractC6405j.m14275c(C0531e1.f2145a);
            return AbstractC12632sd.m22160a(cls);
        }
        C3939e c3939e = this.f2229e;
        AbstractC6405j.m14275c(c3939e);
        Bundle bundleM11370a = c3939e.m11370a(str);
        Class[] clsArr = SavedStateHandle.f2107f;
        SavedStateHandle savedStateHandleM1517b = AbstractC0568v0.m1517b(bundleM11370a, this.f2227c);
        C0564t0 c0564t0 = new C0564t0(str, savedStateHandleM1517b);
        c0564t0.m1515a(abstractC0557q, c3939e);
        EnumC0555p enumC0555p = ((C0573y) abstractC0557q).f2218d;
        if (enumC0555p == EnumC0555p.INITIALIZED || enumC0555p.m1509a(EnumC0555p.STARTED)) {
            c3939e.m11373d();
        } else {
            abstractC0557q.mo1512a(new C0535g(abstractC0557q, c3939e));
        }
        AbstractC0522b1 abstractC0522b1M1537b = (!zIsAssignableFrom || application == null) ? AbstractC0576z0.m1537b(cls, constructorM1536a, savedStateHandleM1517b) : AbstractC0576z0.m1537b(cls, constructorM1536a, application, savedStateHandleM1517b);
        abstractC0522b1M1537b.m1488a(c0564t0, "androidx.lifecycle.savedstate.vm.tag");
        return abstractC0522b1M1537b;
    }
}
