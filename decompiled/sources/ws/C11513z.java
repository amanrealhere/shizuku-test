package ws;

import su.AbstractC9529c;

/* JADX INFO: renamed from: ws.z */
/* JADX INFO: loaded from: classes2.dex */
public final class C11513z extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f44544H;

    /* JADX INFO: renamed from: L */
    public /* synthetic */ Object f44545L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ C11478h0 f44546M;

    /* JADX INFO: renamed from: Q */
    public int f44547Q;

    /* JADX INFO: renamed from: e */
    public Object f44548e;

    /* JADX INFO: renamed from: f */
    public C11471e f44549f;

    /* JADX INFO: renamed from: s */
    public C11478h0 f44550s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11513z(C11478h0 c11478h0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f44546M = c11478h0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f44545L = obj;
        this.f44547Q |= Integer.MIN_VALUE;
        return this.f44546M.m20709f(this);
    }
}
