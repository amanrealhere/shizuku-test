package p430rr;

import java.nio.charset.StandardCharsets;
import java.util.logging.Logger;

/* JADX INFO: renamed from: rr.q5 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC9090q5 {

    /* JADX INFO: renamed from: a */
    public static final Logger f37691a = Logger.getLogger(AbstractC9090q5.class.getName());

    /* JADX INFO: renamed from: b */
    public static final byte[] f37692b = "-bin".getBytes(StandardCharsets.US_ASCII);

    /* JADX INFO: renamed from: a */
    public static boolean m18400a(byte[] bArr, byte[] bArr2) {
        int length = bArr.length - bArr2.length;
        if (length < 0) {
            return false;
        }
        for (int i11 = length; i11 < bArr.length; i11++) {
            if (bArr[i11] != bArr2[i11 - length]) {
                return false;
            }
        }
        return true;
    }
}
