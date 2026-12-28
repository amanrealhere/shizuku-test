package us;

import java.nio.channels.Selector;
import su.AbstractC9529c;

/* JADX INFO: renamed from: us.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C10403c extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C10404d f41648H;

    /* JADX INFO: renamed from: L */
    public int f41649L;

    /* JADX INFO: renamed from: e */
    public C10404d f41650e;

    /* JADX INFO: renamed from: f */
    public Selector f41651f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f41652s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10403c(C10404d c10404d, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f41648H = c10404d;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f41652s = obj;
        this.f41649L |= Integer.MIN_VALUE;
        return this.f41648H.m19653F(null, this);
    }
}
