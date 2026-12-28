package p605z5;

import kotlin.coroutines.Continuation;
import p131ey.C4361a0;
import p131ey.InterfaceC4390k;
import su.AbstractC9529c;

/* JADX INFO: renamed from: z5.h */
/* JADX INFO: loaded from: classes.dex */
public final class C13005h extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C4361a0 f48087H;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f48088e;

    /* JADX INFO: renamed from: f */
    public int f48089f;

    /* JADX INFO: renamed from: s */
    public InterfaceC4390k f48090s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13005h(C4361a0 c4361a0, Continuation continuation) {
        super(continuation);
        this.f48087H = c4361a0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f48088e = obj;
        this.f48089f |= Integer.MIN_VALUE;
        return this.f48087H.mo2071h(null, this);
    }
}
