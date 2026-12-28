package p578y9;

import c10.C1379q0;
import com.samsung.android.ocr.AbstractC2834b;
import java.math.BigInteger;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.RSAPublicKeySpec;
import java.security.spec.X509EncodedKeySpec;
import kotlin.jvm.internal.AbstractC6405j;
import l00.C6479c0;
import mu.AbstractC7329l;
import p099dq.AbstractC4012c;
import p376pp.C8243b;
import p376pp.C8245d;
import p566xx.AbstractC12151a;
import q00.C8483m;

/* JADX INFO: renamed from: y9.ed */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12381ed {
    /* JADX INFO: renamed from: a */
    public static PublicKey m21899a(byte[] encodedPublicKey) {
        AbstractC6405j.m14278f(encodedPublicKey, "encodedPublicKey");
        try {
            KeyFactory keyFactory = KeyFactory.getInstance("RSA");
            AbstractC6405j.m14277e(keyFactory, "getInstance(...)");
            PublicKey publicKeyGeneratePublic = keyFactory.generatePublic(new X509EncodedKeySpec(encodedPublicKey));
            AbstractC6405j.m14277e(publicKeyGeneratePublic, "generatePublic(...)");
            return publicKeyGeneratePublic;
        } catch (Exception e2) {
            AbstractC4012c.m11452d("KeyUtil", "Error during parsing public key. " + e2.getMessage(), e2);
            throw new C8243b(AbstractC2834b.m8492i("Error during parsing public key: ", e2.getMessage()), 0, e2, 2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static RSAPublicKey m21900b(RSAPublicKey publicKey, byte[] bArr) throws InvalidKeySpecException {
        AbstractC6405j.m14278f(publicKey, "publicKey");
        int iBitLength = (publicKey.getModulus().bitLength() + 6) / 8;
        byte[] bytes = "key".getBytes(AbstractC12151a.f46090a);
        AbstractC6405j.m14277e(bytes, "getBytes(...)");
        byte[][] bArr2 = {bytes, bArr, new byte[]{0}};
        int length = 0;
        for (int i11 = 0; i11 < 3; i11++) {
            length += bArr2[i11].length;
        }
        byte[] bArr3 = new byte[length];
        int length2 = 0;
        for (int i12 = 0; i12 < 3; i12++) {
            byte[] bArr4 = bArr2[i12];
            System.arraycopy(bArr4, 0, bArr3, length2, bArr4.length);
            length2 += bArr4.length;
        }
        BigInteger modulus = publicKey.getModulus();
        AbstractC6405j.m14277e(modulus, "getModulus(...)");
        byte[] bArrM21840a = AbstractC12309ad.m21840a(iBitLength, modulus);
        int i13 = iBitLength / 2;
        int i14 = i13 + 16;
        C8483m c8483m = new C8483m(new C6479c0());
        c8483m.mo535f(new C1379q0(bArr3, false, bArrM21840a, bArr));
        byte[] bArr5 = new byte[i14];
        c8483m.mo537h(i14, bArr5);
        bArr5[0] = (byte) (bArr5[0] & 63);
        int i15 = i13 - 1;
        bArr5[i15] = (byte) (bArr5[i15] | 1);
        if (i13 > i14 || i13 <= 0) {
            throw new C8245d("Invalid slice range", 800200, 0);
        }
        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new RSAPublicKeySpec(publicKey.getModulus(), new BigInteger(1, AbstractC7329l.m15697n(0, i13, bArr5))));
        AbstractC6405j.m14276d(publicKeyGeneratePublic, "null cannot be cast to non-null type java.security.interfaces.RSAPublicKey");
        return (RSAPublicKey) publicKeyGeneratePublic;
    }

    /* JADX INFO: renamed from: c */
    public static RSAPublicKey m21901c(RSAPublicKey publicKey, byte[] bArr) {
        AbstractC6405j.m14278f(publicKey, "publicKey");
        try {
            return m21900b(publicKey, bArr);
        } catch (Exception e2) {
            AbstractC4012c.m11452d("KeyUtil", "Error during deriving public key. " + e2.getMessage(), e2);
            throw new C8243b(AbstractC2834b.m8492i("Error during deriving public key: ", e2.getMessage()), 0, e2, 2);
        }
    }
}
