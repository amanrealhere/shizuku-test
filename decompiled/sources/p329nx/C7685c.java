package p329nx;

import java.util.Collection;
import kotlin.jvm.internal.AbstractC6405j;
import p115e8.C4206c;
import p129ew.C4328o;
import p432rv.EnumC9187c;
import p432rv.EnumC9237z;
import p432rv.InterfaceC9181a;
import p432rv.InterfaceC9190d;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9209l;
import p432rv.InterfaceC9216o0;
import p432rv.InterfaceC9225t;
import p432rv.InterfaceC9227u;
import p488uv.AbstractC10461t;
import p488uv.C10444k0;
import p489uw.C10473f;
import sv.InterfaceC9542h;

/* JADX INFO: renamed from: nx.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C7685c extends C10444k0 {
    @Override // p488uv.AbstractC10461t
    /* JADX INFO: renamed from: a1 */
    public final C10444k0 mo16218m0(InterfaceC9209l newOwner, EnumC9237z enumC9237z, C4328o visibility, EnumC9187c kind) {
        AbstractC6405j.m14278f(newOwner, "newOwner");
        AbstractC6405j.m14278f(visibility, "visibility");
        AbstractC6405j.m14278f(kind, "kind");
        return this;
    }

    @Override // p488uv.C10444k0, p488uv.AbstractC10461t
    /* JADX INFO: renamed from: b1 */
    public final AbstractC10461t mo12642b1(EnumC9187c kind, InterfaceC9209l newOwner, InterfaceC9227u interfaceC9227u, InterfaceC9216o0 interfaceC9216o0, InterfaceC9542h annotations, C10473f c10473f) {
        AbstractC6405j.m14278f(newOwner, "newOwner");
        AbstractC6405j.m14278f(kind, "kind");
        AbstractC6405j.m14278f(annotations, "annotations");
        return this;
    }

    @Override // p488uv.AbstractC10461t, p432rv.InterfaceC9227u
    public final boolean isSuspend() {
        return false;
    }

    @Override // p488uv.AbstractC10461t, p432rv.InterfaceC9190d
    /* JADX INFO: renamed from: m0 */
    public final /* bridge */ /* synthetic */ InterfaceC9190d mo16218m0(InterfaceC9196f interfaceC9196f, EnumC9237z enumC9237z, C4328o c4328o, EnumC9187c enumC9187c) {
        mo16218m0(interfaceC9196f, enumC9237z, c4328o, enumC9187c);
        return this;
    }

    @Override // p488uv.AbstractC10461t, p432rv.InterfaceC9190d
    /* JADX INFO: renamed from: p0 */
    public final void mo16219p0(Collection overriddenDescriptors) {
        AbstractC6405j.m14278f(overriddenDescriptors, "overriddenDescriptors");
    }

    @Override // p488uv.AbstractC10461t, p432rv.InterfaceC9184b
    /* JADX INFO: renamed from: r */
    public final Object mo12655r(InterfaceC9181a interfaceC9181a) {
        return null;
    }

    @Override // p488uv.C10444k0, p488uv.AbstractC10461t, p432rv.InterfaceC9227u
    /* JADX INFO: renamed from: v0 */
    public final InterfaceC9225t mo16220v0() {
        return new C4206c(23, this);
    }
}
