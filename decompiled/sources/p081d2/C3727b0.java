package p081d2;

import p106dy.C4056e;
import p600z.C12950q;
import su.AbstractC9529c;

/* JADX INFO: renamed from: d2.b0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3727b0 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public /* synthetic */ Object f19916H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ C3739e0 f19917L;

    /* JADX INFO: renamed from: M */
    public int f19918M;

    /* JADX INFO: renamed from: e */
    public C3739e0 f19919e;

    /* JADX INFO: renamed from: f */
    public C12950q f19920f;

    /* JADX INFO: renamed from: s */
    public C4056e f19921s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3727b0(C3739e0 c3739e0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f19917L = c3739e0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f19916H = obj;
        this.f19918M |= Integer.MIN_VALUE;
        return this.f19917L.m11058c(this);
    }
}
