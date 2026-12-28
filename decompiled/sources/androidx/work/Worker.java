package androidx.work;

import android.content.Context;
import com.google.common.util.concurrent.ListenableFuture;
import com.samsung.android.app.C2115b;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p578y9.AbstractC12723xe;
import p606z6.AbstractC13065x;
import p606z6.C13057q0;
import p606z6.C13063v;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m14256d2 = {"Landroidx/work/Worker;", "Lz6/x;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "work-runtime_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public abstract class Worker extends AbstractC13065x {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Worker(Context context, WorkerParameters workerParams) {
        super(context, workerParams);
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(workerParams, "workerParams");
    }

    @Override // p606z6.AbstractC13065x
    /* JADX INFO: renamed from: a */
    public final ListenableFuture mo2132a() {
        Executor executor = this.f48227b.f3448f;
        AbstractC6405j.m14277e(executor, "getBackgroundExecutor(...)");
        return AbstractC12723xe.m22240a(new C2115b(19, executor, new C13057q0(this, 0)));
    }

    @Override // p606z6.AbstractC13065x
    /* JADX INFO: renamed from: c */
    public final ListenableFuture mo2134c() {
        Executor executor = this.f48227b.f3448f;
        AbstractC6405j.m14277e(executor, "getBackgroundExecutor(...)");
        return AbstractC12723xe.m22240a(new C2115b(19, executor, new C13057q0(this, 1)));
    }

    /* JADX INFO: renamed from: e */
    public abstract C13063v mo2136e();
}
