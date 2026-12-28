package p131ey;

import androidx.room.C0665o;
import androidx.room.C0668p;
import kotlin.coroutines.Continuation;
import su.AbstractC9529c;

/* JADX INFO: renamed from: ey.b0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4364b0 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public C0665o f21749H;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f21750e;

    /* JADX INFO: renamed from: f */
    public int f21751f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C0668p f21752s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4364b0(C0668p c0668p, Continuation continuation) {
        super(continuation);
        this.f21752s = c0668p;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f21750e = obj;
        this.f21751f |= Integer.MIN_VALUE;
        return this.f21752s.mo2086c(null, this);
    }
}
