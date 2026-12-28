package com.sec.spac.internal.worker;

import android.content.Context;
import androidx.work.WorkerParameters;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.bixby2.state.StateHandler;
import java.util.LinkedHashSet;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import p004a3.AbstractC0073a;
import p099dq.AbstractC4012c;
import p100dr.AbstractC4028p;
import p100dr.C4029q;
import p100dr.C4030r;
import p100dr.C4031s;
import p126ep.C4288c;
import p126ep.EnumC4287b;
import p213i7.C5652f;
import p257k3.AbstractC6317a;
import p302m4.C7151c;
import p461tq.AbstractC9837g1;
import p461tq.AbstractC9875z0;
import p461tq.C9836g0;
import p461tq.C9847l0;
import p461tq.C9872y;
import p522w9.AbstractC11267qe;
import p559xq.AbstractC12074n;
import p578y9.AbstractC12584q1;
import p606z6.AbstractC13064w;
import p606z6.C13032e;
import p606z6.EnumC13067z;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m14256d2 = {"Lcom/sec/spac/internal/worker/TiledLogConsistencyWorker;", "Lcom/sec/spac/internal/worker/BaseCoroutineWorker;", "Landroid/content/Context;", StateHandler.KEY_APP_STATE, "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class TiledLogConsistencyWorker extends BaseCoroutineWorker {

    /* JADX INFO: renamed from: h */
    public static final C13032e f19155h;

    static {
        EnumC13067z enumC13067z = EnumC13067z.NOT_REQUIRED;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        EnumC13067z networkType = EnumC13067z.CONNECTED;
        AbstractC6405j.m14278f(networkType, "networkType");
        f19155h = new C13032e(new C5652f(null), networkType, false, false, true, false, -1L, -1L, AbstractC7332o.m15711A0(linkedHashSet));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TiledLogConsistencyWorker(Context appContext, WorkerParameters workerParams) {
        super(appContext, workerParams, "TiledLogConsistencyWorker");
        AbstractC6405j.m14278f(appContext, "appContext");
        AbstractC6405j.m14278f(workerParams, "workerParams");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.sec.spac.internal.worker.BaseCoroutineWorker
    /* JADX INFO: renamed from: g */
    public final Object mo10428g(Exception exc, Continuation continuation) {
        C4030r c4030r;
        if (continuation instanceof C4030r) {
            c4030r = (C4030r) continuation;
            int i11 = c4030r.f20872s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c4030r.f20872s = i11 - Integer.MIN_VALUE;
            } else {
                c4030r = new C4030r(this, (AbstractC9529c) continuation);
            }
        } else {
            c4030r = new C4030r(this, (AbstractC9529c) continuation);
        }
        Object obj = c4030r.f20870e;
        Object obj2 = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c4030r.f20872s;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            AbstractC6317a.m14177u("Tiled log consistency check failed: ", exc.getMessage(), "TiledLogConsistencyWorker", null);
            c4030r.f20872s = 1;
            if (m10430i(exc, c4030r) == obj2) {
                return obj2;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
        }
        return AbstractC13064w.m22545b();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x007d, code lost:
    
        if (r10 == r11) goto L24;
     */
    @Override // com.sec.spac.internal.worker.BaseCoroutineWorker
    /* JADX INFO: renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo10429h(AbstractC9529c abstractC9529c) {
        C4029q c4029q;
        C9847l0 c9847l0;
        if (abstractC9529c instanceof C4029q) {
            c4029q = (C4029q) abstractC9529c;
            int i11 = c4029q.f20866H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c4029q.f20866H = i11 - Integer.MIN_VALUE;
            } else {
                c4029q = new C4029q(this, abstractC9529c);
            }
        } else {
            c4029q = new C4029q(this, abstractC9529c);
        }
        Object objM19097p = c4029q.f20868f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c4029q.f20866H;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM19097p);
            long j11 = AbstractC12074n.f45964f.f45952a;
            long millis = TimeUnit.HOURS.toMillis(j11);
            StringBuilder sbM169u = AbstractC0073a.m169u(j11, "Tiled log consistency check scheduled interval: ", "h (");
            sbM169u.append(millis);
            sbM169u.append("ms)");
            AbstractC4012c.m11453e("TiledLogConsistencyWorker", sbM169u.toString());
            c9847l0 = AbstractC12584q1.f46888a;
            if (c9847l0 == null) {
                AbstractC4012c.m11453e("TiledLogConsistencyWorker", "Skipping tiled log consistency check: transparency config not loaded");
                return AbstractC13064w.m22545b();
            }
            if (c9847l0 == null) {
                throw new IllegalStateException("TiledLogClient not initialized — load transparency config from TUF first");
            }
            c4029q.f20867e = c9847l0;
            c4029q.f20866H = 1;
            if (AbstractC9875z0.m19088g(c9847l0, c4029q) != enumC9174a) {
            }
            return enumC9174a;
        }
        if (i12 == 1) {
            c9847l0 = c4029q.f20867e;
            AbstractC11267qe.m20542b(objM19097p);
        } else {
            if (i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(objM19097p);
        }
        C9836g0 c9836g0 = (C9836g0) objM19097p;
        int i13 = c9836g0.f40344b;
        if (i13 > 0) {
            AbstractC4012c.m11452d("TiledLogConsistencyWorker", "Deferred checkpoint binding drain disproved " + i13 + " pending checkpoint(s) -- forced ENFORCEMENT (confirmed split-view/rollback, not a missed check)", null);
        } else {
            int i14 = c9836g0.f40346d;
            if (i14 > 0) {
                AbstractC4012c.m11452d("TiledLogConsistencyWorker", "Deferred checkpoint binding drain left " + i14 + " pending checkpoint(s) unproven past the age cap -- forced ENFORCEMENT (the proof never completed; not a confirmed forgery)", null);
            } else {
                int i15 = c9836g0.f40343a;
                if (i15 > 0) {
                    AbstractC4012c.m11453e("TiledLogConsistencyWorker", "Deferred checkpoint binding drain proved " + i15 + " pending checkpoint(s)");
                }
            }
        }
        return AbstractC13064w.m22545b();
        AbstractC4012c.m11453e("TiledLogConsistencyWorker", "Tiled log consistency check succeeded; trusted checkpoint updated if advanced");
        c4029q.f20867e = null;
        c4029q.f20866H = 2;
        objM19097p = AbstractC9875z0.m19097p(c9847l0, c4029q);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0074, code lost:
    
        if (r15 == r0) goto L32;
     */
    /* JADX INFO: renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m10430i(Exception exc, AbstractC9529c abstractC9529c) {
        C4031s c4031s;
        if (abstractC9529c instanceof C4031s) {
            c4031s = (C4031s) abstractC9529c;
            int i11 = c4031s.f20875s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c4031s.f20875s = i11 - Integer.MIN_VALUE;
            } else {
                c4031s = new C4031s(this, abstractC9529c);
            }
        } else {
            c4031s = new C4031s(this, abstractC9529c);
        }
        C4031s c4031s2 = c4031s;
        Object objM19058c = c4031s2.f20873e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c4031s2.f20875s;
        Unit unit = Unit.f28134a;
        try {
            if (i12 == 0) {
                AbstractC11267qe.m20542b(objM19058c);
                C9847l0 c9847l0 = AbstractC12584q1.f46888a;
                if (c9847l0 == null) {
                    return unit;
                }
                if (c9847l0 == null) {
                    throw new IllegalStateException("TiledLogClient not initialized — load transparency config from TUF first");
                }
                C7151c c7151c = c9847l0.f40381e;
                if (c7151c != null) {
                    String strM19074e = c9847l0.m19074e();
                    c4031s2.f20875s = 1;
                    if (AbstractC9875z0.m19083b(c7151c, strM19074e, exc, System.currentTimeMillis(), c4031s2) == enumC9174a) {
                    }
                    return enumC9174a;
                }
                return unit;
            }
            if (i12 == 1) {
                AbstractC11267qe.m20542b(objM19058c);
            } else {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(objM19058c);
            }
            C4288c c4288c = (C4288c) objM19058c;
            EnumC4287b enumC4287bM11758c = c4288c != null ? c4288c.m11758c() : null;
            int i13 = enumC4287bM11758c == null ? -1 : AbstractC4028p.f20865a[enumC4287bM11758c.ordinal()];
            if (i13 != 1) {
                if (i13 == 2) {
                    AbstractC4012c.m11452d("TiledLogConsistencyWorker", "Consistency verification ENFORCEMENT (" + c4288c.m11756a() + "): grace period exceeded; attestation verification will fail closed (host should notify ops/security)", null);
                    return unit;
                }
                return unit;
            }
            AbstractC4012c.m11452d("TiledLogConsistencyWorker", "Consistency verification degraded (" + c4288c.m11756a() + "); retries continue until grace ends at " + c4288c.m11757b() + " (host should investigate)", null);
            return unit;
            c4031s2.f20875s = 2;
            C9872y c9872y = AbstractC9837g1.f40347a;
            objM19058c = AbstractC9837g1.m19058c(System.currentTimeMillis(), c4031s2);
        } catch (Exception e2) {
            AbstractC2834b.m8480A("Failed to record consistency failure state: ", e2.getMessage(), "TiledLogConsistencyWorker", null);
            return unit;
        }
    }
}
