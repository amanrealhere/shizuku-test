package p578y9;

/* JADX INFO: renamed from: y9.ja */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12467ja {
    /* JADX INFO: renamed from: a */
    public static void m21983a(long j11, int i11, byte[] bArr) {
        bArr[i11] = (byte) (j11 & 255);
        bArr[i11 + 1] = (byte) ((j11 >> 8) & 255);
        bArr[i11 + 2] = (byte) ((j11 >> 16) & 255);
        bArr[i11 + 3] = (byte) ((j11 >> 24) & 255);
        bArr[i11 + 4] = (byte) ((j11 >> 32) & 255);
        bArr[i11 + 5] = (byte) ((j11 >> 40) & 255);
        bArr[i11 + 6] = (byte) ((j11 >> 48) & 255);
        bArr[i11 + 7] = (byte) ((j11 >> 56) & 255);
    }
}
