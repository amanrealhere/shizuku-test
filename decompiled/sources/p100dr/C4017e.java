package p100dr;

import com.sec.spac.internal.worker.FetchPolicyWorker;
import su.AbstractC9529c;

/* JADX INFO: renamed from: dr.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C4017e extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ FetchPolicyWorker f20812H;

    /* JADX INFO: renamed from: L */
    public int f20813L;

    /* JADX INFO: renamed from: e */
    public FetchPolicyWorker f20814e;

    /* JADX INFO: renamed from: f */
    public Long f20815f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f20816s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4017e(FetchPolicyWorker fetchPolicyWorker, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f20812H = fetchPolicyWorker;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f20816s = obj;
        this.f20813L |= Integer.MIN_VALUE;
        return this.f20812H.mo10429h(this);
    }
}
