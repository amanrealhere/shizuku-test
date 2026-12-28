package p003a2;

import java.util.ArrayList;
import java.util.List;
import mu.C7340w;
import p042c2.AbstractC1424e0;
import p494v2.C10640a;
import p578y9.AbstractC12324ba;

/* JADX INFO: renamed from: a2.x0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0065x0 extends AbstractC1424e0 {

    /* JADX INFO: renamed from: b */
    public static final C0065x0 f135b = new C0065x0("Undefined intrinsics block and it is required");

    @Override // p003a2.InterfaceC0035i0
    /* JADX INFO: renamed from: a */
    public final InterfaceC0037j0 mo56a(InterfaceC0039k0 interfaceC0039k0, List list, long j11) {
        boolean zIsEmpty = list.isEmpty();
        C7340w c7340w = C7340w.f30922a;
        if (zIsEmpty) {
            return interfaceC0039k0.mo109U(C10640a.m19967j(j11), C10640a.m19966i(j11), c7340w, C0057t0.f112d);
        }
        if (list.size() == 1) {
            AbstractC0055s0 abstractC0055s0Mo94z = ((InterfaceC0032h0) list.get(0)).mo94z(j11);
            return interfaceC0039k0.mo109U(AbstractC12324ba.m21853h(abstractC0055s0Mo94z.f104a, j11), AbstractC12324ba.m21852g(abstractC0055s0Mo94z.f105b, j11), c7340w, new C0061v0(abstractC0055s0Mo94z, 0));
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            arrayList.add(((InterfaceC0032h0) list.get(i11)).mo94z(j11));
        }
        int size2 = arrayList.size();
        int iMax = 0;
        int iMax2 = 0;
        for (int i12 = 0; i12 < size2; i12++) {
            AbstractC0055s0 abstractC0055s0 = (AbstractC0055s0) arrayList.get(i12);
            iMax = Math.max(abstractC0055s0.f104a, iMax);
            iMax2 = Math.max(abstractC0055s0.f105b, iMax2);
        }
        return interfaceC0039k0.mo109U(AbstractC12324ba.m21853h(iMax, j11), AbstractC12324ba.m21852g(iMax2, j11), c7340w, new C0063w0(0, arrayList));
    }
}
