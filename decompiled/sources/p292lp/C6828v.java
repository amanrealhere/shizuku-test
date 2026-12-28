package p292lp;

import com.sec.spac.core.domain.model.PublicMetadata;
import su.AbstractC9529c;

/* JADX INFO: renamed from: lp.v */
/* JADX INFO: loaded from: classes2.dex */
public final class C6828v extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public /* synthetic */ Object f29736H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ C6815m0 f29737L;

    /* JADX INFO: renamed from: M */
    public int f29738M;

    /* JADX INFO: renamed from: e */
    public C6815m0 f29739e;

    /* JADX INFO: renamed from: f */
    public Object f29740f;

    /* JADX INFO: renamed from: s */
    public PublicMetadata f29741s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6828v(C6815m0 c6815m0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f29737L = c6815m0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f29736H = obj;
        this.f29738M |= Integer.MIN_VALUE;
        return this.f29737L.m15008n(null, null, this);
    }
}
