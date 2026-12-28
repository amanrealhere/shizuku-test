package p199hs;

import su.AbstractC9529c;

/* JADX INFO: renamed from: hs.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5456a extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f25161H;

    /* JADX INFO: renamed from: e */
    public C5459d f25162e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f25163f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C5459d f25164s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5456a(C5459d c5459d, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f25164s = c5459d;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f25163f = obj;
        this.f25161H |= Integer.MIN_VALUE;
        return this.f25164s.m13005b(this);
    }
}
