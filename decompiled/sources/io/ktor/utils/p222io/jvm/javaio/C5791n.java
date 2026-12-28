package io.ktor.utils.p222io.jvm.javaio;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.AbstractC6422a;

/* JADX INFO: renamed from: io.ktor.utils.io.jvm.javaio.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C5791n extends AbstractC6422a {

    /* JADX INFO: renamed from: c */
    public static final C5791n f26193c = new C5791n();

    @Override // kotlinx.coroutines.AbstractC6422a
    /* JADX INFO: renamed from: D */
    public final void mo2478D(CoroutineContext context, Runnable block) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(block, "block");
        block.run();
    }

    @Override // kotlinx.coroutines.AbstractC6422a
    /* JADX INFO: renamed from: g0 */
    public final boolean mo10800g0(CoroutineContext context) {
        AbstractC6405j.m14278f(context, "context");
        return true;
    }
}
