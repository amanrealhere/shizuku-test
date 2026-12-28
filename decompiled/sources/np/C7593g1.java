package np;

import java.util.List;
import su.AbstractC9529c;

/* JADX INFO: renamed from: np.g1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7593g1 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C7608l1 f31788H;

    /* JADX INFO: renamed from: L */
    public int f31789L;

    /* JADX INFO: renamed from: e */
    public C7608l1 f31790e;

    /* JADX INFO: renamed from: f */
    public List f31791f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f31792s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7593g1(C7608l1 c7608l1, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f31788H = c7608l1;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f31792s = obj;
        this.f31789L |= Integer.MIN_VALUE;
        return this.f31788H.m16122f(null, this);
    }
}
