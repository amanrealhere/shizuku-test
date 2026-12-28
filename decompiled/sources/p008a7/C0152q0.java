package p008a7;

import androidx.work.WorkerParameters;
import su.AbstractC9529c;

/* JADX INFO: renamed from: a7.q0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0152q0 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f419H;

    /* JADX INFO: renamed from: e */
    public WorkerParameters f420e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f421f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C0156s0 f422s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0152q0(C0156s0 c0156s0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f422s = c0156s0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f421f = obj;
        this.f419H |= Integer.MIN_VALUE;
        return C0156s0.m384a(this.f422s, this);
    }
}
