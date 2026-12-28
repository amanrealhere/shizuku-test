package p279l6;

import android.view.ViewGroup;

/* JADX INFO: renamed from: l6.d */
/* JADX INFO: loaded from: classes.dex */
public final class C6626d extends AbstractC6652v {

    /* JADX INFO: renamed from: a */
    public boolean f28932a = false;

    /* JADX INFO: renamed from: b */
    public final ViewGroup f28933b;

    public C6626d(ViewGroup viewGroup) {
        this.f28933b = viewGroup;
    }

    @Override // p279l6.AbstractC6652v, p279l6.InterfaceC6649s
    /* JADX INFO: renamed from: b */
    public final void mo5667b(AbstractC6651u abstractC6651u) {
        if (!this.f28932a) {
            AbstractC6629e0.m14709b(this.f28933b, false);
        }
        abstractC6651u.mo14687J(this);
    }

    @Override // p279l6.AbstractC6652v, p279l6.InterfaceC6649s
    /* JADX INFO: renamed from: c */
    public final void mo5668c(AbstractC6651u abstractC6651u) {
        AbstractC6629e0.m14709b(this.f28933b, true);
    }

    @Override // p279l6.AbstractC6652v, p279l6.InterfaceC6649s
    /* JADX INFO: renamed from: f */
    public final void mo5669f(AbstractC6651u abstractC6651u) {
        AbstractC6629e0.m14709b(this.f28933b, false);
    }

    @Override // p279l6.AbstractC6652v, p279l6.InterfaceC6649s
    /* JADX INFO: renamed from: g */
    public final void mo5670g(AbstractC6651u abstractC6651u) {
        AbstractC6629e0.m14709b(this.f28933b, false);
        this.f28932a = true;
    }
}
