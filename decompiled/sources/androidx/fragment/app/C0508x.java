package androidx.fragment.app;

import java.util.concurrent.atomic.AtomicReference;
import p133f.AbstractC4446c;

/* JADX INFO: renamed from: androidx.fragment.app.x */
/* JADX INFO: loaded from: classes.dex */
public final class C0508x extends AbstractC4446c {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AtomicReference f2090a;

    public C0508x(AtomicReference atomicReference) {
        this.f2090a = atomicReference;
    }

    @Override // p133f.AbstractC4446c
    /* JADX INFO: renamed from: a */
    public final void mo1469a(Object obj) {
        AbstractC4446c abstractC4446c = (AbstractC4446c) this.f2090a.get();
        if (abstractC4446c == null) {
            throw new IllegalStateException("Operation cannot be started before fragment is in created state");
        }
        abstractC4446c.mo1469a(obj);
    }
}
