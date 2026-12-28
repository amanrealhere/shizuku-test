package p513vy;

/* JADX INFO: renamed from: vy.c0 */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC10856c0 {
    HTTP_1_0("http/1.0"),
    HTTP_1_1("http/1.1"),
    SPDY_3("spdy/3.1"),
    HTTP_2("h2"),
    H2_PRIOR_KNOWLEDGE("h2_prior_knowledge"),
    QUIC("quic");

    public static final C10854b0 Companion = new C10854b0();
    private final String protocol;

    EnumC10856c0(String str) {
        this.protocol = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.protocol;
    }
}
