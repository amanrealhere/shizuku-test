package np;

import com.sec.spac.core.domain.model.tuf.TufConfiguration;
import com.sec.spac.core.domain.model.tuf.TufSignedMetadata;
import java.util.List;
import su.AbstractC9529c;

/* JADX INFO: renamed from: np.j1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7602j1 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public TufSignedMetadata f31831H;

    /* JADX INFO: renamed from: L */
    public boolean f31832L;

    /* JADX INFO: renamed from: M */
    public /* synthetic */ Object f31833M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ C7608l1 f31834Q;

    /* JADX INFO: renamed from: X */
    public int f31835X;

    /* JADX INFO: renamed from: e */
    public C7608l1 f31836e;

    /* JADX INFO: renamed from: f */
    public List f31837f;

    /* JADX INFO: renamed from: s */
    public TufConfiguration f31838s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7602j1(C7608l1 c7608l1, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f31834Q = c7608l1;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f31833M = obj;
        this.f31835X |= Integer.MIN_VALUE;
        return this.f31834Q.m16123g(null, false, this);
    }
}
