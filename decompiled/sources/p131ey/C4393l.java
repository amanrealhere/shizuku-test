package p131ey;

import java.util.Iterator;
import kotlin.coroutines.Continuation;
import p086d7.C3952j;
import su.AbstractC9529c;

/* JADX INFO: renamed from: ey.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C4393l extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public InterfaceC4390k f21822H;

    /* JADX INFO: renamed from: L */
    public Iterator f21823L;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f21824e;

    /* JADX INFO: renamed from: f */
    public int f21825f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C3952j f21826s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4393l(C3952j c3952j, Continuation continuation) {
        super(continuation);
        this.f21826s = c3952j;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f21824e = obj;
        this.f21825f |= Integer.MIN_VALUE;
        return this.f21826s.mo2086c(null, this);
    }
}
