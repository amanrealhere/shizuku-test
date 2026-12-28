package bo;

import androidx.room.ExecutorC0625a1;
import com.sec.spac.shaded.google.protobuf.C3512w;
import fr.AbstractC4840c;
import fr.C4839b;
import kotlin.jvm.internal.AbstractC6405j;
import p008a7.C0120a0;
import p008a7.C0130f0;
import p084d5.C3929c;
import p316n5.C7480a;
import p403qr.EnumC8623e1;
import p578y9.AbstractC12419gf;
import p606z6.AbstractC13055p0;
import p606z6.C13035f0;
import p606z6.C13042j;

/* JADX INFO: renamed from: bo.i */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1160i {

    /* JADX INFO: renamed from: a */
    public static volatile C7480a f5030a;

    /* JADX INFO: renamed from: b */
    public static volatile C7480a f5031b;

    /* JADX INFO: renamed from: a */
    public static final C13035f0 m2828a(C0120a0 c0120a0, String name, AbstractC13055p0 workRequest) {
        AbstractC6405j.m14278f(c0120a0, "<this>");
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(workRequest, "workRequest");
        C13042j c13042j = c0120a0.f314b.f3439s;
        String strConcat = "enqueueUniquePeriodic_".concat(name);
        ExecutorC0625a1 executorC0625a1 = (ExecutorC0625a1) c0120a0.f316d.f3519b;
        AbstractC6405j.m14277e(executorC0625a1, "getSerialTaskExecutor(...)");
        return AbstractC12419gf.m21939a(c13042j, strConcat, executorC0625a1, new C0130f0(c0120a0, name, workRequest, 0));
    }

    /* JADX INFO: renamed from: b */
    public static C7480a m2829b() {
        C7480a c7480aM11360b;
        C7480a c7480a = f5030a;
        if (c7480a != null) {
            return c7480a;
        }
        synchronized (AbstractC1160i.class) {
            try {
                c7480aM11360b = f5030a;
                if (c7480aM11360b == null) {
                    C3929c c3929cM16005b = C7480a.m16005b();
                    c3929cM16005b.f20522d = EnumC8623e1.BIDI_STREAMING;
                    c3929cM16005b.f20523e = C7480a.m16004a("spac.compute_gateway.v1.Gateway", "Invoke");
                    c3929cM16005b.f20519a = true;
                    C1166l c1166lM2833v = C1166l.m2833v();
                    C3512w c3512w = AbstractC4840c.f23198a;
                    c3929cM16005b.f20520b = new C4839b(c1166lM2833v);
                    c3929cM16005b.f20521c = new C4839b(C1172o.m2842t());
                    c7480aM11360b = c3929cM16005b.m11360b();
                    f5030a = c7480aM11360b;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c7480aM11360b;
    }
}
