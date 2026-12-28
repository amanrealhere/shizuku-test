package o30;

import b50.AbstractC1064d;
import c10.AbstractC1333b;
import p474u9.AbstractC10177l0;

/* JADX INFO: renamed from: o30.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C7792b extends AbstractC1333b {

    /* JADX INFO: renamed from: b */
    public final C7791a f32579b;

    /* JADX INFO: renamed from: c */
    public final byte[] f32580c;

    /* JADX INFO: renamed from: d */
    public final byte[] f32581d;

    /* JADX INFO: renamed from: e */
    public final byte[] f32582e;

    /* JADX INFO: renamed from: f */
    public final byte[] f32583f;

    /* JADX INFO: renamed from: s */
    public final byte[] f32584s;

    public C7792b(C7791a c7791a, byte[] bArr) {
        super(true);
        int i11 = c7791a.f32578g;
        int i12 = c7791a.f32574c;
        int i13 = c7791a.f32575d;
        int i14 = c7791a.f32577f;
        int i15 = c7791a.f32576e / i14;
        int i16 = i14 * i15;
        int i17 = (i12 - i13) + i11;
        int i18 = i13 + i17;
        int i19 = i18 + i16;
        int i21 = i19 + i16;
        if (bArr.length != i21) {
            StringBuilder sbM19444j = AbstractC10177l0.m19444j(i21, "encoded length mismatch: expected ", ", got ");
            sbM19444j.append(bArr.length);
            throw new IllegalArgumentException(sbM19444j.toString());
        }
        this.f32579b = c7791a;
        this.f32580c = AbstractC1064d.m2659t(0, i11, bArr);
        this.f32581d = AbstractC1064d.m2659t(i11, i17, bArr);
        this.f32582e = AbstractC1064d.m2659t(i17, i18, bArr);
        if (c7791a.f32573b != 1) {
            this.f32583f = AbstractC1064d.m2659t(i18, i19, bArr);
            this.f32584s = AbstractC1064d.m2659t(i19, i21, bArr);
            return;
        }
        this.f32583f = new byte[i16];
        this.f32584s = new byte[i16];
        for (int i22 = 0; i22 < i14; i22++) {
            int i23 = i22 * i15;
            System.arraycopy(bArr, i18, this.f32583f, i23, i15);
            int i24 = i18 + i15;
            System.arraycopy(bArr, i24, this.f32584s, i23, i15);
            i18 = i24 + i15;
        }
    }

    public final byte[] getEncoded() {
        C7791a c7791a = this.f32579b;
        int i11 = c7791a.f32573b;
        byte[] bArr = this.f32584s;
        byte[] bArr2 = this.f32583f;
        byte[] bArr3 = this.f32582e;
        byte[] bArr4 = this.f32581d;
        byte[] bArr5 = this.f32580c;
        if (i11 != 1) {
            return AbstractC1064d.m2655p(new byte[][]{bArr5, bArr4, bArr3, bArr2, bArr});
        }
        int i12 = c7791a.f32577f;
        int i13 = c7791a.f32576e / i12;
        int i14 = 3;
        byte[][] bArr6 = new byte[(i12 * 2) + 3][];
        int i15 = 0;
        bArr6[0] = bArr5;
        bArr6[1] = bArr4;
        bArr6[2] = bArr3;
        while (i15 < i12) {
            int i16 = i14 + 1;
            int i17 = i15 * i13;
            i15++;
            int i18 = i15 * i13;
            bArr6[i14] = AbstractC1064d.m2659t(i17, i18, bArr2);
            i14 += 2;
            bArr6[i16] = AbstractC1064d.m2659t(i17, i18, bArr);
        }
        return AbstractC1064d.m2655p(bArr6);
    }
}
