package io.ktor.utils.p222io;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: renamed from: io.ktor.utils.io.m0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C5797m0 implements CoroutineScope {

    /* JADX INFO: renamed from: a */
    public final C5743c0 f26214a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ CoroutineScope f26215b;

    public C5797m0(CoroutineScope delegate, C5743c0 c5743c0) {
        AbstractC6405j.m14278f(delegate, "delegate");
        this.f26214a = c5743c0;
        this.f26215b = delegate;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    /* JADX INFO: renamed from: d */
    public final CoroutineContext mo1514d() {
        return this.f26215b.mo1514d();
    }
}
