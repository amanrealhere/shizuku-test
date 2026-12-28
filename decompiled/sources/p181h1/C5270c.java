package p181h1;

import p106dy.C4056e;
import su.AbstractC9529c;

/* JADX INFO: renamed from: h1.c */
/* JADX INFO: loaded from: classes.dex */
public final class C5270c extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ ViewOnAttachStateChangeListenerC5271d f24445H;

    /* JADX INFO: renamed from: L */
    public int f24446L;

    /* JADX INFO: renamed from: e */
    public ViewOnAttachStateChangeListenerC5271d f24447e;

    /* JADX INFO: renamed from: f */
    public C4056e f24448f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f24449s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5270c(ViewOnAttachStateChangeListenerC5271d viewOnAttachStateChangeListenerC5271d, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f24445H = viewOnAttachStateChangeListenerC5271d;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f24449s = obj;
        this.f24446L |= Integer.MIN_VALUE;
        return this.f24445H.m12737a(this);
    }
}
