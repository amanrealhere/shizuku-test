package np;

import su.AbstractC9529c;

/* JADX INFO: renamed from: np.y */
/* JADX INFO: loaded from: classes2.dex */
public final class C7633y extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C7586e0 f32031H;

    /* JADX INFO: renamed from: L */
    public int f32032L;

    /* JADX INFO: renamed from: e */
    public C7586e0 f32033e;

    /* JADX INFO: renamed from: f */
    public long f32034f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f32035s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7633y(C7586e0 c7586e0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f32031H = c7586e0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f32035s = obj;
        this.f32032L |= Integer.MIN_VALUE;
        return this.f32031H.m16113e(this);
    }
}
