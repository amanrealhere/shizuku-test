package at;

import androidx.room.C0643g1;
import kotlin.coroutines.Continuation;
import p131ey.InterfaceC4390k;
import su.AbstractC9529c;

/* JADX INFO: renamed from: at.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C0777b extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C0643g1 f3759H;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f3760e;

    /* JADX INFO: renamed from: f */
    public int f3761f;

    /* JADX INFO: renamed from: s */
    public InterfaceC4390k f3762s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0777b(C0643g1 c0643g1, Continuation continuation) {
        super(continuation);
        this.f3759H = c0643g1;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f3760e = obj;
        this.f3761f |= Integer.MIN_VALUE;
        return this.f3759H.mo2071h(null, this);
    }
}
