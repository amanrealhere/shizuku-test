package p108e0;

import p027b4.C0998f;
import su.AbstractC9529c;

/* JADX INFO: renamed from: e0.s0 */
/* JADX INFO: loaded from: classes.dex */
public final class C4147s0 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f21167H;

    /* JADX INFO: renamed from: e */
    public long f21168e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f21169f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C0998f f21170s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4147s0(C0998f c0998f, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f21170s = c0998f;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f21169f = obj;
        this.f21167H |= Integer.MIN_VALUE;
        return this.f21170s.m2567u(0L, 0L, this);
    }
}
