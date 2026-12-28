package p479ui;

import android.content.Context;
import android.os.Handler;
import com.samsung.android.app.smartcapture.baseutil.image.C2paEmbedder;
import com.samsung.android.app.smartcapture.baseutil.image.C2paProvenance;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.sdk.scs.base.tasks.Task;
import com.samsung.android.sdk.scs.p071ai.visual.c2pa.C2paClient;
import com.samsung.android.sdk.scs.p071ai.visual.c2pa.C2paResult;
import com.samsung.android.sesl.visualeffect.lighteffects.guidinglight.RunnableC3098a;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.C6415t;
import p522w9.AbstractC11267qe;

/* JADX INFO: renamed from: ui.c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C10378c implements Function1 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C6415t f41566H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ Context f41567L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ String f41568M;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AtomicBoolean f41569a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ RunnableC10377b f41570b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C2paEmbedder f41571c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f41572d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C2paProvenance f41573e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ RunnableC3098a f41574f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ long f41575s;

    public /* synthetic */ C10378c(AtomicBoolean atomicBoolean, RunnableC10377b runnableC10377b, C2paEmbedder c2paEmbedder, int i11, C2paProvenance c2paProvenance, RunnableC3098a runnableC3098a, long j11, C6415t c6415t, Context context, String str) {
        this.f41569a = atomicBoolean;
        this.f41570b = runnableC10377b;
        this.f41571c = c2paEmbedder;
        this.f41572d = i11;
        this.f41573e = c2paProvenance;
        this.f41574f = runnableC3098a;
        this.f41575s = j11;
        this.f41566H = c6415t;
        this.f41567L = context;
        this.f41568M = str;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x008b  */
    /* JADX WARN: Code duplicated, block: B:26:0x008e  */
    /* JADX WARN: Instruction removed from duplicated block: B:26:0x008e, please report this as an issue */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object objM20541a;
        LoggerBase loggerBase;
        final C2paEmbedder c2paEmbedder = this.f41571c;
        final C2paProvenance c2paProvenance = this.f41573e;
        long j11 = this.f41575s;
        C6415t c6415t = this.f41566H;
        Task task = (Task) obj;
        LoggerBase loggerBase2 = C2paEmbedder.f13121b;
        Handler handler = C2paEmbedder.f13123d;
        AbstractC6405j.m14278f(task, "task");
        if (this.f41569a.compareAndSet(false, true)) {
            handler.removeCallbacks(this.f41570b);
            try {
                C2paResult c2paResult = (C2paResult) task.getResult();
                c2paEmbedder.getClass();
                objM20541a = Boolean.valueOf(C2paEmbedder.m6454j(c2paProvenance, c2paResult, j11));
            } catch (Throwable th2) {
                objM20541a = AbstractC11267qe.m20541a(th2);
            }
            Throwable thM14262a = Result.m14262a(objM20541a);
            try {
                C2paClient c2paClient = (C2paClient) c6415t.f28155a;
                if (c2paClient != null) {
                    c2paClient.release();
                }
            } catch (Throwable th3) {
                AbstractC11267qe.m20541a(th3);
            }
            final RunnableC3098a runnableC3098a = this.f41574f;
            if (thM14262a != null) {
                c2paEmbedder.getClass();
                if (C2paEmbedder.m6453i(thM14262a)) {
                    loggerBase = loggerBase2;
                    final int i11 = this.f41572d;
                    if (i11 < 2) {
                        loggerBase.mo6509a("C2PA embed retry in 500ms (" + c2paProvenance + "): " + thM14262a, new Object[0]);
                        final Context context = this.f41567L;
                        final String str = this.f41568M;
                        handler.postDelayed(new Runnable() { // from class: ui.a
                            @Override // java.lang.Runnable
                            public final void run() {
                                C2paEmbedder c2paEmbedder2 = C2paEmbedder.f13120a;
                                c2paEmbedder.m6457d(context, str, c2paProvenance, runnableC3098a, i11 + 1);
                            }
                        }, 500L);
                    }
                } else {
                    loggerBase = loggerBase2;
                }
                if (thM14262a != null) {
                    loggerBase.mo6509a("C2PA embed error (" + c2paProvenance + "): " + thM14262a, new Object[0]);
                }
                runnableC3098a.run();
            } else {
                loggerBase = loggerBase2;
                if (thM14262a != null) {
                    loggerBase.mo6509a("C2PA embed error (" + c2paProvenance + "): " + thM14262a, new Object[0]);
                }
                runnableC3098a.run();
            }
        }
        return Unit.f28134a;
    }
}
