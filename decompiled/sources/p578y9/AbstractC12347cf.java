package p578y9;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.jvm.internal.AbstractC6405j;
import p606z6.ThreadFactoryC13028c;

/* JADX INFO: renamed from: y9.cf */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12347cf {
    /* JADX INFO: renamed from: a */
    public static final ExecutorService m21881a(boolean z9) {
        ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)), new ThreadFactoryC13028c(z9));
        AbstractC6405j.m14277e(executorServiceNewFixedThreadPool, "newFixedThreadPool(...)");
        return executorServiceNewFixedThreadPool;
    }
}
