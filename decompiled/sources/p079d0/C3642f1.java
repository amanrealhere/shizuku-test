package p079d0;

import aq.C0725b;
import com.google.protobuf.EnumC1814f0;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import p023b0.C0960d;
import p041c1.AbstractC1329n;
import p108e0.InterfaceC4157x0;
import p134f0.C4462i;
import p450t0.C9618a0;
import p450t0.C9629d;
import p450t0.C9691x0;
import p504vm.C10762a;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: d0.f1 */
/* JADX INFO: loaded from: classes.dex */
public final class C3642f1 implements InterfaceC4157x0 {

    /* JADX INFO: renamed from: L */
    public static final C0725b f19627L;

    /* JADX INFO: renamed from: a */
    public final C9691x0 f19629a;

    /* JADX INFO: renamed from: e */
    public float f19633e;

    /* JADX INFO: renamed from: b */
    public final C9691x0 f19630b = C9629d.m18747E(0);

    /* JADX INFO: renamed from: c */
    public final C4462i f19631c = new C4462i();

    /* JADX INFO: renamed from: d */
    public final C9691x0 f19632d = C9629d.m18747E(EnumC1814f0.EDITION_MAX_VALUE);

    /* JADX INFO: renamed from: f */
    public final C10762a f19634f = new C10762a(new C0960d(7, this));

    /* JADX INFO: renamed from: s */
    public final C9618a0 f19635s = C9629d.m18784y(new C3639e1(this, 1));

    /* JADX INFO: renamed from: H */
    public final C9618a0 f19628H = C9629d.m18784y(new C3639e1(this, 0));

    static {
        C3653k c3653k = C3653k.f19673e;
        C0725b c0725b = AbstractC1329n.f5463a;
        f19627L = new C0725b(C3636d1.f19608b, c3653k);
    }

    public C3642f1(int i11) {
        this.f19629a = C9629d.m18747E(i11);
    }

    @Override // p108e0.InterfaceC4157x0
    /* JADX INFO: renamed from: b */
    public final boolean mo10865b() {
        return this.f19634f.mo10865b();
    }

    @Override // p108e0.InterfaceC4157x0
    /* JADX INFO: renamed from: f */
    public final Object mo10866f(EnumC3670s0 enumC3670s0, Function2 function2, AbstractC9529c abstractC9529c) {
        Object objMo10866f = this.f19634f.mo10866f(enumC3670s0, function2, abstractC9529c);
        return objMo10866f == EnumC9174a.COROUTINE_SUSPENDED ? objMo10866f : Unit.f28134a;
    }

    @Override // p108e0.InterfaceC4157x0
    /* JADX INFO: renamed from: k */
    public final boolean mo10867k() {
        return ((Boolean) this.f19628H.getValue()).booleanValue();
    }

    @Override // p108e0.InterfaceC4157x0
    /* JADX INFO: renamed from: l */
    public final boolean mo10868l() {
        return ((Boolean) this.f19635s.getValue()).booleanValue();
    }

    @Override // p108e0.InterfaceC4157x0
    /* JADX INFO: renamed from: m */
    public final float mo10869m(float f11) {
        return this.f19634f.mo10869m(f11);
    }
}
