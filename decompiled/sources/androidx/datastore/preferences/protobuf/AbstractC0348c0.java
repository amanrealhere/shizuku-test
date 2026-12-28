package androidx.datastore.preferences.protobuf;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.c0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0348c0 {

    /* JADX INFO: renamed from: a */
    public static final Charset f1620a;

    /* JADX INFO: renamed from: b */
    public static final byte[] f1621b;

    static {
        Charset.forName("US-ASCII");
        f1620a = Charset.forName("UTF-8");
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        f1621b = bArr;
        ByteBuffer.wrap(bArr);
        try {
            new C0359g(bArr, 0, 0, false).mo974e(0);
        } catch (C0354e0 e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m902a(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m903b(long j11) {
        return (int) (j11 ^ (j11 >>> 32));
    }
}
