package p572y2;

import java.util.ArrayList;
import java.util.List;
import mu.AbstractC7333p;
import mu.C7340w;
import p003a2.AbstractC0055s0;
import p003a2.C0063w0;
import p003a2.InterfaceC0032h0;
import p003a2.InterfaceC0035i0;
import p003a2.InterfaceC0037j0;
import p003a2.InterfaceC0039k0;
import p494v2.C10640a;

/* JADX INFO: renamed from: y2.f */
/* JADX INFO: loaded from: classes.dex */
public final class C12249f implements InterfaceC0035i0 {

    /* JADX INFO: renamed from: a */
    public static final C12249f f46457a = new C12249f();

    @Override // p003a2.InterfaceC0035i0
    /* JADX INFO: renamed from: a */
    public final InterfaceC0037j0 mo56a(InterfaceC0039k0 interfaceC0039k0, List list, long j11) {
        Object obj;
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            arrayList.add(((InterfaceC0032h0) list.get(i11)).mo94z(j11));
        }
        Object obj2 = null;
        int i12 = 1;
        if (!arrayList.isEmpty()) {
            obj = arrayList.get(0);
            int i13 = ((AbstractC0055s0) obj).f104a;
            int iM15778h = AbstractC7333p.m15778h(arrayList);
            if (1 <= iM15778h) {
                int i14 = 1;
                while (true) {
                    Object obj3 = arrayList.get(i14);
                    int i15 = ((AbstractC0055s0) obj3).f104a;
                    if (i13 < i15) {
                        obj = obj3;
                        i13 = i15;
                    }
                    if (i14 == iM15778h) {
                        break;
                    }
                    i14++;
                }
            }
        } else {
            obj = null;
        }
        AbstractC0055s0 abstractC0055s0 = (AbstractC0055s0) obj;
        int iM19967j = abstractC0055s0 != null ? abstractC0055s0.f104a : C10640a.m19967j(j11);
        if (!arrayList.isEmpty()) {
            obj2 = arrayList.get(0);
            int i16 = ((AbstractC0055s0) obj2).f105b;
            int iM15778h2 = AbstractC7333p.m15778h(arrayList);
            if (1 <= iM15778h2) {
                while (true) {
                    Object obj4 = arrayList.get(i12);
                    int i17 = ((AbstractC0055s0) obj4).f105b;
                    if (i16 < i17) {
                        obj2 = obj4;
                        i16 = i17;
                    }
                    if (i12 == iM15778h2) {
                        break;
                    }
                    i12++;
                }
            }
        }
        AbstractC0055s0 abstractC0055s1 = (AbstractC0055s0) obj2;
        return interfaceC0039k0.mo109U(iM19967j, abstractC0055s1 != null ? abstractC0055s1.f105b : C10640a.m19966i(j11), C7340w.f30922a, new C0063w0(1, arrayList));
    }
}
