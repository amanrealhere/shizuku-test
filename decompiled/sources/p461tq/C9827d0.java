package p461tq;

import kotlin.jvm.internal.Ref$BooleanRef;
import su.AbstractC9529c;

/* JADX INFO: renamed from: tq.d0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9827d0 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f40306H;

    /* JADX INFO: renamed from: e */
    public Ref$BooleanRef f40307e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f40308f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C9833f0 f40309s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9827d0(C9833f0 c9833f0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f40309s = c9833f0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f40308f = obj;
        this.f40306H |= Integer.MIN_VALUE;
        return this.f40309s.m19055b(null, null, null, 0, 0L, this);
    }
}
