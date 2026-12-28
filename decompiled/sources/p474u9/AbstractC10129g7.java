package p474u9;

import java.util.ArrayList;
import java.util.List;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import p111e4.C4178d;
import p111e4.C4179e;
import p208i2.C5605b;
import p208i2.C5616m;
import p208i2.C5619p;
import p274l1.C6518c;
import p522w9.AbstractC11247pd;

/* JADX INFO: renamed from: u9.g7 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10129g7 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [mu.v] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.ArrayList] */
    /* JADX INFO: renamed from: a */
    public static final boolean m19372a(ArrayList arrayList) {
        ?? arrayList2;
        long j11;
        if (arrayList.size() >= 2) {
            if (arrayList.size() == 0 || arrayList.size() == 1) {
                arrayList2 = C7339v.f30921a;
            } else {
                arrayList2 = new ArrayList();
                Object obj = arrayList.get(0);
                int iM15778h = AbstractC7333p.m15778h(arrayList);
                int i11 = 0;
                while (i11 < iM15778h) {
                    i11++;
                    Object obj2 = arrayList.get(i11);
                    C5616m c5616m = (C5616m) obj2;
                    C5616m c5616m2 = (C5616m) obj;
                    arrayList2.add(new C6518c(AbstractC11247pd.m20526a(Math.abs(C6518c.m14522d(c5616m2.m13129e().m14529a()) - C6518c.m14522d(c5616m.m13129e().m14529a())), Math.abs(C6518c.m14523e(c5616m2.m13129e().m14529a()) - C6518c.m14523e(c5616m.m13129e().m14529a())))));
                    obj = obj2;
                }
            }
            if (arrayList2.size() == 1) {
                j11 = ((C6518c) AbstractC7332o.m15720H(arrayList2)).f28596a;
            } else {
                if (arrayList2.isEmpty()) {
                    throw new UnsupportedOperationException("Empty collection can't be reduced.");
                }
                Object objM15720H = AbstractC7332o.m15720H(arrayList2);
                int iM15778h2 = AbstractC7333p.m15778h(arrayList2);
                if (1 <= iM15778h2) {
                    int i12 = 1;
                    while (true) {
                        objM15720H = new C6518c(C6518c.m14526h(((C6518c) objM15720H).f28596a, ((C6518c) arrayList2.get(i12)).f28596a));
                        if (i12 == iM15778h2) {
                            break;
                        }
                        i12++;
                    }
                }
                j11 = ((C6518c) objM15720H).f28596a;
            }
            if (C6518c.m14523e(j11) >= C6518c.m14522d(j11)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static final void m19373b(C4179e c4179e, C5616m c5616m) {
        Object obj = c5616m.m13132i().f25615a.get(C5619p.f25654g);
        if (obj == null) {
            obj = null;
        }
        if (obj != null) {
            throw new ClassCastException();
        }
        C5616m c5616mM13133j = c5616m.m13133j();
        if (c5616mM13133j == null) {
            return;
        }
        Object obj2 = c5616mM13133j.m13132i().f25615a.get(C5619p.f25652e);
        if (obj2 == null) {
            obj2 = null;
        }
        if (obj2 != null) {
            Object obj3 = c5616mM13133j.m13132i().f25615a.get(C5619p.f25653f);
            C5605b c5605b = (C5605b) (obj3 != null ? obj3 : null);
            if (c5605b == null || (c5605b.f25578a >= 0 && c5605b.f25579b >= 0)) {
                if (c5616m.m13132i().f25615a.containsKey(C5619p.f25672y)) {
                    ArrayList arrayList = new ArrayList();
                    List listM13124h = C5616m.m13124h(c5616mM13133j, 4);
                    int size = listM13124h.size();
                    int i11 = 0;
                    for (int i12 = 0; i12 < size; i12++) {
                        C5616m c5616m2 = (C5616m) listM13124h.get(i12);
                        if (c5616m2.m13132i().f25615a.containsKey(C5619p.f25672y)) {
                            arrayList.add(c5616m2);
                            if (c5616m2.f25624c.m3185u() < c5616m.f25624c.m3185u()) {
                                i11++;
                            }
                        }
                    }
                    if (arrayList.isEmpty()) {
                        return;
                    }
                    boolean zM19372a = m19372a(arrayList);
                    int i13 = zM19372a ? 0 : i11;
                    int i14 = zM19372a ? i11 : 0;
                    Object obj4 = c5616m.m13132i().f25615a.get(C5619p.f25672y);
                    if (obj4 == null) {
                        obj4 = Boolean.FALSE;
                    }
                    c4179e.m11584g(C4178d.m11576b(i13, 1, i14, 1, ((Boolean) obj4).booleanValue()));
                }
            }
        }
    }
}
