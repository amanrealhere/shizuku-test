package ws;

import su.AbstractC9529c;

/* JADX INFO: renamed from: ws.c0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C11468c0 extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f44422e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C11478h0 f44423f;

    /* JADX INFO: renamed from: s */
    public int f44424s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11468c0(C11478h0 c11478h0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f44423f = c11478h0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f44422e = obj;
        this.f44424s |= Integer.MIN_VALUE;
        return this.f44423f.m20711h(this);
    }
}
