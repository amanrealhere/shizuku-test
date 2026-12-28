package p279l6;

import java.util.ArrayList;
import p600z.C12935e;

/* JADX INFO: renamed from: l6.w */
/* JADX INFO: loaded from: classes.dex */
public final class C6653w extends AbstractC6652v {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C12935e f29030a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ViewTreeObserverOnPreDrawListenerC6654x f29031b;

    public C6653w(ViewTreeObserverOnPreDrawListenerC6654x viewTreeObserverOnPreDrawListenerC6654x, C12935e c12935e) {
        this.f29031b = viewTreeObserverOnPreDrawListenerC6654x;
        this.f29030a = c12935e;
    }

    @Override // p279l6.AbstractC6652v, p279l6.InterfaceC6649s
    /* JADX INFO: renamed from: b */
    public final void mo5667b(AbstractC6651u abstractC6651u) {
        ((ArrayList) this.f29030a.get(this.f29031b.f29033b)).remove(abstractC6651u);
        abstractC6651u.mo14687J(this);
    }
}
