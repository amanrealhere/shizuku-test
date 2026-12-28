package mx;

import kotlin.jvm.internal.AbstractC6405j;
import p295lx.AbstractC6977b0;
import p295lx.AbstractC6979c;
import p295lx.C6999l0;
import p295lx.C7021w0;
import p295lx.EnumC6981c1;
import p360ox.InterfaceC8062d;
import p360ox.InterfaceC8063e;

/* JADX INFO: renamed from: mx.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C7393a extends AbstractC6979c {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC7394b f31014a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C7021w0 f31015b;

    public C7393a(InterfaceC7394b interfaceC7394b, C7021w0 c7021w0) {
        this.f31014a = interfaceC7394b;
        this.f31015b = c7021w0;
    }

    @Override // p295lx.AbstractC6979c
    /* JADX INFO: renamed from: E */
    public final InterfaceC8063e mo15165E(C6999l0 state, InterfaceC8062d type) {
        AbstractC6405j.m14278f(state, "state");
        AbstractC6405j.m14278f(type, "type");
        InterfaceC7394b interfaceC7394b = this.f31014a;
        AbstractC6977b0 abstractC6977b0Mo15857m0 = interfaceC7394b.mo15857m0(this.f31015b.m15221g(interfaceC7394b.mo15823P(type), EnumC6981c1.INVARIANT));
        AbstractC6405j.m14275c(abstractC6977b0Mo15857m0);
        return abstractC6977b0Mo15857m0;
    }
}
