package p574y4;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import p021ay.AbstractC0878d0;

/* JADX INFO: renamed from: y4.a */
/* JADX INFO: loaded from: classes.dex */
public final class C12266a implements AutoCloseable, CoroutineScope {

    /* JADX INFO: renamed from: a */
    public final CoroutineContext f46487a;

    public C12266a(CoroutineContext coroutineContext) {
        AbstractC6405j.m14278f(coroutineContext, "coroutineContext");
        this.f46487a = coroutineContext;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        AbstractC0878d0.m2367i(this.f46487a, null);
    }

    @Override // kotlinx.coroutines.CoroutineScope
    /* JADX INFO: renamed from: d */
    public final CoroutineContext mo1514d() {
        return this.f46487a;
    }
}
