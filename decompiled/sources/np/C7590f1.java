package np;

import com.sec.spac.core.domain.model.tuf.TufSignedMetadata;
import su.AbstractC9529c;

/* JADX INFO: renamed from: np.f1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7590f1 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C7608l1 f31770H;

    /* JADX INFO: renamed from: L */
    public int f31771L;

    /* JADX INFO: renamed from: e */
    public C7608l1 f31772e;

    /* JADX INFO: renamed from: f */
    public TufSignedMetadata f31773f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f31774s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7590f1(C7608l1 c7608l1, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f31770H = c7608l1;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f31774s = obj;
        this.f31771L |= Integer.MIN_VALUE;
        return this.f31770H.m16135t(this);
    }
}
