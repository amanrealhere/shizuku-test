package p605z5;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.C6415t;
import su.AbstractC9529c;

/* JADX INFO: renamed from: z5.s */
/* JADX INFO: loaded from: classes.dex */
public final class C13016s extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public /* synthetic */ Object f48122H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ C13017t f48123L;

    /* JADX INFO: renamed from: M */
    public int f48124M;

    /* JADX INFO: renamed from: e */
    public long f48125e;

    /* JADX INFO: renamed from: f */
    public Function0 f48126f;

    /* JADX INFO: renamed from: s */
    public C6415t f48127s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13016s(C13017t c13017t, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f48123L = c13017t;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f48122H = obj;
        this.f48124M |= Integer.MIN_VALUE;
        return this.f48123L.m22526b(0L, null, this);
    }
}
