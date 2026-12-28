package p213i7;

import java.util.Set;
import kotlin.jvm.internal.AbstractC6405j;
import p008a7.C0131g;
import p008a7.C0143m;
import p008a7.C0156s0;
import p606z6.C13066y;

/* JADX INFO: renamed from: i7.j */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC5656j implements Runnable {

    /* JADX INFO: renamed from: a */
    public final C0131g f25758a;

    /* JADX INFO: renamed from: b */
    public final C0143m f25759b;

    /* JADX INFO: renamed from: c */
    public final boolean f25760c;

    /* JADX INFO: renamed from: d */
    public final int f25761d;

    public RunnableC5656j(C0131g processor, C0143m token, boolean z9, int i11) {
        AbstractC6405j.m14278f(processor, "processor");
        AbstractC6405j.m14278f(token, "token");
        this.f25758a = processor;
        this.f25759b = token;
        this.f25760c = z9;
        this.f25761d = i11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zM352d;
        C0156s0 c0156s0M354b;
        if (this.f25760c) {
            C0131g c0131g = this.f25758a;
            C0143m c0143m = this.f25759b;
            int i11 = this.f25761d;
            c0131g.getClass();
            String str = c0143m.f401a.f24739a;
            synchronized (c0131g.f363k) {
                c0156s0M354b = c0131g.m354b(str);
            }
            zM352d = C0131g.m352d(str, c0156s0M354b, i11);
        } else {
            C0131g c0131g2 = this.f25758a;
            C0143m c0143m2 = this.f25759b;
            int i12 = this.f25761d;
            c0131g2.getClass();
            String str2 = c0143m2.f401a.f24739a;
            synchronized (c0131g2.f363k) {
                try {
                    if (c0131g2.f358f.get(str2) != null) {
                        C13066y.m22547e().m22549a(C0131g.f352l, "Ignored stopWork. WorkerWrapper " + str2 + " is in foreground");
                    } else {
                        Set set = (Set) c0131g2.f360h.get(str2);
                        if (set != null && set.contains(c0143m2)) {
                            zM352d = C0131g.m352d(str2, c0131g2.m354b(str2), i12);
                        }
                    }
                    zM352d = false;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        C13066y.m22547e().m22549a(C13066y.m22548g("StopWorkRunnable"), "StopWorkRunnable for " + this.f25759b.f401a.f24739a + "; Processor.stopWork = " + zM352d);
    }
}
