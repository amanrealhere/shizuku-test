package i00;

import b50.AbstractC1064d;
import c10.C1395v1;
import c10.C1398w1;
import c10.C1401x1;
import c10.C1404y1;
import com.google.protobuf.EnumC1814f0;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.routines.p070v3.data.result.CustomCodeBase;
import h00.AbstractC5254o;
import h00.C5248l;
import h00.InterfaceC5238g;
import h00.InterfaceC5243i0;
import o20.AbstractC7789a;

/* JADX INFO: renamed from: i00.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C5592g implements InterfaceC5243i0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f25543a;

    /* JADX INFO: renamed from: b */
    public Object f25544b;

    public /* synthetic */ C5592g(int i11) {
        this.f25543a = i11;
    }

    @Override // h00.InterfaceC5243i0
    /* JADX INFO: renamed from: a */
    public final void mo12714a(InterfaceC5238g interfaceC5238g) {
        switch (this.f25543a) {
            case 0:
                this.f25544b = (C1395v1) interfaceC5238g;
                ((C5248l) AbstractC5254o.f24436e.get()).getClass();
                return;
            case 1:
                this.f25544b = (C1401x1) interfaceC5238g;
                ((C5248l) AbstractC5254o.f24436e.get()).getClass();
                return;
            default:
                throw null;
        }
    }

    @Override // h00.InterfaceC5243i0
    /* JADX INFO: renamed from: b */
    public final void mo12715b(InterfaceC5238g interfaceC5238g, byte[] bArr, int i11) {
        switch (this.f25543a) {
            case 0:
                C1395v1 c1395v1 = (C1395v1) this.f25544b;
                c1395v1.getClass();
                byte[] bArr2 = new byte[32];
                System.arraycopy(((C1398w1) interfaceC5238g).f5672b, 0, bArr2, 0, 32);
                byte[] bArr3 = c1395v1.f5661b;
                AbstractC1064d.m2636X(0, 32, bArr3);
                AbstractC1064d.m2636X(0, 32, bArr2);
                AbstractC1064d.m2636X(i11, 32, bArr);
                int[] iArr = new int[8];
                for (int i12 = 0; i12 < 8; i12++) {
                    iArr[i12] = AbstractC7789a.m16512o(i12 * 4, bArr3);
                }
                iArr[0] = iArr[0] & (-8);
                int i13 = iArr[7] & EnumC1814f0.EDITION_MAX_VALUE;
                iArr[7] = i13;
                iArr[7] = i13 | 1073741824;
                int[] iArr2 = new int[10];
                AbstractC7789a.m16510m(bArr2, 0, 0, iArr2);
                AbstractC7789a.m16510m(bArr2, 16, 5, iArr2);
                iArr2[9] = iArr2[9] & CustomCodeBase.CUSTOM_CODE_VALUE_MASK;
                int[] iArr3 = new int[10];
                AbstractC7789a.m16505h(0, 0, iArr2, iArr3);
                int[] iArr4 = new int[10];
                iArr4[0] = 1;
                int[] iArr5 = new int[10];
                iArr5[0] = 1;
                int[] iArr6 = new int[10];
                int[] iArr7 = new int[10];
                int[] iArr8 = new int[10];
                int i14 = 254;
                int i15 = 1;
                while (true) {
                    AbstractC7789a.m16500c(iArr5, iArr6, iArr7, iArr5);
                    AbstractC7789a.m16500c(iArr3, iArr4, iArr6, iArr3);
                    AbstractC7789a.m16485E(iArr7, iArr3, iArr7);
                    AbstractC7789a.m16485E(iArr5, iArr6, iArr5);
                    AbstractC7789a.m16493M(iArr6, iArr6);
                    AbstractC7789a.m16493M(iArr3, iArr3);
                    AbstractC7789a.m16496P(iArr6, iArr3, iArr8);
                    AbstractC7789a.m16484D(iArr8, iArr4);
                    AbstractC7789a.m16498a(iArr4, iArr3, iArr4);
                    AbstractC7789a.m16485E(iArr4, iArr8, iArr4);
                    AbstractC7789a.m16485E(iArr3, iArr6, iArr3);
                    AbstractC7789a.m16500c(iArr7, iArr5, iArr5, iArr6);
                    AbstractC7789a.m16493M(iArr5, iArr5);
                    AbstractC7789a.m16493M(iArr6, iArr6);
                    AbstractC7789a.m16485E(iArr6, iArr2, iArr6);
                    i14--;
                    int i16 = (iArr[i14 >>> 5] >>> (i14 & 31)) & 1;
                    int i17 = i15 ^ i16;
                    AbstractC7789a.m16507j(i17, iArr3, iArr5);
                    AbstractC7789a.m16507j(i17, iArr4, iArr6);
                    if (i14 < 3) {
                        for (int i18 = 0; i18 < 3; i18++) {
                            int[] iArr9 = new int[10];
                            int[] iArr10 = new int[10];
                            AbstractC7789a.m16500c(iArr3, iArr4, iArr9, iArr10);
                            AbstractC7789a.m16493M(iArr9, iArr9);
                            AbstractC7789a.m16493M(iArr10, iArr10);
                            AbstractC7789a.m16485E(iArr9, iArr10, iArr3);
                            AbstractC7789a.m16496P(iArr9, iArr10, iArr9);
                            AbstractC7789a.m16484D(iArr9, iArr4);
                            AbstractC7789a.m16498a(iArr4, iArr10, iArr4);
                            AbstractC7789a.m16485E(iArr4, iArr9, iArr4);
                        }
                        AbstractC7789a.m16522y(iArr4, iArr4);
                        AbstractC7789a.m16485E(iArr3, iArr4, iArr3);
                        AbstractC7789a.m16488H(iArr3);
                        AbstractC7789a.m16518u(bArr, 0, i11, iArr3);
                        AbstractC7789a.m16518u(bArr, 5, i11 + 16, iArr3);
                        int i19 = 0;
                        for (int i21 = 0; i21 < 32; i21++) {
                            i19 |= bArr[i11 + i21];
                        }
                        if (i19 == 0) {
                            throw new IllegalStateException("X25519 agreement failed");
                        }
                        return;
                    }
                    i15 = i16;
                }
                break;
            case 1:
                C1401x1 c1401x1 = (C1401x1) this.f25544b;
                c1401x1.getClass();
                byte[] bArr4 = new byte[56];
                System.arraycopy(((C1404y1) interfaceC5238g).f5687b, 0, bArr4, 0, 56);
                byte[] bArr5 = c1401x1.f5683b;
                AbstractC1064d.m2636X(0, 56, bArr5);
                AbstractC1064d.m2636X(0, 56, bArr4);
                AbstractC1064d.m2636X(i11, 56, bArr);
                int[] iArr11 = new int[14];
                for (int i22 = 0; i22 < 14; i22++) {
                    iArr11[i22] = AbstractC7789a.m16513p(i22 * 4, bArr5);
                }
                iArr11[0] = iArr11[0] & (-4);
                iArr11[13] = iArr11[13] | Integer.MIN_VALUE;
                int[] iArr12 = new int[16];
                AbstractC7789a.m16514q(bArr4, iArr12);
                int[] iArr13 = new int[16];
                AbstractC7789a.m16506i(0, 0, iArr12, iArr13);
                int[] iArr14 = new int[16];
                iArr14[0] = 1;
                int[] iArr15 = new int[16];
                iArr15[0] = 1;
                int[] iArr16 = new int[16];
                int[] iArr17 = new int[16];
                int[] iArr18 = new int[16];
                int i23 = 447;
                int i24 = 1;
                while (true) {
                    AbstractC7789a.m16499b(iArr15, iArr16, iArr17);
                    AbstractC7789a.m16497Q(iArr15, iArr16, iArr15);
                    AbstractC7789a.m16499b(iArr13, iArr14, iArr16);
                    AbstractC7789a.m16497Q(iArr13, iArr14, iArr13);
                    AbstractC7789a.m16486F(iArr17, iArr13, iArr17);
                    AbstractC7789a.m16486F(iArr15, iArr16, iArr15);
                    AbstractC7789a.m16495O(iArr16, iArr16);
                    AbstractC7789a.m16495O(iArr13, iArr13);
                    AbstractC7789a.m16497Q(iArr16, iArr13, iArr18);
                    AbstractC7789a.m16483C(39082, iArr18, iArr14);
                    AbstractC7789a.m16499b(iArr14, iArr13, iArr14);
                    AbstractC7789a.m16486F(iArr14, iArr18, iArr14);
                    AbstractC7789a.m16486F(iArr13, iArr16, iArr13);
                    AbstractC7789a.m16497Q(iArr17, iArr15, iArr16);
                    AbstractC7789a.m16499b(iArr17, iArr15, iArr15);
                    AbstractC7789a.m16495O(iArr15, iArr15);
                    AbstractC7789a.m16495O(iArr16, iArr16);
                    AbstractC7789a.m16486F(iArr16, iArr12, iArr16);
                    i23--;
                    int i25 = (iArr11[i23 >>> 5] >>> (i23 & 31)) & 1;
                    int i26 = i24 ^ i25;
                    AbstractC7789a.m16508k(i26, iArr13, iArr15);
                    AbstractC7789a.m16508k(i26, iArr14, iArr16);
                    if (i23 < 2) {
                        for (int i27 = 0; i27 < 2; i27++) {
                            int[] iArr19 = new int[16];
                            int[] iArr20 = new int[16];
                            AbstractC7789a.m16499b(iArr13, iArr14, iArr19);
                            AbstractC7789a.m16497Q(iArr13, iArr14, iArr20);
                            AbstractC7789a.m16495O(iArr19, iArr19);
                            AbstractC7789a.m16495O(iArr20, iArr20);
                            AbstractC7789a.m16486F(iArr19, iArr20, iArr13);
                            AbstractC7789a.m16497Q(iArr19, iArr20, iArr19);
                            AbstractC7789a.m16483C(39082, iArr19, iArr14);
                            AbstractC7789a.m16499b(iArr14, iArr20, iArr14);
                            AbstractC7789a.m16486F(iArr14, iArr19, iArr14);
                        }
                        AbstractC7789a.m16523z(iArr14, iArr14);
                        AbstractC7789a.m16486F(iArr13, iArr14, iArr13);
                        AbstractC7789a.m16491K(1, iArr13);
                        AbstractC7789a.m16491K(-1, iArr13);
                        AbstractC7789a.m16516s(i11, bArr, iArr13);
                        int i28 = 0;
                        for (int i29 = 0; i29 < 56; i29++) {
                            i28 |= bArr[i11 + i29];
                        }
                        if (i28 == 0) {
                            throw new IllegalStateException("X448 agreement failed");
                        }
                        return;
                    }
                    i24 = i25;
                }
                break;
            default:
                AbstractC2834b.m8509z(interfaceC5238g);
                throw null;
        }
    }

    @Override // h00.InterfaceC5243i0
    /* JADX INFO: renamed from: c */
    public final int mo12716c() {
        switch (this.f25543a) {
            case 0:
                return 32;
            case 1:
                return 56;
            default:
                return ((InterfaceC5243i0) this.f25544b).mo12716c() * 2;
        }
    }

    public C5592g(InterfaceC5243i0 interfaceC5243i0) {
        this.f25543a = 2;
        this.f25544b = interfaceC5243i0;
    }
}
