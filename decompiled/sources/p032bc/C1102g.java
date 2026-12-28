package p032bc;

import com.samsung.android.security.keystore.AttestationUtils;
import java.io.Serializable;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import p474u9.AbstractC10209o;
import p474u9.AbstractC10219p;

/* JADX INFO: renamed from: bc.g */
/* JADX INFO: loaded from: classes.dex */
public final class C1102g extends AbstractC10209o implements Serializable {

    /* JADX INFO: renamed from: a */
    public final MessageDigest f4920a;

    /* JADX INFO: renamed from: b */
    public final int f4921b;

    /* JADX INFO: renamed from: c */
    public final boolean f4922c;

    /* JADX INFO: renamed from: d */
    public final String f4923d;

    public C1102g() {
        boolean z9;
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(AttestationUtils.PUBKEY_DIGEST_ALGORITHM);
            this.f4920a = messageDigest;
            this.f4921b = messageDigest.getDigestLength();
            this.f4923d = "Hashing.sha256()";
            try {
                messageDigest.clone();
                z9 = true;
            } catch (CloneNotSupportedException unused) {
                z9 = false;
            }
            this.f4922c = z9;
        } catch (NoSuchAlgorithmException e2) {
            throw new AssertionError(e2);
        }
    }

    @Override // p474u9.AbstractC10209o
    /* JADX INFO: renamed from: a */
    public final AbstractC10219p mo2764a() {
        boolean z9 = this.f4922c;
        int i11 = this.f4921b;
        MessageDigest messageDigest = this.f4920a;
        if (z9) {
            try {
                return new C1101f((MessageDigest) messageDigest.clone(), i11);
            } catch (CloneNotSupportedException unused) {
            }
        }
        try {
            return new C1101f(MessageDigest.getInstance(messageDigest.getAlgorithm()), i11);
        } catch (NoSuchAlgorithmException e2) {
            throw new AssertionError(e2);
        }
    }

    public final String toString() {
        return this.f4923d;
    }
}
