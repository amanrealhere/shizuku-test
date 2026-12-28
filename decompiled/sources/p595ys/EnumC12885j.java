package p595ys;

/* JADX INFO: renamed from: ys.j */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC12885j {
    ANON((byte) 0),
    RSA((byte) 1),
    DSA((byte) 2),
    ECDSA((byte) 3),
    ED25519((byte) 7),
    ED448((byte) 8);

    public static final C12884i Companion = new C12884i();
    private final byte code;

    EnumC12885j(byte b9) {
        this.code = b9;
    }

    /* JADX INFO: renamed from: a */
    public final byte m22374a() {
        return this.code;
    }
}
