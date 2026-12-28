package p100dr;

import com.sec.spac.internal.worker.TiledLogConsistencyWorker;
import su.AbstractC9529c;

/* JADX INFO: renamed from: dr.r */
/* JADX INFO: loaded from: classes2.dex */
public final class C4030r extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f20870e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ TiledLogConsistencyWorker f20871f;

    /* JADX INFO: renamed from: s */
    public int f20872s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4030r(TiledLogConsistencyWorker tiledLogConsistencyWorker, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f20871f = tiledLogConsistencyWorker;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f20870e = obj;
        this.f20872s |= Integer.MIN_VALUE;
        return this.f20871f.mo10428g(null, this);
    }
}
