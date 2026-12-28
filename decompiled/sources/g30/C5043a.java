package g30;

import p115e8.C4208e;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: g30.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5043a {

    /* JADX INFO: renamed from: a */
    public final C4208e f23755a;

    /* JADX INFO: renamed from: b */
    public final int f23756b;

    /* JADX INFO: renamed from: c */
    public final int f23757c;

    /* JADX INFO: renamed from: d */
    public final int f23758d;

    /* JADX INFO: renamed from: e */
    public final int f23759e;

    /* JADX INFO: renamed from: f */
    public final int f23760f;

    public C5043a(int i11) {
        this.f23756b = i11;
        if (i11 == 2) {
            this.f23758d = 3;
        } else {
            if (i11 != 3 && i11 != 4) {
                throw new IllegalArgumentException(AbstractC8471a.m17546g(i11, "K: ", " is not supported for ML-KEM"));
            }
            this.f23758d = 2;
        }
        int i12 = i11 * 384;
        this.f23757c = i12;
        this.f23759e = i12 + 32;
        this.f23760f = i12;
        this.f23755a = new C4208e(11, this);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m12518a(byte[] bArr) {
        int i11 = -1;
        for (int i12 = 0; i12 < this.f23756b; i12++) {
            int i13 = i12 * 384;
            int i14 = -1;
            for (int i15 = 0; i15 < 128; i15++) {
                int i16 = (i15 * 3) + i13;
                int i17 = bArr[i16] & 255;
                int i18 = bArr[i16 + 1] & 255;
                i14 = i14 & (((short) ((i17 | (i18 << 8)) & 4095)) - 3329) & (((short) ((((bArr[i16 + 2] & 255) << 4) | (i18 >> 4)) & 4095)) - 3329);
            }
            i11 &= i14;
        }
        return i11 < 0;
    }
}
