package as;

import ht.C5470a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: as.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C0769a extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C0770b f3731H;

    /* JADX INFO: renamed from: L */
    public int f3732L;

    /* JADX INFO: renamed from: e */
    public C0770b f3733e;

    /* JADX INFO: renamed from: f */
    public C5470a f3734f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f3735s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0769a(C0770b c0770b, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f3731H = c0770b;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f3735s = obj;
        this.f3732L |= Integer.MIN_VALUE;
        return this.f3731H.m2295a(null, this);
    }
}
