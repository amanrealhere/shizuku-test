package p003a2;

import java.util.ArrayList;
import java.util.List;
import p578y9.AbstractC12324ba;

/* JADX INFO: renamed from: a2.i0 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0035i0 {
    /* JADX INFO: renamed from: a */
    InterfaceC0037j0 mo56a(InterfaceC0039k0 interfaceC0039k0, List list, long j11);

    /* JADX INFO: renamed from: b */
    default int mo97b(InterfaceC0042m interfaceC0042m, List list, int i11) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i12 = 0; i12 < size; i12++) {
            arrayList.add(new C0036j((InterfaceC0032h0) list.get(i12), EnumC0044n.Min, EnumC0046o.Width, 0));
        }
        return mo56a(new C0050q(interfaceC0042m, interfaceC0042m.getLayoutDirection()), arrayList, AbstractC12324ba.m21847b(0, i11, 7)).getWidth();
    }

    /* JADX INFO: renamed from: d */
    default int mo98d(InterfaceC0042m interfaceC0042m, List list, int i11) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i12 = 0; i12 < size; i12++) {
            arrayList.add(new C0036j((InterfaceC0032h0) list.get(i12), EnumC0044n.Max, EnumC0046o.Width, 0));
        }
        return mo56a(new C0050q(interfaceC0042m, interfaceC0042m.getLayoutDirection()), arrayList, AbstractC12324ba.m21847b(0, i11, 7)).getWidth();
    }

    /* JADX INFO: renamed from: f */
    default int mo99f(InterfaceC0042m interfaceC0042m, List list, int i11) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i12 = 0; i12 < size; i12++) {
            arrayList.add(new C0036j((InterfaceC0032h0) list.get(i12), EnumC0044n.Min, EnumC0046o.Height, 0));
        }
        return mo56a(new C0050q(interfaceC0042m, interfaceC0042m.getLayoutDirection()), arrayList, AbstractC12324ba.m21847b(i11, 0, 13)).getHeight();
    }

    /* JADX INFO: renamed from: h */
    default int mo100h(InterfaceC0042m interfaceC0042m, List list, int i11) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i12 = 0; i12 < size; i12++) {
            arrayList.add(new C0036j((InterfaceC0032h0) list.get(i12), EnumC0044n.Max, EnumC0046o.Height, 0));
        }
        return mo56a(new C0050q(interfaceC0042m, interfaceC0042m.getLayoutDirection()), arrayList, AbstractC12324ba.m21847b(i11, 0, 13)).getHeight();
    }
}
