package np;

import com.sec.spac.core.domain.model.tuf.TufSignedMetadata;
import su.AbstractC9529c;

/* JADX INFO: renamed from: np.e1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7587e1 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public /* synthetic */ Object f31750H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ C7608l1 f31751L;

    /* JADX INFO: renamed from: M */
    public int f31752M;

    /* JADX INFO: renamed from: e */
    public C7608l1 f31753e;

    /* JADX INFO: renamed from: f */
    public TufSignedMetadata f31754f;

    /* JADX INFO: renamed from: s */
    public int f31755s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7587e1(C7608l1 c7608l1, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f31751L = c7608l1;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f31750H = obj;
        this.f31752M |= Integer.MIN_VALUE;
        return this.f31751L.m16127l(this);
    }
}
