package p131ey;

import kotlin.coroutines.Continuation;
import p086d7.C3952j;
import p160fy.C4932v;
import su.AbstractC9529c;

/* JADX INFO: renamed from: ey.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C4360a extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f21733H;

    /* JADX INFO: renamed from: e */
    public C4932v f21734e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f21735f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C3952j f21736s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4360a(C3952j c3952j, Continuation continuation) {
        super(continuation);
        this.f21736s = c3952j;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f21735f = obj;
        this.f21733H |= Integer.MIN_VALUE;
        return this.f21736s.mo2086c(null, this);
    }
}
