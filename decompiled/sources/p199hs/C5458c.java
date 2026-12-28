package p199hs;

import su.AbstractC9529c;

/* JADX INFO: renamed from: hs.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C5458c extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C5459d f25170H;

    /* JADX INFO: renamed from: L */
    public int f25171L;

    /* JADX INFO: renamed from: e */
    public C5459d f25172e;

    /* JADX INFO: renamed from: f */
    public String f25173f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f25174s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5458c(C5459d c5459d, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f25170H = c5459d;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f25174s = obj;
        this.f25171L |= Integer.MIN_VALUE;
        return this.f25170H.m13007d(null, this);
    }
}
