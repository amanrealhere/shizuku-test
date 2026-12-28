package p513vy;

/* JADX INFO: renamed from: vy.k0 */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC10872k0 {
    TLS_1_3("TLSv1.3"),
    TLS_1_2("TLSv1.2"),
    TLS_1_1("TLSv1.1"),
    TLS_1_0("TLSv1"),
    SSL_3_0("SSLv3");

    public static final C10870j0 Companion = new C10870j0();
    private final String javaName;

    EnumC10872k0(String str) {
        this.javaName = str;
    }

    /* JADX INFO: renamed from: a */
    public final String m20254a() {
        return this.javaName;
    }
}
