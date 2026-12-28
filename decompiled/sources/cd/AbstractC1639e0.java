package cd;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import p119ed.AbstractC4227c;
import p193hd.C5412a;
import p193hd.C5414c;
import p193hd.EnumC5413b;
import p474u9.AbstractC10195m7;
import p610zc.AbstractC13102g0;
import p610zc.C13117u;

/* JADX INFO: renamed from: cd.e0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1639e0 extends AbstractC13102g0 {

    /* JADX INFO: renamed from: a */
    public final C1645g0 f6597a;

    public AbstractC1639e0(C1645g0 c1645g0) {
        this.f6597a = c1645g0;
    }

    @Override // p610zc.AbstractC13102g0
    /* JADX INFO: renamed from: b */
    public final Object mo2771b(C5412a c5412a) throws IOException {
        if (c5412a.mo3509g0() == EnumC5413b.NULL) {
            c5412a.mo3505W();
            return null;
        }
        Object objMo3482d = mo3482d();
        Map map = this.f6597a.f6602a;
        try {
            c5412a.mo3508d();
            while (c5412a.mo3522y()) {
                C1636d0 c1636d0 = (C1636d0) map.get(c5412a.mo3504T());
                if (c1636d0 == null) {
                    c5412a.mo3512n0();
                } else {
                    mo3484f(objMo3482d, c5412a, c1636d0);
                }
            }
            c5412a.mo3511l();
            return mo3483e(objMo3482d);
        } catch (IllegalAccessException e2) {
            AbstractC10195m7 abstractC10195m7 = AbstractC4227c.f21357a;
            throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.14.0). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e2);
        } catch (IllegalStateException e11) {
            throw new C13117u(e11);
        }
    }

    @Override // p610zc.AbstractC13102g0
    /* JADX INFO: renamed from: c */
    public final void mo2772c(C5414c c5414c, Object obj) throws IOException {
        if (obj == null) {
            c5414c.mo3536t();
            return;
        }
        c5414c.mo3532e();
        try {
            Iterator it = this.f6597a.f6603b.iterator();
            while (it.hasNext()) {
                ((C1636d0) it.next()).m3481a(c5414c, obj);
            }
            c5414c.mo3534l();
        } catch (IllegalAccessException e2) {
            AbstractC10195m7 abstractC10195m7 = AbstractC4227c.f21357a;
            throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.14.0). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e2);
        }
    }

    /* JADX INFO: renamed from: d */
    public abstract Object mo3482d();

    /* JADX INFO: renamed from: e */
    public abstract Object mo3483e(Object obj);

    /* JADX INFO: renamed from: f */
    public abstract void mo3484f(Object obj, C5412a c5412a, C1636d0 c1636d0);
}
