package p125eo;

import android.widget.EdgeEffect;
import androidx.core.widget.AbstractC0305b;
import androidx.core.widget.AbstractC0307c;
import com.sec.spac.shaded.google.protobuf.C3512w;
import fr.AbstractC4840c;
import fr.C4839b;
import p084d5.C3929c;
import p316n5.C7480a;
import p403qr.EnumC8623e1;
import p578y9.AbstractC12540nb;

/* JADX INFO: renamed from: eo.f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4283f {

    /* JADX INFO: renamed from: a */
    public static volatile C7480a f21540a;

    /* JADX INFO: renamed from: a */
    public static C7480a m11750a() {
        C7480a c7480aM11360b;
        C7480a c7480a = f21540a;
        if (c7480a != null) {
            return c7480a;
        }
        synchronized (AbstractC4283f.class) {
            try {
                c7480aM11360b = f21540a;
                if (c7480aM11360b == null) {
                    C3929c c3929cM16005b = C7480a.m16005b();
                    c3929cM16005b.f20522d = EnumC8623e1.UNARY;
                    c3929cM16005b.f20523e = C7480a.m16004a("spac.identity.v1.api.IdentityService", "Authenticate");
                    c3929cM16005b.f20519a = true;
                    C4280c c4280cM11744y = C4280c.m11744y();
                    C3512w c3512w = AbstractC4840c.f23198a;
                    c3929cM16005b.f20520b = new C4839b(c4280cM11744y);
                    c3929cM16005b.f20521c = new C4839b(C4282e.m11746t());
                    c7480aM11360b = c3929cM16005b.m11360b();
                    f21540a = c7480aM11360b;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c7480aM11360b;
    }

    /* JADX INFO: renamed from: b */
    public static float m11751b(EdgeEffect edgeEffect) {
        if (AbstractC12540nb.m22060a()) {
            return AbstractC0307c.m853b(edgeEffect);
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: c */
    public static float m11752c(EdgeEffect edgeEffect, float f11, float f12) {
        if (AbstractC12540nb.m22060a()) {
            return AbstractC0307c.m854c(edgeEffect, f11, f12);
        }
        AbstractC0305b.m851a(edgeEffect, f11, f12);
        return f11;
    }
}
