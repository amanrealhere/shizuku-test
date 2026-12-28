package p305m7;

import android.content.Context;
import androidx.room.ExecutorC0625a1;
import androidx.work.Configuration;
import androidx.work.WorkerParameters;
import aq.C0726b0;
import ca.ExecutorC1614l;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import java.util.HashMap;
import java.util.HashSet;
import java.util.UUID;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.AbstractC6422a;
import p005a4.RunnableC0104p;
import p021ay.AbstractC0878d0;
import p039c.RunnableC1247i;
import p040c0.C1277g;
import p191hb.C5374f;
import p203hy.C5518c;
import p318n7.C7500f;
import p318n7.C7501g;
import p318n7.C7512r;
import p499v8.C10725d;
import p522w9.AbstractC11061fg;
import p602z2.C12978n;
import p602z2.C12979o;
import p606z6.AbstractC13065x;
import p606z6.C13038h;
import p606z6.C13066y;

/* JADX INFO: renamed from: m7.j */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC7221j extends AbstractBinderC7213b {

    /* JADX INFO: renamed from: n */
    public static final String f30646n = C13066y.m22548g("ListenableWorkerImpl");

    /* JADX INFO: renamed from: o */
    public static final byte[] f30647o = new byte[0];

    /* JADX INFO: renamed from: p */
    public static final Object f30648p = new Object();

    /* JADX INFO: renamed from: h */
    public final Context f30649h;

    /* JADX INFO: renamed from: i */
    public final Configuration f30650i;

    /* JADX INFO: renamed from: j */
    public final C0726b0 f30651j;

    /* JADX INFO: renamed from: k */
    public final C5374f f30652k;

    /* JADX INFO: renamed from: l */
    public final HashMap f30653l;

    /* JADX INFO: renamed from: m */
    public final HashMap f30654m;

    public BinderC7221j(AbstractServiceC7236y abstractServiceC7236y) {
        attachInterface(this, InterfaceC7214c.f30635c);
        this.f30649h = abstractServiceC7236y.getApplicationContext();
        if (C7235x.f30688f == null) {
            synchronized (C7235x.f30687e) {
                try {
                    if (C7235x.f30688f == null) {
                        C7235x.f30688f = new C7235x(abstractServiceC7236y);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        C7235x c7235x = C7235x.f30688f;
        this.f30650i = c7235x.f30689a;
        this.f30651j = c7235x.f30690b;
        this.f30652k = c7235x.f30692d;
        this.f30653l = new HashMap();
        this.f30654m = new HashMap();
    }

    @Override // p305m7.InterfaceC7214c
    /* JADX INFO: renamed from: b */
    public final void mo15523b(InterfaceC7218g interfaceC7218g, byte[] bArr) {
        try {
            C7500f c7500f = (C7500f) AbstractC11061fg.m20386b(bArr, C7500f.CREATOR);
            String str = c7500f.f31354a;
            int i11 = c7500f.f31355b;
            C13066y.m22547e().m22549a(f30646n, "Interrupting work with id (" + str + ")");
            AbstractC13065x abstractC13065x = (AbstractC13065x) this.f30653l.get(str);
            if (abstractC13065x != null) {
                ((ExecutorC0625a1) this.f30651j.f3519b).execute(new RunnableC1247i(abstractC13065x, i11, interfaceC7218g, 4));
            } else {
                RunnableC7219h.m15531b(interfaceC7218g, f30647o);
            }
        } catch (Throwable th2) {
            RunnableC7219h.m15530a(interfaceC7218g, th2);
        }
    }

    @Override // p305m7.InterfaceC7214c
    /* JADX INFO: renamed from: h */
    public final void mo15524h(InterfaceC7218g interfaceC7218g, byte[] bArr) {
        C0726b0 c0726b0 = this.f30651j;
        try {
            C7501g c7501g = (C7501g) AbstractC11061fg.m20386b(bArr, C7501g.CREATOR);
            C7512r c7512r = c7501g.f31357b;
            Configuration configuration = this.f30650i;
            C5374f c5374f = this.f30652k;
            UUID uuid = c7512r.f31374a;
            WorkerParameters workerParameters = new WorkerParameters(uuid, c7512r.f31375b, c7512r.f31376c, c7512r.f31377d, c7512r.f31378e, c7512r.f31379f, configuration.f3421a, configuration.f3422b, c0726b0, configuration.f3425e, c5374f);
            String string = uuid.toString();
            String str = c7501g.f31356a;
            C13066y.m22547e().m22549a(f30646n, "Executing work request (" + string + ArcCommonLog.TAG_COMMA + str + ")");
            C12978n c12978nM15533w = m15533w(str, workerParameters);
            c12978nM15533w.f47981b.addListener(new RunnableC7220i(this, c12978nM15533w, interfaceC7218g, string), (ExecutorC0625a1) c0726b0.f3519b);
        } catch (Throwable th2) {
            RunnableC7219h.m15530a(interfaceC7218g, th2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [m7.g] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v4, types: [int] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    @Override // p305m7.InterfaceC7214c
    /* JADX INFO: renamed from: k */
    public final void mo15525k(InterfaceC7218g interfaceC7218g, byte[] bArr) {
        ?? r5;
        Throwable th2;
        ?? r11;
        C0726b0 c0726b0 = this.f30651j;
        try {
            C7501g c7501g = (C7501g) AbstractC11061fg.m20386b(bArr, C7501g.CREATOR);
            C7512r c7512r = c7501g.f31357b;
            Configuration configuration = this.f30650i;
            C5374f c5374f = this.f30652k;
            UUID uuid = c7512r.f31374a;
            C13038h c13038h = c7512r.f31375b;
            HashSet hashSet = c7512r.f31376c;
            C10725d c10725d = c7512r.f31377d;
            r5 = c7512r.f31378e;
            WorkerParameters workerParameters = new WorkerParameters(uuid, c13038h, hashSet, c10725d, r5, c7512r.f31379f, configuration.f3421a, configuration.f3422b, c0726b0, configuration.f3425e, c5374f);
            String string = uuid.toString();
            m15532m(string, c7501g.f31356a, workerParameters);
            AbstractC13065x abstractC13065x = (AbstractC13065x) this.f30653l.get(string);
            Throwable th3 = (Throwable) this.f30654m.get(string);
            if (th3 != null) {
                try {
                    RunnableC7219h.m15530a(interfaceC7218g, th3);
                    return;
                } catch (Throwable th4) {
                    th2 = th4;
                    r11 = interfaceC7218g;
                }
            } else {
                try {
                    if (abstractC13065x == null) {
                        RunnableC7219h.m15530a(interfaceC7218g, new IllegalStateException("Should never happen."));
                        return;
                    } else {
                        ((ExecutorC0625a1) c0726b0.f3519b).execute(new RunnableC0104p(this, abstractC13065x, interfaceC7218g, 3, false));
                        return;
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
            }
        } catch (Throwable th6) {
            th = th6;
            r5 = interfaceC7218g;
        }
        th2 = th;
        r11 = r5;
        RunnableC7219h.m15530a(r11, th2);
    }

    /* JADX INFO: renamed from: m */
    public final void m15532m(String str, String str2, WorkerParameters workerParameters) {
        AbstractC13065x abstractC13065x = (AbstractC13065x) this.f30653l.get(str);
        Throwable th2 = (Throwable) this.f30654m.get(str);
        if (abstractC13065x == null && th2 == null) {
            synchronized (f30648p) {
                try {
                    AbstractC13065x abstractC13065x2 = (AbstractC13065x) this.f30653l.get(str);
                    Throwable th3 = (Throwable) this.f30654m.get(str);
                    if (abstractC13065x2 == null && th3 == null) {
                        try {
                            this.f30653l.put(str, this.f30650i.f3425e.m22537a(this.f30649h, workerParameters, str2));
                        } catch (Throwable th4) {
                            this.f30654m.put(str, th4);
                        }
                    }
                } catch (Throwable th5) {
                    throw th5;
                }
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public final C12978n m15533w(String workerClassName, WorkerParameters workerParameters) {
        String string = workerParameters.f3443a.toString();
        m15532m(string, workerClassName, workerParameters);
        AbstractC13065x abstractC13065x = (AbstractC13065x) this.f30653l.get(string);
        Throwable th2 = (Throwable) this.f30654m.get(string);
        Configuration configuration = this.f30650i;
        AbstractC6405j.m14278f(configuration, "configuration");
        AbstractC6405j.m14278f(workerClassName, "workerClassName");
        C0726b0 taskExecutor = this.f30651j;
        AbstractC6405j.m14278f(taskExecutor, "taskExecutor");
        ExecutorC1614l executorC1614l = (ExecutorC1614l) taskExecutor.f3522e;
        AbstractC6405j.m14277e(executorC1614l, "getMainThreadExecutor(...)");
        AbstractC6422a abstractC6422aM2376r = AbstractC0878d0.m2376r(executorC1614l);
        C5518c c5518c = C12979o.f47982a;
        return C12979o.m22517a(abstractC6422aM2376r, false, new C1277g(abstractC13065x, th2, configuration, taskExecutor, workerClassName, workerParameters, null, 2));
    }
}
