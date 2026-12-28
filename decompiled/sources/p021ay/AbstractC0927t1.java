package p021ay;

/* JADX INFO: renamed from: ay.t1 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0927t1 {

    /* JADX INFO: renamed from: a */
    public static final ThreadLocal f3983a = new ThreadLocal();

    /* JADX INFO: renamed from: a */
    public static AbstractC0926t0 m2477a() {
        ThreadLocal threadLocal = f3983a;
        AbstractC0926t0 abstractC0926t0 = (AbstractC0926t0) threadLocal.get();
        if (abstractC0926t0 != null) {
            return abstractC0926t0;
        }
        C0889h c0889h = new C0889h(Thread.currentThread());
        threadLocal.set(c0889h);
        return c0889h;
    }
}
