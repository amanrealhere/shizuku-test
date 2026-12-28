package p295lx;

import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import p130ex.InterfaceC4354o;
import p360ox.InterfaceC8062d;
import p533ww.C11539k;

/* JADX INFO: renamed from: lx.r */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7010r extends AbstractC6978b1 implements InterfaceC8062d {

    /* JADX INFO: renamed from: b */
    public final AbstractC6977b0 f30101b;

    /* JADX INFO: renamed from: c */
    public final AbstractC6977b0 f30102c;

    public AbstractC7010r(AbstractC6977b0 lowerBound, AbstractC6977b0 upperBound) {
        AbstractC6405j.m14278f(lowerBound, "lowerBound");
        AbstractC6405j.m14278f(upperBound, "upperBound");
        this.f30101b = lowerBound;
        this.f30102c = upperBound;
    }

    /* JADX INFO: renamed from: C0 */
    public abstract AbstractC6977b0 mo14017C0();

    /* JADX INFO: renamed from: E0 */
    public abstract String mo14018E0(C11539k c11539k, C11539k c11539k2);

    @Override // p295lx.AbstractC7022x
    /* JADX INFO: renamed from: O */
    public InterfaceC4354o mo14019O() {
        return mo14017C0().mo14019O();
    }

    @Override // p295lx.AbstractC7022x
    /* JADX INFO: renamed from: R */
    public final List mo15166R() {
        return mo14017C0().mo15166R();
    }

    @Override // p295lx.AbstractC7022x
    /* JADX INFO: renamed from: a0 */
    public final C6993i0 mo15167a0() {
        return mo14017C0().mo15167a0();
    }

    @Override // p295lx.AbstractC7022x
    /* JADX INFO: renamed from: i0 */
    public final InterfaceC7001m0 mo15168i0() {
        return mo14017C0().mo15168i0();
    }

    @Override // p295lx.AbstractC7022x
    /* JADX INFO: renamed from: k0 */
    public final boolean mo15124k0() {
        return mo14017C0().mo15124k0();
    }

    public String toString() {
        return C11539k.f44597e.m20766X(this);
    }
}
