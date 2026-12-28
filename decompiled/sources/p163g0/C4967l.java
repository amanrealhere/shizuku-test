package p163g0;

import java.util.List;
import mu.C7340w;
import p003a2.InterfaceC0035i0;
import p003a2.InterfaceC0037j0;
import p003a2.InterfaceC0039k0;
import p494v2.C10640a;

/* JADX INFO: renamed from: g0.l */
/* JADX INFO: loaded from: classes.dex */
public final class C4967l implements InterfaceC0035i0 {

    /* JADX INFO: renamed from: b */
    public static final C4967l f23502b = new C4967l(0);

    /* JADX INFO: renamed from: c */
    public static final C4967l f23503c = new C4967l(1);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f23504a;

    public /* synthetic */ C4967l(int i11) {
        this.f23504a = i11;
    }

    @Override // p003a2.InterfaceC0035i0
    /* JADX INFO: renamed from: a */
    public final InterfaceC0037j0 mo56a(InterfaceC0039k0 interfaceC0039k0, List list, long j11) {
        switch (this.f23504a) {
            case 0:
                return interfaceC0039k0.mo109U(C10640a.m19967j(j11), C10640a.m19966i(j11), C7340w.f30922a, C4965k.f23496c);
            default:
                return interfaceC0039k0.mo109U(C10640a.m19963f(j11) ? C10640a.m19965h(j11) : 0, C10640a.m19962e(j11) ? C10640a.m19964g(j11) : 0, C7340w.f30922a, C4965k.f23498e);
        }
    }
}
