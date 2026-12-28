package p163g0;

import com.samsung.android.ocr.AbstractC2834b;
import java.util.List;
import kotlin.jvm.internal.C6413r;
import mu.C7340w;
import p003a2.AbstractC0055s0;
import p003a2.InterfaceC0032h0;
import p003a2.InterfaceC0035i0;
import p003a2.InterfaceC0037j0;
import p003a2.InterfaceC0039k0;
import p135f1.C4511d;
import p494v2.C10640a;

/* JADX INFO: renamed from: g0.p */
/* JADX INFO: loaded from: classes.dex */
public final class C4975p implements InterfaceC0035i0 {

    /* JADX INFO: renamed from: a */
    public final C4511d f23530a;

    /* JADX INFO: renamed from: b */
    public final boolean f23531b;

    public C4975p(C4511d c4511d, boolean z9) {
        this.f23530a = c4511d;
        this.f23531b = z9;
    }

    @Override // p003a2.InterfaceC0035i0
    /* JADX INFO: renamed from: a */
    public final InterfaceC0037j0 mo56a(InterfaceC0039k0 interfaceC0039k0, List list, long j11) {
        boolean zIsEmpty = list.isEmpty();
        C7340w c7340w = C7340w.f30922a;
        if (zIsEmpty) {
            return interfaceC0039k0.mo109U(C10640a.m19967j(j11), C10640a.m19966i(j11), c7340w, C4965k.f23497d);
        }
        long jM19958a = this.f23531b ? j11 : C10640a.m19958a(j11, 0, 0, 0, 0, 10);
        if (list.size() == 1) {
            InterfaceC0032h0 interfaceC0032h0 = (InterfaceC0032h0) list.get(0);
            interfaceC0032h0.mo89B();
            AbstractC0055s0 abstractC0055s0Mo94z = interfaceC0032h0.mo94z(jM19958a);
            int iMax = Math.max(C10640a.m19967j(j11), abstractC0055s0Mo94z.f104a);
            int iMax2 = Math.max(C10640a.m19966i(j11), abstractC0055s0Mo94z.f105b);
            return interfaceC0039k0.mo109U(iMax, iMax2, c7340w, new C4971n(abstractC0055s0Mo94z, interfaceC0032h0, interfaceC0039k0, iMax, iMax2, this));
        }
        AbstractC0055s0[] abstractC0055s0Arr = new AbstractC0055s0[list.size()];
        C6413r c6413r = new C6413r();
        c6413r.f28153a = C10640a.m19967j(j11);
        C6413r c6413r2 = new C6413r();
        c6413r2.f28153a = C10640a.m19966i(j11);
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            InterfaceC0032h0 interfaceC0032h1 = (InterfaceC0032h0) list.get(i11);
            interfaceC0032h1.mo89B();
            AbstractC0055s0 abstractC0055s0Mo94z2 = interfaceC0032h1.mo94z(jM19958a);
            abstractC0055s0Arr[i11] = abstractC0055s0Mo94z2;
            c6413r.f28153a = Math.max(c6413r.f28153a, abstractC0055s0Mo94z2.f104a);
            c6413r2.f28153a = Math.max(c6413r2.f28153a, abstractC0055s0Mo94z2.f105b);
        }
        return interfaceC0039k0.mo109U(c6413r.f28153a, c6413r2.f28153a, c7340w, new C4973o(abstractC0055s0Arr, list, interfaceC0039k0, c6413r, c6413r2, this));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4975p)) {
            return false;
        }
        C4975p c4975p = (C4975p) obj;
        return this.f23530a.equals(c4975p.f23530a) && this.f23531b == c4975p.f23531b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f23531b) + (this.f23530a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BoxMeasurePolicy(alignment=");
        sb2.append(this.f23530a);
        sb2.append(", propagateMinConstraints=");
        return AbstractC2834b.m8497n(sb2, this.f23531b, ')');
    }
}
