package p474u9;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p600z.C12935e;

/* JADX INFO: renamed from: u9.b0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10067b0 {
    /* JADX INFO: renamed from: a */
    public static final void m19327a(C12935e map, Function1 function1) {
        AbstractC6405j.m14278f(map, "map");
        C12935e c12935e = new C12935e(999);
        int i11 = map.f47858c;
        int i12 = 0;
        int i13 = 0;
        while (i12 < i11) {
            c12935e.put(map.m22432f(i12), map.m22435i(i12));
            i12++;
            i13++;
            if (i13 == 999) {
                function1.invoke(c12935e);
                c12935e.clear();
                i13 = 0;
            }
        }
        if (i13 > 0) {
            function1.invoke(c12935e);
        }
    }
}
