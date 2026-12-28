package c10;

/* JADX INFO: renamed from: c10.w1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1398w1 extends AbstractC1333b {

    /* JADX INFO: renamed from: b */
    public final byte[] f5672b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1398w1(byte[] bArr) {
        this(bArr, 0);
        if (bArr.length != 32) {
            throw new IllegalArgumentException("'buf' must have length 32");
        }
    }

    public C1398w1(byte[] bArr, int i11) {
        super(false);
        byte[] bArr2 = new byte[32];
        this.f5672b = bArr2;
        System.arraycopy(bArr, i11, bArr2, 0, 32);
    }
}
