package p447sq;

import com.samsung.android.security.keystore.AttestationUtils;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: sq.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C9481a {

    /* JADX INFO: renamed from: a */
    public static final C9481a f38938a = new C9481a();

    /* JADX INFO: renamed from: a */
    public final byte[] m18620a(byte[] left, byte[] right) throws NoSuchAlgorithmException {
        AbstractC6405j.m14278f(left, "left");
        AbstractC6405j.m14278f(right, "right");
        MessageDigest messageDigest = MessageDigest.getInstance(AttestationUtils.PUBKEY_DIGEST_ALGORITHM);
        messageDigest.update((byte) 1);
        messageDigest.update(left);
        messageDigest.update(right);
        byte[] bArrDigest = messageDigest.digest();
        AbstractC6405j.m14277e(bArrDigest, "digest(...)");
        return bArrDigest;
    }
}
