package us;

import java.nio.channels.Selector;
import su.AbstractC9529c;

/* JADX INFO: renamed from: us.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C10401a extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public /* synthetic */ Object f41637H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ C10404d f41638L;

    /* JADX INFO: renamed from: M */
    public int f41639M;

    /* JADX INFO: renamed from: e */
    public C10404d f41640e;

    /* JADX INFO: renamed from: f */
    public C10411k f41641f;

    /* JADX INFO: renamed from: s */
    public Selector f41642s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10401a(C10404d c10404d, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f41638L = c10404d;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f41637H = obj;
        this.f41639M |= Integer.MIN_VALUE;
        return C10404d.m19648a(this.f41638L, null, null, this);
    }
}
