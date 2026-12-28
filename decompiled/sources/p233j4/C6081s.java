package p233j4;

import su.AbstractC9529c;

/* JADX INFO: renamed from: j4.s */
/* JADX INFO: loaded from: classes.dex */
public final class C6081s extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f27118H;

    /* JADX INFO: renamed from: e */
    public int f27119e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f27120f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C6093y f27121s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6081s(C6093y c6093y, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f27121s = c6093y;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f27120f = obj;
        this.f27118H |= Integer.MIN_VALUE;
        return C6093y.m13868e(this.f27121s, this);
    }
}
