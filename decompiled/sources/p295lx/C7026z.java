package p295lx;

import cz.C3604m;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import mx.C7398f;
import p130ex.InterfaceC4354o;
import p271kx.C6449i;
import p271kx.C6452l;
import p271kx.EnumC6451k;
import p271kx.InterfaceC6456p;

/* JADX INFO: renamed from: lx.z */
/* JADX INFO: loaded from: classes2.dex */
public final class C7026z extends AbstractC7022x {

    /* JADX INFO: renamed from: b */
    public final InterfaceC6456p f30124b;

    /* JADX INFO: renamed from: c */
    public final Function0 f30125c;

    /* JADX INFO: renamed from: d */
    public final C6449i f30126d;

    public C7026z(InterfaceC6456p storageManager, Function0 function0) {
        AbstractC6405j.m14278f(storageManager, "storageManager");
        this.f30124b = storageManager;
        this.f30125c = function0;
        this.f30126d = new C6449i((C6452l) storageManager, function0);
    }

    @Override // p295lx.AbstractC7022x
    /* JADX INFO: renamed from: O */
    public final InterfaceC4354o mo14019O() {
        return m15225u0().mo14019O();
    }

    @Override // p295lx.AbstractC7022x
    /* JADX INFO: renamed from: R */
    public final List mo15166R() {
        return m15225u0().mo15166R();
    }

    @Override // p295lx.AbstractC7022x
    /* JADX INFO: renamed from: a0 */
    public final C6993i0 mo15167a0() {
        return m15225u0().mo15167a0();
    }

    @Override // p295lx.AbstractC7022x
    /* JADX INFO: renamed from: i0 */
    public final InterfaceC7001m0 mo15168i0() {
        return m15225u0().mo15168i0();
    }

    @Override // p295lx.AbstractC7022x
    /* JADX INFO: renamed from: k0 */
    public final boolean mo15124k0() {
        return m15225u0().mo15124k0();
    }

    @Override // p295lx.AbstractC7022x
    /* JADX INFO: renamed from: n0 */
    public final AbstractC7022x mo14022z0(C7398f kotlinTypeRefiner) {
        AbstractC6405j.m14278f(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new C7026z(this.f30124b, new C3604m(11, kotlinTypeRefiner, this, false));
    }

    @Override // p295lx.AbstractC7022x
    /* JADX INFO: renamed from: s0 */
    public final AbstractC6978b1 mo15131s0() {
        AbstractC7022x abstractC7022xM15225u0 = m15225u0();
        while (abstractC7022xM15225u0 instanceof C7026z) {
            abstractC7022xM15225u0 = ((C7026z) abstractC7022xM15225u0).m15225u0();
        }
        AbstractC6405j.m14276d(abstractC7022xM15225u0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.UnwrappedType");
        return (AbstractC6978b1) abstractC7022xM15225u0;
    }

    public final String toString() {
        C6449i c6449i = this.f30126d;
        return (c6449i.f28232c == EnumC6451k.NOT_COMPUTED || c6449i.f28232c == EnumC6451k.COMPUTING) ? "<Not computed yet>" : m15225u0().toString();
    }

    /* JADX INFO: renamed from: u0 */
    public final AbstractC7022x m15225u0() {
        return (AbstractC7022x) this.f30126d.invoke();
    }
}
