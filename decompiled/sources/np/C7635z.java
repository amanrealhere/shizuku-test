package np;

import su.AbstractC9529c;

/* JADX INFO: renamed from: np.z */
/* JADX INFO: loaded from: classes2.dex */
public final class C7635z extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f32040H;

    /* JADX INFO: renamed from: e */
    public String f32041e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f32042f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C7586e0 f32043s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7635z(C7586e0 c7586e0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f32043s = c7586e0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f32042f = obj;
        this.f32040H |= Integer.MIN_VALUE;
        return this.f32043s.m16112c(null, this);
    }
}
