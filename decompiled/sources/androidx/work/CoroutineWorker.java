package androidx.work;

import android.content.Context;
import com.google.common.util.concurrent.ListenableFuture;
import com.samsung.android.sdk.bixby2.action.ActionHandler;
import com.samsung.android.sdk.bixby2.state.StateHandler;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.AbstractC6405j;
import p021ay.AbstractC0878d0;
import p021ay.C0873b1;
import p545x9.AbstractC11960z6;
import p578y9.AbstractC12383ef;
import p606z6.AbstractC13065x;
import p606z6.C13034f;
import p606z6.C13036g;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001:\u0001\bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, m14256d2 = {"Landroidx/work/CoroutineWorker;", "Lz6/x;", "Landroid/content/Context;", StateHandler.KEY_APP_STATE, "Landroidx/work/WorkerParameters;", ActionHandler.PARAMS, "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "z6/f", "work-runtime_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public abstract class CoroutineWorker extends AbstractC13065x {

    /* JADX INFO: renamed from: e */
    public final WorkerParameters f3440e;

    /* JADX INFO: renamed from: f */
    public final C13034f f3441f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutineWorker(Context appContext, WorkerParameters params) {
        super(appContext, params);
        AbstractC6405j.m14278f(appContext, "appContext");
        AbstractC6405j.m14278f(params, "params");
        this.f3440e = params;
        this.f3441f = C13034f.f48172c;
    }

    @Override // p606z6.AbstractC13065x
    /* JADX INFO: renamed from: a */
    public final ListenableFuture mo2132a() {
        C0873b1 c0873b1M2362d = AbstractC0878d0.m2362d();
        C13034f c13034f = this.f3441f;
        c13034f.getClass();
        return AbstractC12383ef.m21906b(AbstractC11960z6.m21366c(c0873b1M2362d, c13034f), new C13036g(this, null, 0));
    }

    @Override // p606z6.AbstractC13065x
    /* JADX INFO: renamed from: b */
    public final void mo2133b() {
    }

    @Override // p606z6.AbstractC13065x
    /* JADX INFO: renamed from: c */
    public final ListenableFuture mo2134c() {
        C13034f c13034f = C13034f.f48172c;
        CoroutineContext coroutineContext = this.f3441f;
        if (AbstractC6405j.m14274b(coroutineContext, c13034f)) {
            coroutineContext = this.f3440e.f3449g;
        }
        AbstractC6405j.m14275c(coroutineContext);
        return AbstractC12383ef.m21906b(coroutineContext.mo2091j(AbstractC0878d0.m2362d()), new C13036g(this, null, 1));
    }

    /* JADX INFO: renamed from: e */
    public abstract Object mo2135e(C13036g c13036g);
}
