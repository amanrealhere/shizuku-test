package p545x9;

import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import mu.AbstractC7332o;
import mu.C7339v;
import p359ow.C8055d;
import p404qs.C8690d;
import ps.C8261g;
import ps.C8262h;

/* JADX INFO: renamed from: x9.e6 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11708e6 {
    /* JADX INFO: renamed from: a */
    public static C8262h m20982a(C8690d c8690d) {
        C8262h c8262h = null;
        if (c8690d == null) {
            return null;
        }
        List listM17118G = C8055d.m17118G(C8262h.f34813f, c8690d, 0, 0, C8261g.f34808d, 6);
        if (listM17118G.size() == 1) {
            return (C8262h) ((Pair) listM17118G.get(0)).f28132b;
        }
        int length = c8690d.length();
        ArrayList arrayList = null;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            while (true) {
                char cCharAt = c8690d.charAt(i11);
                if (cCharAt != ' ' && cCharAt != ',') {
                    i12 = i11;
                    i11 = i12;
                    break;
                }
                i11++;
                if (i11 >= length) {
                    i11 = i11;
                    break;
                }
            }
            while (i11 < length) {
                char cCharAt2 = c8690d.charAt(i11);
                if (cCharAt2 == ' ' || cCharAt2 == ',') {
                    break;
                }
                i11++;
            }
            Pair pair = (Pair) AbstractC7332o.m15751m0(C8262h.f34813f.m17125F(c8690d, i12, i11, true, C8261g.f34809e));
            if (pair == null) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(c8690d.subSequence(i12, i11).toString());
            } else {
                Object obj = pair.f28132b;
                if (c8262h == null) {
                    c8262h = (C8262h) obj;
                } else {
                    c8262h = new C8262h(c8262h.f34814a || ((C8262h) obj).f34814a, c8262h.f34815b || ((C8262h) obj).f34815b, c8262h.f34816c || ((C8262h) obj).f34816c, C7339v.f30921a);
                }
            }
        }
        if (c8262h == null) {
            c8262h = C8262h.f34812e;
        }
        return arrayList == null ? c8262h : new C8262h(c8262h.f34814a, c8262h.f34815b, c8262h.f34816c, arrayList);
    }
}
