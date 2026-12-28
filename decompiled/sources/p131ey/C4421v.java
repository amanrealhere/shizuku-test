package p131ey;

import androidx.room.C0668p;
import kotlin.coroutines.Continuation;
import su.AbstractC9529c;

/* JADX INFO: renamed from: ey.v */
/* JADX INFO: loaded from: classes2.dex */
public final class C4421v extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public C0668p f21927H;

    /* JADX INFO: renamed from: L */
    public InterfaceC4390k f21928L;

    /* JADX INFO: renamed from: M */
    public Throwable f21929M;

    /* JADX INFO: renamed from: Q */
    public long f21930Q;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f21931e;

    /* JADX INFO: renamed from: f */
    public int f21932f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C0668p f21933s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4421v(C0668p c0668p, Continuation continuation) {
        super(continuation);
        this.f21933s = c0668p;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f21931e = obj;
        this.f21932f |= Integer.MIN_VALUE;
        return this.f21933s.mo2086c(null, this);
    }
}
