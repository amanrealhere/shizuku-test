package p131ey;

import androidx.room.C0668p;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C6415t;
import su.AbstractC9529c;

/* JADX INFO: renamed from: ey.t0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4418t0 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public C0668p f21912H;

    /* JADX INFO: renamed from: L */
    public InterfaceC4390k f21913L;

    /* JADX INFO: renamed from: M */
    public C6415t f21914M;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f21915e;

    /* JADX INFO: renamed from: f */
    public int f21916f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C0668p f21917s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4418t0(C0668p c0668p, Continuation continuation) {
        super(continuation);
        this.f21917s = c0668p;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f21915e = obj;
        this.f21916f |= Integer.MIN_VALUE;
        return this.f21917s.mo2086c(null, this);
    }
}
