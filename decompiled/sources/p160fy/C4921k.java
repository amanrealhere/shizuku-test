package p160fy;

import androidx.room.C0643g1;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.Job;
import su.AbstractC9529c;

/* JADX INFO: renamed from: fy.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C4921k extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public /* synthetic */ Object f23383H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ C0643g1 f23384L;

    /* JADX INFO: renamed from: M */
    public int f23385M;

    /* JADX INFO: renamed from: e */
    public C0643g1 f23386e;

    /* JADX INFO: renamed from: f */
    public Object f23387f;

    /* JADX INFO: renamed from: s */
    public Job f23388s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4921k(C0643g1 c0643g1, Continuation continuation) {
        super(continuation);
        this.f23384L = c0643g1;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f23383H = obj;
        this.f23385M |= Integer.MIN_VALUE;
        return this.f23384L.mo2071h(null, this);
    }
}
