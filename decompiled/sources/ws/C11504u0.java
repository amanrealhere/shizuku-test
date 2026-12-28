package ws;

import io.ktor.utils.p222io.InterfaceC5793k0;
import p106dy.C4056e;
import p106dy.InterfaceC4051b0;
import su.AbstractC9529c;

/* JADX INFO: renamed from: ws.u0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C11504u0 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public /* synthetic */ Object f44503H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ C11510x0 f44504L;

    /* JADX INFO: renamed from: M */
    public int f44505M;

    /* JADX INFO: renamed from: e */
    public InterfaceC5793k0 f44506e;

    /* JADX INFO: renamed from: f */
    public InterfaceC4051b0 f44507f;

    /* JADX INFO: renamed from: s */
    public C4056e f44508s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11504u0(C11510x0 c11510x0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f44504L = c11510x0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f44503H = obj;
        this.f44505M |= Integer.MIN_VALUE;
        return C11510x0.m20727j(this.f44504L, null, this);
    }
}
