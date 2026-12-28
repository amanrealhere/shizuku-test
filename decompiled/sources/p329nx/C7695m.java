package p329nx;

import java.util.Collection;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p130ex.C4345f;
import p432rv.InterfaceC9203i;
import p489uw.C10473f;
import p622zv.InterfaceC13185a;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: nx.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C7695m extends C7689g {
    @Override // p329nx.C7689g, p130ex.InterfaceC4354o
    /* JADX INFO: renamed from: a */
    public final Set mo11794a() {
        throw new IllegalStateException();
    }

    @Override // p329nx.C7689g, p130ex.InterfaceC4356q
    /* JADX INFO: renamed from: b */
    public final Collection mo11795b(C4345f kindFilter, Function1 function1) {
        AbstractC6405j.m14278f(kindFilter, "kindFilter");
        throw new IllegalStateException(this.f32159b);
    }

    @Override // p329nx.C7689g, p130ex.InterfaceC4354o
    /* JADX INFO: renamed from: c */
    public final /* bridge */ /* synthetic */ Collection mo11796c(C10473f c10473f, InterfaceC13185a interfaceC13185a) {
        mo11796c(c10473f, interfaceC13185a);
        throw null;
    }

    @Override // p329nx.C7689g, p130ex.InterfaceC4354o
    /* JADX INFO: renamed from: d */
    public final Set mo11797d() {
        throw new IllegalStateException();
    }

    @Override // p329nx.C7689g, p130ex.InterfaceC4356q
    /* JADX INFO: renamed from: e */
    public final InterfaceC9203i mo11798e(C10473f name, InterfaceC13185a location) {
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(location, "location");
        throw new IllegalStateException(this.f32159b + ", required name: " + name);
    }

    @Override // p329nx.C7689g, p130ex.InterfaceC4354o
    /* JADX INFO: renamed from: f */
    public final /* bridge */ /* synthetic */ Collection mo11799f(C10473f c10473f, InterfaceC13185a interfaceC13185a) {
        mo11799f(c10473f, interfaceC13185a);
        throw null;
    }

    @Override // p329nx.C7689g, p130ex.InterfaceC4354o
    /* JADX INFO: renamed from: g */
    public final Set mo11800g() {
        throw new IllegalStateException();
    }

    @Override // p329nx.C7689g
    /* JADX INFO: renamed from: h */
    public final Set mo11799f(C10473f name, InterfaceC13185a location) {
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(location, "location");
        throw new IllegalStateException(this.f32159b + ", required name: " + name);
    }

    @Override // p329nx.C7689g
    /* JADX INFO: renamed from: i */
    public final Set mo11796c(C10473f name, InterfaceC13185a location) {
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(location, "location");
        throw new IllegalStateException(this.f32159b + ", required name: " + name);
    }

    @Override // p329nx.C7689g
    public final String toString() {
        return AbstractC8471a.m17550k(new StringBuilder("ThrowingScope{"), this.f32159b, '}');
    }
}
