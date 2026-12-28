package p382q0;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p080d1.C3714t;
import p131ey.InterfaceC4390k;
import p134f0.C4454a;
import p134f0.C4455b;
import p134f0.C4456c;
import p134f0.C4457d;
import p134f0.C4458e;
import p134f0.C4459f;
import p134f0.C4460g;
import p134f0.C4463j;
import p134f0.C4464k;
import p134f0.C4465l;
import p134f0.InterfaceC4461h;

/* JADX INFO: renamed from: q0.s */
/* JADX INFO: loaded from: classes.dex */
public final class C8439s implements InterfaceC4390k {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f35813a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C3714t f35814b;

    public /* synthetic */ C8439s(C3714t c3714t, int i11) {
        this.f35813a = i11;
        this.f35814b = c3714t;
    }

    @Override // p131ey.InterfaceC4390k
    /* JADX INFO: renamed from: h */
    public final Object mo2071h(Object obj, Continuation continuation) {
        switch (this.f35813a) {
            case 0:
                InterfaceC4461h interfaceC4461h = (InterfaceC4461h) obj;
                boolean z9 = interfaceC4461h instanceof C4459f;
                C3714t c3714t = this.f35814b;
                if (z9) {
                    c3714t.add(interfaceC4461h);
                } else if (interfaceC4461h instanceof C4460g) {
                    c3714t.remove(((C4460g) interfaceC4461h).f21986a);
                } else if (interfaceC4461h instanceof C4457d) {
                    c3714t.add(interfaceC4461h);
                } else if (interfaceC4461h instanceof C4458e) {
                    c3714t.remove(((C4458e) interfaceC4461h).f21985a);
                } else if (interfaceC4461h instanceof C4464k) {
                    c3714t.add(interfaceC4461h);
                } else if (interfaceC4461h instanceof C4465l) {
                    c3714t.remove(((C4465l) interfaceC4461h).f21990a);
                } else if (interfaceC4461h instanceof C4463j) {
                    c3714t.remove(((C4463j) interfaceC4461h).f21988a);
                }
                break;
            default:
                InterfaceC4461h interfaceC4461h2 = (InterfaceC4461h) obj;
                boolean z11 = interfaceC4461h2 instanceof C4464k;
                C3714t c3714t2 = this.f35814b;
                if (z11) {
                    c3714t2.add(interfaceC4461h2);
                } else if (interfaceC4461h2 instanceof C4465l) {
                    c3714t2.remove(((C4465l) interfaceC4461h2).f21990a);
                } else if (interfaceC4461h2 instanceof C4463j) {
                    c3714t2.remove(((C4463j) interfaceC4461h2).f21988a);
                } else if (interfaceC4461h2 instanceof C4455b) {
                    c3714t2.add(interfaceC4461h2);
                } else if (interfaceC4461h2 instanceof C4456c) {
                    c3714t2.remove(((C4456c) interfaceC4461h2).f21984a);
                } else if (interfaceC4461h2 instanceof C4454a) {
                    c3714t2.remove(((C4454a) interfaceC4461h2).f21983a);
                }
                break;
        }
        return Unit.f28134a;
    }
}
