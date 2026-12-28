package p382q0;

import java.util.ArrayList;
import java.util.List;
import kotlin.coroutines.Continuation;
import mu.AbstractC7333p;
import mu.C7340w;
import p003a2.AbstractC0055s0;
import p003a2.InterfaceC0032h0;
import p003a2.InterfaceC0037j0;
import p003a2.InterfaceC0039k0;
import p021ay.AbstractC0878d0;
import p040c0.AbstractC1306u0;
import p040c0.C1271d;
import p163g0.C4971n;
import p203hy.C5518c;
import p206i0.C5555f0;

/* JADX INFO: renamed from: q0.j1 */
/* JADX INFO: loaded from: classes.dex */
public final class C8405j1 {

    /* JADX INFO: renamed from: a */
    public final C5518c f35639a;

    /* JADX INFO: renamed from: b */
    public C1271d f35640b;

    /* JADX INFO: renamed from: c */
    public Integer f35641c;

    public C8405j1(C5518c c5518c) {
        this.f35639a = c5518c;
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC0037j0 m17505a(InterfaceC0039k0 interfaceC0039k0, ArrayList arrayList, long j11) {
        Object obj;
        Object obj2;
        Object obj3;
        List list = (List) arrayList.get(0);
        int i11 = 1;
        List list2 = (List) arrayList.get(1);
        ArrayList arrayList2 = new ArrayList(list.size());
        int size = list.size();
        for (int i12 = 0; i12 < size; i12++) {
            arrayList2.add(((InterfaceC0032h0) list.get(i12)).mo94z(j11));
        }
        Continuation continuation = null;
        if (!arrayList2.isEmpty()) {
            obj = arrayList2.get(0);
            int i13 = ((AbstractC0055s0) obj).f104a;
            int iM15778h = AbstractC7333p.m15778h(arrayList2);
            if (1 <= iM15778h) {
                int i14 = 1;
                while (true) {
                    Object obj4 = arrayList2.get(i14);
                    int i15 = ((AbstractC0055s0) obj4).f104a;
                    if (i13 < i15) {
                        obj = obj4;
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
        int i16 = abstractC0055s0 != null ? abstractC0055s0.f104a : 0;
        ArrayList arrayList3 = new ArrayList(list2.size());
        int size2 = list2.size();
        for (int i17 = 0; i17 < size2; i17++) {
            arrayList3.add(((InterfaceC0032h0) list2.get(i17)).mo94z(j11));
        }
        if (!arrayList3.isEmpty()) {
            obj2 = arrayList3.get(0);
            int i18 = ((AbstractC0055s0) obj2).f104a;
            int iM15778h2 = AbstractC7333p.m15778h(arrayList3);
            if (1 <= iM15778h2) {
                int i19 = 1;
                while (true) {
                    Object obj5 = arrayList3.get(i19);
                    int i21 = ((AbstractC0055s0) obj5).f104a;
                    if (i18 < i21) {
                        obj2 = obj5;
                        i18 = i21;
                    }
                    if (i19 == iM15778h2) {
                        break;
                    }
                    i19++;
                }
            }
        } else {
            obj2 = null;
        }
        AbstractC0055s0 abstractC0055s1 = (AbstractC0055s0) obj2;
        Integer numValueOf = abstractC0055s1 != null ? Integer.valueOf(abstractC0055s1.f104a) : null;
        if (!arrayList3.isEmpty()) {
            obj3 = arrayList3.get(0);
            int i22 = ((AbstractC0055s0) obj3).f105b;
            int iM15778h3 = AbstractC7333p.m15778h(arrayList3);
            if (1 <= iM15778h3) {
                while (true) {
                    Object obj6 = arrayList3.get(i11);
                    int i23 = ((AbstractC0055s0) obj6).f105b;
                    if (i22 < i23) {
                        obj3 = obj6;
                        i22 = i23;
                    }
                    if (i11 == iM15778h3) {
                        break;
                    }
                    i11++;
                }
            }
        } else {
            obj3 = null;
        }
        AbstractC0055s0 abstractC0055s2 = (AbstractC0055s0) obj3;
        int i24 = abstractC0055s2 != null ? abstractC0055s2.f105b : 0;
        float f11 = C8409k1.f35655b;
        int iMax = Math.max(interfaceC0039k0.mo119T(f11), i16);
        float f12 = AbstractC8429p1.f35759a;
        int iIntValue = (numValueOf != null ? numValueOf.intValue() : 0) + interfaceC0039k0.mo119T(f12) + iMax;
        int i25 = i16 == 0 ? (-(interfaceC0039k0.mo119T(f12) + interfaceC0039k0.mo119T(f11))) / 2 : 0;
        Integer num = this.f35641c;
        if (num == null) {
            this.f35641c = Integer.valueOf(i25);
        } else {
            C1271d c1271d = this.f35640b;
            if (c1271d == null) {
                c1271d = new C1271d(num, AbstractC1306u0.f5398b, null, 12);
                this.f35640b = c1271d;
            }
            if (((Number) c1271d.f5273e.getValue()).intValue() != i25) {
                AbstractC0878d0.m2345C(this.f35639a, null, null, new C5555f0(c1271d, i25, continuation, 1), 3);
            }
        }
        return interfaceC0039k0.mo109U(iIntValue, i24, C7340w.f30922a, new C4971n(arrayList2, interfaceC0039k0, this, i25, arrayList3, i24));
    }
}
