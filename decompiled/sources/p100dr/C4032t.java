package p100dr;

import com.sec.spac.internal.worker.TufMetadataRefreshWorker;
import su.AbstractC9529c;

/* JADX INFO: renamed from: dr.t */
/* JADX INFO: loaded from: classes2.dex */
public final class C4032t extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f20876e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ TufMetadataRefreshWorker f20877f;

    /* JADX INFO: renamed from: s */
    public int f20878s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4032t(TufMetadataRefreshWorker tufMetadataRefreshWorker, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f20877f = tufMetadataRefreshWorker;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f20876e = obj;
        this.f20878s |= Integer.MIN_VALUE;
        return this.f20877f.mo10429h(this);
    }
}
