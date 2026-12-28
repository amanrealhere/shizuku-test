package p595ys;

import com.samsung.android.security.keystore.AttestationUtils;

/* JADX INFO: renamed from: ys.b */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC12877b {
    NONE((byte) 0, "", ""),
    MD5((byte) 1, "MD5", "HmacMD5"),
    SHA1((byte) 2, "SHA-1", "HmacSHA1"),
    SHA224((byte) 3, "SHA-224", "HmacSHA224"),
    SHA256((byte) 4, AttestationUtils.PUBKEY_DIGEST_ALGORITHM, "HmacSHA256"),
    SHA384((byte) 5, "SHA-384", "HmacSHA384"),
    SHA512((byte) 6, "SHA-512", "HmacSHA512"),
    INTRINSIC((byte) 8, "INTRINSIC", "Intrinsic");

    public static final C12876a Companion = new C12876a();
    private final byte code;
    private final String macName;
    private final String openSSLName;

    EnumC12877b(byte b9, String str, String str2) {
        this.code = b9;
        this.openSSLName = str;
        this.macName = str2;
    }

    /* JADX INFO: renamed from: a */
    public final byte m22368a() {
        return this.code;
    }

    /* JADX INFO: renamed from: b */
    public final String m22369b() {
        return this.macName;
    }

    /* JADX INFO: renamed from: c */
    public final String m22370c() {
        return this.openSSLName;
    }
}
