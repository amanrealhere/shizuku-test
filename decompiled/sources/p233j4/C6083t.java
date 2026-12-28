package p233j4;

import kotlin.coroutines.Continuation;
import su.AbstractC9529c;

/* JADX INFO: renamed from: j4.t */
/* JADX INFO: loaded from: classes.dex */
public final class C6083t extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C6093y f27122H;

    /* JADX INFO: renamed from: L */
    public int f27123L;

    /* JADX INFO: renamed from: e */
    public boolean f27124e;

    /* JADX INFO: renamed from: f */
    public AbstractC6047c1 f27125f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f27126s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6083t(C6093y c6093y, Continuation continuation) {
        super(continuation);
        this.f27122H = c6093y;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f27126s = obj;
        this.f27123L |= Integer.MIN_VALUE;
        return C6093y.m13869f(this.f27122H, false, this);
    }
}
