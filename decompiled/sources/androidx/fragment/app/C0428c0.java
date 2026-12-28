package androidx.fragment.app;

import java.util.concurrent.atomic.AtomicReference;
import p039c.C1248j;
import p133f.InterfaceC4445b;
import p162g.AbstractC4939b;

/* JADX INFO: renamed from: androidx.fragment.app.c0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0428c0 extends AbstractC0440f0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C0424b0 f1821a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AtomicReference f1822b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC4939b f1823c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC4445b f1824d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Fragment f1825e;

    public C0428c0(Fragment fragment, C0424b0 c0424b0, AtomicReference atomicReference, AbstractC4939b abstractC4939b, InterfaceC4445b interfaceC4445b) {
        this.f1825e = fragment;
        this.f1821a = c0424b0;
        this.f1822b = atomicReference;
        this.f1823c = abstractC4939b;
        this.f1824d = interfaceC4445b;
    }

    @Override // androidx.fragment.app.AbstractC0440f0
    /* JADX INFO: renamed from: a */
    public final void mo1266a() {
        Fragment fragment = this.f1825e;
        this.f1822b.set(((C1248j) this.f1821a.apply(null)).m2973c(fragment.generateActivityResultKey(), fragment, this.f1823c, this.f1824d));
    }
}
