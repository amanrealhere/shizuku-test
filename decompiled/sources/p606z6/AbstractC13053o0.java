package p606z6;

import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7325h0;
import mu.AbstractC7332o;
import p187h7.C5349r;
import p522w9.AbstractC11346v1;
import p566xx.AbstractC12165o;

/* JADX INFO: renamed from: z6.o0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC13053o0 {

    /* JADX INFO: renamed from: a */
    public boolean f48207a;

    /* JADX INFO: renamed from: b */
    public UUID f48208b;

    /* JADX INFO: renamed from: c */
    public C5349r f48209c;

    /* JADX INFO: renamed from: d */
    public final Set f48210d;

    public AbstractC13053o0(Class cls) {
        UUID uuidRandomUUID = UUID.randomUUID();
        AbstractC6405j.m14277e(uuidRandomUUID, "randomUUID(...)");
        this.f48208b = uuidRandomUUID;
        String string = this.f48208b.toString();
        AbstractC6405j.m14277e(string, "toString(...)");
        this.f48209c = new C5349r(string, cls.getName());
        this.f48210d = AbstractC7325h0.m15656d(cls.getName());
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC13055p0 m22539a() {
        AbstractC13055p0 abstractC13055p0Mo22530b = mo22530b();
        C13032e c13032e = this.f48209c.f24779j;
        boolean z9 = c13032e.m22533b() || c13032e.f48167e || c13032e.f48165c || c13032e.f48166d;
        C5349r c5349r = this.f48209c;
        if (c5349r.f24786q) {
            if (z9) {
                throw new IllegalArgumentException("Expedited jobs only support network and storage constraints");
            }
            if (c5349r.f24776g > 0) {
                throw new IllegalArgumentException("Expedited jobs cannot be delayed");
            }
        }
        String str = c5349r.f24793x;
        if (str == null) {
            List listM21661P = AbstractC12165o.m21661P(c5349r.f24772c, new String[]{"."}, 6);
            String strM21668W = listM21661P.size() == 1 ? (String) listM21661P.get(0) : (String) AbstractC7332o.m15729Q(listM21661P);
            if (strM21668W.length() > 127) {
                strM21668W = AbstractC12165o.m21668W(127, strM21668W);
            }
            c5349r.f24793x = strM21668W;
        } else if (str.length() > 127) {
            this.f48209c.f24793x = AbstractC12165o.m21668W(127, str);
        }
        UUID uuidRandomUUID = UUID.randomUUID();
        AbstractC6405j.m14277e(uuidRandomUUID, "randomUUID(...)");
        this.f48208b = uuidRandomUUID;
        String string = uuidRandomUUID.toString();
        AbstractC6405j.m14277e(string, "toString(...)");
        C5349r other = this.f48209c;
        AbstractC6405j.m14278f(other, "other");
        this.f48209c = new C5349r(string, other.f24771b, other.f24772c, other.f24773d, new C13038h(other.f24774e), new C13038h(other.f24775f), other.f24776g, other.f24777h, other.f24778i, new C13032e(other.f24779j), other.f24780k, other.f24781l, other.f24782m, other.f24783n, other.f24784o, other.f24785p, other.f24786q, other.f24787r, other.f24788s, other.f24790u, other.f24791v, other.f24792w, other.f24793x, other.f24794y, SpenSettingSelectionInfo.FIND_TYPE_PLOT);
        return abstractC13055p0Mo22530b;
    }

    /* JADX INFO: renamed from: b */
    public abstract AbstractC13055p0 mo22530b();

    /* JADX INFO: renamed from: c */
    public abstract AbstractC13053o0 mo22531c();

    /* JADX INFO: renamed from: d */
    public final AbstractC13053o0 m22540d(EnumC13024a backoffPolicy, long j11) {
        TimeUnit timeUnit = TimeUnit.MINUTES;
        AbstractC6405j.m14278f(backoffPolicy, "backoffPolicy");
        AbstractC6405j.m14278f(timeUnit, "timeUnit");
        this.f48207a = true;
        C5349r c5349r = this.f48209c;
        c5349r.f24781l = backoffPolicy;
        long millis = timeUnit.toMillis(j11);
        String str = C5349r.f24769z;
        if (millis > 18000000) {
            C13066y.m22547e().m22554h(str, "Backoff delay duration exceeds maximum value");
        }
        if (millis < 10000) {
            C13066y.m22547e().m22554h(str, "Backoff delay duration less than minimum value");
        }
        c5349r.f24782m = AbstractC11346v1.m20597d(millis, 10000L, 18000000L);
        return mo22531c();
    }

    /* JADX INFO: renamed from: e */
    public final AbstractC13053o0 m22541e(C13032e constraints) {
        AbstractC6405j.m14278f(constraints, "constraints");
        this.f48209c.f24779j = constraints;
        return mo22531c();
    }

    /* JADX INFO: renamed from: f */
    public final AbstractC13053o0 m22542f(long j11, TimeUnit timeUnit) {
        AbstractC6405j.m14278f(timeUnit, "timeUnit");
        this.f48209c.f24776g = timeUnit.toMillis(j11);
        if (Long.MAX_VALUE - System.currentTimeMillis() > this.f48209c.f24776g) {
            return mo22531c();
        }
        throw new IllegalArgumentException("The given initial delay is too large and will cause an overflow!");
    }
}
