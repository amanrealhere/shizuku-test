package p008a7;

import android.content.Context;
import androidx.room.C0639f0;
import androidx.room.ExecutorC0625a1;
import androidx.work.Configuration;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import aq.C0726b0;
import com.samsung.android.app.smartcapture.R;
import j50.AbstractC6104e;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import p004a3.C0080h;
import p010a9.C0179d;
import p030b7.C1076c;
import p047c7.C1576d;
import p213i7.AbstractC5654h;
import p606z6.C13042j;
import p606z6.C13066y;

/* JADX INFO: renamed from: a7.c0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0124c0 {
    /* JADX INFO: renamed from: a */
    public static void m349a(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr[1] ^ jArr2[1];
        jArr3[2] = jArr[2] ^ jArr2[2];
        jArr3[3] = jArr2[3] ^ jArr[3];
    }

    /* JADX INFO: renamed from: b */
    public static void m350b(long[] jArr, long[] jArr2) {
        jArr2[0] = jArr[0];
        jArr2[1] = jArr[1];
        jArr2[2] = jArr[2];
        jArr2[3] = jArr[3];
    }

    /* JADX INFO: renamed from: c */
    public static final C0120a0 m351c(Context context, Configuration configuration) {
        C0639f0 c0639f0M13877a;
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(configuration, "configuration");
        C0726b0 c0726b0 = new C0726b0(configuration.f3423c);
        Context applicationContext = context.getApplicationContext();
        AbstractC6405j.m14277e(applicationContext, "getApplicationContext(...)");
        ExecutorC0625a1 executorC0625a1 = (ExecutorC0625a1) c0726b0.f3519b;
        AbstractC6405j.m14277e(executorC0625a1, "getSerialTaskExecutor(...)");
        C13042j clock = configuration.f3424d;
        boolean z9 = context.getResources().getBoolean(R.bool.workmanager_test_configuration);
        AbstractC6405j.m14278f(clock, "clock");
        int i11 = 0;
        if (z9) {
            c0639f0M13877a = new C0639f0(applicationContext, null, WorkDatabase.class);
            c0639f0M13877a.f3158i = true;
        } else {
            c0639f0M13877a = AbstractC6104e.m13877a(applicationContext, "androidx.work.workdb", WorkDatabase.class);
            c0639f0M13877a.f3157h = new C0157t(applicationContext, i11);
        }
        c0639f0M13877a.f3155f = executorC0625a1;
        c0639f0M13877a.f3153d.add(new C0119a(clock));
        c0639f0M13877a.m2067a(C0123c.f329h);
        c0639f0M13877a.m2067a(new C0133h(applicationContext, 2, 3));
        c0639f0M13877a.m2067a(C0123c.f330i);
        c0639f0M13877a.m2067a(C0123c.f331j);
        c0639f0M13877a.m2067a(new C0133h(applicationContext, 5, 6));
        c0639f0M13877a.m2067a(C0123c.f332k);
        c0639f0M13877a.m2067a(C0123c.f333l);
        c0639f0M13877a.m2067a(C0123c.f334m);
        c0639f0M13877a.m2067a(new C0133h(applicationContext));
        c0639f0M13877a.m2067a(new C0133h(applicationContext, 10, 11));
        c0639f0M13877a.m2067a(C0123c.f325d);
        c0639f0M13877a.m2067a(C0123c.f326e);
        c0639f0M13877a.m2067a(C0123c.f327f);
        c0639f0M13877a.m2067a(C0123c.f328g);
        c0639f0M13877a.m2067a(new C0133h(applicationContext, 21, 22));
        c0639f0M13877a.f3165p = false;
        c0639f0M13877a.f3166q = true;
        c0639f0M13877a.f3167r = true;
        WorkDatabase workDatabase = (WorkDatabase) c0639f0M13877a.m2068b();
        Context applicationContext2 = context.getApplicationContext();
        AbstractC6405j.m14277e(applicationContext2, "getApplicationContext(...)");
        C0179d c0179d = new C0179d(applicationContext2, c0726b0);
        C0131g c0131g = new C0131g(context.getApplicationContext(), configuration, c0726b0, workDatabase);
        int i12 = C0122b0.f324a;
        String str = AbstractC0141l.f399a;
        C1576d c1576d = new C1576d(context, workDatabase, configuration);
        AbstractC5654h.m13183a(context, SystemJobService.class, true);
        C13066y.m22547e().m22549a(AbstractC0141l.f399a, "Created SystemJobScheduler and enabled SystemJobService");
        return new C0120a0(context.getApplicationContext(), configuration, c0726b0, workDatabase, AbstractC7333p.m15780j(c1576d, new C1076c(context, configuration, c0179d, c0131g, new C0080h(c0131g, c0726b0), c0726b0)), c0131g, c0179d);
    }
}
