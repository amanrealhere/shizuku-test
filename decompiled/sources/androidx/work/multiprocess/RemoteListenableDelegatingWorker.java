package androidx.work.multiprocess;

import android.content.ComponentName;
import android.content.Context;
import androidx.work.WorkerParameters;
import com.google.common.util.concurrent.ListenableFuture;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.AbstractC6422a;
import p008a7.C0120a0;
import p203hy.C5518c;
import p234j5.C6099a;
import p305m7.C7223l;
import p305m7.C7229r;
import p602z2.C12979o;
import p606z6.AbstractC13065x;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m14256d2 = {"Landroidx/work/multiprocess/RemoteListenableDelegatingWorker;", "Lz6/x;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "work-multiprocess_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class RemoteListenableDelegatingWorker extends AbstractC13065x {

    /* JADX INFO: renamed from: e */
    public final Context f3472e;

    /* JADX INFO: renamed from: f */
    public final WorkerParameters f3473f;

    /* JADX INFO: renamed from: g */
    public final C7223l f3474g;

    /* JADX INFO: renamed from: h */
    public ComponentName f3475h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemoteListenableDelegatingWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(workerParameters, "workerParameters");
        this.f3472e = context;
        this.f3473f = workerParameters;
        this.f3474g = new C7223l(context, workerParameters.f3448f);
    }

    @Override // p606z6.AbstractC13065x
    /* JADX INFO: renamed from: a */
    public final ListenableFuture mo2132a() {
        C0120a0 c0120a0M341d = C0120a0.m341d(this.f3472e.getApplicationContext());
        AbstractC6405j.m14277e(c0120a0M341d, "getInstance(...)");
        AbstractC6422a abstractC6422a = (AbstractC6422a) c0120a0M341d.f316d.f3520c;
        AbstractC6405j.m14277e(abstractC6422a, "getTaskCoroutineDispatcher(...)");
        C5518c c5518c = C12979o.f47982a;
        return C12979o.m22517a(abstractC6422a, true, new C7229r(this, null, this, 0));
    }

    @Override // p606z6.AbstractC13065x
    /* JADX INFO: renamed from: b */
    public final void mo2133b() {
        ComponentName componentName = this.f3475h;
        if (componentName != null) {
            this.f3474g.m15534a(componentName, new C6099a(5, this));
        }
    }

    @Override // p606z6.AbstractC13065x
    /* JADX INFO: renamed from: c */
    public final ListenableFuture mo2134c() {
        C0120a0 c0120a0M341d = C0120a0.m341d(this.f3472e.getApplicationContext());
        AbstractC6405j.m14277e(c0120a0M341d, "getInstance(...)");
        AbstractC6422a abstractC6422a = (AbstractC6422a) c0120a0M341d.f316d.f3520c;
        AbstractC6405j.m14277e(abstractC6422a, "getTaskCoroutineDispatcher(...)");
        C5518c c5518c = C12979o.f47982a;
        return C12979o.m22517a(abstractC6422a, true, new C7229r(this, null, this, 1));
    }
}
