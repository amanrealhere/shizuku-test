package np;

import com.sec.spac.core.domain.model.PublicMetadata;
import su.AbstractC9529c;

/* JADX INFO: renamed from: np.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C7606l extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public /* synthetic */ Object f31852H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ C7629w f31853L;

    /* JADX INFO: renamed from: M */
    public int f31854M;

    /* JADX INFO: renamed from: e */
    public Object f31855e;

    /* JADX INFO: renamed from: f */
    public Object f31856f;

    /* JADX INFO: renamed from: s */
    public PublicMetadata f31857s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7606l(C7629w c7629w, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f31853L = c7629w;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f31852H = obj;
        this.f31854M |= Integer.MIN_VALUE;
        return this.f31853L.m16145a(null, this);
    }
}
