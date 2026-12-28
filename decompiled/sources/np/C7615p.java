package np;

import com.sec.spac.core.data.local.p075db.model.TokenValidationPolicyModel;
import com.sec.spac.core.domain.model.RenewalWindow;
import su.AbstractC9529c;

/* JADX INFO: renamed from: np.p */
/* JADX INFO: loaded from: classes2.dex */
public final class C7615p extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public long f31910H;

    /* JADX INFO: renamed from: L */
    public long f31911L;

    /* JADX INFO: renamed from: M */
    public /* synthetic */ Object f31912M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ C7629w f31913Q;

    /* JADX INFO: renamed from: X */
    public int f31914X;

    /* JADX INFO: renamed from: e */
    public Object f31915e;

    /* JADX INFO: renamed from: f */
    public TokenValidationPolicyModel f31916f;

    /* JADX INFO: renamed from: s */
    public RenewalWindow f31917s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7615p(C7629w c7629w, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f31913Q = c7629w;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f31912M = obj;
        this.f31914X |= Integer.MIN_VALUE;
        return this.f31913Q.m16147c(0L, 0L, this);
    }
}
