package np;

import com.sec.spac.core.data.local.p075db.model.AttestationModel;
import su.AbstractC9529c;

/* JADX INFO: renamed from: np.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C7579c extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public /* synthetic */ Object f31703H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ C7582d f31704L;

    /* JADX INFO: renamed from: M */
    public int f31705M;

    /* JADX INFO: renamed from: e */
    public Object f31706e;

    /* JADX INFO: renamed from: f */
    public String f31707f;

    /* JADX INFO: renamed from: s */
    public AttestationModel f31708s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7579c(C7582d c7582d, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f31704L = c7582d;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f31703H = obj;
        this.f31705M |= Integer.MIN_VALUE;
        return this.f31704L.m16102a(null, null, 0L, null, this);
    }
}
