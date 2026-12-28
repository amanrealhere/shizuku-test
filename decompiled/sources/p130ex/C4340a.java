package p130ex;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import mu.AbstractC7337t;
import mu.C7339v;
import mu.C7341x;
import p432rv.InterfaceC9203i;
import p432rv.InterfaceC9205j;
import p432rv.InterfaceC9233x;
import p474u9.AbstractC10086c8;
import p489uw.C10473f;
import p545x9.AbstractC11688ca;
import p622zv.InterfaceC13185a;

/* JADX INFO: renamed from: ex.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C4340a implements InterfaceC4354o {

    /* JADX INFO: renamed from: b */
    public final String f21678b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC4354o[] f21679c;

    public C4340a(String str, InterfaceC4354o[] interfaceC4354oArr) {
        this.f21678b = str;
        this.f21679c = interfaceC4354oArr;
    }

    @Override // p130ex.InterfaceC4354o
    /* JADX INFO: renamed from: a */
    public final Set mo11794a() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (InterfaceC4354o interfaceC4354o : this.f21679c) {
            AbstractC7337t.m15788r(linkedHashSet, interfaceC4354o.mo11794a());
        }
        return linkedHashSet;
    }

    @Override // p130ex.InterfaceC4356q
    /* JADX INFO: renamed from: b */
    public final Collection mo11795b(C4345f kindFilter, Function1 function1) {
        AbstractC6405j.m14278f(kindFilter, "kindFilter");
        InterfaceC4354o[] interfaceC4354oArr = this.f21679c;
        int length = interfaceC4354oArr.length;
        if (length == 0) {
            return C7339v.f30921a;
        }
        if (length == 1) {
            return interfaceC4354oArr[0].mo11795b(kindFilter, function1);
        }
        Collection collectionM20967a = null;
        for (InterfaceC4354o interfaceC4354o : interfaceC4354oArr) {
            collectionM20967a = AbstractC11688ca.m20967a(collectionM20967a, interfaceC4354o.mo11795b(kindFilter, function1));
        }
        return collectionM20967a == null ? C7341x.f30923a : collectionM20967a;
    }

    @Override // p130ex.InterfaceC4354o
    /* JADX INFO: renamed from: c */
    public final Collection mo11796c(C10473f name, InterfaceC13185a location) {
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(location, "location");
        InterfaceC4354o[] interfaceC4354oArr = this.f21679c;
        int length = interfaceC4354oArr.length;
        if (length == 0) {
            return C7339v.f30921a;
        }
        if (length == 1) {
            return interfaceC4354oArr[0].mo11796c(name, location);
        }
        Collection collectionM20967a = null;
        for (InterfaceC4354o interfaceC4354o : interfaceC4354oArr) {
            collectionM20967a = AbstractC11688ca.m20967a(collectionM20967a, interfaceC4354o.mo11796c(name, location));
        }
        return collectionM20967a == null ? C7341x.f30923a : collectionM20967a;
    }

    @Override // p130ex.InterfaceC4354o
    /* JADX INFO: renamed from: d */
    public final Set mo11797d() {
        return AbstractC10086c8.m19338a(AbstractC7329l.m15685b(this.f21679c));
    }

    @Override // p130ex.InterfaceC4356q
    /* JADX INFO: renamed from: e */
    public final InterfaceC9203i mo11798e(C10473f name, InterfaceC13185a location) {
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(location, "location");
        InterfaceC9203i interfaceC9203i = null;
        for (InterfaceC4354o interfaceC4354o : this.f21679c) {
            InterfaceC9203i interfaceC9203iMo11798e = interfaceC4354o.mo11798e(name, location);
            if (interfaceC9203iMo11798e != null) {
                if (!(interfaceC9203iMo11798e instanceof InterfaceC9205j) || !((InterfaceC9233x) interfaceC9203iMo11798e).mo13439D()) {
                    return interfaceC9203iMo11798e;
                }
                if (interfaceC9203i == null) {
                    interfaceC9203i = interfaceC9203iMo11798e;
                }
            }
        }
        return interfaceC9203i;
    }

    @Override // p130ex.InterfaceC4354o
    /* JADX INFO: renamed from: f */
    public final Collection mo11799f(C10473f name, InterfaceC13185a location) {
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(location, "location");
        InterfaceC4354o[] interfaceC4354oArr = this.f21679c;
        int length = interfaceC4354oArr.length;
        if (length == 0) {
            return C7339v.f30921a;
        }
        if (length == 1) {
            return interfaceC4354oArr[0].mo11799f(name, location);
        }
        Collection collectionM20967a = null;
        for (InterfaceC4354o interfaceC4354o : interfaceC4354oArr) {
            collectionM20967a = AbstractC11688ca.m20967a(collectionM20967a, interfaceC4354o.mo11799f(name, location));
        }
        return collectionM20967a == null ? C7341x.f30923a : collectionM20967a;
    }

    @Override // p130ex.InterfaceC4354o
    /* JADX INFO: renamed from: g */
    public final Set mo11800g() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (InterfaceC4354o interfaceC4354o : this.f21679c) {
            AbstractC7337t.m15788r(linkedHashSet, interfaceC4354o.mo11800g());
        }
        return linkedHashSet;
    }

    public final String toString() {
        return this.f21678b;
    }
}
