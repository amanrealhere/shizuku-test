package p611zd;

import android.os.SystemClock;
import androidx.fragment.app.C0468m0;
import bz.C1227a;
import ca.AbstractC1611i;
import ca.C1615m;
import id.C5673a;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import md.AbstractC7251f;
import md.C7253h;
import md.EnumC7258m;
import p172g9.C5104g;
import p172g9.C5107j;
import p477ud.C10373a;
import p522w9.C11397xg;
import p522w9.RunnableC11343ug;
import p525wd.C11445e;
import p525wd.InterfaceC11447g;
import p578y9.C12422h0;
import p578y9.C12491kg;
import p578y9.C12638t1;
import p578y9.C12669ue;
import p578y9.EnumC12666ub;
import p578y9.EnumC12684vb;
import r00.C8818a;
import r50.C8886s;

/* JADX INFO: renamed from: zd.a */
/* JADX INFO: loaded from: classes.dex */
public final class C13123a extends AbstractC7251f {

    /* JADX INFO: renamed from: i */
    public static final C0468m0 f48320i = new C0468m0(4);

    /* JADX INFO: renamed from: j */
    public static boolean f48321j = true;

    /* JADX INFO: renamed from: e */
    public final InterfaceC13125c f48322e;

    /* JADX INFO: renamed from: f */
    public final C12491kg f48323f;

    /* JADX INFO: renamed from: g */
    public final C11397xg f48324g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC11447g f48325h;

    public C13123a(C12491kg c12491kg, InterfaceC13125c interfaceC13125c, InterfaceC11447g interfaceC11447g) {
        super((interfaceC11447g.mo562d() == 8 || interfaceC11447g.mo562d() == 7) ? new C0468m0(4) : f48320i);
        this.f48323f = c12491kg;
        this.f48322e = interfaceC13125c;
        this.f48324g = new C11397xg(C7253h.m15604c().m15607b(), 1);
        this.f48325h = interfaceC11447g;
    }

    @Override // c20.AbstractC1500l
    /* JADX INFO: renamed from: d */
    public final synchronized void mo3344d() {
        this.f48322e.mo1369g();
    }

    @Override // c20.AbstractC1500l
    /* JADX INFO: renamed from: e */
    public final synchronized void mo3345e() {
        f48321j = true;
        this.f48322e.mo1370h();
    }

    @Override // md.AbstractC7251f
    /* JADX INFO: renamed from: g */
    public final Object mo15601g(C10373a c10373a) {
        C11445e c11445eMo1365c;
        synchronized (this) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            try {
                c11445eMo1365c = this.f48322e.mo1365c(c10373a);
                m22599h(EnumC12666ub.NO_ERROR, jElapsedRealtime, c10373a);
                f48321j = false;
            } catch (C5673a e2) {
                m22599h(e2.f25801a == 14 ? EnumC12666ub.MODEL_NOT_DOWNLOADED : EnumC12666ub.UNKNOWN_ERROR, jElapsedRealtime, c10373a);
                throw e2;
            }
        }
        return c11445eMo1365c;
    }

    /* JADX INFO: renamed from: h */
    public final void m22599h(EnumC12666ub enumC12666ub, long j11, C10373a c10373a) {
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j11;
        this.f48323f.m22002b(new C8818a(this, jElapsedRealtime, enumC12666ub, c10373a), EnumC12684vb.ON_DEVICE_TEXT_DETECT);
        C12422h0 c12422h0 = new C12422h0();
        c12422h0.f46713a = enumC12666ub;
        c12422h0.f46714b = Boolean.valueOf(f48321j);
        C8886s c8886s = new C8886s();
        c8886s.f37036a = AbstractC13124b.m22602c(this.f48325h.mo562d());
        c12422h0.f46715c = new C12669ue(c8886s);
        C12638t1 c12638t1 = new C12638t1(c12422h0);
        C8886s c8886s2 = new C8886s(this);
        EnumC7258m.zza.execute(new RunnableC11343ug(this.f48323f, EnumC12684vb.AGGREGATED_ON_DEVICE_TEXT_DETECTION, c12638t1, jElapsedRealtime, c8886s2, 1));
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j12 = jCurrentTimeMillis - jElapsedRealtime;
        C11397xg c11397xg = this.f48324g;
        int iMo566h = this.f48325h.mo566h();
        int iMo21860a = enumC12666ub.mo21860a();
        synchronized (c11397xg) {
            AtomicLong atomicLong = c11397xg.f44292b;
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            if (atomicLong.get() != -1 && jElapsedRealtime2 - c11397xg.f44292b.get() <= TimeUnit.MINUTES.toMillis(30L)) {
                return;
            }
            C1615m c1615mM13189d = c11397xg.f44291a.m13189d(new C5107j(0, Arrays.asList(new C5104g(iMo566h, iMo21860a, 0, j12, jCurrentTimeMillis, null, null, 0, -1))));
            C1227a c1227a = new C1227a(c11397xg, jElapsedRealtime2, 6);
            c1615mM13189d.getClass();
            c1615mM13189d.m3456a(AbstractC1611i.f6536a, c1227a);
        }
    }
}
