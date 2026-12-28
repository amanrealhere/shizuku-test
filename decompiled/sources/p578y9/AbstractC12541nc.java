package p578y9;

import bz.C1234h;
import java.lang.annotation.Annotation;
import kotlin.jvm.internal.AbstractC6405j;
import p129ew.AbstractC4336w;
import p328nw.InterfaceC7675n;
import p334o2.C7783n;
import p359ow.C8055d;
import p359ow.C8056e;
import p359ow.C8058g;
import p359ow.EnumC8053b;
import p489uw.C10469b;
import p489uw.C10470c;
import p532wv.C11524b;
import p564xv.AbstractC12109d;
import rw.C9243e;
import tw.AbstractC9893a;

/* JADX INFO: renamed from: y9.nc */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12541nc {
    /* JADX WARN: Code duplicated, block: B:47:0x00d4  */
    /* JADX INFO: renamed from: a */
    public static C11524b m22064a(Class klass) {
        C1234h c1234h;
        InterfaceC7675n c7783n;
        EnumC8053b enumC8053b;
        AbstractC6405j.m14278f(klass, "klass");
        C8058g c8058g = new C8058g();
        c8058g.f34122a = null;
        c8058g.f34123b = null;
        c8058g.f34124c = 0;
        c8058g.f34125d = null;
        c8058g.f34126e = null;
        c8058g.f34127f = null;
        c8058g.f34128s = null;
        c8058g.f34121H = null;
        Annotation[] declaredAnnotations = klass.getDeclaredAnnotations();
        AbstractC6405j.m14277e(declaredAnnotations, "getDeclaredAnnotations(...)");
        for (Annotation annotation : declaredAnnotations) {
            AbstractC6405j.m14275c(annotation);
            Class clsM22192b = AbstractC12670uf.m22192b(AbstractC12670uf.m22191a(annotation));
            C10469b c10469bM21542a = AbstractC12109d.m21542a(clsM22192b);
            C10470c c10470cM19754a = c10469bM21542a.m19754a();
            if (c10470cM19754a.equals(AbstractC4336w.f21642a)) {
                c7783n = new C8055d(c8058g);
            } else if (c10470cM19754a.equals(AbstractC4336w.f21656o)) {
                c7783n = new C8056e(0, c8058g);
            } else if (C8058g.f34119L || c8058g.f34128s != null || (enumC8053b = (EnumC8053b) C8058g.f34120M.get(c10469bM21542a)) == null) {
                c7783n = null;
            } else {
                c8058g.f34128s = enumC8053b;
                c7783n = new C7783n(c8058g);
            }
            if (c7783n != null) {
                AbstractC12505lc.m22020c(c7783n, annotation, clsM22192b);
            }
        }
        C9243e c9243e = C9243e.f38160g;
        if (c8058g.f34128s == null || c8058g.f34122a == null) {
            c1234h = null;
        } else {
            C9243e c9243e2 = new C9243e(c8058g.f34122a, (c8058g.f34124c & 8) != 0);
            if (c9243e2.m18488b(c9243e)) {
                EnumC8053b enumC8053b2 = c8058g.f34128s;
                if ((enumC8053b2 == EnumC8053b.CLASS || enumC8053b2 == EnumC8053b.FILE_FACADE || enumC8053b2 == EnumC8053b.MULTIFILE_CLASS_PART) && c8058g.f34125d == null) {
                    c1234h = null;
                }
            } else {
                c8058g.f34127f = c8058g.f34125d;
                c8058g.f34125d = null;
            }
            String[] strArr = c8058g.f34121H;
            if (strArr != null) {
                AbstractC9893a.m19126a(strArr);
            }
            c1234h = new C1234h(c8058g.f34128s, c9243e2, c8058g.f34125d, c8058g.f34127f, c8058g.f34126e, c8058g.f34123b, c8058g.f34124c);
        }
        if (c1234h == null) {
            return null;
        }
        return new C11524b(klass, c1234h);
    }
}
