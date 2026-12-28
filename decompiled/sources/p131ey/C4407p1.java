package p131ey;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.Job;
import su.AbstractC9529c;

/* JADX INFO: renamed from: ey.p1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4407p1 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public Job f21874H;

    /* JADX INFO: renamed from: L */
    public Object f21875L;

    /* JADX INFO: renamed from: M */
    public /* synthetic */ Object f21876M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ C4410q1 f21877Q;

    /* JADX INFO: renamed from: X */
    public int f21878X;

    /* JADX INFO: renamed from: e */
    public C4410q1 f21879e;

    /* JADX INFO: renamed from: f */
    public InterfaceC4390k f21880f;

    /* JADX INFO: renamed from: s */
    public C4413r1 f21881s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4407p1(C4410q1 c4410q1, Continuation continuation) {
        super(continuation);
        this.f21877Q = c4410q1;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f21876M = obj;
        this.f21878X |= Integer.MIN_VALUE;
        return this.f21877Q.mo2086c(null, this);
    }
}
