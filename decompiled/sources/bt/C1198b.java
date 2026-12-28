package bt;

import su.AbstractC9529c;

/* JADX INFO: renamed from: bt.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C1198b extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f5089e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C1202f f5090f;

    /* JADX INFO: renamed from: s */
    public int f5091s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1198b(C1202f c1202f, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f5090f = c1202f;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f5089e = obj;
        this.f5091s |= Integer.MIN_VALUE;
        return this.f5090f.m2905b(null, null, null, this);
    }
}
