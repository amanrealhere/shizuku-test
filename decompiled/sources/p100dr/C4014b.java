package p100dr;

import su.AbstractC9529c;

/* JADX INFO: renamed from: dr.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C4014b extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f20800e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C4016d f20801f;

    /* JADX INFO: renamed from: s */
    public int f20802s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4014b(C4016d c4016d, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f20801f = c4016d;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f20800e = obj;
        this.f20802s |= Integer.MIN_VALUE;
        return this.f20801f.m11458b(this);
    }
}
