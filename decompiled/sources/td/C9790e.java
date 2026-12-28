package td;

import ac.C0218d;
import ac.C0222h;
import android.os.SystemClock;
import bz.C1227a;
import ca.AbstractC1611i;
import ca.C1615m;
import id.C5673a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import md.AbstractC7251f;
import md.C7253h;
import md.EnumC7258m;
import p010a9.C0179d;
import p097dn.C4005b;
import p172g9.AbstractC5116s;
import p172g9.C5104g;
import p172g9.C5107j;
import p334o2.C7783n;
import p393qd.C8570b;
import p423rd.C8949a;
import p430rr.RunnableC8972a;
import p477ud.C10373a;
import p502vd.C10750a;
import p504vm.C10762a;
import p522w9.C11303sc;
import p522w9.C11379wg;
import p522w9.C11381x0;
import p522w9.C11397xg;
import p522w9.EnumC11057fc;
import p522w9.EnumC11076gc;
import p522w9.EnumC11095hc;
import p522w9.EnumC11265qc;
import p522w9.EnumC11284rc;
import p522w9.RunnableC11343ug;

/* JADX INFO: renamed from: td.e */
/* JADX INFO: loaded from: classes.dex */
public final class C9790e extends AbstractC7251f {

    /* JADX INFO: renamed from: k */
    public static boolean f40185k = true;

    /* JADX INFO: renamed from: e */
    public final C8570b f40186e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC9791f f40187f;

    /* JADX INFO: renamed from: g */
    public final C11379wg f40188g;

    /* JADX INFO: renamed from: h */
    public final C11397xg f40189h;

    /* JADX INFO: renamed from: i */
    public final C10750a f40190i = new C10750a();

    /* JADX INFO: renamed from: j */
    public boolean f40191j;

    public C9790e(C7253h c7253h, C8570b c8570b, InterfaceC9791f interfaceC9791f, C11379wg c11379wg) {
        AbstractC5116s.m12596f(c7253h, "MlKitContext can not be null");
        AbstractC5116s.m12596f(c8570b, "BarcodeScannerOptions can not be null");
        this.f40186e = c8570b;
        this.f40187f = interfaceC9791f;
        this.f40188g = c11379wg;
        this.f40189h = new C11397xg(c7253h.m15607b(), 0);
    }

    @Override // c20.AbstractC1500l
    /* JADX INFO: renamed from: d */
    public final synchronized void mo3344d() {
        this.f40191j = this.f40187f.mo12453h();
    }

    @Override // c20.AbstractC1500l
    /* JADX INFO: renamed from: e */
    public final synchronized void mo3345e() {
        try {
            this.f40187f.mo12452g();
            f40185k = true;
            C10762a c10762a = new C10762a(10);
            EnumC11057fc enumC11057fc = this.f40191j ? EnumC11057fc.TYPE_THICK : EnumC11057fc.TYPE_THIN;
            C11379wg c11379wg = this.f40188g;
            c10762a.f42936d = enumC11057fc;
            C0179d c0179d = new C0179d(17, false);
            c0179d.f524c = AbstractC9786a.m19028a(this.f40186e);
            c10762a.f42937e = new C11303sc(c0179d);
            EnumC7258m.zza.execute(new RunnableC8972a((Object) c11379wg, (Object) new C0222h(c10762a, 0), (Enum) EnumC11095hc.ON_DEVICE_BARCODE_CLOSE, c11379wg.m20638c(), 5));
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // md.AbstractC7251f
    /* JADX INFO: renamed from: g */
    public final Object mo15601g(C10373a c10373a) throws Throwable {
        C9790e c9790e;
        C10373a c10373a2;
        synchronized (this) {
            try {
                try {
                    C10750a c10750a = this.f40190i;
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    c10750a.m20081a(c10373a);
                    try {
                        ArrayList arrayListMo12450c = this.f40187f.mo12450c(c10373a);
                        c9790e = this;
                        c10373a2 = c10373a;
                        try {
                            c9790e.m19031h(EnumC11076gc.NO_ERROR, jElapsedRealtime, c10373a2, arrayListMo12450c);
                            f40185k = false;
                            return arrayListMo12450c;
                        } catch (C5673a e2) {
                            e = e2;
                            C5673a c5673a = e;
                            c9790e.m19031h(c5673a.f25801a == 14 ? EnumC11076gc.MODEL_NOT_DOWNLOADED : EnumC11076gc.UNKNOWN_ERROR, jElapsedRealtime, c10373a2, null);
                            throw c5673a;
                        }
                    } catch (C5673a e11) {
                        e = e11;
                        c9790e = this;
                        c10373a2 = c10373a;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
        throw th;
    }

    /* JADX INFO: renamed from: h */
    public final void m19031h(EnumC11076gc enumC11076gc, long j11, C10373a c10373a, List list) {
        C0218d c0218d = new C0218d(1);
        C0218d c0218d2 = new C0218d(1);
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C8949a c8949a = (C8949a) it.next();
                int format = c8949a.f37250a.getFormat();
                if (format > 4096 || format == 0) {
                    format = -1;
                }
                EnumC11265qc enumC11265qc = (EnumC11265qc) AbstractC9786a.f40177a.get(format);
                if (enumC11265qc == null) {
                    enumC11265qc = EnumC11265qc.FORMAT_UNKNOWN;
                }
                c0218d.m516e(enumC11265qc);
                EnumC11284rc enumC11284rc = (EnumC11284rc) AbstractC9786a.f40178b.get(c8949a.f37250a.mo17194j());
                if (enumC11284rc == null) {
                    enumC11284rc = EnumC11284rc.TYPE_UNKNOWN;
                }
                c0218d2.m516e(enumC11284rc);
            }
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j11;
        this.f40188g.m20637b(new C4005b(this, jElapsedRealtime, enumC11076gc, c0218d, c0218d2, c10373a), EnumC11095hc.ON_DEVICE_BARCODE_DETECT);
        C0179d c0179d = new C0179d(15, false);
        c0179d.f523b = enumC11076gc;
        c0179d.f524c = Boolean.valueOf(f40185k);
        c0179d.f525d = AbstractC9786a.m19028a(this.f40186e);
        c0179d.f526e = c0218d.m518g();
        c0179d.f527f = c0218d2.m518g();
        EnumC7258m.zza.execute(new RunnableC11343ug(this.f40188g, EnumC11095hc.AGGREGATED_ON_DEVICE_BARCODE_DETECTION, new C11381x0(c0179d), jElapsedRealtime, new C7783n(this), 0));
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z9 = this.f40191j;
        long j12 = jCurrentTimeMillis - jElapsedRealtime;
        C11397xg c11397xg = this.f40189h;
        int i11 = true != z9 ? 24301 : 24302;
        int iMo20381a = enumC11076gc.mo20381a();
        synchronized (c11397xg) {
            AtomicLong atomicLong = c11397xg.f44292b;
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            if (atomicLong.get() != -1 && jElapsedRealtime2 - c11397xg.f44292b.get() <= TimeUnit.MINUTES.toMillis(30L)) {
                return;
            }
            C1615m c1615mM13189d = c11397xg.f44291a.m13189d(new C5107j(0, Arrays.asList(new C5104g(i11, iMo20381a, 0, j12, jCurrentTimeMillis, null, null, 0, -1))));
            C1227a c1227a = new C1227a(c11397xg, jElapsedRealtime2, 5);
            c1615mM13189d.getClass();
            c1615mM13189d.m3456a(AbstractC1611i.f6536a, c1227a);
        }
    }
}
