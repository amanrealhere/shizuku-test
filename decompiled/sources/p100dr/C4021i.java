package p100dr;

import com.sec.spac.internal.worker.FptRefreshWorker;
import su.AbstractC9529c;

/* JADX INFO: renamed from: dr.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C4021i extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f20835e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ FptRefreshWorker f20836f;

    /* JADX INFO: renamed from: s */
    public int f20837s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4021i(FptRefreshWorker fptRefreshWorker, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f20836f = fptRefreshWorker;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f20835e = obj;
        this.f20837s |= Integer.MIN_VALUE;
        return this.f20836f.mo10428g(null, this);
    }
}
