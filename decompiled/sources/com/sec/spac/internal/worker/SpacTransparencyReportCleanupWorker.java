package com.sec.spac.internal.worker;

import android.content.Context;
import androidx.work.WorkerParameters;
import com.samsung.android.sdk.bixby2.state.StateHandler;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC6405j;
import np.C7612n0;
import p099dq.AbstractC4012c;
import p100dr.C4027o;
import p522w9.AbstractC11267qe;
import p593yq.C12832l;
import p606z6.AbstractC13064w;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m14256d2 = {"Lcom/sec/spac/internal/worker/SpacTransparencyReportCleanupWorker;", "Lcom/sec/spac/internal/worker/BaseCoroutineWorker;", "Landroid/content/Context;", StateHandler.KEY_APP_STATE, "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class SpacTransparencyReportCleanupWorker extends BaseCoroutineWorker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpacTransparencyReportCleanupWorker(Context appContext, WorkerParameters workerParams) {
        super(appContext, workerParams, "SpacTransparencyReportCleanupWorker");
        AbstractC6405j.m14278f(appContext, "appContext");
        AbstractC6405j.m14278f(workerParams, "workerParams");
    }

    @Override // com.sec.spac.internal.worker.BaseCoroutineWorker
    /* JADX INFO: renamed from: g */
    public final Object mo10428g(Exception exc, Continuation continuation) {
        AbstractC4012c.m11454f("SpacTransparencyReportCleanupWorker", "Transparency report cleanup failed: " + exc.getMessage(), exc);
        return AbstractC13064w.m22545b();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.sec.spac.internal.worker.BaseCoroutineWorker
    /* JADX INFO: renamed from: h */
    public final Object mo10429h(AbstractC9529c abstractC9529c) {
        C4027o c4027o;
        if (abstractC9529c instanceof C4027o) {
            c4027o = (C4027o) abstractC9529c;
            int i11 = c4027o.f20864s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c4027o.f20864s = i11 - Integer.MIN_VALUE;
            } else {
                c4027o = new C4027o(this, abstractC9529c);
            }
        } else {
            c4027o = new C4027o(this, abstractC9529c);
        }
        Object obj = c4027o.f20862e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c4027o.f20864s;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            C12832l c12832l = C12832l.f47463a;
            C7612n0 c7612n0 = C12832l.f47481s;
            if (c7612n0 == null) {
                AbstractC6405j.m14283k("spacTransparencyReportRepository");
                throw null;
            }
            c4027o.f20864s = 1;
            if (c7612n0.m16144i(c4027o) == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
        }
        AbstractC4012c.m11453e("SpacTransparencyReportCleanupWorker", "Transparency report cleanup completed successfully");
        return AbstractC13064w.m22545b();
    }
}
