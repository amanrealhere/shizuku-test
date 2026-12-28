package com.google.protobuf;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.google.protobuf.y6 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2048y6 {

    /* JADX INFO: renamed from: a */
    public static final Charset f8318a;

    /* JADX INFO: renamed from: b */
    public static final Charset f8319b;

    /* JADX INFO: renamed from: c */
    public static final byte[] f8320c;

    /* JADX INFO: renamed from: d */
    public static final ByteBuffer f8321d;

    static {
        Charset.forName("US-ASCII");
        f8318a = Charset.forName("UTF-8");
        f8319b = Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        f8320c = bArr;
        f8321d = ByteBuffer.wrap(bArr);
        AbstractC1957r.m4544h(bArr, 0, 0, false);
    }

    /* JADX INFO: renamed from: a */
    public static void m4760a(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m4761b(boolean z9) {
        return z9 ? 1231 : 1237;
    }

    /* JADX INFO: renamed from: c */
    public static int m4762c(long j11) {
        return (int) (j11 ^ (j11 >>> 32));
    }
}
