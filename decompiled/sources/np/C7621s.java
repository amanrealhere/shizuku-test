package np;

import kotlinx.coroutines.sync.Mutex;
import su.AbstractC9529c;

/* JADX INFO: renamed from: np.s */
/* JADX INFO: loaded from: classes2.dex */
public final class C7621s extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public /* synthetic */ Object f31942H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ C7629w f31943L;

    /* JADX INFO: renamed from: M */
    public int f31944M;

    /* JADX INFO: renamed from: e */
    public Object f31945e;

    /* JADX INFO: renamed from: f */
    public Mutex f31946f;

    /* JADX INFO: renamed from: s */
    public long f31947s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7621s(C7629w c7629w, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f31943L = c7629w;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f31942H = obj;
        this.f31944M |= Integer.MIN_VALUE;
        return this.f31943L.m16148d(0L, this);
    }
}
