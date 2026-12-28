package p605z5;

import kotlin.jvm.functions.Function1;
import su.AbstractC9529c;

/* JADX INFO: renamed from: z5.m */
/* JADX INFO: loaded from: classes.dex */
public final class C13010m extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C13012o f48101H;

    /* JADX INFO: renamed from: L */
    public int f48102L;

    /* JADX INFO: renamed from: e */
    public String f48103e;

    /* JADX INFO: renamed from: f */
    public Function1 f48104f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f48105s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13010m(C13012o c13012o, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f48101H = c13012o;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f48105s = obj;
        this.f48102L |= Integer.MIN_VALUE;
        return this.f48101H.mo2098a(null, null, this);
    }
}
