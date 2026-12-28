package p100dr;

import com.sec.spac.internal.worker.FptRefreshWorker;
import su.AbstractC9529c;

/* JADX INFO: renamed from: dr.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C4020h extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public /* synthetic */ Object f20829H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ FptRefreshWorker f20830L;

    /* JADX INFO: renamed from: M */
    public int f20831M;

    /* JADX INFO: renamed from: e */
    public FptRefreshWorker f20832e;

    /* JADX INFO: renamed from: f */
    public String f20833f;

    /* JADX INFO: renamed from: s */
    public int f20834s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4020h(FptRefreshWorker fptRefreshWorker, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f20830L = fptRefreshWorker;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f20829H = obj;
        this.f20831M |= Integer.MIN_VALUE;
        return this.f20830L.mo10429h(this);
    }
}
