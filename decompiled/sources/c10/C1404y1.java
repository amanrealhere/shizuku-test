package c10;

/* JADX INFO: renamed from: c10.y1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1404y1 extends AbstractC1333b {

    /* JADX INFO: renamed from: b */
    public final byte[] f5687b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1404y1(byte[] bArr) {
        this(bArr, 0);
        if (bArr.length != 56) {
            throw new IllegalArgumentException("'buf' must have length 56");
        }
    }

    public C1404y1(byte[] bArr, int i11) {
        super(false);
        byte[] bArr2 = new byte[56];
        this.f5687b = bArr2;
        System.arraycopy(bArr, i11, bArr2, 0, 56);
    }
}
