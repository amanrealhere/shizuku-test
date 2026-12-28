package p578y9;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;

/* JADX INFO: renamed from: y9.ec */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12380ec {
    /* JADX INFO: renamed from: a */
    public static final byte[] m21898a(SecretKeySpec secret, byte[] label, byte[] bArr, int i11) throws NoSuchAlgorithmException, InvalidKeyException {
        AbstractC6405j.m14278f(secret, "secret");
        AbstractC6405j.m14278f(label, "label");
        byte[] bArrM15673G = AbstractC7329l.m15673G(label, bArr);
        Mac mac = Mac.getInstance(secret.getAlgorithm());
        AbstractC6405j.m14277e(mac, "getInstance(secret.algorithm)");
        if (i11 < 12) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        byte[] bArrM15673G2 = new byte[0];
        byte[] bArrDoFinal = bArrM15673G;
        while (bArrM15673G2.length < i11) {
            mac.reset();
            mac.init(secret);
            mac.update(bArrDoFinal);
            bArrDoFinal = mac.doFinal();
            AbstractC6405j.m14277e(bArrDoFinal, "mac.doFinal()");
            mac.reset();
            mac.init(secret);
            mac.update(bArrDoFinal);
            mac.update(bArrM15673G);
            byte[] bArrDoFinal2 = mac.doFinal();
            AbstractC6405j.m14277e(bArrDoFinal2, "mac.doFinal()");
            bArrM15673G2 = AbstractC7329l.m15673G(bArrM15673G2, bArrDoFinal2);
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArrM15673G2, i11);
        AbstractC6405j.m14277e(bArrCopyOf, "copyOf(this, newSize)");
        return bArrCopyOf;
    }
}
