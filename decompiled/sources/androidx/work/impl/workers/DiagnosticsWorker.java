package androidx.work.impl.workers;

import android.content.Context;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import ar.C0759c;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p008a7.C0120a0;
import p099dq.C4010a;
import p187h7.C5341j;
import p187h7.C5344m;
import p187h7.C5354w;
import p187h7.C5356y;
import p280l7.AbstractC6657a;
import p474u9.AbstractC10319z;
import p606z6.AbstractC13064w;
import p606z6.C13063v;
import p606z6.C13066y;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m14256d2 = {"Landroidx/work/impl/workers/DiagnosticsWorker;", "Landroidx/work/Worker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "parameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "work-runtime_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class DiagnosticsWorker extends Worker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiagnosticsWorker(Context context, WorkerParameters parameters) {
        super(context, parameters);
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(parameters, "parameters");
    }

    @Override // androidx.work.Worker
    /* JADX INFO: renamed from: e */
    public final C13063v mo2136e() {
        C0120a0 c0120a0M341d = C0120a0.m341d(this.f48226a);
        AbstractC6405j.m14277e(c0120a0M341d, "getInstance(...)");
        WorkDatabase workDatabase = c0120a0M341d.f315c;
        AbstractC6405j.m14277e(workDatabase, "getWorkDatabase(...)");
        C5354w c5354wMo2143h = workDatabase.mo2143h();
        C5344m c5344mMo2141f = workDatabase.mo2141f();
        C5356y c5356yMo2144i = workDatabase.mo2144i();
        C5341j c5341jMo2140e = workDatabase.mo2140e();
        c0120a0M341d.f314b.f3424d.getClass();
        List list = (List) AbstractC10319z.m19575c(c5354wMo2143h.f24803a, true, false, new C0759c(14, System.currentTimeMillis() - TimeUnit.DAYS.toMillis(1L)));
        List list2 = (List) AbstractC10319z.m19575c(c5354wMo2143h.f24803a, true, false, new C4010a(13));
        List list3 = (List) AbstractC10319z.m19575c(c5354wMo2143h.f24803a, true, false, new C4010a(18));
        if (!list.isEmpty()) {
            C13066y c13066yM22547e = C13066y.m22547e();
            String str = AbstractC6657a.f29037a;
            c13066yM22547e.m22553f(str, "Recently completed work:\n\n");
            C13066y.m22547e().m22553f(str, AbstractC6657a.m14743a(c5344mMo2141f, c5356yMo2144i, c5341jMo2140e, list));
        }
        if (!list2.isEmpty()) {
            C13066y c13066yM22547e2 = C13066y.m22547e();
            String str2 = AbstractC6657a.f29037a;
            c13066yM22547e2.m22553f(str2, "Running work:\n\n");
            C13066y.m22547e().m22553f(str2, AbstractC6657a.m14743a(c5344mMo2141f, c5356yMo2144i, c5341jMo2140e, list2));
        }
        if (!list3.isEmpty()) {
            C13066y c13066yM22547e3 = C13066y.m22547e();
            String str3 = AbstractC6657a.f29037a;
            c13066yM22547e3.m22553f(str3, "Enqueued work:\n\n");
            C13066y.m22547e().m22553f(str3, AbstractC6657a.m14743a(c5344mMo2141f, c5356yMo2144i, c5341jMo2140e, list3));
        }
        return AbstractC13064w.m22545b();
    }
}
