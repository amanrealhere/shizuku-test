package p131ey;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.Job;
import su.AbstractC9529c;

/* JADX INFO: renamed from: ey.c1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4368c1 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public Job f21760H;

    /* JADX INFO: renamed from: L */
    public /* synthetic */ Object f21761L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ C4371d1 f21762M;

    /* JADX INFO: renamed from: Q */
    public int f21763Q;

    /* JADX INFO: renamed from: e */
    public C4371d1 f21764e;

    /* JADX INFO: renamed from: f */
    public InterfaceC4390k f21765f;

    /* JADX INFO: renamed from: s */
    public C4377f1 f21766s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4368c1(C4371d1 c4371d1, Continuation continuation) {
        super(continuation);
        this.f21762M = c4371d1;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f21761L = obj;
        this.f21763Q |= Integer.MIN_VALUE;
        return C4371d1.m11818n(this.f21762M, null, this);
    }
}
