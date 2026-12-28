package np;

import com.sec.spac.core.domain.model.tuf.TufSignedMetadata;
import su.AbstractC9529c;

/* JADX INFO: renamed from: np.s0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7622s0 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C7608l1 f31948H;

    /* JADX INFO: renamed from: L */
    public int f31949L;

    /* JADX INFO: renamed from: e */
    public C7608l1 f31950e;

    /* JADX INFO: renamed from: f */
    public TufSignedMetadata f31951f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f31952s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7622s0(C7608l1 c7608l1, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f31948H = c7608l1;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f31952s = obj;
        this.f31949L |= Integer.MIN_VALUE;
        return this.f31948H.m16132q(this);
    }
}
