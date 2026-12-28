package p233j4;

import p021ay.C0919r;
import su.AbstractC9529c;

/* JADX INFO: renamed from: j4.q */
/* JADX INFO: loaded from: classes.dex */
public final class C6077q extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f27105H;

    /* JADX INFO: renamed from: e */
    public C0919r f27106e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f27107f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C6093y f27108s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6077q(C6093y c6093y, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f27108s = c6093y;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f27107f = obj;
        this.f27105H |= Integer.MIN_VALUE;
        return C6093y.m13866c(this.f27108s, null, this);
    }
}
