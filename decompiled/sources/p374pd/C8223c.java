package p374pd;

import android.content.Context;
import android.os.SystemClock;
import ca.C1615m;
import md.EnumC7258m;
import p172g9.C5103f;
import p20.C8114d;
import p430rr.RunnableC8972a;
import p457t9.C9778s;
import p474u9.AbstractC10109e9;
import p474u9.AbstractC10164j9;
import p474u9.C10076b9;
import p474u9.C10106e6;
import p474u9.C10142h9;
import p474u9.C10151i7;
import p474u9.C10186l9;
import p474u9.C10205n6;
import p474u9.C10318y8;
import p474u9.EnumC10172k6;
import p474u9.EnumC10183l6;
import p474u9.EnumC10194m6;
import p578y9.AbstractC12744z0;
import t00.C9699a;

/* JADX INFO: renamed from: pd.c */
/* JADX INFO: loaded from: classes.dex */
public final class C8223c {

    /* JADX INFO: renamed from: c */
    public static final C10186l9 f34726c;

    /* JADX INFO: renamed from: a */
    public final C10076b9 f34727a;

    /* JADX INFO: renamed from: b */
    public boolean f34728b;

    static {
        C10142h9 c10142h9 = AbstractC10164j9.f41227b;
        Object[] objArr = {"com.google.android.gms.mlkit.langid", "com.google.android.gms.mlkit.nlclassifier", "com.google.android.gms.tflite_dynamite"};
        AbstractC12744z0.m22252a(3, objArr);
        f34726c = new C10186l9(3, objArr);
    }

    public C8223c(Context context) {
        C10076b9 c10076b9;
        synchronized (AbstractC10109e9.class) {
            byte b9 = (byte) (((byte) 1) | 2);
            if (b9 != 3) {
                StringBuilder sb2 = new StringBuilder();
                if ((b9 & 1) == 0) {
                    sb2.append(" enableFirelog");
                }
                if ((b9 & 2) == 0) {
                    sb2.append(" firelogEventType");
                }
                throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
            }
            C10318y8 c10318y8 = new C10318y8();
            synchronized (AbstractC10109e9.class) {
                try {
                    if (AbstractC10109e9.f41170a == null) {
                        AbstractC10109e9.f41170a = new C9778s(1);
                    }
                    c10076b9 = (C10076b9) AbstractC10109e9.f41170a.m15600c(c10318y8);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            this.f34727a = c10076b9;
        }
        this.f34727a = c10076b9;
    }

    /* JADX INFO: renamed from: a */
    public final void m17326a(long j11, EnumC10183l6 enumC10183l6) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        C10205n6 c10205n6 = new C10205n6();
        c10205n6.f41258c = EnumC10172k6.TYPE_THIN;
        C8114d c8114d = new C8114d(13, false);
        C9699a c9699a = new C9699a((char) 0, 2);
        c9699a.f40026b = Long.valueOf(Long.MAX_VALUE & (jElapsedRealtime - j11));
        c9699a.f40027c = enumC10183l6;
        c8114d.f34309b = new C10106e6(c9699a);
        c10205n6.f41259d = new C10151i7(c8114d);
        C9699a c9699a2 = new C9699a(c10205n6);
        EnumC10194m6 enumC10194m6 = EnumC10194m6.ON_DEVICE_LANGUAGE_IDENTIFICATION_LOAD;
        C10076b9 c10076b9 = this.f34727a;
        C1615m c1615m = c10076b9.f41126e;
        EnumC7258m.zza.execute(new RunnableC8972a((Object) c10076b9, (Object) c9699a2, (Enum) enumC10194m6, c1615m.m3461f() ? (String) c1615m.m3459d() : C5103f.f23991c.m12579a(c10076b9.f41128g), 4));
    }
}
