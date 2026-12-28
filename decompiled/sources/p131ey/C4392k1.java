package p131ey;

import androidx.room.C0665o;
import kotlin.coroutines.Continuation;
import su.AbstractC9529c;

/* JADX INFO: renamed from: ey.k1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4392k1 extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f21819e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C0665o f21820f;

    /* JADX INFO: renamed from: s */
    public int f21821s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4392k1(C0665o c0665o, Continuation continuation) {
        super(continuation);
        this.f21820f = c0665o;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f21819e = obj;
        this.f21821s |= Integer.MIN_VALUE;
        return this.f21820f.m2078b(0, this);
    }
}
