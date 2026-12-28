package p522w9;

import a00.AbstractC0004b;
import b50.AbstractC1071k;
import g00.AbstractC5002f;
import g00.AbstractC5006j;
import g00.C5005i;
import java.util.Enumeration;
import java.util.Vector;
import m00.AbstractC7036b;
import m10.AbstractC7075a;
import p410qz.C8783q;
import p435rz.AbstractC9356a;
import p536wz.AbstractC11574c;
import p625zz.AbstractC13230c;
import tz.AbstractC9929b;
import uz.AbstractC10490a;

/* JADX INFO: renamed from: w9.u0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11327u0 {
    /* JADX INFO: renamed from: a */
    public static void m20572a(Vector vector, Enumeration enumeration) {
        while (enumeration.hasMoreElements()) {
            vector.addElement(enumeration.nextElement());
        }
    }

    /* JADX INFO: renamed from: b */
    public static C5005i m20573b(String str) {
        AbstractC5006j abstractC5006j;
        AbstractC5006j abstractC5006j2;
        AbstractC5006j abstractC5006j3;
        AbstractC5006j abstractC5006j4;
        AbstractC5006j abstractC5006j5;
        AbstractC5006j abstractC5006j6;
        C8783q c8783q = (C8783q) AbstractC5002f.f23582a.get(AbstractC1071k.m2677e(str));
        C5005i c5005iM12422d = (c8783q == null || (abstractC5006j = (AbstractC5006j) AbstractC5002f.f23583b.get(c8783q)) == null) ? null : abstractC5006j.m12422d();
        if (c5005iM12422d == null) {
            C8783q c8783q2 = (C8783q) AbstractC13230c.f48518a.get(AbstractC1071k.m2677e(str));
            c5005iM12422d = (c8783q2 == null || (abstractC5006j6 = (AbstractC5006j) AbstractC13230c.f48519b.get(c8783q2)) == null) ? null : abstractC5006j6.m12422d();
        }
        if (c5005iM12422d == null) {
            C8783q c8783q3 = (C8783q) AbstractC11574c.f44703a.get(AbstractC1071k.m2680h(str));
            c5005iM12422d = (c8783q3 == null || (abstractC5006j5 = (AbstractC5006j) AbstractC13230c.f48519b.get(c8783q3)) == null) ? null : abstractC5006j5.m12422d();
        }
        if (c5005iM12422d == null) {
            C8783q c8783q4 = (C8783q) AbstractC0004b.f5a.get(AbstractC1071k.m2677e(str));
            c5005iM12422d = (c8783q4 == null || (abstractC5006j4 = (AbstractC5006j) AbstractC0004b.f6b.get(c8783q4)) == null) ? null : abstractC5006j4.m12422d();
        }
        if (c5005iM12422d == null) {
            C8783q c8783q5 = (C8783q) AbstractC9356a.f38381a.get(AbstractC1071k.m2677e(str));
            c5005iM12422d = (c8783q5 == null || (abstractC5006j3 = (AbstractC5006j) AbstractC9356a.f38382b.get(c8783q5)) == null) ? null : abstractC5006j3.m12422d();
        }
        if (c5005iM12422d == null) {
            C8783q c8783qM19187f = AbstractC9929b.m19187f(str);
            c5005iM12422d = c8783qM19187f == null ? null : AbstractC9929b.m19185d(c8783qM19187f);
        }
        if (c5005iM12422d != null) {
            return c5005iM12422d;
        }
        C8783q c8783q6 = (C8783q) AbstractC10490a.f41946a.get(AbstractC1071k.m2677e(str));
        if (c8783q6 == null || (abstractC5006j2 = (AbstractC5006j) AbstractC10490a.f41947b.get(c8783q6)) == null) {
            return null;
        }
        return abstractC5006j2.m12422d();
    }

    /* JADX INFO: renamed from: c */
    public static C5005i m20574c(C8783q c8783q) {
        AbstractC5006j abstractC5006j = (AbstractC5006j) AbstractC5002f.f23583b.get(c8783q);
        C5005i c5005iM12422d = abstractC5006j == null ? null : abstractC5006j.m12422d();
        if (c5005iM12422d == null) {
            AbstractC5006j abstractC5006j2 = (AbstractC5006j) AbstractC13230c.f48519b.get(c8783q);
            c5005iM12422d = abstractC5006j2 == null ? null : abstractC5006j2.m12422d();
        }
        if (c5005iM12422d == null) {
            AbstractC5006j abstractC5006j3 = (AbstractC5006j) AbstractC0004b.f6b.get(c8783q);
            c5005iM12422d = abstractC5006j3 == null ? null : abstractC5006j3.m12422d();
        }
        if (c5005iM12422d == null) {
            AbstractC5006j abstractC5006j4 = (AbstractC5006j) AbstractC9356a.f38382b.get(c8783q);
            c5005iM12422d = abstractC5006j4 == null ? null : abstractC5006j4.m12422d();
        }
        if (c5005iM12422d == null) {
            c5005iM12422d = AbstractC9929b.m19185d(c8783q);
        }
        if (c5005iM12422d != null) {
            return c5005iM12422d;
        }
        AbstractC5006j abstractC5006j5 = (AbstractC5006j) AbstractC10490a.f41947b.get(c8783q);
        if (abstractC5006j5 == null) {
            return null;
        }
        return abstractC5006j5.m12422d();
    }

    /* JADX INFO: renamed from: d */
    public static String m20575d(C8783q c8783q) {
        String strM19186e = (String) AbstractC5002f.f23584c.get(c8783q);
        if (strM19186e == null) {
            strM19186e = (String) AbstractC13230c.f48520c.get(c8783q);
        }
        if (strM19186e == null) {
            strM19186e = (String) AbstractC11574c.f44704b.get(c8783q);
        }
        if (strM19186e == null) {
            strM19186e = (String) AbstractC0004b.f7c.get(c8783q);
        }
        if (strM19186e == null) {
            strM19186e = (String) AbstractC9356a.f38383c.get(c8783q);
        }
        if (strM19186e == null) {
            strM19186e = AbstractC9929b.m19186e(c8783q);
        }
        if (strM19186e == null) {
            strM19186e = (String) AbstractC10490a.f41948c.get(c8783q);
        }
        return strM19186e == null ? (String) AbstractC7036b.f30147d.get(c8783q) : strM19186e;
    }

    /* JADX INFO: renamed from: e */
    public static Enumeration m20576e() {
        Vector vector = new Vector();
        m20572a(vector, AbstractC5002f.f23582a.keys());
        m20572a(vector, AbstractC13230c.f48520c.elements());
        m20572a(vector, AbstractC11574c.f44703a.keys());
        m20572a(vector, AbstractC0004b.f7c.elements());
        m20572a(vector, AbstractC9356a.f38383c.elements());
        m20572a(vector, AbstractC9929b.f40660c.elements());
        m20572a(vector, AbstractC10490a.f41948c.elements());
        return vector.elements();
    }

    /* JADX INFO: renamed from: f */
    public static C8783q m20577f(String str) {
        C8783q c8783qM19187f = (C8783q) AbstractC5002f.f23582a.get(AbstractC1071k.m2677e(str));
        if (c8783qM19187f == null) {
            c8783qM19187f = (C8783q) AbstractC13230c.f48518a.get(AbstractC1071k.m2677e(str));
        }
        if (c8783qM19187f == null) {
            c8783qM19187f = (C8783q) AbstractC11574c.f44703a.get(AbstractC1071k.m2680h(str));
        }
        if (c8783qM19187f == null) {
            c8783qM19187f = (C8783q) AbstractC0004b.f5a.get(AbstractC1071k.m2677e(str));
        }
        if (c8783qM19187f == null) {
            c8783qM19187f = (C8783q) AbstractC9356a.f38381a.get(AbstractC1071k.m2677e(str));
        }
        if (c8783qM19187f == null) {
            c8783qM19187f = AbstractC9929b.m19187f(str);
        }
        if (c8783qM19187f == null) {
            c8783qM19187f = (C8783q) AbstractC10490a.f41946a.get(AbstractC1071k.m2677e(str));
        }
        return (c8783qM19187f == null && str.equals("curve25519")) ? AbstractC7075a.f30224a : c8783qM19187f;
    }
}
