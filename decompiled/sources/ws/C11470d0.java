package ws;

import lt.C6846d;
import su.AbstractC9529c;

/* JADX INFO: renamed from: ws.d0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C11470d0 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f44425H;

    /* JADX INFO: renamed from: e */
    public C6846d f44426e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f44427f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C11478h0 f44428s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11470d0(C11478h0 c11478h0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f44428s = c11478h0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f44427f = obj;
        this.f44425H |= Integer.MIN_VALUE;
        return this.f44428s.m20712i(this);
    }
}
