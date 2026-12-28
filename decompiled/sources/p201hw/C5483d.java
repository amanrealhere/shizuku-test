package p201hw;

import aq.C0726b0;
import cz.C3604m;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6857f;
import mu.C7339v;
import p225iw.C5885q;
import p271kx.C6445e;
import p271kx.C6446f;
import p271kx.C6447g;
import p271kx.C6452l;
import p432rv.InterfaceC9204i0;
import p489uw.C10470c;
import p564xv.C12132y;

/* JADX INFO: renamed from: hw.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C5483d implements InterfaceC9204i0 {

    /* JADX INFO: renamed from: a */
    public final C0726b0 f25260a;

    /* JADX INFO: renamed from: b */
    public final C6445e f25261b;

    public C5483d(C5480a c5480a) {
        this.f25260a = new C0726b0(c5480a, C5481b.f25255b, new C6857f());
        C6452l c6452l = (C6452l) c5480a.f25230a;
        c6452l.getClass();
        this.f25261b = new C6445e(c6452l, new ConcurrentHashMap(3, 1.0f, 2), new C6446f(), 0);
    }

    @Override // p432rv.InterfaceC9204i0
    /* JADX INFO: renamed from: a */
    public final void mo13020a(C10470c fqName, ArrayList arrayList) {
        AbstractC6405j.m14278f(fqName, "fqName");
        arrayList.add(m13022c(fqName));
    }

    @Override // p432rv.InterfaceC9204i0
    /* JADX INFO: renamed from: b */
    public final boolean mo13021b(C10470c fqName) {
        AbstractC6405j.m14278f(fqName, "fqName");
        ((C5480a) this.f25260a.f3519b).f25231b.getClass();
        return false;
    }

    /* JADX INFO: renamed from: c */
    public final C5885q m13022c(C10470c fqName) throws Throwable {
        ((C5480a) this.f25260a.f3519b).f25231b.getClass();
        AbstractC6405j.m14278f(fqName, "fqName");
        C3604m c3604m = new C3604m(4, this, new C12132y(fqName), false);
        C6445e c6445e = this.f25261b;
        c6445e.getClass();
        Object objInvoke = c6445e.invoke(new C6447g(fqName, c3604m));
        if (objInvoke != null) {
            return (C5885q) objInvoke;
        }
        C6445e.m14330a(3);
        throw null;
    }

    @Override // p432rv.InterfaceC9204i0
    /* JADX INFO: renamed from: i */
    public final Collection mo13023i(C10470c fqName, Function1 function1) {
        AbstractC6405j.m14278f(fqName, "fqName");
        List list = (List) m13022c(fqName).f26460X.invoke();
        return list == null ? C7339v.f30921a : list;
    }

    public final String toString() {
        return "LazyJavaPackageFragmentProvider of module " + ((C5480a) this.f25260a.f3519b).f25244o;
    }
}
