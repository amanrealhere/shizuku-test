package p295lx;

import kotlin.jvm.internal.AbstractC6405j;
import p432rv.InterfaceC9203i;
import p432rv.InterfaceC9224s0;

/* JADX INFO: renamed from: lx.u */
/* JADX INFO: loaded from: classes2.dex */
public final class C7016u extends AbstractC7013s0 {

    /* JADX INFO: renamed from: b */
    public final InterfaceC9224s0[] f30109b;

    /* JADX INFO: renamed from: c */
    public final AbstractC7007p0[] f30110c;

    /* JADX INFO: renamed from: d */
    public final boolean f30111d;

    public C7016u(InterfaceC9224s0[] parameters, AbstractC7007p0[] arguments, boolean z9) {
        AbstractC6405j.m14278f(parameters, "parameters");
        AbstractC6405j.m14278f(arguments, "arguments");
        this.f30109b = parameters;
        this.f30110c = arguments;
        this.f30111d = z9;
    }

    @Override // p295lx.AbstractC7013s0
    /* JADX INFO: renamed from: b */
    public final boolean mo15209b() {
        return this.f30111d;
    }

    @Override // p295lx.AbstractC7013s0
    /* JADX INFO: renamed from: d */
    public final AbstractC7007p0 mo14011d(AbstractC7022x abstractC7022x) {
        InterfaceC9203i interfaceC9203iMo13435f = abstractC7022x.mo15168i0().mo13435f();
        InterfaceC9224s0 interfaceC9224s0 = interfaceC9203iMo13435f instanceof InterfaceC9224s0 ? (InterfaceC9224s0) interfaceC9203iMo13435f : null;
        if (interfaceC9224s0 != null) {
            int index = interfaceC9224s0.getIndex();
            InterfaceC9224s0[] interfaceC9224s0Arr = this.f30109b;
            if (index < interfaceC9224s0Arr.length && AbstractC6405j.m14274b(interfaceC9224s0Arr[index].mo13451s(), interfaceC9224s0.mo13451s())) {
                return this.f30110c[index];
            }
        }
        return null;
    }

    @Override // p295lx.AbstractC7013s0
    /* JADX INFO: renamed from: e */
    public final boolean mo15198e() {
        return this.f30110c.length == 0;
    }
}
