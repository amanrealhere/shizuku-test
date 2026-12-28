package p292lp;

import com.sec.spac.core.domain.model.PublicMetadata;
import p008a7.C0138j0;
import su.AbstractC9529c;

/* JADX INFO: renamed from: lp.j0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6809j0 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public PublicMetadata f29638H;

    /* JADX INFO: renamed from: L */
    public PublicMetadata f29639L;

    /* JADX INFO: renamed from: M */
    public /* synthetic */ Object f29640M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ C6815m0 f29641Q;

    /* JADX INFO: renamed from: X */
    public int f29642X;

    /* JADX INFO: renamed from: e */
    public C6815m0 f29643e;

    /* JADX INFO: renamed from: f */
    public C0138j0 f29644f;

    /* JADX INFO: renamed from: s */
    public byte[] f29645s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6809j0(C6815m0 c6815m0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f29641Q = c6815m0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f29640M = obj;
        this.f29642X |= Integer.MIN_VALUE;
        return this.f29641Q.m15000f(null, null, null, null, this);
    }
}
