package androidx.lifecycle;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import p021ay.AbstractC0878d0;

/* JADX INFO: renamed from: androidx.lifecycle.s */
/* JADX INFO: loaded from: classes.dex */
public final class C0561s implements InterfaceC0567v, CoroutineScope {

    /* JADX INFO: renamed from: a */
    public final AbstractC0557q f2197a;

    /* JADX INFO: renamed from: b */
    public final CoroutineContext f2198b;

    public C0561s(AbstractC0557q abstractC0557q, CoroutineContext coroutineContext) {
        AbstractC6405j.m14278f(coroutineContext, "coroutineContext");
        this.f2197a = abstractC0557q;
        this.f2198b = coroutineContext;
        if (((C0573y) abstractC0557q).f2218d == EnumC0555p.DESTROYED) {
            AbstractC0878d0.m2367i(coroutineContext, null);
        }
    }

    @Override // kotlinx.coroutines.CoroutineScope
    /* JADX INFO: renamed from: d */
    public final CoroutineContext mo1514d() {
        return this.f2198b;
    }

    @Override // androidx.lifecycle.InterfaceC0567v
    /* JADX INFO: renamed from: e */
    public final void mo1258e(LifecycleOwner lifecycleOwner, EnumC0553o enumC0553o) {
        AbstractC0557q abstractC0557q = this.f2197a;
        if (((C0573y) abstractC0557q).f2218d.compareTo(EnumC0555p.DESTROYED) <= 0) {
            abstractC0557q.mo1513b(this);
            AbstractC0878d0.m2367i(this.f2198b, null);
        }
    }
}
