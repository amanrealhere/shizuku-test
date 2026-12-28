package co;

import com.sec.spac.shaded.google.protobuf.C3512w;
import fr.AbstractC4840c;
import fr.C4839b;
import p004a3.AbstractC0073a;
import p084d5.C3929c;
import p316n5.C7480a;
import p403qr.EnumC8623e1;

/* JADX INFO: renamed from: co.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1708a {

    /* JADX INFO: renamed from: a */
    public static volatile C7480a f6750a;

    /* JADX INFO: renamed from: a */
    public static void m3537a(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException(AbstractC0073a.m158j(obj2, "null key in entry: null="));
        }
        if (obj2 != null) {
            return;
        }
        throw new NullPointerException("null value in entry: " + obj + "=null");
    }

    /* JADX INFO: renamed from: b */
    public static void m3538b(int i11, String str) {
        if (i11 >= 0) {
            return;
        }
        throw new IllegalArgumentException(str + " cannot be negative but was: " + i11);
    }

    /* JADX INFO: renamed from: c */
    public static C7480a m3539c() {
        C7480a c7480aM11360b;
        C7480a c7480a = f6750a;
        if (c7480a != null) {
            return c7480a;
        }
        synchronized (AbstractC1708a.class) {
            try {
                c7480aM11360b = f6750a;
                if (c7480aM11360b == null) {
                    C3929c c3929cM16005b = C7480a.m16005b();
                    c3929cM16005b.f20522d = EnumC8623e1.UNARY;
                    c3929cM16005b.f20523e = C7480a.m16004a("spac.fraud_detector.v1.api.FraudDetector", "ValidateFraud");
                    c3929cM16005b.f20519a = true;
                    C1711d c1711dM3540A = C1711d.m3540A();
                    C3512w c3512w = AbstractC4840c.f23198a;
                    c3929cM16005b.f20520b = new C4839b(c1711dM3540A);
                    c3929cM16005b.f20521c = new C4839b(C1713f.m3550t());
                    c7480aM11360b = c3929cM16005b.m11360b();
                    f6750a = c7480aM11360b;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c7480aM11360b;
    }
}
