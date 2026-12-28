package p255k1;

import java.util.Arrays;
import java.util.Comparator;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import p042c2.AbstractC1426f;
import p042c2.C1433h0;

/* JADX INFO: renamed from: k1.y */
/* JADX INFO: loaded from: classes.dex */
public final class C6278y implements Comparator {

    /* JADX INFO: renamed from: a */
    public static final C6278y f27746a = new C6278y();

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        C6274u c6274u = (C6274u) obj;
        C6274u c6274u2 = (C6274u) obj2;
        int i11 = 0;
        if (AbstractC6258e.m14109t(c6274u) && AbstractC6258e.m14109t(c6274u2)) {
            C1433h0 c1433h0M3137v = AbstractC1426f.m3137v(c6274u);
            C1433h0 c1433h0M3137v2 = AbstractC1426f.m3137v(c6274u2);
            if (!AbstractC6405j.m14274b(c1433h0M3137v, c1433h0M3137v2)) {
                Object[] objArrCopyOf = new C1433h0[16];
                int i12 = 0;
                while (c1433h0M3137v != null) {
                    int i13 = i12 + 1;
                    if (objArrCopyOf.length < i13) {
                        objArrCopyOf = Arrays.copyOf(objArrCopyOf, Math.max(i13, objArrCopyOf.length * 2));
                        AbstractC6405j.m14277e(objArrCopyOf, "copyOf(this, newSize)");
                    }
                    if (i12 != 0) {
                        AbstractC7329l.m15691h(0 + 1, 0, i12, objArrCopyOf, objArrCopyOf);
                    }
                    objArrCopyOf[0] = c1433h0M3137v;
                    i12++;
                    c1433h0M3137v = c1433h0M3137v.m3184t();
                }
                Object[] objArrCopyOf2 = new C1433h0[16];
                int i14 = 0;
                while (c1433h0M3137v2 != null) {
                    int i15 = i14 + 1;
                    if (objArrCopyOf2.length < i15) {
                        objArrCopyOf2 = Arrays.copyOf(objArrCopyOf2, Math.max(i15, objArrCopyOf2.length * 2));
                        AbstractC6405j.m14277e(objArrCopyOf2, "copyOf(this, newSize)");
                    }
                    if (i14 != 0) {
                        AbstractC7329l.m15691h(0 + 1, 0, i14, objArrCopyOf2, objArrCopyOf2);
                    }
                    objArrCopyOf2[0] = c1433h0M3137v2;
                    i14++;
                    c1433h0M3137v2 = c1433h0M3137v2.m3184t();
                }
                int iMin = Math.min(i12 - 1, i14 - 1);
                if (iMin >= 0) {
                    while (AbstractC6405j.m14274b(objArrCopyOf[i11], objArrCopyOf2[i11])) {
                        if (i11 != iMin) {
                            i11++;
                        }
                    }
                    return AbstractC6405j.m14279g(((C1433h0) objArrCopyOf[i11]).m3185u(), ((C1433h0) objArrCopyOf2[i11]).m3185u());
                }
                throw new IllegalStateException("Could not find a common ancestor between the two FocusModifiers.");
            }
        } else {
            if (AbstractC6258e.m14109t(c6274u)) {
                return -1;
            }
            if (AbstractC6258e.m14109t(c6274u2)) {
                return 1;
            }
        }
        return 0;
    }
}
