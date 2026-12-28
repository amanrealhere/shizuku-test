package p131ey;

import androidx.room.C0665o;
import kotlin.coroutines.Continuation;
import su.AbstractC9529c;

/* JADX INFO: renamed from: ey.c0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4367c0 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C0665o f21755H;

    /* JADX INFO: renamed from: L */
    public Object f21756L;

    /* JADX INFO: renamed from: e */
    public C0665o f21757e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f21758f;

    /* JADX INFO: renamed from: s */
    public int f21759s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4367c0(C0665o c0665o, Continuation continuation) {
        super(continuation);
        this.f21755H = c0665o;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f21758f = obj;
        this.f21759s |= Integer.MIN_VALUE;
        return this.f21755H.mo2071h(null, this);
    }
}
