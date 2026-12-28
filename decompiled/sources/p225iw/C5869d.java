package p225iw;

import aq.C0726b0;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import kotlin.jvm.internal.C6410o;
import kotlin.reflect.KProperty;
import mu.AbstractC7329l;
import mu.AbstractC7337t;
import mu.C7339v;
import mu.C7341x;
import p086d7.C3950h;
import p130ex.C4345f;
import p130ex.InterfaceC4354o;
import p201hw.C5480a;
import p271kx.C6449i;
import p271kx.C6452l;
import p271kx.InterfaceC6456p;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9203i;
import p432rv.InterfaceC9205j;
import p432rv.InterfaceC9233x;
import p474u9.AbstractC10086c8;
import p489uw.C10473f;
import p522w9.AbstractC11190md;
import p545x9.AbstractC11688ca;
import p564xv.C12132y;
import p578y9.AbstractC12507le;
import p622zv.InterfaceC13185a;

/* JADX INFO: renamed from: iw.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C5869d implements InterfaceC4354o {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ KProperty[] f26389f = {AbstractC6416u.f28156a.mo14292g(new C6410o(C5869d.class, "kotlinScopes", "getKotlinScopes()[Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;", 0))};

    /* JADX INFO: renamed from: b */
    public final C0726b0 f26390b;

    /* JADX INFO: renamed from: c */
    public final C5885q f26391c;

    /* JADX INFO: renamed from: d */
    public final C5890v f26392d;

    /* JADX INFO: renamed from: e */
    public final C6449i f26393e;

    public C5869d(C0726b0 c0726b0, C12132y c12132y, C5885q c5885q) {
        this.f26390b = c0726b0;
        this.f26391c = c5885q;
        this.f26392d = new C5890v(c0726b0, c12132y, c5885q);
        InterfaceC6456p interfaceC6456p = ((C5480a) c0726b0.f3519b).f25230a;
        C3950h c3950h = new C3950h(8, this);
        C6452l c6452l = (C6452l) interfaceC6456p;
        c6452l.getClass();
        this.f26393e = new C6449i(c6452l, c3950h);
    }

    @Override // p130ex.InterfaceC4354o
    /* JADX INFO: renamed from: a */
    public final Set mo11794a() {
        InterfaceC4354o[] interfaceC4354oArrM13427h = m13427h();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (InterfaceC4354o interfaceC4354o : interfaceC4354oArrM13427h) {
            AbstractC7337t.m15788r(linkedHashSet, interfaceC4354o.mo11794a());
        }
        linkedHashSet.addAll(this.f26392d.mo11794a());
        return linkedHashSet;
    }

    @Override // p130ex.InterfaceC4356q
    /* JADX INFO: renamed from: b */
    public final Collection mo11795b(C4345f kindFilter, Function1 function1) {
        AbstractC6405j.m14278f(kindFilter, "kindFilter");
        InterfaceC4354o[] interfaceC4354oArrM13427h = m13427h();
        Collection collectionMo11795b = this.f26392d.mo11795b(kindFilter, function1);
        for (InterfaceC4354o interfaceC4354o : interfaceC4354oArrM13427h) {
            collectionMo11795b = AbstractC11688ca.m20967a(collectionMo11795b, interfaceC4354o.mo11795b(kindFilter, function1));
        }
        return collectionMo11795b == null ? C7341x.f30923a : collectionMo11795b;
    }

    @Override // p130ex.InterfaceC4354o
    /* JADX INFO: renamed from: c */
    public final Collection mo11796c(C10473f name, InterfaceC13185a location) {
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(location, "location");
        m13428i(name, location);
        InterfaceC4354o[] interfaceC4354oArrM13427h = m13427h();
        this.f26392d.mo11796c(name, location);
        Collection collectionM20967a = C7339v.f30921a;
        for (InterfaceC4354o interfaceC4354o : interfaceC4354oArrM13427h) {
            collectionM20967a = AbstractC11688ca.m20967a(collectionM20967a, interfaceC4354o.mo11796c(name, location));
        }
        return collectionM20967a == null ? C7341x.f30923a : collectionM20967a;
    }

    @Override // p130ex.InterfaceC4354o
    /* JADX INFO: renamed from: d */
    public final Set mo11797d() {
        HashSet hashSetM19338a = AbstractC10086c8.m19338a(AbstractC7329l.m15685b(m13427h()));
        if (hashSetM19338a == null) {
            return null;
        }
        hashSetM19338a.addAll(this.f26392d.mo11797d());
        return hashSetM19338a;
    }

    @Override // p130ex.InterfaceC4356q
    /* JADX INFO: renamed from: e */
    public final InterfaceC9203i mo11798e(C10473f name, InterfaceC13185a location) {
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(location, "location");
        m13428i(name, location);
        C5890v c5890v = this.f26392d;
        c5890v.getClass();
        InterfaceC9203i interfaceC9203i = null;
        InterfaceC9196f interfaceC9196fM13479v = c5890v.m13479v(name, null);
        if (interfaceC9196fM13479v != null) {
            return interfaceC9196fM13479v;
        }
        for (InterfaceC4354o interfaceC4354o : m13427h()) {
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
        m13428i(name, location);
        InterfaceC4354o[] interfaceC4354oArrM13427h = m13427h();
        Collection collectionMo11799f = this.f26392d.mo11799f(name, location);
        for (InterfaceC4354o interfaceC4354o : interfaceC4354oArrM13427h) {
            collectionMo11799f = AbstractC11688ca.m20967a(collectionMo11799f, interfaceC4354o.mo11799f(name, location));
        }
        return collectionMo11799f == null ? C7341x.f30923a : collectionMo11799f;
    }

    @Override // p130ex.InterfaceC4354o
    /* JADX INFO: renamed from: g */
    public final Set mo11800g() {
        InterfaceC4354o[] interfaceC4354oArrM13427h = m13427h();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (InterfaceC4354o interfaceC4354o : interfaceC4354oArrM13427h) {
            AbstractC7337t.m15788r(linkedHashSet, interfaceC4354o.mo11800g());
        }
        linkedHashSet.addAll(this.f26392d.mo11800g());
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: h */
    public final InterfaceC4354o[] m13427h() {
        return (InterfaceC4354o[]) AbstractC11190md.m20489a(this.f26393e, f26389f[0]);
    }

    /* JADX INFO: renamed from: i */
    public final void m13428i(C10473f name, InterfaceC13185a location) {
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(location, "location");
        AbstractC12507le.m22023a(((C5480a) this.f26390b.f3519b).f25243n, location, this.f26391c, name);
    }

    public final String toString() {
        return "scope for " + this.f26391c;
    }
}
