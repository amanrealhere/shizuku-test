package p522w9;

import android.content.Context;
import android.os.SystemClock;
import ca.C1615m;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import md.AbstractC7248c;
import md.C7252g;
import md.C7256k;
import md.EnumC7258m;
import p172g9.C5103f;
import p390q9.C8553d;
import p430rr.RunnableC8972a;
import p457t9.CallableC9775p;
import p457t9.CallableC9776q;
import p474u9.C10077c;

/* JADX INFO: renamed from: w9.wg */
/* JADX INFO: loaded from: classes.dex */
public final class C11379wg {

    /* JADX INFO: renamed from: k */
    public static C11045f0 f44241k;

    /* JADX INFO: renamed from: l */
    public static final C10077c f44242l;

    /* JADX INFO: renamed from: a */
    public final String f44243a;

    /* JADX INFO: renamed from: b */
    public final String f44244b;

    /* JADX INFO: renamed from: c */
    public final C11307sg f44245c;

    /* JADX INFO: renamed from: d */
    public final C7256k f44246d;

    /* JADX INFO: renamed from: e */
    public final C1615m f44247e;

    /* JADX INFO: renamed from: f */
    public final C1615m f44248f;

    /* JADX INFO: renamed from: g */
    public final String f44249g;

    /* JADX INFO: renamed from: h */
    public final int f44250h;

    /* JADX INFO: renamed from: i */
    public final HashMap f44251i = new HashMap();

    /* JADX INFO: renamed from: j */
    public final HashMap f44252j = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        Objects.requireNonNull(objArr[0]);
        Objects.requireNonNull(objArr[1]);
        f44242l = new C10077c(2, objArr);
    }

    public C11379wg(Context context, C7256k c7256k, C11307sg c11307sg, String str) {
        this.f44243a = context.getPackageName();
        this.f44244b = AbstractC7248c.m15597a(context);
        this.f44246d = c7256k;
        this.f44245c = c11307sg;
        C10967ah.m20330b();
        this.f44249g = str;
        C7252g c7252gM15602a = C7252g.m15602a();
        CallableC9775p callableC9775p = new CallableC9775p(3, this);
        c7252gM15602a.getClass();
        this.f44247e = C7252g.m15603b(callableC9775p);
        C7252g c7252gM15602a2 = C7252g.m15602a();
        Objects.requireNonNull(c7256k);
        CallableC9776q callableC9776q = new CallableC9776q(c7256k, 3);
        c7252gM15602a2.getClass();
        this.f44248f = C7252g.m15603b(callableC9776q);
        C10077c c10077c = f44242l;
        this.f44250h = c10077c.containsKey(str) ? C8553d.m17643d(context, (String) c10077c.get(str), false) : -1;
    }

    /* JADX INFO: renamed from: a */
    public static long m20636a(ArrayList arrayList, double d11) {
        return ((Long) arrayList.get(Math.max(((int) Math.ceil((d11 / 100.0d) * ((double) arrayList.size()))) - 1, 0))).longValue();
    }

    /* JADX INFO: renamed from: b */
    public final void m20637b(InterfaceC11361vg interfaceC11361vg, EnumC11095hc enumC11095hc) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (m20639d(enumC11095hc, jElapsedRealtime)) {
            this.f44251i.put(enumC11095hc, Long.valueOf(jElapsedRealtime));
            EnumC7258m.zza.execute(new RunnableC8972a((Object) this, (Object) interfaceC11361vg.mo11440a(), (Enum) enumC11095hc, m20638c(), 5));
        }
    }

    /* JADX INFO: renamed from: c */
    public final String m20638c() {
        C1615m c1615m = this.f44247e;
        if (c1615m.m3461f()) {
            return (String) c1615m.m3459d();
        }
        return C5103f.f23991c.m12579a(this.f44249g);
    }

    /* JADX INFO: renamed from: d */
    public final boolean m20639d(EnumC11095hc enumC11095hc, long j11) {
        HashMap map = this.f44251i;
        return map.get(enumC11095hc) == null || j11 - ((Long) map.get(enumC11095hc)).longValue() > TimeUnit.SECONDS.toMillis(30L);
    }
}
