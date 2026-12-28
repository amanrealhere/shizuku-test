package o00;

import b50.AbstractC1064d;
import c10.C1344e1;
import c10.C1347f1;
import c10.C1353h1;
import c10.C1388t0;
import com.samsung.android.sdk.cover.ScoverState;
import h00.AbstractC5254o;
import h00.C5231c0;
import h00.C5248l;
import h00.C5258q;
import h00.EnumC5244j;
import h00.InterfaceC5232d;
import h00.InterfaceC5238g;
import h00.InterfaceC5255o0;
import p257k3.AbstractC6317a;

/* JADX INFO: renamed from: o00.d0 */
/* JADX INFO: loaded from: classes2.dex */
public class C7723d0 implements InterfaceC5232d, InterfaceC5255o0 {

    /* JADX INFO: renamed from: d */
    public static final byte[] f32266d = {-42, -112, -23, -2, -52, -31, 61, -73, 22, -74, 20, -62, 40, -5, 44, 5, 43, 103, -102, 118, 42, -66, 4, -61, -86, 68, 19, 38, 73, -122, 6, -103, -100, 66, 80, -12, -111, -17, -104, 122, 51, 84, 11, 67, -19, -49, -84, 98, -28, -77, 28, -87, -55, 8, -24, -107, -128, -33, -108, -6, 117, -113, 63, -90, 71, 7, -89, -4, -13, 115, 23, -70, -125, 89, 60, 25, -26, -123, 79, -88, 104, 107, -127, -78, 113, 100, -38, -117, -8, -21, 15, 75, 112, 86, -99, 53, 30, 36, 14, 94, 99, 88, -47, -94, 37, 34, 124, 59, 1, 33, 120, -121, -44, 0, 70, 87, -97, -45, 39, 82, 76, 54, 2, -25, -96, -60, -56, -98, -22, -65, -118, -46, 64, -57, 56, -75, -93, -9, -14, -50, -7, 97, 21, -95, -32, -82, 93, -92, -101, 52, 26, 85, -83, -109, 50, 48, -11, -116, -79, -29, 29, -10, -30, 46, -126, 102, -54, 96, -64, 41, 35, -85, 13, 83, 78, 111, -43, -37, 55, 69, -34, -3, -114, 47, 3, -1, 106, 114, 109, 108, 91, 81, -115, 27, -81, -110, -69, -35, -68, 127, 17, -39, 92, 65, 31, 16, 90, -40, 10, -63, 49, -120, -91, -51, 123, -67, 45, 116, -48, 18, -72, -27, -76, -80, -119, 105, -105, 74, 12, -106, 119, 126, 101, -71, -15, 9, -59, 110, -58, -124, 24, -16, 125, -20, 58, -36, 77, 32, 121, -18, 95, 62, -41, -53, 57, 72};

    /* JADX INFO: renamed from: e */
    public static final int[] f32267e = {462357, 472066609, 943670861, 1415275113, 1886879365, -1936483679, -1464879427, -993275175, -521670923, -66909679, 404694573, 876298825, 1347903077, 1819507329, -2003855715, -1532251463, -1060647211, -589042959, -117504499, 337322537, 808926789, 1280531041, 1752135293, -2071227751, -1599623499, -1128019247, -656414995, -184876535, 269950501, 741554753, 1213159005, 1684763257};

    /* JADX INFO: renamed from: f */
    public static final int[] f32268f = {-1548633402, 1453994832, 1736282519, -1301273892};

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f32269a;

    /* JADX INFO: renamed from: b */
    public final Object f32270b;

    /* JADX INFO: renamed from: c */
    public Object f32271c;

    public C7723d0(int i11) {
        this.f32269a = i11;
        switch (i11) {
            case 1:
                this.f32270b = new C7746p();
                this.f32271c = new C7721c0();
                break;
            default:
                this.f32270b = new int[4];
                break;
        }
    }

    /* JADX INFO: renamed from: d */
    public static int m16292d(int i11) {
        int iM16295h = m16295h(i11);
        return m16294f(iM16295h, 24) ^ (((m16294f(iM16295h, 2) ^ iM16295h) ^ m16294f(iM16295h, 10)) ^ m16294f(iM16295h, 18));
    }

    /* JADX INFO: renamed from: e */
    public static int m16293e(int i11) {
        int iM16295h = m16295h(i11);
        return m16294f(iM16295h, 23) ^ (m16294f(iM16295h, 13) ^ iM16295h);
    }

    /* JADX INFO: renamed from: f */
    public static int m16294f(int i11, int i12) {
        return (i11 >>> (-i12)) | (i11 << i12);
    }

    /* JADX INFO: renamed from: h */
    public static int m16295h(int i11) {
        int i12 = (i11 >> 24) & ScoverState.TYPE_NFC_SMART_COVER;
        byte[] bArr = f32266d;
        return (bArr[i11 & ScoverState.TYPE_NFC_SMART_COVER] & 255) | ((bArr[i12] & 255) << 24) | ((bArr[(i11 >> 16) & ScoverState.TYPE_NFC_SMART_COVER] & 255) << 16) | ((bArr[(i11 >> 8) & ScoverState.TYPE_NFC_SMART_COVER] & 255) << 8);
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: a */
    public void mo11668a(boolean z9, InterfaceC5238g interfaceC5238g) {
        switch (this.f32269a) {
            case 0:
                if (!(interfaceC5238g instanceof C1388t0)) {
                    throw new IllegalArgumentException(AbstractC6317a.m14166j(interfaceC5238g, "invalid parameter passed to SM4 init - "));
                }
                byte[] bArr = ((C1388t0) interfaceC5238g).f5653a;
                if (bArr.length != 16) {
                    throw new IllegalArgumentException("SM4 requires a 128 bit key");
                }
                int[] iArr = new int[32];
                int[] iArr2 = {AbstractC1064d.m2643d(0, bArr), AbstractC1064d.m2643d(4, bArr), AbstractC1064d.m2643d(8, bArr), AbstractC1064d.m2643d(12, bArr)};
                int i11 = iArr2[0];
                int[] iArr3 = f32268f;
                int[] iArr4 = {i11 ^ iArr3[0], iArr2[1] ^ iArr3[1], iArr2[2] ^ iArr3[2], iArr2[3] ^ iArr3[3]};
                int[] iArr5 = f32267e;
                if (z9) {
                    int iM16293e = iArr4[0] ^ m16293e(((iArr4[1] ^ iArr4[2]) ^ iArr4[3]) ^ iArr5[0]);
                    iArr[0] = iM16293e;
                    int iM16293e2 = m16293e((iM16293e ^ (iArr4[2] ^ iArr4[3])) ^ iArr5[1]) ^ iArr4[1];
                    iArr[1] = iM16293e2;
                    int iM16293e3 = m16293e((iM16293e2 ^ (iArr4[3] ^ iArr[0])) ^ iArr5[2]) ^ iArr4[2];
                    iArr[2] = iM16293e3;
                    iArr[3] = m16293e((iM16293e3 ^ (iArr[0] ^ iArr[1])) ^ iArr5[3]) ^ iArr4[3];
                    for (int i12 = 4; i12 < 32; i12++) {
                        iArr[i12] = iArr[i12 - 4] ^ m16293e(((iArr[i12 - 3] ^ iArr[i12 - 2]) ^ iArr[i12 - 1]) ^ iArr5[i12]);
                    }
                } else {
                    int iM16293e4 = iArr4[0] ^ m16293e(((iArr4[1] ^ iArr4[2]) ^ iArr4[3]) ^ iArr5[0]);
                    iArr[31] = iM16293e4;
                    int iM16293e5 = m16293e((iM16293e4 ^ (iArr4[2] ^ iArr4[3])) ^ iArr5[1]) ^ iArr4[1];
                    iArr[30] = iM16293e5;
                    int iM16293e6 = m16293e((iM16293e5 ^ (iArr4[3] ^ iArr[31])) ^ iArr5[2]) ^ iArr4[2];
                    iArr[29] = iM16293e6;
                    iArr[28] = m16293e((iM16293e6 ^ (iArr[31] ^ iArr[30])) ^ iArr5[3]) ^ iArr4[3];
                    for (int i13 = 27; i13 >= 0; i13--) {
                        iArr[i13] = iArr[i13 + 4] ^ m16293e(((iArr[i13 + 3] ^ iArr[i13 + 2]) ^ iArr[i13 + 1]) ^ iArr5[31 - i13]);
                    }
                }
                this.f32271c = iArr;
                if (interfaceC5238g instanceof EnumC5244j) {
                    throw new IllegalArgumentException("params should not be CryptoServicePurpose");
                }
                ((C5248l) AbstractC5254o.f24436e.get()).getClass();
                return;
            default:
                if (interfaceC5238g instanceof C1347f1) {
                    interfaceC5238g = ((C1347f1) interfaceC5238g).f5522b;
                }
                C1353h1 c1353h1 = (C1353h1) interfaceC5238g;
                ((C7746p) this.f32270b).mo11668a(z9, c1353h1.f5530b);
                C7721c0 c7721c0 = (C7721c0) this.f32271c;
                InterfaceC5238g interfaceC5238g2 = c1353h1.f5530b;
                byte[] bArr2 = c1353h1.f5529a;
                c7721c0.mo307a(new C1344e1(interfaceC5238g2, bArr2, 0, bArr2.length));
                return;
        }
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: b */
    public final String mo11669b() {
        switch (this.f32269a) {
            case 0:
                return "SM4";
            default:
                return "GOST28147Wrap";
        }
    }

    @Override // h00.InterfaceC5255o0
    /* JADX INFO: renamed from: c */
    public byte[] mo12727c(int i11, byte[] bArr) {
        C7721c0 c7721c0 = (C7721c0) this.f32271c;
        c7721c0.mo311e(0, i11, bArr);
        byte[] bArr2 = new byte[i11 + 4];
        C7746p c7746p = (C7746p) this.f32270b;
        c7746p.mo11674q(bArr, bArr2, 0, 0);
        c7746p.mo11674q(bArr, bArr2, 8, 8);
        c7746p.mo11674q(bArr, bArr2, 16, 16);
        c7746p.mo11674q(bArr, bArr2, 24, 24);
        c7721c0.mo309c(i11, bArr2);
        return bArr2;
    }

    @Override // h00.InterfaceC5255o0
    /* JADX INFO: renamed from: g */
    public byte[] mo12728g(int i11, int i12, byte[] bArr) {
        C7721c0 c7721c0 = (C7721c0) this.f32271c;
        c7721c0.getClass();
        int i13 = i12 - 4;
        byte[] bArr2 = new byte[i13];
        C7746p c7746p = (C7746p) this.f32270b;
        c7746p.mo11674q(bArr, bArr2, i11, 0);
        c7746p.mo11674q(bArr, bArr2, i11 + 8, 8);
        c7746p.mo11674q(bArr, bArr2, i11 + 16, 16);
        c7746p.mo11674q(bArr, bArr2, i11 + 24, 24);
        c7721c0.getClass();
        byte[] bArr3 = new byte[4];
        c7721c0.mo311e(0, i13, bArr2);
        c7721c0.mo309c(0, bArr3);
        c7721c0.getClass();
        byte[] bArr4 = new byte[4];
        c7721c0.getClass();
        System.arraycopy(bArr, (i11 + i12) - 4, bArr4, 0, 4);
        if (AbstractC1064d.m2657r(bArr3, bArr4)) {
            return bArr2;
        }
        throw new IllegalStateException("mac mismatch");
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: p */
    public int mo11673p() {
        return 16;
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: q */
    public int mo11674q(byte[] bArr, byte[] bArr2, int i11, int i12) {
        int[] iArr = (int[]) this.f32270b;
        if (((int[]) this.f32271c) == null) {
            throw new IllegalStateException("SM4 not initialised");
        }
        if (i11 + 16 > bArr.length) {
            throw new C5258q("input buffer too short");
        }
        if (i12 + 16 > bArr2.length) {
            throw new C5231c0("output buffer too short");
        }
        iArr[0] = AbstractC1064d.m2643d(i11, bArr);
        iArr[1] = AbstractC1064d.m2643d(i11 + 4, bArr);
        iArr[2] = AbstractC1064d.m2643d(i11 + 8, bArr);
        iArr[3] = AbstractC1064d.m2643d(i11 + 12, bArr);
        for (int i13 = 0; i13 < 32; i13 += 4) {
            int iM16292d = m16292d(((int[]) this.f32271c)[i13] ^ ((iArr[1] ^ iArr[2]) ^ iArr[3])) ^ iArr[0];
            iArr[0] = iM16292d;
            int iM16292d2 = m16292d((iM16292d ^ (iArr[2] ^ iArr[3])) ^ ((int[]) this.f32271c)[i13 + 1]) ^ iArr[1];
            iArr[1] = iM16292d2;
            int iM16292d3 = m16292d((iM16292d2 ^ (iArr[3] ^ iArr[0])) ^ ((int[]) this.f32271c)[i13 + 2]) ^ iArr[2];
            iArr[2] = iM16292d3;
            iArr[3] = m16292d((iM16292d3 ^ (iArr[0] ^ iArr[1])) ^ ((int[]) this.f32271c)[i13 + 3]) ^ iArr[3];
        }
        AbstractC1064d.m2615C(iArr[3], i12, bArr2);
        AbstractC1064d.m2615C(iArr[2], i12 + 4, bArr2);
        AbstractC1064d.m2615C(iArr[1], i12 + 8, bArr2);
        AbstractC1064d.m2615C(iArr[0], i12 + 12, bArr2);
        return 16;
    }

    @Override // h00.InterfaceC5232d
    public void reset() {
    }
}
