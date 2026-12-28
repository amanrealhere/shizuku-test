package p535wy;

import java.util.concurrent.ThreadFactory;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: wy.a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ThreadFactoryC11570a implements ThreadFactory {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f44688a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f44689b;

    public /* synthetic */ ThreadFactoryC11570a(String str, boolean z9) {
        this.f44688a = str;
        this.f44689b = z9;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        String name = this.f44688a;
        AbstractC6405j.m14278f(name, "$name");
        Thread thread = new Thread(runnable, name);
        thread.setDaemon(this.f44689b);
        return thread;
    }
}
