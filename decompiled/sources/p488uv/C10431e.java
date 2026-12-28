package p488uv;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import p038bx.AbstractC1226e;
import p251jx.C6228u;
import p295lx.InterfaceC7001m0;
import p358ov.AbstractC8039i;
import p432rv.InterfaceC9203i;

/* JADX INFO: renamed from: uv.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C10431e implements InterfaceC7001m0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC10433f f41701a;

    public C10431e(AbstractC10433f abstractC10433f) {
        this.f41701a = abstractC10433f;
    }

    @Override // p295lx.InterfaceC7001m0
    /* JADX INFO: renamed from: e */
    public final AbstractC8039i mo15129e() {
        return AbstractC1226e.m2944e(this.f41701a);
    }

    @Override // p295lx.InterfaceC7001m0
    /* JADX INFO: renamed from: f */
    public final InterfaceC9203i mo13435f() {
        return this.f41701a;
    }

    @Override // p295lx.InterfaceC7001m0
    /* JADX INFO: renamed from: g */
    public final Collection mo15193g() {
        Collection collectionMo15193g = ((C6228u) this.f41701a).m14052b1().mo15168i0().mo15193g();
        AbstractC6405j.m14277e(collectionMo15193g, "getSupertypes(...)");
        return collectionMo15193g;
    }

    @Override // p295lx.InterfaceC7001m0
    public final List getParameters() {
        List list = ((C6228u) this.f41701a).f27640j2;
        if (list != null) {
            return list;
        }
        AbstractC6405j.m14283k("typeConstructorParameters");
        throw null;
    }

    @Override // p295lx.InterfaceC7001m0
    /* JADX INFO: renamed from: h */
    public final boolean mo13436h() {
        return true;
    }

    public final String toString() {
        return "[typealias " + this.f41701a.getName().m19776b() + ']';
    }
}
