package p100dr;

import com.sec.spac.internal.worker.LttRefreshWorker;
import su.AbstractC9529c;

/* JADX INFO: renamed from: dr.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C4024l extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f20849H;

    /* JADX INFO: renamed from: e */
    public LttRefreshWorker f20850e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f20851f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ LttRefreshWorker f20852s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4024l(LttRefreshWorker lttRefreshWorker, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f20852s = lttRefreshWorker;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f20851f = obj;
        this.f20849H |= Integer.MIN_VALUE;
        return this.f20852s.mo10429h(this);
    }
}
