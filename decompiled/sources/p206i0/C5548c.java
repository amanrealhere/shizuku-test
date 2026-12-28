package p206i0;

import p405qu.C8704h;
import su.AbstractC9529c;

/* JADX INFO: renamed from: i0.c */
/* JADX INFO: loaded from: classes.dex */
public final class C5548c extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f25434H;

    /* JADX INFO: renamed from: e */
    public C8704h f25435e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f25436f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C5550d f25437s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5548c(C5550d c5550d, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f25437s = c5550d;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f25436f = obj;
        this.f25434H |= Integer.MIN_VALUE;
        return this.f25437s.m13091f(this);
    }
}
