package p131ey;

import androidx.room.C0668p;
import kotlin.coroutines.Continuation;
import p160fy.C4932v;
import su.AbstractC9529c;

/* JADX INFO: renamed from: ey.s */
/* JADX INFO: loaded from: classes2.dex */
public final class C4414s extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public C0668p f21897H;

    /* JADX INFO: renamed from: L */
    public InterfaceC4390k f21898L;

    /* JADX INFO: renamed from: M */
    public C4932v f21899M;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f21900e;

    /* JADX INFO: renamed from: f */
    public int f21901f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C0668p f21902s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4414s(C0668p c0668p, Continuation continuation) {
        super(continuation);
        this.f21902s = c0668p;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f21900e = obj;
        this.f21901f |= Integer.MIN_VALUE;
        return this.f21902s.mo2086c(null, this);
    }
}
