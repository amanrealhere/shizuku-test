package np;

import su.AbstractC9529c;

/* JADX INFO: renamed from: np.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C7594h extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f31793H;

    /* JADX INFO: renamed from: e */
    public C7629w f31794e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f31795f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C7629w f31796s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7594h(C7629w c7629w, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f31796s = c7629w;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f31795f = obj;
        this.f31793H |= Integer.MIN_VALUE;
        return this.f31796s.m16159o(this);
    }
}
