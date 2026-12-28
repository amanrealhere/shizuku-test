package p182h2;

import su.AbstractC9529c;

/* JADX INFO: renamed from: h2.f */
/* JADX INFO: loaded from: classes.dex */
public final class C5279f extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f24505H;

    /* JADX INFO: renamed from: e */
    public C5280g f24506e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f24507f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C5280g f24508s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5279f(C5280g c5280g, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f24508s = c5280g;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f24507f = obj;
        this.f24505H |= Integer.MIN_VALUE;
        return this.f24508s.m12755a(0.0f, this);
    }
}
