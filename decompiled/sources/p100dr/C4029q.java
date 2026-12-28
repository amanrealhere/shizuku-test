package p100dr;

import com.sec.spac.internal.worker.TiledLogConsistencyWorker;
import p461tq.C9847l0;
import su.AbstractC9529c;

/* JADX INFO: renamed from: dr.q */
/* JADX INFO: loaded from: classes2.dex */
public final class C4029q extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f20866H;

    /* JADX INFO: renamed from: e */
    public C9847l0 f20867e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f20868f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ TiledLogConsistencyWorker f20869s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4029q(TiledLogConsistencyWorker tiledLogConsistencyWorker, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f20869s = tiledLogConsistencyWorker;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f20868f = obj;
        this.f20866H |= Integer.MIN_VALUE;
        return this.f20869s.mo10429h(this);
    }
}
