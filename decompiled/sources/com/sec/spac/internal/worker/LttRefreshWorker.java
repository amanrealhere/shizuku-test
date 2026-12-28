package com.sec.spac.internal.worker;

import android.content.Context;
import androidx.fragment.app.C0436e0;
import androidx.work.WorkerParameters;
import com.samsung.android.sdk.bixby2.state.StateHandler;
import com.sec.spac.core.domain.model.CredentialRefreshResult;
import java.util.LinkedHashSet;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import np.C7629w;
import p099dq.AbstractC4012c;
import p100dr.AbstractC4023k;
import p100dr.C4024l;
import p100dr.C4025m;
import p100dr.C4035w;
import p213i7.C5652f;
import p257k3.AbstractC6317a;
import p359ow.C8055d;
import p428rp.InterfaceC8966a;
import p522w9.AbstractC11267qe;
import p559xq.AbstractC12074n;
import p559xq.C12073m;
import p593yq.C12832l;
import p606z6.AbstractC13064w;
import p606z6.C13032e;
import p606z6.C13061t;
import p606z6.C13062u;
import p606z6.EnumC13067z;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\bB\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, m14256d2 = {"Lcom/sec/spac/internal/worker/LttRefreshWorker;", "Lcom/sec/spac/internal/worker/BaseCoroutineWorker;", "Landroid/content/Context;", StateHandler.KEY_APP_STATE, "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "dr/w", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class LttRefreshWorker extends BaseCoroutineWorker {

    /* JADX INFO: renamed from: h */
    public static final C4035w f19152h = new C4035w(2);

    /* JADX INFO: renamed from: i */
    public static final C13032e f19153i;

    static {
        EnumC13067z enumC13067z = EnumC13067z.NOT_REQUIRED;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        EnumC13067z networkType = EnumC13067z.CONNECTED;
        AbstractC6405j.m14278f(networkType, "networkType");
        f19153i = new C13032e(new C5652f(null), networkType, false, false, false, false, -1L, -1L, AbstractC7332o.m15711A0(linkedHashSet));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LttRefreshWorker(Context appContext, WorkerParameters workerParams) {
        super(appContext, workerParams, "LttRefreshWorker");
        AbstractC6405j.m14278f(appContext, "appContext");
        AbstractC6405j.m14278f(workerParams, "workerParams");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.sec.spac.internal.worker.BaseCoroutineWorker
    /* JADX INFO: renamed from: g */
    public final Object mo10428g(Exception exc, Continuation continuation) {
        C4025m c4025m;
        if (continuation instanceof C4025m) {
            c4025m = (C4025m) continuation;
            int i11 = c4025m.f20855s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c4025m.f20855s = i11 - Integer.MIN_VALUE;
            } else {
                c4025m = new C4025m(this, (AbstractC9529c) continuation);
            }
        } else {
            c4025m = new C4025m(this, (AbstractC9529c) continuation);
        }
        Object obj = c4025m.f20853e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c4025m.f20855s;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            AbstractC6317a.m14176t("Failed with exception: ", exc.getMessage(), "LttRefreshWorker", exc);
            Context context = this.f48226a;
            AbstractC6405j.m14277e(context, "getApplicationContext(...)");
            c4025m.f20855s = 1;
            if (f19152h.m11463b(context, true, true, c4025m) == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
        }
        return new C13061t();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00cb, code lost:
    
        if (r10.m11463b(r12, true, true, r0) == r1) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00f1, code lost:
    
        if (r10.m11463b(r12, true, true, r0) == r1) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x010b, code lost:
    
        if (r10.m11463b(r12, true, false, r0) == r1) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0125, code lost:
    
        if (r10.m11463b(r12, false, false, r0) == r1) goto L56;
     */
    @Override // com.sec.spac.internal.worker.BaseCoroutineWorker
    /* JADX INFO: renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo10429h(AbstractC9529c abstractC9529c) throws Throwable {
        C4024l c4024l;
        if (abstractC9529c instanceof C4024l) {
            c4024l = (C4024l) abstractC9529c;
            int i11 = c4024l.f20849H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c4024l.f20849H = i11 - Integer.MIN_VALUE;
            } else {
                c4024l = new C4024l(this, abstractC9529c);
            }
        } else {
            c4024l = new C4024l(this, abstractC9529c);
        }
        Object objM16157m = c4024l.f20851f;
        Object obj = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c4024l.f20849H;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM16157m);
            AbstractC4012c.m11453e("LttRefreshWorker", "Starting LTT refresh");
            C12832l c12832l = C12832l.f47463a;
            C8055d c8055dM22328x = C12832l.m22328x();
            c4024l.f20850e = this;
            c4024l.f20849H = 1;
            objM16157m = ((C7629w) ((InterfaceC8966a) c8055dM22328x.f34114a)).m16157m(c4024l);
            if (objM16157m != obj) {
            }
            return obj;
        }
        if (i12 != 1) {
            if (i12 == 2) {
                AbstractC11267qe.m20542b(objM16157m);
                return AbstractC13064w.m22545b();
            }
            if (i12 == 3) {
                AbstractC11267qe.m20542b(objM16157m);
                return AbstractC13064w.m22545b();
            }
            if (i12 == 4) {
                AbstractC11267qe.m20542b(objM16157m);
                return AbstractC13064w.m22545b();
            }
            if (i12 != 5) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(objM16157m);
            return new C13061t();
        }
        this = c4024l.f20850e;
        AbstractC11267qe.m20542b(objM16157m);
        int i13 = AbstractC4023k.f20848a[((CredentialRefreshResult) objM16157m).ordinal()];
        C4035w c4035w = f19152h;
        if (i13 == 1) {
            AbstractC4012c.m11453e("LttRefreshWorker", "LTT refreshed. Scheduling next cycle.");
            Context context = this.f48226a;
            AbstractC6405j.m14277e(context, "getApplicationContext(...)");
            c4024l.f20850e = null;
            c4024l.f20849H = 2;
        } else if (i13 == 2) {
            AbstractC4012c.m11453e("LttRefreshWorker", "LTT not due yet; rescheduling with remaining delay (no delay-0 spin)");
            Context context2 = this.f48226a;
            AbstractC6405j.m14277e(context2, "getApplicationContext(...)");
            c4024l.f20850e = null;
            c4024l.f20849H = 3;
        } else if (i13 == 3) {
            AbstractC4012c.m11453e("LttRefreshWorker", "LTT refresh already in progress; scheduling follow-up");
            Context context3 = this.f48226a;
            AbstractC6405j.m14277e(context3, "getApplicationContext(...)");
            c4024l.f20850e = null;
            c4024l.f20849H = 4;
        } else {
            if (i13 != 4) {
                if (i13 != 5) {
                    throw new C0436e0(7);
                }
                AbstractC4012c.m11454f("LttRefreshWorker", "Unexpected LTT refresh result: SKIPPED_BOUND_BY_LTT", null);
                return AbstractC13064w.m22545b();
            }
            C12073m c12073m = AbstractC12074n.f45959a;
            int i14 = this.f48227b.f3447e;
            if (i14 < c12073m.f45954c) {
                AbstractC4012c.m11454f("LttRefreshWorker", "LTT refresh failed, retrying", null);
                return new C13062u();
            }
            AbstractC4012c.m11454f("LttRefreshWorker", "LTT refresh failed after " + i14 + " attempts. Rescheduling.", null);
            Context context4 = this.f48226a;
            AbstractC6405j.m14277e(context4, "getApplicationContext(...)");
            c4024l.f20850e = null;
            c4024l.f20849H = 5;
        }
        return obj;
    }
}
