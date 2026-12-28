package p131ey;

import kotlin.coroutines.Continuation;
import su.AbstractC9529c;

/* JADX INFO: renamed from: ey.f0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4376f0 extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f21791e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C4379g0 f21792f;

    /* JADX INFO: renamed from: s */
    public int f21793s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4376f0(C4379g0 c4379g0, Continuation continuation) {
        super(continuation);
        this.f21792f = c4379g0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f21791e = obj;
        this.f21793s |= Integer.MIN_VALUE;
        return this.f21792f.m11854a(null, this);
    }
}
