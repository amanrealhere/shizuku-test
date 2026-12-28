package np;

import java.util.List;
import su.AbstractC9529c;

/* JADX INFO: renamed from: np.h1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7596h1 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C7608l1 f31800H;

    /* JADX INFO: renamed from: L */
    public int f31801L;

    /* JADX INFO: renamed from: e */
    public C7608l1 f31802e;

    /* JADX INFO: renamed from: f */
    public List f31803f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f31804s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7596h1(C7608l1 c7608l1, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f31800H = c7608l1;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f31804s = obj;
        this.f31801L |= Integer.MIN_VALUE;
        return this.f31800H.m16128m(null, this);
    }
}
