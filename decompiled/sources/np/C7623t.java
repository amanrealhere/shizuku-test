package np;

import su.AbstractC9529c;

/* JADX INFO: renamed from: np.t */
/* JADX INFO: loaded from: classes2.dex */
public final class C7623t extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C7629w f31953H;

    /* JADX INFO: renamed from: L */
    public int f31954L;

    /* JADX INFO: renamed from: e */
    public C7629w f31955e;

    /* JADX INFO: renamed from: f */
    public long f31956f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f31957s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7623t(C7629w c7629w, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f31953H = c7629w;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f31957s = obj;
        this.f31954L |= Integer.MIN_VALUE;
        return this.f31953H.m16146b(this);
    }
}
