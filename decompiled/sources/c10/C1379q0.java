package c10;

import b50.AbstractC1064d;
import h00.InterfaceC5262u;

/* JADX INFO: renamed from: c10.q0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1379q0 implements InterfaceC5262u {

    /* JADX INFO: renamed from: a */
    public final byte[] f5600a;

    /* JADX INFO: renamed from: b */
    public final boolean f5601b;

    /* JADX INFO: renamed from: c */
    public final byte[] f5602c;

    /* JADX INFO: renamed from: d */
    public final byte[] f5603d;

    public C1379q0(byte[] bArr, boolean z9, byte[] bArr2, byte[] bArr3) {
        if (bArr == null) {
            throw new IllegalArgumentException("IKM (input keying material) should not be null");
        }
        this.f5600a = AbstractC1064d.m2647h(bArr);
        this.f5601b = z9;
        if (bArr2 == null || bArr2.length == 0) {
            this.f5602c = null;
        } else {
            this.f5602c = AbstractC1064d.m2647h(bArr2);
        }
        if (bArr3 == null) {
            this.f5603d = new byte[0];
        } else {
            this.f5603d = AbstractC1064d.m2647h(bArr3);
        }
    }
}
