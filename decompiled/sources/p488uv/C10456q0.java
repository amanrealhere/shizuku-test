package p488uv;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6866o;
import p295lx.AbstractC7022x;
import p378pv.C8279g;
import p432rv.InterfaceC9184b;
import p432rv.InterfaceC9216o0;
import p489uw.C10473f;
import p522w9.AbstractC11248pe;
import sv.InterfaceC9542h;

/* JADX INFO: renamed from: uv.q0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C10456q0 extends C10458r0 {

    /* JADX INFO: renamed from: Y */
    public final C6866o f41795Y;

    public C10456q0(InterfaceC9184b interfaceC9184b, C10458r0 c10458r0, int i11, InterfaceC9542h interfaceC9542h, C10473f c10473f, AbstractC7022x abstractC7022x, boolean z9, boolean z11, boolean z12, AbstractC7022x abstractC7022x2, InterfaceC9216o0 interfaceC9216o0, Function0 function0) {
        super(interfaceC9184b, c10458r0, i11, interfaceC9542h, c10473f, abstractC7022x, z9, z11, z12, abstractC7022x2, interfaceC9216o0);
        this.f41795Y = AbstractC11248pe.m20529b(function0);
    }

    @Override // p488uv.C10458r0
    /* JADX INFO: renamed from: Z0 */
    public final C10458r0 mo19733Z0(C8279g c8279g, C10473f c10473f, int i11) {
        InterfaceC9542h annotations = getAnnotations();
        AbstractC6405j.m14277e(annotations, "<get-annotations>(...)");
        AbstractC7022x type = getType();
        AbstractC6405j.m14277e(type, "getType(...)");
        return new C10456q0(c8279g, null, i11, annotations, c10473f, type, m19734a1(), this.f41797L, this.f41798M, this.f41799Q, InterfaceC9216o0.f38079L0, new C10454p0(0, this));
    }
}
