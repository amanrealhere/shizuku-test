package p199hs;

import su.AbstractC9529c;

/* JADX INFO: renamed from: hs.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5457b extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C5459d f25165H;

    /* JADX INFO: renamed from: L */
    public int f25166L;

    /* JADX INFO: renamed from: e */
    public C5459d f25167e;

    /* JADX INFO: renamed from: f */
    public String f25168f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f25169s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5457b(C5459d c5459d, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f25165H = c5459d;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f25169s = obj;
        this.f25166L |= Integer.MIN_VALUE;
        return this.f25165H.m13006c(null, this);
    }
}
