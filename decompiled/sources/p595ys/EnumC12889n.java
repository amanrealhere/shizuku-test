package p595ys;

/* JADX INFO: renamed from: ys.n */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC12889n {
    SERVER_NAME(0),
    MAX_FRAGMENT_LENGTH(1),
    CLIENT_CERTIFICATE_URL(2),
    TRUSTED_CA_KEYS(3),
    TRUNCATED_HMAC(4),
    STATUS_REQUEST(5),
    ELLIPTIC_CURVES(10),
    EC_POINT_FORMAT(11),
    SIGNATURE_ALGORITHMS(13);

    public static final C12888m Companion = new C12888m();
    private final short code;

    EnumC12889n(short s5) {
        this.code = s5;
    }

    /* JADX INFO: renamed from: a */
    public final short m22376a() {
        return this.code;
    }
}
