package p225iw;

import aq.C0726b0;
import cz.C3604m;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7339v;
import mu.C7341x;
import p008a7.C0158t0;
import p130ex.C4345f;
import p130ex.C4351l;
import p201hw.C5480a;
import p271kx.C6448h;
import p271kx.C6450j;
import p271kx.C6452l;
import p271kx.InterfaceC6456p;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9203i;
import p432rv.InterfaceC9209l;
import p489uw.AbstractC10475h;
import p489uw.C10473f;
import p564xv.C12122o;
import p564xv.C12132y;
import p622zv.InterfaceC13185a;
import rw.C9243e;

/* JADX INFO: renamed from: iw.v */
/* JADX INFO: loaded from: classes2.dex */
public final class C5890v extends AbstractC5872e0 {

    /* JADX INFO: renamed from: n */
    public final C12132y f26467n;

    /* JADX INFO: renamed from: o */
    public final C5885q f26468o;

    /* JADX INFO: renamed from: p */
    public final C6448h f26469p;

    /* JADX INFO: renamed from: q */
    public final C6450j f26470q;

    public C5890v(C0726b0 c0726b0, C12132y c12132y, C5885q c5885q) {
        super(c0726b0, null);
        this.f26467n = c12132y;
        this.f26468o = c5885q;
        InterfaceC6456p interfaceC6456p = ((C5480a) c0726b0.f3519b).f25230a;
        C3604m c3604m = new C3604m(6, c0726b0, this, false);
        C6452l c6452l = (C6452l) interfaceC6456p;
        c6452l.getClass();
        this.f26469p = new C6448h(c6452l, c3604m);
        this.f26470q = ((C6452l) interfaceC6456p).m14339c(new C0158t0(4, this, c0726b0));
    }

    @Override // p225iw.AbstractC5864a0, p130ex.AbstractC4355p, p130ex.InterfaceC4356q
    /* JADX INFO: renamed from: b */
    public final Collection mo11795b(C4345f kindFilter, Function1 function1) {
        AbstractC6405j.m14278f(kindFilter, "kindFilter");
        if (!kindFilter.m11802a(C4345f.f21694l | C4345f.f21687e)) {
            return C7339v.f30921a;
        }
        Iterable iterable = (Iterable) this.f26375d.invoke();
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            InterfaceC9209l interfaceC9209l = (InterfaceC9209l) obj;
            if (interfaceC9209l instanceof InterfaceC9196f) {
                C10473f name = ((InterfaceC9196f) interfaceC9209l).getName();
                AbstractC6405j.m14277e(name, "getName(...)");
                if (((Boolean) function1.invoke(name)).booleanValue()) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    @Override // p225iw.AbstractC5864a0, p130ex.AbstractC4355p, p130ex.InterfaceC4354o
    /* JADX INFO: renamed from: c */
    public final Collection mo11796c(C10473f name, InterfaceC13185a location) {
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(location, "location");
        return C7339v.f30921a;
    }

    @Override // p130ex.AbstractC4355p, p130ex.InterfaceC4356q
    /* JADX INFO: renamed from: e */
    public final InterfaceC9203i mo11798e(C10473f name, InterfaceC13185a location) {
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(location, "location");
        return m13479v(name, null);
    }

    @Override // p225iw.AbstractC5864a0
    /* JADX INFO: renamed from: h */
    public final Set mo13415h(C4345f kindFilter, Function1 function1) {
        AbstractC6405j.m14278f(kindFilter, "kindFilter");
        if (!kindFilter.m11802a(C4345f.f21687e)) {
            return C7341x.f30923a;
        }
        Set set = (Set) this.f26469p.invoke();
        if (set == null) {
            this.f26467n.getClass();
            return new LinkedHashSet();
        }
        HashSet hashSet = new HashSet();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            hashSet.add(C10473f.m19773e((String) it.next()));
        }
        return hashSet;
    }

    @Override // p225iw.AbstractC5864a0
    /* JADX INFO: renamed from: i */
    public final Set mo13416i(C4345f kindFilter, C4351l c4351l) {
        AbstractC6405j.m14278f(kindFilter, "kindFilter");
        return C7341x.f30923a;
    }

    @Override // p225iw.AbstractC5864a0
    /* JADX INFO: renamed from: k */
    public final InterfaceC5867c mo13418k() {
        return C5865b.f26384a;
    }

    @Override // p225iw.AbstractC5864a0
    /* JADX INFO: renamed from: m */
    public final void mo13419m(LinkedHashSet linkedHashSet, C10473f name) {
        AbstractC6405j.m14278f(name, "name");
    }

    @Override // p225iw.AbstractC5864a0
    /* JADX INFO: renamed from: o */
    public final Set mo13421o(C4345f kindFilter) {
        AbstractC6405j.m14278f(kindFilter, "kindFilter");
        return C7341x.f30923a;
    }

    @Override // p225iw.AbstractC5864a0
    /* JADX INFO: renamed from: q */
    public final InterfaceC9209l mo13423q() {
        return this.f26468o;
    }

    /* JADX INFO: renamed from: v */
    public final InterfaceC9196f m13479v(C10473f name, C12122o c12122o) {
        C10473f c10473f = AbstractC10475h.f41896a;
        AbstractC6405j.m14278f(name, "name");
        String strM19776b = name.m19776b();
        AbstractC6405j.m14277e(strM19776b, "asString(...)");
        if (strM19776b.length() <= 0 || name.f41893b) {
            return null;
        }
        Set set = (Set) this.f26469p.invoke();
        if (c12122o == null && set != null && !set.contains(name.m19776b())) {
            return null;
        }
        return (InterfaceC9196f) this.f26470q.invoke(new C5886r(name, c12122o));
    }

    /* JADX INFO: renamed from: w */
    public final C9243e m13480w() {
        ((C5480a) this.f26373b.f3519b).f25233d.m16199c().f25283c.getClass();
        return C9243e.f38160g;
    }
}
