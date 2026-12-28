package np;

import kotlinx.coroutines.sync.Mutex;
import su.AbstractC9529c;

/* JADX INFO: renamed from: np.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C7597i extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public /* synthetic */ Object f31805H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ C7629w f31806L;

    /* JADX INFO: renamed from: M */
    public int f31807M;

    /* JADX INFO: renamed from: e */
    public C7629w f31808e;

    /* JADX INFO: renamed from: f */
    public Mutex f31809f;

    /* JADX INFO: renamed from: s */
    public boolean f31810s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7597i(C7629w c7629w, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f31806L = c7629w;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f31805H = obj;
        this.f31807M |= Integer.MIN_VALUE;
        return this.f31806L.m16155k(false, this);
    }
}
