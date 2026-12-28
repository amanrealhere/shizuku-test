package com.sec.spac.shaded.google.protobuf;

import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.sec.spac.shaded.google.protobuf.p0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3487p0 {

    /* JADX INFO: renamed from: a */
    public static final byte[] f19263a;

    static {
        byte[] bArr = new byte[0];
        f19263a = bArr;
        ByteBuffer.wrap(bArr);
        AbstractC3474m.m10642f(bArr, 0, 0, false);
    }

    /* JADX INFO: renamed from: a */
    public static int m10715a(long j11) {
        return (int) (j11 ^ (j11 >>> 32));
    }

    /* JADX INFO: renamed from: b */
    public static int m10716b(byte[] bArr, int i11, int i12, int i13) {
        for (int i14 = i12; i14 < i12 + i13; i14++) {
            i11 = (i11 * 31) + bArr[i14];
        }
        return i11;
    }
}
