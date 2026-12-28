package p100dr;

import com.sec.spac.internal.worker.PrefetchAttestationWorker;
import java.util.Iterator;
import su.AbstractC9529c;

/* JADX INFO: renamed from: dr.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C4026n extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public /* synthetic */ Object f20856H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ PrefetchAttestationWorker f20857L;

    /* JADX INFO: renamed from: M */
    public int f20858M;

    /* JADX INFO: renamed from: e */
    public Object f20859e;

    /* JADX INFO: renamed from: f */
    public Iterator f20860f;

    /* JADX INFO: renamed from: s */
    public String f20861s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4026n(PrefetchAttestationWorker prefetchAttestationWorker, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f20857L = prefetchAttestationWorker;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f20856H = obj;
        this.f20858M |= Integer.MIN_VALUE;
        return this.f20857L.mo10429h(this);
    }
}
