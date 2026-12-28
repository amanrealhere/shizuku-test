package p325nq;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.Base64;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import p257k3.AbstractC6317a;
import p554xk.C12033a;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: nq.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C7637a {

    /* JADX INFO: renamed from: a */
    public static final SecureRandom f32049a = new SecureRandom();

    /* JADX INFO: renamed from: a */
    public static String m16162a(String str, String str2) {
        String ts = String.valueOf(System.currentTimeMillis() / ((long) 1000));
        byte[] bArr = new byte[16];
        f32049a.nextBytes(bArr);
        String nonce = AbstractC7329l.m15670D(bArr, "", new C12033a(2), 30);
        AbstractC6405j.m14278f(ts, "ts");
        AbstractC6405j.m14278f(nonce, "nonce");
        String strConcat = ts.concat(nonce);
        Charset charset = StandardCharsets.UTF_8;
        byte[] bArrM17564y = AbstractC8471a.m17564y(charset, "UTF_8", strConcat, charset, "getBytes(...)");
        if (str2.length() % 2 != 0) {
            throw new IllegalStateException("Must have an even length");
        }
        int length = str2.length() / 2;
        byte[] bArr2 = new byte[length];
        int i11 = 0;
        while (i11 < length) {
            int i12 = i11 + 1;
            bArr2[i11] = (byte) Integer.parseInt(str2, i11 * 2, i12 * 2, 16);
            i11 = i12;
        }
        Mac mac = Mac.getInstance("HmacSHA256");
        mac.init(new SecretKeySpec(bArr2, "HmacSHA256"));
        byte[] bArrDoFinal = mac.doFinal(bArrM17564y);
        AbstractC6405j.m14277e(bArrDoFinal, "doFinal(...)");
        return AbstractC6317a.m14170n(AbstractC8471a.m17555p("kid=", str, ",alg=hmac-sha256,ts=", ts, ",nonce="), nonce, ",sig=", Base64.getUrlEncoder().withoutPadding().encodeToString(bArrDoFinal));
    }
}
