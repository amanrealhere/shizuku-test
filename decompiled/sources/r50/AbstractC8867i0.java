package r50;

import p005a4.ExecutorC0103o;

/* JADX INFO: renamed from: r50.i0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8867i0 {

    /* JADX INFO: renamed from: a */
    public static final ExecutorC0103o f36958a;

    /* JADX INFO: renamed from: b */
    public static final C8850a f36959b;

    /* JADX INFO: renamed from: c */
    public static final C8850a f36960c;

    static {
        String property = System.getProperty("java.vm.name");
        property.getClass();
        if (property.equals("RoboVM")) {
            f36958a = null;
            f36959b = new C8850a(7);
            f36960c = new C8850a(6);
        } else if (property.equals("Dalvik")) {
            f36958a = new ExecutorC0103o(3);
            f36959b = new C8869j0(0);
            f36960c = new C8854c(6);
        } else {
            f36958a = null;
            f36959b = new C8869j0(1);
            f36960c = new C8854c(6);
        }
    }
}
