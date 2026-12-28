package p295lx;

import java.util.List;
import mx.C7398f;
import mx.C7405m;
import p130ex.InterfaceC4354o;
import p360ox.InterfaceC8062d;
import sv.InterfaceC9535a;
import sv.InterfaceC9542h;

/* JADX INFO: renamed from: lx.x */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7022x implements InterfaceC9535a, InterfaceC8062d {

    /* JADX INFO: renamed from: a */
    public int f30119a;

    /* JADX INFO: renamed from: O */
    public abstract InterfaceC4354o mo14019O();

    /* JADX INFO: renamed from: R */
    public abstract List mo15166R();

    /* JADX INFO: renamed from: a0 */
    public abstract C6993i0 mo15167a0();

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AbstractC7022x)) {
            return false;
        }
        AbstractC7022x abstractC7022x = (AbstractC7022x) obj;
        if (mo15124k0() == abstractC7022x.mo15124k0()) {
            return AbstractC6979c.m15164z(C7405m.f31036a, mo15131s0(), abstractC7022x.mo15131s0());
        }
        return false;
    }

    @Override // sv.InterfaceC9535a
    public final InterfaceC9542h getAnnotations() {
        return AbstractC6992i.m15200a(mo15167a0());
    }

    public final int hashCode() {
        int iHashCode;
        int i11 = this.f30119a;
        if (i11 != 0) {
            return i11;
        }
        if (AbstractC6979c.m15149k(this)) {
            iHashCode = super.hashCode();
        } else {
            iHashCode = (mo15124k0() ? 1 : 0) + ((mo15166R().hashCode() + (mo15168i0().hashCode() * 31)) * 31);
        }
        this.f30119a = iHashCode;
        return iHashCode;
    }

    /* JADX INFO: renamed from: i0 */
    public abstract InterfaceC7001m0 mo15168i0();

    /* JADX INFO: renamed from: k0 */
    public abstract boolean mo15124k0();

    /* JADX INFO: renamed from: n0 */
    public abstract AbstractC7022x mo14020n0(C7398f c7398f);

    /* JADX INFO: renamed from: s0 */
    public abstract AbstractC6978b1 mo15131s0();
}
