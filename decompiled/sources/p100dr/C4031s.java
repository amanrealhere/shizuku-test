package p100dr;

import com.sec.spac.internal.worker.TiledLogConsistencyWorker;
import p606z6.C13032e;
import su.AbstractC9529c;

/* JADX INFO: renamed from: dr.s */
/* JADX INFO: loaded from: classes2.dex */
public final class C4031s extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f20873e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ TiledLogConsistencyWorker f20874f;

    /* JADX INFO: renamed from: s */
    public int f20875s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4031s(TiledLogConsistencyWorker tiledLogConsistencyWorker, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f20874f = tiledLogConsistencyWorker;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f20873e = obj;
        this.f20875s |= Integer.MIN_VALUE;
        C13032e c13032e = TiledLogConsistencyWorker.f19155h;
        return this.f20874f.m10430i(null, this);
    }
}
