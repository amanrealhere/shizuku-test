package np;

import com.sec.spac.core.domain.model.PublicMetadata;
import su.AbstractC9529c;

/* JADX INFO: renamed from: np.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C7611n extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public Object f31884H;

    /* JADX INFO: renamed from: L */
    public Object f31885L;

    /* JADX INFO: renamed from: M */
    public PublicMetadata f31886M;

    /* JADX INFO: renamed from: Q */
    public long f31887Q;

    /* JADX INFO: renamed from: V1 */
    public int f31888V1;

    /* JADX INFO: renamed from: X */
    public long f31889X;

    /* JADX INFO: renamed from: Y */
    public int f31890Y;

    /* JADX INFO: renamed from: Z */
    public int f31891Z;

    /* JADX INFO: renamed from: e */
    public C7629w f31892e;

    /* JADX INFO: renamed from: f */
    public Object f31893f;

    /* JADX INFO: renamed from: h2 */
    public /* synthetic */ Object f31894h2;

    /* JADX INFO: renamed from: i2 */
    public final /* synthetic */ C7629w f31895i2;

    /* JADX INFO: renamed from: j2 */
    public int f31896j2;

    /* JADX INFO: renamed from: s */
    public Object f31897s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7611n(C7629w c7629w, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f31895i2 = c7629w;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f31894h2 = obj;
        this.f31896j2 |= Integer.MIN_VALUE;
        return this.f31895i2.m16161q(this);
    }
}
