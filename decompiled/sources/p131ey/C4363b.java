package p131ey;

import p106dy.InterfaceC4077z;
import su.AbstractC9529c;

/* JADX INFO: renamed from: ey.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C4363b extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f21745H;

    /* JADX INFO: renamed from: e */
    public InterfaceC4077z f21746e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f21747f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C4366c f21748s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4363b(C4366c c4366c, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f21748s = c4366c;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f21747f = obj;
        this.f21745H |= Integer.MIN_VALUE;
        return this.f21748s.mo11813h(null, this);
    }
}
