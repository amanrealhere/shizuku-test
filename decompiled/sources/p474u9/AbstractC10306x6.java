package p474u9;

import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.security.keystore.AttestationUtils;
import java.security.MessageDigest;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import p004a3.AbstractC0073a;
import p554xk.C12033a;
import p566xx.AbstractC12151a;

/* JADX INFO: renamed from: u9.x6 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10306x6 {
    /* JADX INFO: renamed from: a */
    public static String m19560a(byte[] bytes) {
        AbstractC6405j.m14278f(bytes, "bytes");
        return "bytes(size=" + bytes.length + ",sha256=" + m19561b(bytes) + ")";
    }

    /* JADX INFO: renamed from: b */
    public static String m19561b(byte[] bArr) {
        byte[] bArrDigest = MessageDigest.getInstance(AttestationUtils.PUBKEY_DIGEST_ALGORITHM).digest(bArr);
        AbstractC6405j.m14277e(bArrDigest, "digest(...)");
        return AbstractC7329l.m15670D(bArrDigest, "", new C12033a(2), 30);
    }

    /* JADX INFO: renamed from: c */
    public static String m19562c(String body) {
        AbstractC6405j.m14278f(body, "body");
        if (body.length() == 0) {
            return "body(empty=true)";
        }
        byte[] bytes = body.getBytes(AbstractC12151a.f46090a);
        AbstractC6405j.m14277e(bytes, "getBytes(...)");
        int length = body.length();
        int length2 = bytes.length;
        return AbstractC0073a.m167s(AbstractC2834b.m8502s("body(redacted=true,chars=", ",bytes=", ",sha256=", length, length2), m19561b(bytes), ")");
    }
}
