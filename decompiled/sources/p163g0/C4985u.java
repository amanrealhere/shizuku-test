package p163g0;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p025b2.InterfaceC0983c;
import p025b2.InterfaceC0987g;

/* JADX INFO: renamed from: g0.u */
/* JADX INFO: loaded from: classes.dex */
public final class C4985u implements InterfaceC0983c {

    /* JADX INFO: renamed from: a */
    public final Function1 f23551a;

    /* JADX INFO: renamed from: b */
    public InterfaceC4996z0 f23552b;

    public C4985u(Function1 function1) {
        this.f23551a = function1;
    }

    @Override // p025b2.InterfaceC0983c
    /* JADX INFO: renamed from: e */
    public final void mo2534e(InterfaceC0987g interfaceC0987g) {
        InterfaceC4996z0 interfaceC4996z0 = (InterfaceC4996z0) interfaceC0987g.mo2538d(AbstractC4948c1.f23465a);
        if (AbstractC6405j.m14274b(interfaceC4996z0, this.f23552b)) {
            return;
        }
        this.f23552b = interfaceC4996z0;
        this.f23551a.invoke(interfaceC4996z0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4985u) && ((C4985u) obj).f23551a == this.f23551a;
    }

    public final int hashCode() {
        return this.f23551a.hashCode();
    }
}
