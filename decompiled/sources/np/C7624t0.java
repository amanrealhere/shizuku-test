package np;

import com.sec.spac.core.domain.model.tuf.TufSignedMetadata;
import su.AbstractC9529c;

/* JADX INFO: renamed from: np.t0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7624t0 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C7608l1 f31958H;

    /* JADX INFO: renamed from: L */
    public int f31959L;

    /* JADX INFO: renamed from: e */
    public C7608l1 f31960e;

    /* JADX INFO: renamed from: f */
    public TufSignedMetadata f31961f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f31962s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7624t0(C7608l1 c7608l1, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f31958H = c7608l1;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f31962s = obj;
        this.f31959L |= Integer.MIN_VALUE;
        return this.f31958H.m16133r(this);
    }
}
