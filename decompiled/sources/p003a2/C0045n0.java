package p003a2;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import p042c2.AbstractC1426f;
import p382q0.C8405j1;
import p578y9.AbstractC12324ba;

/* JADX INFO: renamed from: a2.n0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0045n0 implements InterfaceC0035i0 {

    /* JADX INFO: renamed from: a */
    public final C8405j1 f91a;

    public C0045n0(C8405j1 c8405j1) {
        this.f91a = c8405j1;
    }

    @Override // p003a2.InterfaceC0035i0
    /* JADX INFO: renamed from: a */
    public final InterfaceC0037j0 mo56a(InterfaceC0039k0 interfaceC0039k0, List list, long j11) {
        return this.f91a.m17505a(interfaceC0039k0, AbstractC1426f.m3127l(interfaceC0039k0), j11);
    }

    @Override // p003a2.InterfaceC0035i0
    /* JADX INFO: renamed from: b */
    public final int mo97b(InterfaceC0042m interfaceC0042m, List list, int i11) {
        ArrayList arrayListM3127l = AbstractC1426f.m3127l(interfaceC0042m);
        C8405j1 c8405j1 = this.f91a;
        c8405j1.getClass();
        ArrayList arrayList = new ArrayList(arrayListM3127l.size());
        int size = arrayListM3127l.size();
        for (int i12 = 0; i12 < size; i12++) {
            List list2 = (List) arrayListM3127l.get(i12);
            ArrayList arrayList2 = new ArrayList(list2.size());
            int size2 = list2.size();
            for (int i13 = 0; i13 < size2; i13++) {
                arrayList2.add(new C0036j((InterfaceC0032h0) list2.get(i13), EnumC0044n.Min, EnumC0046o.Width, 0));
            }
            arrayList.add(arrayList2);
        }
        return c8405j1.m17505a(new C0050q(interfaceC0042m, interfaceC0042m.getLayoutDirection()), arrayList, AbstractC12324ba.m21847b(0, i11, 7)).getWidth();
    }

    @Override // p003a2.InterfaceC0035i0
    /* JADX INFO: renamed from: d */
    public final int mo98d(InterfaceC0042m interfaceC0042m, List list, int i11) {
        ArrayList arrayListM3127l = AbstractC1426f.m3127l(interfaceC0042m);
        C8405j1 c8405j1 = this.f91a;
        c8405j1.getClass();
        ArrayList arrayList = new ArrayList(arrayListM3127l.size());
        int size = arrayListM3127l.size();
        for (int i12 = 0; i12 < size; i12++) {
            List list2 = (List) arrayListM3127l.get(i12);
            ArrayList arrayList2 = new ArrayList(list2.size());
            int size2 = list2.size();
            for (int i13 = 0; i13 < size2; i13++) {
                arrayList2.add(new C0036j((InterfaceC0032h0) list2.get(i13), EnumC0044n.Max, EnumC0046o.Width, 0));
            }
            arrayList.add(arrayList2);
        }
        return c8405j1.m17505a(new C0050q(interfaceC0042m, interfaceC0042m.getLayoutDirection()), arrayList, AbstractC12324ba.m21847b(0, i11, 7)).getWidth();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0045n0) && AbstractC6405j.m14274b(this.f91a, ((C0045n0) obj).f91a);
    }

    @Override // p003a2.InterfaceC0035i0
    /* JADX INFO: renamed from: f */
    public final int mo99f(InterfaceC0042m interfaceC0042m, List list, int i11) {
        ArrayList arrayListM3127l = AbstractC1426f.m3127l(interfaceC0042m);
        C8405j1 c8405j1 = this.f91a;
        c8405j1.getClass();
        ArrayList arrayList = new ArrayList(arrayListM3127l.size());
        int size = arrayListM3127l.size();
        for (int i12 = 0; i12 < size; i12++) {
            List list2 = (List) arrayListM3127l.get(i12);
            ArrayList arrayList2 = new ArrayList(list2.size());
            int size2 = list2.size();
            for (int i13 = 0; i13 < size2; i13++) {
                arrayList2.add(new C0036j((InterfaceC0032h0) list2.get(i13), EnumC0044n.Min, EnumC0046o.Height, 0));
            }
            arrayList.add(arrayList2);
        }
        return c8405j1.m17505a(new C0050q(interfaceC0042m, interfaceC0042m.getLayoutDirection()), arrayList, AbstractC12324ba.m21847b(i11, 0, 13)).getHeight();
    }

    @Override // p003a2.InterfaceC0035i0
    /* JADX INFO: renamed from: h */
    public final int mo100h(InterfaceC0042m interfaceC0042m, List list, int i11) {
        ArrayList arrayListM3127l = AbstractC1426f.m3127l(interfaceC0042m);
        C8405j1 c8405j1 = this.f91a;
        c8405j1.getClass();
        ArrayList arrayList = new ArrayList(arrayListM3127l.size());
        int size = arrayListM3127l.size();
        for (int i12 = 0; i12 < size; i12++) {
            List list2 = (List) arrayListM3127l.get(i12);
            ArrayList arrayList2 = new ArrayList(list2.size());
            int size2 = list2.size();
            for (int i13 = 0; i13 < size2; i13++) {
                arrayList2.add(new C0036j((InterfaceC0032h0) list2.get(i13), EnumC0044n.Max, EnumC0046o.Height, 0));
            }
            arrayList.add(arrayList2);
        }
        return c8405j1.m17505a(new C0050q(interfaceC0042m, interfaceC0042m.getLayoutDirection()), arrayList, AbstractC12324ba.m21847b(i11, 0, 13)).getHeight();
    }

    public final int hashCode() {
        return this.f91a.hashCode();
    }

    public final String toString() {
        return "MultiContentMeasurePolicyImpl(measurePolicy=" + this.f91a + ')';
    }
}
