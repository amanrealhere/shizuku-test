package ws;

import io.ktor.utils.p222io.InterfaceC5753h0;
import java.nio.ByteBuffer;
import p326nt.InterfaceC7650g;
import su.AbstractC9529c;

/* JADX INFO: renamed from: ws.v0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C11506v0 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public Object f44511H;

    /* JADX INFO: renamed from: L */
    public ByteBuffer f44512L;

    /* JADX INFO: renamed from: M */
    public /* synthetic */ Object f44513M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ C11510x0 f44514Q;

    /* JADX INFO: renamed from: X */
    public int f44515X;

    /* JADX INFO: renamed from: e */
    public C11510x0 f44516e;

    /* JADX INFO: renamed from: f */
    public InterfaceC5753h0 f44517f;

    /* JADX INFO: renamed from: s */
    public InterfaceC7650g f44518s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11506v0(C11510x0 c11510x0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f44514Q = c11510x0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f44513M = obj;
        this.f44515X |= Integer.MIN_VALUE;
        return C11510x0.m20728l(this.f44514Q, null, this);
    }
}
