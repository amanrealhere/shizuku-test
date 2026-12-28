package p295lx;

import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.C7339v;
import p081d2.C3735d0;
import p106dy.C4075x;
import p358ov.AbstractC8039i;
import p360ox.InterfaceC8066h;
import p432rv.InterfaceC9203i;
import p474u9.AbstractC10130g8;

/* JADX INFO: renamed from: lx.w */
/* JADX INFO: loaded from: classes2.dex */
public final class C7020w implements InterfaceC7001m0, InterfaceC8066h {

    /* JADX INFO: renamed from: a */
    public AbstractC7022x f30114a;

    /* JADX INFO: renamed from: b */
    public final LinkedHashSet f30115b;

    /* JADX INFO: renamed from: c */
    public final int f30116c;

    public C7020w(AbstractCollection typesToIntersect) {
        AbstractC6405j.m14278f(typesToIntersect, "typesToIntersect");
        typesToIntersect.isEmpty();
        LinkedHashSet linkedHashSet = new LinkedHashSet(typesToIntersect);
        this.f30115b = linkedHashSet;
        this.f30116c = linkedHashSet.hashCode();
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC6977b0 m15212b() {
        C6993i0.f30074b.getClass();
        return AbstractC6979c.m15161w(C6993i0.f30075c, this, C7339v.f30921a, false, AbstractC10130g8.m19374a("member scope for intersection type", this.f30115b), new C4075x(15, this));
    }

    /* JADX INFO: renamed from: c */
    public final String m15213c(Function1 getProperTypeRelatedToStringify) {
        AbstractC6405j.m14278f(getProperTypeRelatedToStringify, "getProperTypeRelatedToStringify");
        return AbstractC7332o.m15727O(AbstractC7332o.m15754p0(this.f30115b, new C3735d0(2, getProperTypeRelatedToStringify)), " & ", "{", ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT, new C4075x(14, getProperTypeRelatedToStringify), 24);
    }

    @Override // p295lx.InterfaceC7001m0
    /* JADX INFO: renamed from: e */
    public final AbstractC8039i mo15129e() {
        AbstractC8039i abstractC8039iMo15129e = ((AbstractC7022x) this.f30115b.iterator().next()).mo15168i0().mo15129e();
        AbstractC6405j.m14277e(abstractC8039iMo15129e, "getBuiltIns(...)");
        return abstractC8039iMo15129e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7020w)) {
            return false;
        }
        return AbstractC6405j.m14274b(this.f30115b, ((C7020w) obj).f30115b);
    }

    @Override // p295lx.InterfaceC7001m0
    /* JADX INFO: renamed from: f */
    public final InterfaceC9203i mo13435f() {
        return null;
    }

    @Override // p295lx.InterfaceC7001m0
    /* JADX INFO: renamed from: g */
    public final Collection mo15193g() {
        return this.f30115b;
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

    public final int hashCode() {
        return this.f30116c;
    }

    public final String toString() {
        return m15213c(C7018v.f30112b);
    }
}
