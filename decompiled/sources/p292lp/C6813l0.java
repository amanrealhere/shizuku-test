package p292lp;

import com.sec.spac.core.domain.model.PublicMetadata;
import jo.C6173k;
import su.AbstractC9529c;

/* JADX INFO: renamed from: lp.l0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6813l0 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public byte[] f29652H;

    /* JADX INFO: renamed from: L */
    public Object f29653L;

    /* JADX INFO: renamed from: M */
    public PublicMetadata f29654M;

    /* JADX INFO: renamed from: Q */
    public /* synthetic */ Object f29655Q;

    /* JADX INFO: renamed from: X */
    public final /* synthetic */ C6815m0 f29656X;

    /* JADX INFO: renamed from: Y */
    public int f29657Y;

    /* JADX INFO: renamed from: e */
    public C6815m0 f29658e;

    /* JADX INFO: renamed from: f */
    public C6173k f29659f;

    /* JADX INFO: renamed from: s */
    public byte[] f29660s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6813l0(C6815m0 c6815m0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f29656X = c6815m0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f29655Q = obj;
        this.f29657Y |= Integer.MIN_VALUE;
        return this.f29656X.m15004j(null, null, null, this);
    }
}
