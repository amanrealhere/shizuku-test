package p160fy;

import androidx.room.C0643g1;
import kotlin.coroutines.Continuation;
import p131ey.InterfaceC4387j;
import su.AbstractC9529c;

/* JADX INFO: renamed from: fy.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C4916f extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C0643g1 f23370H;

    /* JADX INFO: renamed from: L */
    public int f23371L;

    /* JADX INFO: renamed from: e */
    public C0643g1 f23372e;

    /* JADX INFO: renamed from: f */
    public InterfaceC4387j f23373f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f23374s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4916f(C0643g1 c0643g1, Continuation continuation) {
        super(continuation);
        this.f23370H = c0643g1;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f23374s = obj;
        this.f23371L |= Integer.MIN_VALUE;
        return this.f23370H.m2069a(null, this);
    }
}
