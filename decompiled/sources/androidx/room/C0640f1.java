package androidx.room;

import kotlin.coroutines.Continuation;
import su.AbstractC9529c;

/* JADX INFO: renamed from: androidx.room.f1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0640f1 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f3169H;

    /* JADX INFO: renamed from: e */
    public int[] f3170e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f3171f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C0643g1 f3172s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0640f1(C0643g1 c0643g1, Continuation continuation) {
        super(continuation);
        this.f3172s = c0643g1;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f3171f = obj;
        this.f3169H |= Integer.MIN_VALUE;
        return this.f3172s.m2070b(null, this);
    }
}
