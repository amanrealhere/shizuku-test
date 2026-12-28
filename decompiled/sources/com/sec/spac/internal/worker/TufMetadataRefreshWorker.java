package com.sec.spac.internal.worker;

import android.content.Context;
import androidx.work.WorkerParameters;
import com.samsung.android.sdk.bixby2.state.StateHandler;
import com.sec.spac.core.domain.model.tuf.TufUpdateResult;
import java.util.LinkedHashSet;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import np.C7575a1;
import np.C7608l1;
import p099dq.AbstractC4012c;
import p100dr.C4032t;
import p213i7.C5652f;
import p334o2.C7783n;
import p428rp.InterfaceC8968c;
import p522w9.AbstractC11267qe;
import p593yq.C12832l;
import p606z6.AbstractC13064w;
import p606z6.C13032e;
import p606z6.C13061t;
import p606z6.EnumC13067z;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m14256d2 = {"Lcom/sec/spac/internal/worker/TufMetadataRefreshWorker;", "Lcom/sec/spac/internal/worker/BaseCoroutineWorker;", "Landroid/content/Context;", StateHandler.KEY_APP_STATE, "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class TufMetadataRefreshWorker extends BaseCoroutineWorker {
    static {
        EnumC13067z enumC13067z = EnumC13067z.NOT_REQUIRED;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        EnumC13067z networkType = EnumC13067z.CONNECTED;
        AbstractC6405j.m14278f(networkType, "networkType");
        new C13032e(new C5652f(null), networkType, false, false, true, false, -1L, -1L, AbstractC7332o.m15711A0(linkedHashSet));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TufMetadataRefreshWorker(Context appContext, WorkerParameters workerParams) {
        super(appContext, workerParams, "TufMetadataRefreshWorker");
        AbstractC6405j.m14278f(appContext, "appContext");
        AbstractC6405j.m14278f(workerParams, "workerParams");
    }

    @Override // com.sec.spac.internal.worker.BaseCoroutineWorker
    /* JADX INFO: renamed from: g */
    public final Object mo10428g(Exception exc, Continuation continuation) {
        AbstractC4012c.m11454f("TufMetadataRefreshWorker", "TUF metadata refresh error: " + exc.getMessage(), null);
        return new C13061t();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // com.sec.spac.internal.worker.BaseCoroutineWorker
    /* JADX INFO: renamed from: h */
    public final Object mo10429h(AbstractC9529c abstractC9529c) {
        C4032t c4032t;
        if (abstractC9529c instanceof C4032t) {
            c4032t = (C4032t) abstractC9529c;
            int i11 = c4032t.f20878s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c4032t.f20878s = i11 - Integer.MIN_VALUE;
            } else {
                c4032t = new C4032t(this, abstractC9529c);
            }
        } else {
            c4032t = new C4032t(this, abstractC9529c);
        }
        C4032t c4032t2 = c4032t;
        Object objM16124h = c4032t2.f20876e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c4032t2.f20878s;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM16124h);
            C12832l c12832l = C12832l.f47463a;
            C7783n c7783n = C12832l.f47486x;
            if (c7783n == null) {
                AbstractC6405j.m14283k("tufUpdateApi");
                throw null;
            }
            c4032t2.f20878s = 1;
            C7608l1 c7608l1 = (C7608l1) ((InterfaceC8968c) c7783n.f32546a);
            c7608l1.getClass();
            objM16124h = c7608l1.m16124h(new C7575a1(false, c7608l1, null), null, true, true, c4032t2);
            if (objM16124h == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(objM16124h);
        }
        TufUpdateResult tufUpdateResult = (TufUpdateResult) objM16124h;
        if (tufUpdateResult instanceof TufUpdateResult.Success) {
            AbstractC4012c.m11453e("TufMetadataRefreshWorker", "TUF metadata refresh succeeded");
            return AbstractC13064w.m22545b();
        }
        AbstractC4012c.m11454f("TufMetadataRefreshWorker", "TUF metadata refresh failed: " + tufUpdateResult, null);
        return AbstractC13064w.m22545b();
    }
}
