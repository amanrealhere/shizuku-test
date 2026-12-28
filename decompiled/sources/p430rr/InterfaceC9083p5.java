package p430rr;

/* JADX INFO: renamed from: rr.p5 */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC9083p5 {

    /* JADX INFO: renamed from: K0 */
    public static final InterfaceC9083p5 f37663K0;

    static {
        C9035j c9035j;
        try {
            Class.forName("java.time.Instant");
            c9035j = new C9035j(13);
        } catch (ClassNotFoundException unused) {
            c9035j = new C9035j(5);
        }
        f37663K0 = c9035j;
    }

    /* JADX INFO: renamed from: c */
    long mo18358c();
}
