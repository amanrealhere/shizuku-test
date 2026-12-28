package com.sec.spac.internal.worker;

import android.content.Context;
import androidx.work.WorkerParameters;
import com.samsung.android.sdk.bixby2.state.StateHandler;
import java.util.LinkedHashSet;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import np.C7586e0;
import p099dq.AbstractC4012c;
import p100dr.C4016d;
import p100dr.C4017e;
import p213i7.C5652f;
import p359ow.C8056e;
import p428rp.InterfaceC8967b;
import p522w9.AbstractC11267qe;
import p593yq.C12832l;
import p606z6.AbstractC13064w;
import p606z6.C13032e;
import p606z6.C13062u;
import p606z6.EnumC13067z;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\bB\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, m14256d2 = {"Lcom/sec/spac/internal/worker/FetchPolicyWorker;", "Lcom/sec/spac/internal/worker/BaseCoroutineWorker;", "Landroid/content/Context;", StateHandler.KEY_APP_STATE, "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "dr/d", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class FetchPolicyWorker extends BaseCoroutineWorker {

    /* JADX INFO: renamed from: h */
    public static final C4016d f19148h = new C4016d();

    /* JADX INFO: renamed from: i */
    public static final C13032e f19149i;

    static {
        EnumC13067z enumC13067z = EnumC13067z.NOT_REQUIRED;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        EnumC13067z networkType = EnumC13067z.CONNECTED;
        AbstractC6405j.m14278f(networkType, "networkType");
        f19149i = new C13032e(new C5652f(null), networkType, false, false, true, false, -1L, -1L, AbstractC7332o.m15711A0(linkedHashSet));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FetchPolicyWorker(Context appContext, WorkerParameters workerParams) {
        super(appContext, workerParams, "FetchPolicyWorker");
        AbstractC6405j.m14278f(appContext, "appContext");
        AbstractC6405j.m14278f(workerParams, "workerParams");
    }

    @Override // com.sec.spac.internal.worker.BaseCoroutineWorker
    /* JADX INFO: renamed from: g */
    public final Object mo10428g(Exception exc, Continuation continuation) {
        AbstractC4012c.m11454f("FetchPolicyWorker", "Fetch Policy Failed: " + exc.getMessage(), exc);
        return new C13062u();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a3, code lost:
    
        if (com.sec.spac.internal.worker.FetchPolicyWorker.f19148h.m11457a(r7, r5, r0) == r1) goto L34;
     */
    @Override // com.sec.spac.internal.worker.BaseCoroutineWorker
    /* JADX INFO: renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo10429h(AbstractC9529c abstractC9529c) throws Throwable {
        C4017e c4017e;
        FetchPolicyWorker fetchPolicyWorker;
        Long l11;
        if (abstractC9529c instanceof C4017e) {
            c4017e = (C4017e) abstractC9529c;
            int i11 = c4017e.f20813L;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c4017e.f20813L = i11 - Integer.MIN_VALUE;
            } else {
                c4017e = new C4017e(this, abstractC9529c);
            }
        } else {
            c4017e = new C4017e(this, abstractC9529c);
        }
        Object obj = c4017e.f20816s;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c4017e.f20813L;
        if (i12 != 0) {
            if (i12 == 1) {
                l11 = c4017e.f20815f;
                fetchPolicyWorker = c4017e.f20814e;
                AbstractC11267qe.m20542b(obj);
            } else {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
            }
            return AbstractC13064w.m22545b();
        }
        AbstractC11267qe.m20542b(obj);
        AbstractC4012c.m11453e("FetchPolicyWorker", "Fetching Policy");
        C12832l c12832l = C12832l.f47463a;
        C8056e c8056eM22329y = C12832l.m22329y();
        Long lM21513e = C12832l.m22330z().m21513e();
        c4017e.f20814e = this;
        c4017e.f20815f = lM21513e;
        c4017e.f20813L = 1;
        Object objM16113e = ((C7586e0) ((InterfaceC8967b) c8056eM22329y.f34116b)).m16113e(c4017e);
        if (objM16113e != enumC9174a) {
            objM16113e = Unit.f28134a;
        }
        if (objM16113e != enumC9174a) {
            fetchPolicyWorker = this;
            l11 = lM21513e;
        }
        return enumC9174a;
        C12832l c12832l2 = C12832l.f47463a;
        Long lM21513e2 = C12832l.m22330z().m21513e();
        boolean z9 = (lM21513e2 == null || lM21513e2.equals(l11)) ? false : true;
        if (z9) {
            AbstractC4012c.m11453e("FetchPolicyWorker", "Fetch Policy Success (server). Scheduling next Fetch Policy.");
        } else {
            AbstractC4012c.m11453e("FetchPolicyWorker", "Fetch Policy returned but used local fallback. Scheduling next Fetch Policy with backoff.");
        }
        Context context = fetchPolicyWorker.f48226a;
        AbstractC6405j.m14277e(context, "getApplicationContext(...)");
        c4017e.f20814e = null;
        c4017e.f20815f = null;
        c4017e.f20813L = 2;
    }
}
