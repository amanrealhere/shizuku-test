package p233j4;

import aq.C0726b0;
import kotlinx.coroutines.sync.Mutex;
import su.AbstractC9529c;

/* JADX INFO: renamed from: j4.u0 */
/* JADX INFO: loaded from: classes.dex */
public final class C6086u0 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f27134H;

    /* JADX INFO: renamed from: e */
    public Mutex f27135e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f27136f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C0726b0 f27137s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6086u0(C0726b0 c0726b0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f27137s = c0726b0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f27136f = obj;
        this.f27134H |= Integer.MIN_VALUE;
        return this.f27137s.m2259j0(this);
    }
}
