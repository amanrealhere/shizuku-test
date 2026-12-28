package p292lp;

import com.sec.spac.core.domain.model.PublicMetadata;
import su.AbstractC9529c;

/* JADX INFO: renamed from: lp.u */
/* JADX INFO: loaded from: classes2.dex */
public final class C6827u extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public Long f29729H;

    /* JADX INFO: renamed from: L */
    public /* synthetic */ Object f29730L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ C6815m0 f29731M;

    /* JADX INFO: renamed from: Q */
    public int f29732Q;

    /* JADX INFO: renamed from: e */
    public PublicMetadata f29733e;

    /* JADX INFO: renamed from: f */
    public byte[] f29734f;

    /* JADX INFO: renamed from: s */
    public byte[] f29735s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6827u(C6815m0 c6815m0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f29731M = c6815m0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f29730L = obj;
        this.f29732Q |= Integer.MIN_VALUE;
        return this.f29731M.m15001g(null, null, null, null, null, this);
    }
}
