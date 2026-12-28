package p146fc;

import java.util.Arrays;

/* JADX INFO: renamed from: fc.c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4727c {

    /* JADX INFO: renamed from: a */
    public static final byte[] f23066a;

    static {
        byte[] bArr = new byte[128];
        Arrays.fill(bArr, (byte) -1);
        for (int i11 = 0; i11 < 10; i11++) {
            bArr[i11 + 48] = (byte) i11;
        }
        for (int i12 = 0; i12 < 26; i12++) {
            byte b9 = (byte) (i12 + 10);
            bArr[i12 + 65] = b9;
            bArr[i12 + 97] = b9;
        }
        f23066a = bArr;
    }
}
