package v00;

import a50.AbstractC0117d;
import b50.AbstractC1064d;
import c10.C1388t0;
import l00.C6489h0;
import o00.C7716a;
import p474u9.AbstractC10177l0;

/* JADX INFO: renamed from: v00.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C10633b extends AbstractC0117d {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f42487c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C10633b(int i11, int i12, int i13) {
        super(i11, i12);
        this.f42487c = i13;
    }

    @Override // a50.AbstractC0117d
    /* JADX INFO: renamed from: c */
    public final short[] mo336c(int i11, byte[] bArr) {
        switch (this.f42487c) {
            case 0:
                int i12 = this.f303a;
                short[] sArr = new short[i12 * i12];
                byte[] bArr2 = new byte[16];
                byte[] bArr3 = new byte[16];
                C7716a c7716aM16260e = C7716a.m16260e();
                c7716aM16260e.mo11668a(true, new C1388t0(i11, 16, bArr));
                for (int i13 = 0; i13 < i12; i13++) {
                    AbstractC1064d.m2635W((short) i13, bArr2, 0);
                    for (int i14 = 0; i14 < i12; i14 += 8) {
                        AbstractC1064d.m2635W((short) i14, bArr2, 2);
                        c7716aM16260e.mo11674q(bArr2, bArr3, 0, 0);
                        for (int i15 = 0; i15 < 8; i15++) {
                            sArr[AbstractC10177l0.m19434B(i13, i12, i14, i15)] = (short) (AbstractC1064d.m2627O(i15 * 2, bArr3) & (this.f304b - 1));
                        }
                    }
                }
                return sArr;
            default:
                int i16 = this.f303a;
                short[] sArr2 = new short[i16 * i16];
                int i17 = (i16 * 16) / 8;
                byte[] bArr4 = new byte[i17];
                byte[] bArr5 = new byte[18];
                System.arraycopy(bArr, i11, bArr5, 2, 16);
                C6489h0 c6489h0 = new C6489h0(128);
                for (int i18 = 0; i18 < i16; i18++) {
                    AbstractC1064d.m2635W((short) i18, bArr5, 0);
                    c6489h0.m14448k(0, 18, bArr5);
                    c6489h0.mo12729h(0, i17, bArr4);
                    for (int i19 = 0; i19 < i16; i19++) {
                        sArr2[(i18 * i16) + i19] = (short) (AbstractC1064d.m2627O(i19 * 2, bArr4) & (this.f304b - 1));
                    }
                }
                return sArr2;
        }
    }
}
