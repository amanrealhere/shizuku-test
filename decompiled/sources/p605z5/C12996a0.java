package p605z5;

import kotlin.jvm.functions.Function1;
import su.AbstractC9529c;

/* JADX INFO: renamed from: z5.a0 */
/* JADX INFO: loaded from: classes.dex */
public final class C12996a0 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public /* synthetic */ Object f48050H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ C12998b0 f48051L;

    /* JADX INFO: renamed from: M */
    public int f48052M;

    /* JADX INFO: renamed from: e */
    public String f48053e;

    /* JADX INFO: renamed from: f */
    public Function1 f48054f;

    /* JADX INFO: renamed from: s */
    public C13004g f48055s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12996a0(C12998b0 c12998b0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f48051L = c12998b0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f48050H = obj;
        this.f48052M |= Integer.MIN_VALUE;
        return this.f48051L.mo2098a(null, null, this);
    }
}
