package p382q0;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C6413r;
import mu.AbstractC7332o;
import mu.C7340w;
import p003a2.AbstractC0055s0;
import p003a2.InterfaceC0032h0;
import p003a2.InterfaceC0035i0;
import p003a2.InterfaceC0037j0;
import p003a2.InterfaceC0039k0;
import p163g0.C4980r0;
import p494v2.C10640a;

/* JADX INFO: renamed from: q0.e */
/* JADX INFO: loaded from: classes.dex */
public final class C8383e implements InterfaceC0035i0 {
    /* JADX INFO: renamed from: c */
    public static final void m17493c(ArrayList arrayList, C6413r c6413r, InterfaceC0039k0 interfaceC0039k0, ArrayList arrayList2, ArrayList arrayList3, C6413r c6413r2, ArrayList arrayList4, C6413r c6413r3, C6413r c6413r4) {
        float f11 = AbstractC8399i.f35613d;
        if (!arrayList.isEmpty()) {
            c6413r.f28153a = interfaceC0039k0.mo119T(f11) + c6413r.f28153a;
        }
        arrayList.add(0, AbstractC7332o.m15762v0(arrayList2));
        arrayList3.add(Integer.valueOf(c6413r2.f28153a));
        arrayList4.add(Integer.valueOf(c6413r.f28153a));
        c6413r.f28153a += c6413r2.f28153a;
        c6413r3.f28153a = Math.max(c6413r3.f28153a, c6413r4.f28153a);
        arrayList2.clear();
        c6413r4.f28153a = 0;
        c6413r2.f28153a = 0;
    }

    @Override // p003a2.InterfaceC0035i0
    /* JADX INFO: renamed from: a */
    public final InterfaceC0037j0 mo56a(InterfaceC0039k0 interfaceC0039k0, List list, long j11) {
        ArrayList arrayList;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        C6413r c6413r = new C6413r();
        C6413r c6413r2 = new C6413r();
        ArrayList arrayList5 = new ArrayList();
        C6413r c6413r3 = new C6413r();
        C6413r c6413r4 = new C6413r();
        float f11 = AbstractC8399i.f35612c;
        float f12 = AbstractC8399i.f35610a;
        int size = list.size();
        int i11 = 0;
        while (i11 < size) {
            AbstractC0055s0 abstractC0055s0Mo94z = ((InterfaceC0032h0) list.get(i11)).mo94z(j11);
            if (!arrayList5.isEmpty()) {
                ArrayList arrayList6 = arrayList2;
                C6413r c6413r5 = c6413r2;
                if (interfaceC0039k0.mo119T(f11) + c6413r3.f28153a + abstractC0055s0Mo94z.f104a <= C10640a.m19965h(j11)) {
                    arrayList2 = arrayList6;
                    c6413r2 = c6413r5;
                } else {
                    arrayList2 = arrayList6;
                    c6413r2 = c6413r5;
                    m17493c(arrayList2, c6413r2, interfaceC0039k0, arrayList5, arrayList3, c6413r4, arrayList4, c6413r, c6413r3);
                }
            }
            ArrayList arrayList7 = arrayList2;
            if (!arrayList5.isEmpty()) {
                c6413r3.f28153a = interfaceC0039k0.mo119T(f11) + c6413r3.f28153a;
            }
            arrayList5.add(abstractC0055s0Mo94z);
            c6413r3.f28153a += abstractC0055s0Mo94z.f104a;
            c6413r4.f28153a = Math.max(c6413r4.f28153a, abstractC0055s0Mo94z.f105b);
            i11++;
            arrayList2 = arrayList7;
        }
        ArrayList arrayList8 = arrayList2;
        if (arrayList5.isEmpty()) {
            arrayList = arrayList8;
        } else {
            float f13 = AbstractC8399i.f35610a;
            arrayList = arrayList8;
            m17493c(arrayList, c6413r2, interfaceC0039k0, arrayList5, arrayList3, c6413r4, arrayList4, c6413r, c6413r3);
        }
        int iMax = Math.max(c6413r.f28153a, C10640a.m19967j(j11));
        int iMax2 = Math.max(c6413r2.f28153a, C10640a.m19966i(j11));
        float f14 = AbstractC8399i.f35610a;
        return interfaceC0039k0.mo109U(iMax, iMax2, C7340w.f30922a, new C4980r0(arrayList, interfaceC0039k0, iMax, arrayList4));
    }
}
