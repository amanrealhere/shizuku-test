package np;

import java.util.List;
import su.AbstractC9529c;

/* JADX INFO: renamed from: np.b0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7577b0 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public /* synthetic */ Object f31691H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ C7586e0 f31692L;

    /* JADX INFO: renamed from: M */
    public int f31693M;

    /* JADX INFO: renamed from: e */
    public C7586e0 f31694e;

    /* JADX INFO: renamed from: f */
    public List f31695f;

    /* JADX INFO: renamed from: s */
    public List f31696s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7577b0(C7586e0 c7586e0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f31692L = c7586e0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f31691H = obj;
        this.f31693M |= Integer.MIN_VALUE;
        return this.f31692L.m16115k(this);
    }
}
