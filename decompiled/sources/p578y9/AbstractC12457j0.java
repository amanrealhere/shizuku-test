package p578y9;

/* JADX INFO: renamed from: y9.j0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12457j0 {
    /* JADX INFO: renamed from: a */
    public static short m21978a(short s5) {
        short s6 = (short) (((s5 & 65280) >> 8) | ((s5 & 255) << 8));
        short s11 = (short) (((s6 & 61680) >> 4) | ((s6 & 3855) << 4));
        short s12 = (short) (((s11 & 52428) >> 2) | ((s11 & 13107) << 2));
        return (short) (((short) (((s12 & 43690) >> 1) | ((s12 & 21845) << 1))) >> 3);
    }

    /* JADX INFO: renamed from: b */
    public static void m21979b(long j11, int i11, byte[] bArr) {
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
