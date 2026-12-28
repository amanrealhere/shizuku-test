package kotlinx.coroutines;

import java.io.Closeable;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.AbstractC6405j;
import p021ay.C0937x;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ExecutorCoroutineDispatcher extends AbstractC6422a implements Closeable, AutoCloseable {
    static {
        C0937x baseKey = AbstractC6422a.f28160b;
        AbstractC6405j.m14278f(baseKey, "baseKey");
    }

    /* JADX INFO: renamed from: i0 */
    public abstract Executor mo2479i0();
}
