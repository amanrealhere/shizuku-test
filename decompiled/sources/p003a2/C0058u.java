package p003a2;

import kotlin.jvm.functions.Function3;
import p042c2.InterfaceC1483y;
import p135f1.AbstractC4518k;
import p494v2.C10640a;

/* JADX INFO: renamed from: a2.u */
/* JADX INFO: loaded from: classes.dex */
public final class C0058u extends AbstractC4518k implements InterfaceC1483y {

    /* JADX INFO: renamed from: Z */
    public Function3 f114Z;

    @Override // p042c2.InterfaceC1483y
    /* JADX INFO: renamed from: e */
    public final InterfaceC0037j0 mo136e(InterfaceC0039k0 interfaceC0039k0, InterfaceC0032h0 interfaceC0032h0, long j11) {
        return (InterfaceC0037j0) this.f114Z.invoke(interfaceC0039k0, interfaceC0032h0, new C10640a(j11));
    }

    public final String toString() {
        return "LayoutModifierImpl(measureBlock=" + this.f114Z + ')';
    }
}
