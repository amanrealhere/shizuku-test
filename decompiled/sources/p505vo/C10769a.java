package p505vo;

import android.content.Context;
import androidx.room.C0637e1;
import aq.C0726b0;
import br.C1195a;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import np.C7582d;
import np.C7612n0;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p021ay.C0921r1;
import p035bp.C1187d;
import p035bp.EnumC1185b;
import p099dq.AbstractC4012c;
import p203hy.C5518c;
import p244jq.AbstractC6185e;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p545x9.AbstractC11960z6;
import p559xq.C12077q;
import p593yq.C12832l;
import p593yq.C12846z;
import p618zq.C13171b;
import ro.C8965b;
import tr.C9883h;

/* JADX INFO: renamed from: vo.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C10769a {
    /* JADX INFO: renamed from: a */
    public static C8965b m20106a(Context context, C1187d c1187d) throws Throwable {
        C12846z c12846z = C12846z.f47539a;
        EnumC1185b level = c1187d.f5052d;
        EnumC1185b enumC1185b = AbstractC4012c.f20795a;
        AbstractC6405j.m14278f(level, "level");
        AbstractC4012c.f20795a = level;
        C12832l c12832l = C12832l.f47463a;
        C12832l.m22324q(context, c1187d, false);
        AbstractC6185e.f27522e.set(false);
        C1195a c1195a = new C1195a(context, c1187d);
        C0921r1 c0921r1M2363e = AbstractC0878d0.m2363e();
        C6237f c6237f = AbstractC0899k0.f3948a;
        ExecutorC6236e executorC6236e = ExecutorC6236e.f27668c;
        C5518c c5518cM2361c = AbstractC0878d0.m2361c(AbstractC11960z6.m21366c(executorC6236e, c0921r1M2363e));
        C12077q c12077qM22330z = C12832l.m22330z();
        C7582d c7582d = C12832l.f47478p;
        if (c7582d == null) {
            AbstractC6405j.m14283k("attestationRepository");
            throw null;
        }
        C0726b0 c0726b0 = C12832l.f47469g;
        if (c0726b0 == null) {
            AbstractC6405j.m14283k("secureInvocationClient");
            throw null;
        }
        C7612n0 c7612n0 = C12832l.f47481s;
        if (c7612n0 == null) {
            AbstractC6405j.m14283k("spacTransparencyReportRepository");
            throw null;
        }
        C13171b c13171b = new C13171b(c12077qM22330z, c7582d, c0726b0, c7612n0);
        Context applicationContext = context.getApplicationContext();
        AbstractC6405j.m14277e(applicationContext, "getApplicationContext(...)");
        C8965b c8965b = new C8965b(new C9883h(applicationContext, c13171b, c5518cM2361c, AbstractC7333p.m15779i(c1195a)));
        AbstractC0878d0.m2349G(executorC6236e, new C0637e1(c5518cM2361c, null, 13));
        return c8965b;
    }
}
