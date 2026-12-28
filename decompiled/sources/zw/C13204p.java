package zw;

import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6866o;
import mu.AbstractC7332o;
import mu.C7339v;
import p295lx.AbstractC6979c;
import p295lx.C6993i0;
import p295lx.InterfaceC7001m0;
import p329nx.C7694l;
import p329nx.EnumC7690h;
import p358ov.AbstractC8039i;
import p432rv.InterfaceC9203i;
import p522w9.AbstractC11248pe;

/* JADX INFO: renamed from: zw.p */
/* JADX INFO: loaded from: classes2.dex */
public final class C13204p implements InterfaceC7001m0 {

    /* JADX INFO: renamed from: a */
    public final Set f48436a;

    /* JADX INFO: renamed from: b */
    public final C6866o f48437b;

    public C13204p(Set set) {
        C6993i0.f30074b.getClass();
        C6993i0 attributes = C6993i0.f30075c;
        AbstractC6405j.m14278f(attributes, "attributes");
        AbstractC6979c.m15160v(C7694l.m16249a(EnumC7690h.INTEGER_LITERAL_TYPE_SCOPE, true, "unknown integer literal type"), C7339v.f30921a, attributes, this, false);
        this.f48437b = AbstractC11248pe.m20529b(new C13200l());
        this.f48436a = set;
    }

    @Override // p295lx.InterfaceC7001m0
    /* JADX INFO: renamed from: e */
    public final AbstractC8039i mo15129e() {
        throw null;
    }

    @Override // p295lx.InterfaceC7001m0
    /* JADX INFO: renamed from: f */
    public final InterfaceC9203i mo13435f() {
        return null;
    }

    @Override // p295lx.InterfaceC7001m0
    /* JADX INFO: renamed from: g */
    public final Collection mo15193g() {
        return (List) this.f48437b.getValue();
    }

    @Override // p295lx.InterfaceC7001m0
    public final List getParameters() {
        return C7339v.f30921a;
    }

    @Override // p295lx.InterfaceC7001m0
    /* JADX INFO: renamed from: h */
    public final boolean mo13436h() {
        return false;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("IntegerLiteralType");
        sb2.append("[" + AbstractC7332o.m15727O(this.f48436a, ",", null, null, C13201m.f48434a, 30) + ']');
        return sb2.toString();
    }
}
