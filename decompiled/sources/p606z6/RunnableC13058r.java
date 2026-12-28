package p606z6;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;
import p602z2.C12972h;

/* JADX INFO: renamed from: z6.r */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC13058r implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f48219a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AtomicBoolean f48220b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C12972h f48221c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Function0 f48222d;

    public /* synthetic */ RunnableC13058r(AtomicBoolean atomicBoolean, C12972h c12972h, Function0 function0, int i11) {
        this.f48219a = i11;
        this.f48220b = atomicBoolean;
        this.f48221c = c12972h;
        this.f48222d = function0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f48219a) {
            case 0:
                C12972h c12972h = this.f48221c;
                Function0 function0 = this.f48222d;
                if (!this.f48220b.get()) {
                    try {
                        c12972h.m22514a(function0.invoke());
                    } catch (Throwable th2) {
                        c12972h.m22515b(th2);
                        return;
                    }
                    break;
                }
                break;
            default:
                C12972h c12972h2 = this.f48221c;
                Function0 function1 = this.f48222d;
                if (!this.f48220b.get()) {
                    try {
                        c12972h2.m22514a(function1.invoke());
                    } catch (Throwable th3) {
                        c12972h2.m22515b(th3);
                    }
                    break;
                }
                break;
        }
    }
}
