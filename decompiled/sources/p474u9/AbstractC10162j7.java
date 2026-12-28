package p474u9;

import g00.AbstractC5006j;
import g00.C5005i;
import h20.C5286c;
import m00.AbstractC7036b;
import p410qz.C8783q;
import p522w9.AbstractC11327u0;

/* JADX INFO: renamed from: u9.j7 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10162j7 {
    /* JADX WARN: Code duplicated, block: B:6:0x0011  */
    /* JADX INFO: renamed from: a */
    public static C5286c m19414a(String str) {
        C5005i c5005iM12422d;
        C8783q c8783qM18016L = C8783q.m18016L(str);
        if (c8783qM18016L != null) {
            AbstractC5006j abstractC5006j = (AbstractC5006j) AbstractC7036b.f30146c.get(c8783qM18016L);
            if (abstractC5006j == null) {
                c5005iM12422d = null;
            } else {
                c5005iM12422d = abstractC5006j.m12422d();
            }
        } else {
            AbstractC5006j abstractC5006jM15242e = AbstractC7036b.m15242e(str);
            if (abstractC5006jM15242e == null) {
                c5005iM12422d = null;
            } else {
                c5005iM12422d = abstractC5006jM15242e.m12422d();
            }
        }
        if (c5005iM12422d == null) {
            c5005iM12422d = c8783qM18016L != null ? AbstractC11327u0.m20574c(c8783qM18016L) : AbstractC11327u0.m20573b(str);
        }
        if (c5005iM12422d == null) {
            return null;
        }
        return new C5286c(str, c5005iM12422d.f23591b.f23586a, c5005iM12422d.f23592c.m12423q(), c5005iM12422d.f23593d, c5005iM12422d.f23594e, c5005iM12422d.m12420r());
    }
}
