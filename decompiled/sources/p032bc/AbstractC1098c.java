package p032bc;

import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: bc.c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1098c {

    /* JADX INFO: renamed from: a */
    public static final char[] f4914a = "0123456789abcdef".toCharArray();

    public final boolean equals(Object obj) {
        boolean z9;
        if (obj instanceof AbstractC1098c) {
            byte[] bArr = ((C1097b) this).f4913b;
            int length = bArr.length * 8;
            byte[] bArr2 = ((C1097b) ((AbstractC1098c) obj)).f4913b;
            if (length == bArr2.length * 8) {
                if (bArr.length != bArr2.length) {
                    z9 = false;
                } else {
                    z9 = true;
                    for (int i11 = 0; i11 < bArr.length; i11++) {
                        z9 &= bArr[i11] == bArr2[i11];
                    }
                }
                if (z9) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        byte[] bArr = ((C1097b) this).f4913b;
        if (bArr.length * 8 >= 32) {
            AbstractC12580pf.m22115l(bArr.length, "HashCode#asInt() requires >= 4 bytes (it only has %s bytes).", bArr.length >= 4);
            return ((bArr[3] & 255) << 24) | (bArr[0] & 255) | ((bArr[1] & 255) << 8) | ((bArr[2] & 255) << 16);
        }
        int i11 = bArr[0] & 255;
        for (int i12 = 1; i12 < bArr.length; i12++) {
            i11 |= (bArr[i12] & 255) << (i12 * 8);
        }
        return i11;
    }

    public final String toString() {
        byte[] bArr = ((C1097b) this).f4913b;
        StringBuilder sb2 = new StringBuilder(bArr.length * 2);
        for (byte b9 : bArr) {
            char[] cArr = f4914a;
            sb2.append(cArr[(b9 >> 4) & 15]);
            sb2.append(cArr[b9 & 15]);
        }
        return sb2.toString();
    }
}
