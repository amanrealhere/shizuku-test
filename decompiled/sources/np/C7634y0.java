package np;

import su.AbstractC9529c;

/* JADX INFO: renamed from: np.y0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7634y0 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f32036H;

    /* JADX INFO: renamed from: e */
    public C7608l1 f32037e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f32038f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C7608l1 f32039s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7634y0(C7608l1 c7608l1, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f32039s = c7608l1;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f32038f = obj;
        this.f32036H |= Integer.MIN_VALUE;
        return this.f32039s.m16125i(this);
    }
}
