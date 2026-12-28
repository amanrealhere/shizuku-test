package p578y9;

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

/* JADX INFO: renamed from: y9.kg */
/* JADX INFO: loaded from: classes.dex */
public final class C12491kg {

    /* JADX INFO: renamed from: k */
    public static C12672v f46794k;

    /* JADX INFO: renamed from: l */
    public static final C10077c f46795l;

    /* JADX INFO: renamed from: a */
    public final String f46796a;

    /* JADX INFO: renamed from: b */
    public final String f46797b;

    /* JADX INFO: renamed from: c */
    public final C12420gg f46798c;

    /* JADX INFO: renamed from: d */
    public final C7256k f46799d;

    /* JADX INFO: renamed from: e */
    public final C1615m f46800e;

    /* JADX INFO: renamed from: f */
    public final C1615m f46801f;

    /* JADX INFO: renamed from: g */
    public final String f46802g;

    /* JADX INFO: renamed from: h */
    public final int f46803h;

    /* JADX INFO: renamed from: i */
    public final HashMap f46804i = new HashMap();

    /* JADX INFO: renamed from: j */
    public final HashMap f46805j = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        Objects.requireNonNull(objArr[0]);
        Objects.requireNonNull(objArr[1]);
        f46795l = new C10077c(4, objArr);
    }

    public C12491kg(Context context, C7256k c7256k, C12420gg c12420gg, String str) {
        this.f46796a = context.getPackageName();
        this.f46797b = AbstractC7248c.m15597a(context);
        this.f46799d = c7256k;
        this.f46798c = c12420gg;
        C12545ng.m22074b();
        this.f46802g = str;
        C7252g c7252gM15602a = C7252g.m15602a();
        CallableC9775p callableC9775p = new CallableC9775p(5, this);
        c7252gM15602a.getClass();
        this.f46800e = C7252g.m15603b(callableC9775p);
        C7252g c7252gM15602a2 = C7252g.m15602a();
        Objects.requireNonNull(c7256k);
        CallableC9776q callableC9776q = new CallableC9776q(c7256k, 5);
        c7252gM15602a2.getClass();
        this.f46801f = C7252g.m15603b(callableC9776q);
        C10077c c10077c = f46795l;
        this.f46803h = c10077c.containsKey(str) ? C8553d.m17643d(context, (String) c10077c.get(str), false) : -1;
    }

    /* JADX INFO: renamed from: a */
    public static long m22001a(ArrayList arrayList, double d11) {
        return ((Long) arrayList.get(Math.max(((int) Math.ceil((d11 / 100.0d) * ((double) arrayList.size()))) - 1, 0))).longValue();
    }

    /* JADX INFO: renamed from: b */
    public final void m22002b(InterfaceC12473jg interfaceC12473jg, EnumC12684vb enumC12684vb) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (m22004d(enumC12684vb, jElapsedRealtime)) {
            this.f46804i.put(enumC12684vb, Long.valueOf(jElapsedRealtime));
            EnumC7258m.zza.execute(new RunnableC8972a((Object) this, (Object) interfaceC12473jg.mo2547a(), (Enum) enumC12684vb, m22003c(), 7));
        }
    }

    /* JADX INFO: renamed from: c */
    public final String m22003c() {
        C1615m c1615m = this.f46800e;
        if (c1615m.m3461f()) {
            return (String) c1615m.m3459d();
        }
        return C5103f.f23991c.m12579a(this.f46802g);
    }

    /* JADX INFO: renamed from: d */
    public final boolean m22004d(EnumC12684vb enumC12684vb, long j11) {
        HashMap map = this.f46804i;
        return map.get(enumC12684vb) == null || j11 - ((Long) map.get(enumC12684vb)).longValue() > TimeUnit.SECONDS.toMillis(30L);
    }
}
