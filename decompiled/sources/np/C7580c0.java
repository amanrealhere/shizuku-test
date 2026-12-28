package np;

import com.sec.spac.core.domain.model.Policies;
import su.AbstractC9529c;

/* JADX INFO: renamed from: np.c0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7580c0 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public long f31709H;

    /* JADX INFO: renamed from: L */
    public /* synthetic */ Object f31710L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ C7586e0 f31711M;

    /* JADX INFO: renamed from: Q */
    public int f31712Q;

    /* JADX INFO: renamed from: e */
    public C7586e0 f31713e;

    /* JADX INFO: renamed from: f */
    public Object f31714f;

    /* JADX INFO: renamed from: s */
    public Policies f31715s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7580c0(C7586e0 c7586e0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f31711M = c7586e0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f31710L = obj;
        this.f31712Q |= Integer.MIN_VALUE;
        return this.f31711M.m16111b(null, null, this);
    }
}
