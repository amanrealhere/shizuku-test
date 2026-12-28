package p233j4;

import kotlin.jvm.internal.C6413r;
import su.AbstractC9529c;

/* JADX INFO: renamed from: j4.x */
/* JADX INFO: loaded from: classes.dex */
public final class C6091x extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f27154H;

    /* JADX INFO: renamed from: e */
    public C6413r f27155e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f27156f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C6093y f27157s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6091x(C6093y c6093y, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f27157s = c6093y;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f27156f = obj;
        this.f27154H |= Integer.MIN_VALUE;
        return this.f27157s.m13873j(null, false, this);
    }
}
