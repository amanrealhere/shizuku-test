package p233j4;

import my.C7414b;
import su.AbstractC9529c;

/* JADX INFO: renamed from: j4.r */
/* JADX INFO: loaded from: classes.dex */
public final class C6079r extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f27111H;

    /* JADX INFO: renamed from: e */
    public C7414b f27112e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f27113f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C6093y f27114s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6079r(C6093y c6093y, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f27114s = c6093y;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f27113f = obj;
        this.f27111H |= Integer.MIN_VALUE;
        return C6093y.m13867d(this.f27114s, this);
    }
}
