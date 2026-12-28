package p450t0;

import kotlin.jvm.functions.Function1;
import p081d2.C3807v0;
import su.AbstractC9529c;

/* JADX INFO: renamed from: t0.b1 */
/* JADX INFO: loaded from: classes.dex */
public final class C9623b1 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C3807v0 f39751H;

    /* JADX INFO: renamed from: L */
    public int f39752L;

    /* JADX INFO: renamed from: e */
    public C3807v0 f39753e;

    /* JADX INFO: renamed from: f */
    public Function1 f39754f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f39755s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9623b1(C3807v0 c3807v0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f39751H = c3807v0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f39755s = obj;
        this.f39752L |= Integer.MIN_VALUE;
        return this.f39751H.mo11162W(null, this);
    }
}
