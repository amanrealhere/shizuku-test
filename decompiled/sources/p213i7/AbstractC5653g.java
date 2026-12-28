package p213i7;

import android.net.NetworkRequest;
import android.util.Log;
import androidx.work.Configuration;
import androidx.work.WorkerExceptionInfo;
import androidx.work.impl.WorkDatabase;
import cg.C1700b;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.AbstractC7337t;
import p008a7.C0120a0;
import p008a7.C0131g;
import p008a7.C0155s;
import p008a7.C0156s0;
import p008a7.InterfaceC0135i;
import p044c4.InterfaceC1530a;
import p099dq.C4010a;
import p187h7.C5334c;
import p187h7.C5349r;
import p187h7.C5354w;
import p257k3.AbstractC6317a;
import p474u9.AbstractC10319z;
import p578y9.AbstractC12365df;
import p606z6.AbstractC13055p0;
import p606z6.C13035f0;
import p606z6.C13038h;
import p606z6.C13066y;
import p606z6.EnumC13047l0;

/* JADX INFO: renamed from: i7.g */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5653g {

    /* JADX INFO: renamed from: a */
    public static final int[] f25756a = {13, 15, 14};

    /* JADX INFO: renamed from: a */
    public static final void m13177a(int i11, StringBuilder sb2) {
        if (i11 <= 0) {
            return;
        }
        ArrayList arrayList = new ArrayList(i11);
        for (int i12 = 0; i12 < i11; i12++) {
            arrayList.add("?");
        }
        sb2.append(AbstractC7332o.m15727O(arrayList, ",", null, null, null, 62));
    }

    /* JADX INFO: renamed from: b */
    public static final void m13178b(C0120a0 c0120a0, String str) {
        C0156s0 c0156s0M354b;
        WorkDatabase workDatabase = c0120a0.f315c;
        AbstractC6405j.m14277e(workDatabase, "getWorkDatabase(...)");
        C5354w c5354wMo2143h = workDatabase.mo2143h();
        C5334c c5334cMo2137b = workDatabase.mo2137b();
        ArrayList arrayListM15782l = AbstractC7333p.m15782l(str);
        while (!arrayListM15782l.isEmpty()) {
            String str2 = (String) AbstractC7337t.m15790t(arrayListM15782l);
            EnumC13047l0 enumC13047l0M12827d = c5354wMo2143h.m12827d(str2);
            if (enumC13047l0M12827d != EnumC13047l0.SUCCEEDED && enumC13047l0M12827d != EnumC13047l0.FAILED) {
                ((Number) AbstractC10319z.m19575c(c5354wMo2143h.f24803a, false, true, new C1700b(str2, 27))).intValue();
            }
            arrayListM15782l.addAll(c5334cMo2137b.m12814a(str2));
        }
        C0131g c0131g = c0120a0.f318f;
        AbstractC6405j.m14277e(c0131g, "getProcessor(...)");
        synchronized (c0131g.f363k) {
            C13066y.m22547e().m22549a(C0131g.f352l, "Processor cancelling " + str);
            c0131g.f361i.add(str);
            c0156s0M354b = c0131g.m354b(str);
        }
        C0131g.m352d(str, c0156s0M354b, 1);
        Iterator it = c0120a0.f317e.iterator();
        while (it.hasNext()) {
            ((InterfaceC0135i) it.next()).cancel(str);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m13179c(WorkDatabase workDatabase, Configuration configuration, C0155s c0155s) {
        int i11;
        AbstractC6405j.m14278f(workDatabase, "workDatabase");
        AbstractC6405j.m14278f(configuration, "configuration");
        ArrayList arrayListM15782l = AbstractC7333p.m15782l(c0155s);
        int i12 = 0;
        while (!arrayListM15782l.isEmpty()) {
            C0155s c0155s2 = (C0155s) AbstractC7337t.m15790t(arrayListM15782l);
            List list = c0155s2.f434d;
            AbstractC6405j.m14277e(list, "getWork(...)");
            if (list.isEmpty()) {
                i11 = 0;
            } else {
                Iterator it = list.iterator();
                i11 = 0;
                while (it.hasNext()) {
                    if (((AbstractC13055p0) it.next()).f48213b.f24779j.m22533b() && (i11 = i11 + 1) < 0) {
                        AbstractC7333p.m15784n();
                        throw null;
                    }
                }
            }
            i12 += i11;
            List list2 = c0155s2.f437g;
            if (list2 != null) {
                arrayListM15782l.addAll(list2);
            }
        }
        if (i12 == 0) {
            return;
        }
        int iIntValue = ((Number) AbstractC10319z.m19575c(workDatabase.mo2143h().f24803a, true, false, new C4010a(16))).intValue();
        int i13 = configuration.f3436p;
        if (iIntValue + i12 > i13) {
            throw new IllegalArgumentException(AbstractC6317a.m14169m(AbstractC2834b.m8502s("Too many workers with contentUriTriggers are enqueued:\ncontentUriTrigger workers limit: ", ";\nalready enqueued count: ", ";\ncurrent enqueue operation count: ", i13, iIntValue), i12, ".\nTo address this issue you can: \n1. enqueue less workers or batch some of workers with content uri triggers together;\n2. increase limit via Configuration.Builder.setContentUriTriggerWorkersLimit;\nPlease beware that workers with content uri triggers immediately occupy slots in JobScheduler so no updates to content uris are missed."));
        }
    }

    /* JADX INFO: renamed from: d */
    public static final NetworkRequest m13180d(int[] capabilities, int[] transports) {
        AbstractC6405j.m14278f(capabilities, "capabilities");
        AbstractC6405j.m14278f(transports, "transports");
        NetworkRequest.Builder builder = new NetworkRequest.Builder();
        for (int i11 : capabilities) {
            try {
                builder.addCapability(i11);
            } catch (IllegalArgumentException e2) {
                C13066y c13066yM22547e = C13066y.m22547e();
                String str = C5652f.f25754b;
                String str2 = C5652f.f25754b;
                String str3 = "Ignoring adding capability '" + i11 + '\'';
                if (c13066yM22547e.f48232a <= 5) {
                    Log.w(str2, str3, e2);
                }
            }
        }
        for (int i12 = 0; i12 < 3; i12++) {
            int i13 = f25756a[i12];
            if (!AbstractC7329l.m15688e(i13, capabilities)) {
                try {
                    builder.removeCapability(i13);
                } catch (IllegalArgumentException e11) {
                    C13066y c13066yM22547e2 = C13066y.m22547e();
                    String str4 = C5652f.f25754b;
                    String str5 = C5652f.f25754b;
                    String str6 = "Ignoring removing default capability '" + i13 + '\'';
                    if (c13066yM22547e2.f48232a <= 5) {
                        Log.w(str5, str6, e11);
                    }
                }
            }
        }
        for (int i14 : transports) {
            builder.addTransportType(i14);
        }
        NetworkRequest networkRequestBuild = builder.build();
        AbstractC6405j.m14277e(networkRequestBuild, "build(...)");
        return networkRequestBuild;
    }

    /* JADX INFO: renamed from: e */
    public static final void m13181e(InterfaceC1530a interfaceC1530a, WorkerExceptionInfo workerExceptionInfo, String tag) {
        AbstractC6405j.m14278f(interfaceC1530a, "<this>");
        AbstractC6405j.m14278f(tag, "tag");
        try {
            interfaceC1530a.accept(workerExceptionInfo);
        } catch (Throwable th2) {
            C13066y.m22547e().m22552d(tag, "Exception handler threw an exception", th2);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final C5349r m13182f(List schedulers, C5349r workSpec) {
        AbstractC6405j.m14278f(schedulers, "schedulers");
        AbstractC6405j.m14278f(workSpec, "workSpec");
        boolean zM22536b = workSpec.f24774e.m22536b("androidx.work.multiprocess.RemoteListenableDelegatingWorker.ARGUMENT_REMOTE_LISTENABLE_WORKER_NAME");
        boolean zM22536b2 = workSpec.f24774e.m22536b("androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_PACKAGE_NAME");
        boolean zM22536b3 = workSpec.f24774e.m22536b("androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_CLASS_NAME");
        if (zM22536b || !zM22536b2 || !zM22536b3) {
            return workSpec;
        }
        String str = workSpec.f24772c;
        C13035f0 c13035f0 = new C13035f0();
        LinkedHashMap linkedHashMap = (LinkedHashMap) c13035f0.f48176a;
        C13038h data = workSpec.f24774e;
        AbstractC6405j.m14278f(data, "data");
        c13035f0.m22534a(data.f48186a);
        linkedHashMap.put("androidx.work.multiprocess.RemoteListenableDelegatingWorker.ARGUMENT_REMOTE_LISTENABLE_WORKER_NAME", str);
        C13038h c13038h = new C13038h(linkedHashMap);
        AbstractC12365df.m21892c(c13038h);
        return C5349r.m12820b(workSpec, null, null, "androidx.work.multiprocess.RemoteListenableDelegatingWorker", c13038h, 0, 0L, 0, 0, 0L, 0, 33554411);
    }
}
