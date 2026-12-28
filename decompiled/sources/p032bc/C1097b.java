package p032bc;

import java.io.Serializable;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: bc.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1097b extends AbstractC1098c implements Serializable {

    /* JADX INFO: renamed from: b */
    public final byte[] f4913b;

    public C1097b(byte[] bArr) {
        bArr.getClass();
        this.f4913b = bArr;
    }

    /* JADX INFO: renamed from: a */
    public final long m2760a() {
        byte[] bArr = this.f4913b;
        AbstractC12580pf.m22115l(bArr.length, "HashCode#asLong() requires >= 8 bytes (it only has %s bytes).", bArr.length >= 8);
        long j11 = bArr[0] & 255;
        for (int i11 = 1; i11 < Math.min(bArr.length, 8); i11++) {
            j11 |= (((long) bArr[i11]) & 255) << (i11 * 8);
        }
        return j11;
    }
}
