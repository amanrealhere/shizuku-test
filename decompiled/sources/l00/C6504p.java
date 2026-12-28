package l00;

import b50.InterfaceC1065e;
import com.samsung.android.sdk.cover.ScoverState;
import h00.AbstractC5254o;
import h00.EnumC5244j;
import h00.InterfaceC5264w;

/* JADX INFO: renamed from: l00.p */
/* JADX INFO: loaded from: classes2.dex */
public final class C6504p implements InterfaceC5264w, InterfaceC1065e {

    /* JADX INFO: renamed from: f */
    public static final byte[] f28496f = {41, 46, 67, -55, -94, -40, 124, 1, 61, 54, 84, -95, -20, -16, 6, 19, 98, -89, 5, -13, -64, -57, 115, -116, -104, -109, 43, -39, -68, 76, -126, -54, 30, -101, 87, 60, -3, -44, -32, 22, 103, 66, 111, 24, -118, 23, -27, 18, -66, 78, -60, -42, -38, -98, -34, 73, -96, -5, -11, -114, -69, 47, -18, 122, -87, 104, 121, -111, 21, -78, 7, 63, -108, -62, 16, -119, 11, 34, 95, 33, -128, 127, 93, -102, 90, -112, 50, 39, 53, 62, -52, -25, -65, -9, -105, 3, -1, 25, 48, -77, 72, -91, -75, -47, -41, 94, -110, 42, -84, 86, -86, -58, 79, -72, 56, -46, -106, -92, 125, -74, 118, -4, 107, -30, -100, 116, 4, -15, 69, -99, 112, 89, 100, 113, -121, 32, -122, 91, -49, 101, -26, 45, -88, 2, 27, 96, 37, -83, -82, -80, -71, -10, 28, 70, 97, 105, 52, 64, 126, 15, 85, 71, -93, 35, -35, 81, -81, 58, -61, 92, -7, -50, -70, -59, -22, 38, 44, 83, 13, 110, -123, 40, -124, 9, -45, -33, -51, -12, 65, -127, 77, 82, 106, -36, 55, -56, 108, -63, -85, -6, 36, -31, 123, 8, 12, -67, -79, 74, 120, -120, -107, -117, -29, 99, -24, 109, -23, -53, -43, -2, 59, 0, 29, 57, -14, -17, -73, 14, 102, 88, -48, -28, -90, 119, 114, -8, -21, 117, 75, 10, 49, 68, 80, -76, -113, -19, 31, 26, -37, -103, -115, 51, -97, 17, -125, 20};

    /* JADX INFO: renamed from: a */
    public final EnumC5244j f28497a;

    /* JADX INFO: renamed from: b */
    public final byte[] f28498b;

    /* JADX INFO: renamed from: c */
    public final byte[] f28499c;

    /* JADX INFO: renamed from: d */
    public int f28500d;

    /* JADX INFO: renamed from: e */
    public final byte[] f28501e;

    public C6504p() {
        this(EnumC5244j.ANY);
    }

    /* JADX INFO: renamed from: a */
    public final void m14463a(C6504p c6504p) {
        byte[] bArr = c6504p.f28498b;
        System.arraycopy(bArr, 0, this.f28498b, 0, bArr.length);
        byte[] bArr2 = c6504p.f28499c;
        System.arraycopy(bArr2, 0, this.f28499c, 0, bArr2.length);
        this.f28500d = c6504p.f28500d;
        byte[] bArr3 = c6504p.f28501e;
        System.arraycopy(bArr3, 0, this.f28501e, 0, bArr3.length);
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: b */
    public final String mo11224b() {
        return "MD2";
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: c */
    public final int mo11225c(int i11, byte[] bArr) {
        byte[] bArr2 = this.f28499c;
        int length = bArr2.length;
        int i12 = this.f28500d;
        byte b9 = (byte) (length - i12);
        while (i12 < bArr2.length) {
            bArr2[i12] = b9;
            i12++;
        }
        m14465k(bArr2);
        m14464j(bArr2);
        m14464j(this.f28501e);
        System.arraycopy(this.f28498b, 0, bArr, i11, 16);
        reset();
        return 16;
    }

    @Override // b50.InterfaceC1065e
    public final InterfaceC1065e copy() {
        return new C6504p(this);
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: d */
    public final void mo11226d(byte b9) {
        int i11 = this.f28500d;
        int i12 = i11 + 1;
        this.f28500d = i12;
        byte[] bArr = this.f28499c;
        bArr[i11] = b9;
        if (i12 == 16) {
            m14465k(bArr);
            m14464j(bArr);
            this.f28500d = 0;
        }
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: e */
    public final void mo11227e(int i11, int i12, byte[] bArr) {
        while (this.f28500d != 0 && i12 > 0) {
            mo11226d(bArr[i11]);
            i11++;
            i12--;
        }
        while (i12 >= 16) {
            byte[] bArr2 = this.f28499c;
            System.arraycopy(bArr, i11, bArr2, 0, 16);
            m14465k(bArr2);
            m14464j(bArr2);
            i12 -= 16;
            i11 += 16;
        }
        while (i12 > 0) {
            mo11226d(bArr[i11]);
            i11++;
            i12--;
        }
    }

    @Override // b50.InterfaceC1065e
    /* JADX INFO: renamed from: f */
    public final void mo2666f(InterfaceC1065e interfaceC1065e) {
        m14463a((C6504p) interfaceC1065e);
    }

    @Override // h00.InterfaceC5264w
    /* JADX INFO: renamed from: g */
    public final int mo12732g() {
        return 16;
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: i */
    public final int mo11228i() {
        return 16;
    }

    /* JADX INFO: renamed from: j */
    public final void m14464j(byte[] bArr) {
        byte[] bArr2;
        int i11 = 0;
        while (true) {
            bArr2 = this.f28498b;
            if (i11 >= 16) {
                break;
            }
            bArr2[i11 + 16] = bArr[i11];
            bArr2[i11 + 32] = (byte) (bArr[i11] ^ bArr2[i11]);
            i11++;
        }
        int i12 = 0;
        for (int i13 = 0; i13 < 18; i13++) {
            for (int i14 = 0; i14 < 48; i14++) {
                byte b9 = (byte) (f28496f[i12] ^ bArr2[i14]);
                bArr2[i14] = b9;
                i12 = b9 & 255;
            }
            i12 = (i12 + i13) % 256;
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m14465k(byte[] bArr) {
        byte[] bArr2 = this.f28501e;
        byte b9 = bArr2[15];
        for (int i11 = 0; i11 < 16; i11++) {
            b9 = (byte) (f28496f[(b9 ^ bArr[i11]) & ScoverState.TYPE_NFC_SMART_COVER] ^ bArr2[i11]);
            bArr2[i11] = b9;
        }
    }

    @Override // h00.InterfaceC5263v
    public final void reset() {
        int i11 = 0;
        while (true) {
            byte[] bArr = this.f28498b;
            if (i11 == bArr.length) {
                break;
            }
            bArr[i11] = 0;
            i11++;
        }
        this.f28500d = 0;
        int i12 = 0;
        while (true) {
            byte[] bArr2 = this.f28499c;
            if (i12 == bArr2.length) {
                break;
            }
            bArr2[i12] = 0;
            i12++;
        }
        int i13 = 0;
        while (true) {
            byte[] bArr3 = this.f28501e;
            if (i13 == bArr3.length) {
                return;
            }
            bArr3[i13] = 0;
            i13++;
        }
    }

    public C6504p(EnumC5244j enumC5244j) {
        this.f28498b = new byte[48];
        this.f28499c = new byte[16];
        this.f28501e = new byte[16];
        this.f28497a = enumC5244j;
        AbstractC6503o0.m14460a(this);
        AbstractC5254o.m12721a();
        reset();
    }

    public C6504p(C6504p c6504p) {
        this.f28498b = new byte[48];
        this.f28499c = new byte[16];
        this.f28501e = new byte[16];
        this.f28497a = c6504p.f28497a;
        AbstractC6503o0.m14460a(this);
        AbstractC5254o.m12721a();
        m14463a(c6504p);
    }
}
