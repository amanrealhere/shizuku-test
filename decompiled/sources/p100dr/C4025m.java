package p100dr;

import com.sec.spac.internal.worker.LttRefreshWorker;
import su.AbstractC9529c;

/* JADX INFO: renamed from: dr.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C4025m extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f20853e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ LttRefreshWorker f20854f;

    /* JADX INFO: renamed from: s */
    public int f20855s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4025m(LttRefreshWorker lttRefreshWorker, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f20854f = lttRefreshWorker;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f20853e = obj;
        this.f20855s |= Integer.MIN_VALUE;
        return this.f20854f.mo10428g(null, this);
    }
}
