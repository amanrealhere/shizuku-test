package p108e0;

import kotlin.jvm.internal.C6414s;
import su.AbstractC9529c;

/* JADX INFO: renamed from: e0.y0 */
/* JADX INFO: loaded from: classes.dex */
public final class C4159y0 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f21233H;

    /* JADX INFO: renamed from: e */
    public C6414s f21234e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f21235f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C4104d1 f21236s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4159y0(C4104d1 c4104d1, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f21236s = c4104d1;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f21235f = obj;
        this.f21233H |= Integer.MIN_VALUE;
        return this.f21236s.m11546b(0L, this);
    }
}
