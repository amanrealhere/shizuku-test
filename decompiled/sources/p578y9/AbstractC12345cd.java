package p578y9;

import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import p554xk.C12033a;

/* JADX INFO: renamed from: y9.cd */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12345cd {
    /* JADX INFO: renamed from: a */
    public static byte[] m21878a(String hex) {
        AbstractC6405j.m14278f(hex, "hex");
        if (hex.length() % 2 != 0) {
            throw new IllegalStateException("Must have an even length");
        }
        int length = hex.length() / 2;
        byte[] bArr = new byte[length];
        int i11 = 0;
        while (i11 < length) {
            int i12 = i11 + 1;
            bArr[i11] = (byte) Integer.parseInt(hex, i11 * 2, i12 * 2, 16);
            i11 = i12;
        }
        return bArr;
    }

    /* JADX INFO: renamed from: b */
    public static String m21879b(byte[] bytes) {
        AbstractC6405j.m14278f(bytes, "bytes");
        return AbstractC7329l.m15670D(bytes, "", new C12033a(2), 30);
    }
}
