package com.sec.spac.internal.worker;

import android.content.Context;
import androidx.work.WorkerParameters;
import com.samsung.android.sdk.bixby2.state.StateHandler;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.C7339v;
import np.C7586e0;
import p035bp.C1187d;
import p099dq.AbstractC4012c;
import p100dr.C4026n;
import p213i7.C5652f;
import p359ow.C8056e;
import p428rp.InterfaceC8967b;
import p446sp.C9480a;
import p522w9.AbstractC11267qe;
import p559xq.AbstractC12074n;
import p559xq.C12067g;
import p593yq.C12832l;
import p606z6.AbstractC13064w;
import p606z6.C13032e;
import p606z6.C13061t;
import p606z6.C13062u;
import p606z6.EnumC13067z;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m14256d2 = {"Lcom/sec/spac/internal/worker/PrefetchAttestationWorker;", "Lcom/sec/spac/internal/worker/BaseCoroutineWorker;", "Landroid/content/Context;", StateHandler.KEY_APP_STATE, "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class PrefetchAttestationWorker extends BaseCoroutineWorker {

    /* JADX INFO: renamed from: h */
    public static final C13032e f19154h;

    static {
        EnumC13067z enumC13067z = EnumC13067z.NOT_REQUIRED;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        EnumC13067z networkType = EnumC13067z.CONNECTED;
        AbstractC6405j.m14278f(networkType, "networkType");
        f19154h = new C13032e(new C5652f(null), networkType, false, false, true, false, -1L, -1L, AbstractC7332o.m15711A0(linkedHashSet));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrefetchAttestationWorker(Context appContext, WorkerParameters workerParams) {
        super(appContext, workerParams, "PrefetchAttestationWorker");
        AbstractC6405j.m14278f(appContext, "appContext");
        AbstractC6405j.m14278f(workerParams, "workerParams");
    }

    @Override // com.sec.spac.internal.worker.BaseCoroutineWorker
    /* JADX INFO: renamed from: g */
    public final Object mo10428g(Exception exc, Continuation continuation) {
        return new C13061t();
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:40:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:44:0x00db  */
    /* JADX WARN: Code duplicated, block: B:51:0x012c  */
    /* JADX WARN: Code duplicated, block: B:53:0x0131  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x006c, code lost:
    
        if (r9 == r1) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ef, code lost:
    
        if (r9 == r1) goto L47;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:36:0x00a4, please report this as an issue */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x00ef -> B:48:0x00f2). Please report as a decompilation issue!!! */
    @Override // com.sec.spac.internal.worker.BaseCoroutineWorker
    /* JADX INFO: renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo10429h(AbstractC9529c abstractC9529c) {
        C4026n c4026n;
        C9480a c9480a;
        List list;
        C9480a c9480a2;
        Iterator it;
        String str;
        if (abstractC9529c instanceof C4026n) {
            c4026n = (C4026n) abstractC9529c;
            int i11 = c4026n.f20858M;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c4026n.f20858M = i11 - Integer.MIN_VALUE;
            } else {
                c4026n = new C4026n(this, abstractC9529c);
            }
        } else {
            c4026n = new C4026n(this, abstractC9529c);
        }
        Object objM16115k = c4026n.f20856H;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c4026n.f20858M;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM16115k);
            if (C12067g.f45923c.length() == 0) {
                AbstractC4012c.m11453e("PrefetchAttestationWorker", "Gateway target not set, attempting to restore policy from local database");
                C12832l c12832l = C12832l.f47463a;
                C8056e c8056eM22329y = C12832l.m22329y();
                c4026n.f20859e = this;
                c4026n.f20858M = 1;
                objM16115k = ((C7586e0) ((InterfaceC8967b) c8056eM22329y.f34116b)).m16115k(c4026n);
            } else {
                C12832l c12832l2 = C12832l.f47463a;
                c9480a = C12832l.f47484v;
                if (c9480a != null) {
                    AbstractC6405j.m14283k("attestationApi");
                    throw null;
                }
                AbstractC4012c.m11453e("PrefetchAttestationWorker", "Prefetch Attestation with interval: " + TimeUnit.HOURS.toMillis(AbstractC12074n.f45963e.f45952a));
                C1187d c1187dM21514f = C12832l.m22330z().m21514f();
                list = c1187dM21514f != null ? c1187dM21514f.f5056h : null;
                if (list == null) {
                    list = C7339v.f30921a;
                }
                c9480a2 = c9480a;
                it = list.iterator();
                if (it.hasNext()) {
                    return AbstractC13064w.m22545b();
                }
                str = (String) it.next();
                c4026n.f20859e = c9480a2;
                c4026n.f20860f = it;
                c4026n.f20861s = str;
                c4026n.f20858M = 2;
                objM16115k = c9480a2.f38937a.m16103b(str, c4026n);
            }
            return enumC9174a;
        }
        if (i12 == 1) {
            this = (PrefetchAttestationWorker) c4026n.f20859e;
            AbstractC11267qe.m20542b(objM16115k);
        } else {
            if (i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = c4026n.f20861s;
            it = c4026n.f20860f;
            c9480a2 = (C9480a) c4026n.f20859e;
            try {
                AbstractC11267qe.m20542b(objM16115k);
            } catch (Exception e2) {
                AbstractC4012c.m11452d("PrefetchAttestationWorker", "Failed Attestation Prefetch for " + str + " model", e2);
                if (it.hasNext()) {
                    return AbstractC13064w.m22545b();
                }
                str = (String) it.next();
                c4026n.f20859e = c9480a2;
                c4026n.f20860f = it;
                c4026n.f20861s = str;
                c4026n.f20858M = 2;
                objM16115k = c9480a2.f38937a.m16103b(str, c4026n);
            }
        }
        AbstractC4012c.m11453e("PrefetchAttestationWorker", "Refreshed Attestations for " + str + " model, count: " + ((List) objM16115k).size());
        if (it.hasNext()) {
            return AbstractC13064w.m22545b();
        }
        str = (String) it.next();
        c4026n.f20859e = c9480a2;
        c4026n.f20860f = it;
        c4026n.f20861s = str;
        c4026n.f20858M = 2;
        objM16115k = c9480a2.f38937a.m16103b(str, c4026n);
        if (!((Boolean) objM16115k).booleanValue()) {
            if (this.f48227b.f3447e < AbstractC12074n.f45963e.f45954c) {
                AbstractC4012c.m11453e("PrefetchAttestationWorker", "Failed to restore policy from local database, will retry after backoff delay");
                return new C13062u();
            }
            AbstractC4012c.m11453e("PrefetchAttestationWorker", "Failed to restore policy from local database after max retries, skipping. Next periodic run will handle it.");
            return AbstractC13064w.m22545b();
        }
        AbstractC4012c.m11453e("PrefetchAttestationWorker", "Policy successfully restored from local database");
        C12832l c12832l3 = C12832l.f47463a;
        c9480a = C12832l.f47484v;
        if (c9480a != null) {
            AbstractC6405j.m14283k("attestationApi");
            throw null;
        }
        AbstractC4012c.m11453e("PrefetchAttestationWorker", "Prefetch Attestation with interval: " + TimeUnit.HOURS.toMillis(AbstractC12074n.f45963e.f45952a));
        C1187d c1187dM21514f2 = C12832l.m22330z().m21514f();
        if (c1187dM21514f2 != null) {
        }
        if (list == null) {
            list = C7339v.f30921a;
        }
        c9480a2 = c9480a;
        it = list.iterator();
        if (it.hasNext()) {
            return AbstractC13064w.m22545b();
        }
        str = (String) it.next();
        c4026n.f20859e = c9480a2;
        c4026n.f20860f = it;
        c4026n.f20861s = str;
        c4026n.f20858M = 2;
        objM16115k = c9480a2.f38937a.m16103b(str, c4026n);
    }
}
