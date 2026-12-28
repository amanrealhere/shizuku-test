package p474u9;

import g00.C5005i;
import h20.C5286c;
import p410qz.C8783q;
import tz.AbstractC9929b;

/* JADX INFO: renamed from: u9.h7 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10140h7 {
    /* JADX INFO: renamed from: a */
    public static C5286c m19386a(String str) {
        C8783q c8783qM18016L;
        C8783q c8783qM19187f = AbstractC9929b.m19187f(str);
        C5005i c5005iM19185d = c8783qM19187f == null ? null : AbstractC9929b.m19185d(c8783qM19187f);
        if (c5005iM19185d == null && (c8783qM18016L = C8783q.m18016L(str)) != null) {
            c5005iM19185d = AbstractC9929b.m19185d(c8783qM18016L);
        }
        if (c5005iM19185d == null) {
            return null;
        }
        return new C5286c(str, c5005iM19185d.f23591b.f23586a, c5005iM19185d.f23592c.m12423q(), c5005iM19185d.f23593d, c5005iM19185d.f23594e, c5005iM19185d.m12420r());
    }
}
