package p081d2;

import android.R;
import java.util.LinkedHashMap;
import p111e4.C4176b;
import p111e4.C4179e;
import p208i2.AbstractC5611h;
import p208i2.C5604a;
import p208i2.C5616m;

/* JADX INFO: renamed from: d2.w */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3809w {
    /* JADX INFO: renamed from: a */
    public static final void m11163a(C4179e c4179e, C5616m c5616m) {
        boolean zM11088f = AbstractC3763k0.m11088f(c5616m);
        LinkedHashMap linkedHashMap = c5616m.f25625d.f25615a;
        if (zM11088f) {
            Object obj = linkedHashMap.get(AbstractC5611h.f25610v);
            if (obj == null) {
                obj = null;
            }
            C5604a c5604a = (C5604a) obj;
            if (c5604a != null) {
                c4179e.m11580b(new C4176b(R.id.accessibilityActionPageUp, c5604a.f25576a));
            }
            Object obj2 = linkedHashMap.get(AbstractC5611h.f25612x);
            if (obj2 == null) {
                obj2 = null;
            }
            C5604a c5604a2 = (C5604a) obj2;
            if (c5604a2 != null) {
                c4179e.m11580b(new C4176b(R.id.accessibilityActionPageDown, c5604a2.f25576a));
            }
            Object obj3 = linkedHashMap.get(AbstractC5611h.f25611w);
            if (obj3 == null) {
                obj3 = null;
            }
            C5604a c5604a3 = (C5604a) obj3;
            if (c5604a3 != null) {
                c4179e.m11580b(new C4176b(R.id.accessibilityActionPageLeft, c5604a3.f25576a));
            }
            Object obj4 = linkedHashMap.get(AbstractC5611h.f25613y);
            C5604a c5604a4 = (C5604a) (obj4 != null ? obj4 : null);
            if (c5604a4 != null) {
                c4179e.m11580b(new C4176b(R.id.accessibilityActionPageRight, c5604a4.f25576a));
            }
        }
    }
}
