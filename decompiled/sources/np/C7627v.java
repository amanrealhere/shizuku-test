package np;

import com.sec.spac.core.domain.model.PublicMetadata;
import su.AbstractC9529c;

/* JADX INFO: renamed from: np.v */
/* JADX INFO: loaded from: classes2.dex */
public final class C7627v extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public /* synthetic */ Object f31973H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ C7629w f31974L;

    /* JADX INFO: renamed from: M */
    public int f31975M;

    /* JADX INFO: renamed from: e */
    public Object f31976e;

    /* JADX INFO: renamed from: f */
    public Object f31977f;

    /* JADX INFO: renamed from: s */
    public PublicMetadata f31978s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7627v(C7629w c7629w, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f31974L = c7629w;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f31973H = obj;
        this.f31975M |= Integer.MIN_VALUE;
        return this.f31974L.m16154j(null, this);
    }
}
