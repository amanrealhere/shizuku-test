package f30;

import a10.C0009b;
import a30.AbstractC0084a;
import b50.AbstractC1064d;
import l00.C6489h0;
import p004a3.C0076d;
import p115e8.C4208e;
import p137f3.C4543i;
import p403qr.C8642l;

/* JADX INFO: renamed from: f30.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C4558b extends AbstractC0084a {

    /* JADX INFO: renamed from: H */
    public final byte[] f22443H;

    /* JADX INFO: renamed from: L */
    public final byte[] f22444L;

    /* JADX INFO: renamed from: M */
    public final byte[] f22445M;

    /* JADX INFO: renamed from: Q */
    public final int f22446Q;

    /* JADX INFO: renamed from: c */
    public final byte[] f22447c;

    /* JADX INFO: renamed from: d */
    public final byte[] f22448d;

    /* JADX INFO: renamed from: e */
    public final byte[] f22449e;

    /* JADX INFO: renamed from: f */
    public final byte[] f22450f;

    /* JADX INFO: renamed from: s */
    public final byte[] f22451s;

    public C4558b(C4557a c4557a, byte[] bArr, C4559c c4559c) {
        C4558b c4558b;
        int i11;
        super((Object) c4557a, true);
        C4543i c4543i = new C4543i(c4557a.f22441a);
        int i12 = c4543i.f22291c;
        int i13 = c4543i.f22289a;
        int i14 = c4543i.f22290b;
        if (bArr.length == 32) {
            byte[] bArr2 = new byte[128];
            byte[] bArr3 = new byte[64];
            byte[] bArr4 = new byte[32];
            byte[] bArr5 = new byte[64];
            byte[] bArr6 = new byte[32];
            C8642l c8642l = new C8642l(c4543i);
            C0076d[] c0076dArr = (C0076d[]) new C0009b(c4543i).f33b;
            C0076d[] c0076dArr2 = (C0076d[]) new C4208e(c4543i).f21324b;
            C4208e c4208e = new C4208e(c4543i);
            C4208e c4208e2 = new C4208e(c4543i);
            C6489h0 c6489h0 = (C6489h0) c4543i.f22295g;
            c6489h0.m14448k(0, 32, bArr);
            c6489h0.mo11226d((byte) i14);
            c6489h0.mo11226d((byte) i12);
            c6489h0.mo12729h(0, 128, bArr2);
            System.arraycopy(bArr2, 0, bArr4, 0, 32);
            System.arraycopy(bArr2, 32, bArr5, 0, 64);
            System.arraycopy(bArr2, 96, bArr6, 0, 32);
            c8642l.m17795O(bArr4);
            int i15 = 0;
            short s5 = 0;
            while (i15 < c0076dArr.length) {
                c0076dArr[i15].m204K(bArr5, s5);
                i15++;
                s5 = (short) (s5 + 1);
            }
            short s6 = (short) i12;
            int i16 = 0;
            while (i16 < c0076dArr2.length) {
                c0076dArr2[i16].m204K(bArr5, s6);
                i16++;
                s6 = (short) (s6 + 1);
            }
            C0009b c0009b = new C0009b(c4543i);
            for (int i17 = 0; i17 < c0076dArr.length; i17++) {
                System.arraycopy((int[]) c0076dArr[i17].f178b, 0, (int[]) ((C0076d[]) c0009b.f33b)[i17].f178b, 0, 256);
            }
            c0009b.m23H();
            c8642l.m17796Q(c4208e, c0009b);
            c4208e.m11667Z();
            c4208e.m11664U();
            int i18 = 0;
            while (true) {
                C0076d[] c0076dArr3 = (C0076d[]) c4208e.f21324b;
                if (i18 >= c0076dArr3.length) {
                    break;
                }
                C0076d c0076d = c0076dArr3[i18];
                C0076d c0076d2 = c0076dArr2[i18];
                int i19 = 0;
                while (i19 < 256) {
                    int[] iArr = (int[]) c0076d.f178b;
                    iArr[i19] = iArr[i19] + ((int[]) c0076d2.f178b)[i19];
                    i19++;
                    i18 = i18;
                }
                c0076d.getClass();
                i18++;
            }
            c4208e.m11659O();
            c4208e.m11666Y(c4208e2);
            byte[] bArrM11996b = AbstractC4560d.m11996b(c4208e, c4543i);
            c6489h0.m14448k(0, 32, bArr4);
            c6489h0.m14448k(0, bArrM11996b.length, bArrM11996b);
            c6489h0.mo12729h(0, 64, bArr3);
            byte[][] bArr7 = new byte[6][];
            bArr7[0] = bArr4;
            bArr7[1] = bArr6;
            bArr7[2] = bArr3;
            bArr7[3] = new byte[i12 * i13];
            for (int i21 = 0; i21 < i12; i21++) {
                c0076dArr[i21].m230y(i21 * i13, bArr7[3]);
            }
            bArr7[4] = new byte[i14 * i13];
            for (int i22 = 0; i22 < i14; i22++) {
                c0076dArr2[i22].m230y(i22 * i13, bArr7[4]);
            }
            bArr7[5] = new byte[i14 * 416];
            int i23 = 0;
            while (i23 < i14) {
                C0076d c0076d3 = ((C0076d[]) c4208e2.f21324b)[i23];
                byte[] bArr8 = bArr7[5];
                int i24 = i23 * 416;
                int i25 = 0;
                while (i25 < 32) {
                    int i26 = i25 * 8;
                    int[] iArr2 = (int[]) c0076d3.f178b;
                    int i27 = i23;
                    int[] iArr3 = {4096 - iArr2[i26], 4096 - iArr2[i26 + 1], 4096 - iArr2[i26 + 2], 4096 - iArr2[i26 + 3], 4096 - iArr2[i26 + 4], 4096 - iArr2[i26 + 5], 4096 - iArr2[i26 + 6], 4096 - iArr2[i26 + 7]};
                    int i28 = (i25 * 13) + i24;
                    int i29 = iArr3[0];
                    bArr8[i28] = (byte) i29;
                    int i31 = i28 + 1;
                    byte b9 = (byte) (i29 >> 8);
                    bArr8[i31] = b9;
                    int i32 = iArr3[1];
                    bArr8[i31] = (byte) (b9 | ((byte) (i32 << 5)));
                    bArr8[i28 + 2] = (byte) (i32 >> 3);
                    int i33 = i28 + 3;
                    byte b11 = (byte) (i32 >> 11);
                    bArr8[i33] = b11;
                    int i34 = iArr3[2];
                    bArr8[i33] = (byte) (b11 | ((byte) (i34 << 2)));
                    int i35 = i28 + 4;
                    byte b12 = (byte) (i34 >> 6);
                    bArr8[i35] = b12;
                    int i36 = iArr3[3];
                    bArr8[i35] = (byte) (b12 | ((byte) (i36 << 7)));
                    bArr8[i28 + 5] = (byte) (i36 >> 1);
                    int i37 = i28 + 6;
                    byte b13 = (byte) (i36 >> 9);
                    bArr8[i37] = b13;
                    int i38 = iArr3[4];
                    bArr8[i37] = (byte) (b13 | ((byte) (i38 << 4)));
                    bArr8[i28 + 7] = (byte) (i38 >> 4);
                    int i39 = i28 + 8;
                    byte b14 = (byte) (i38 >> 12);
                    bArr8[i39] = b14;
                    int i41 = iArr3[5];
                    bArr8[i39] = (byte) (b14 | ((byte) (i41 << 1)));
                    int i42 = i28 + 9;
                    byte b15 = (byte) (i41 >> 7);
                    bArr8[i42] = b15;
                    int i43 = iArr3[6];
                    bArr8[i42] = (byte) (b15 | ((byte) (i43 << 6)));
                    bArr8[i28 + 10] = (byte) (i43 >> 2);
                    int i44 = i28 + 11;
                    byte b16 = (byte) (i43 >> 10);
                    bArr8[i44] = b16;
                    int i45 = iArr3[7];
                    bArr8[i44] = (byte) (b16 | ((byte) (i45 << 3)));
                    bArr8[i28 + 12] = (byte) (i45 >> 5);
                    i25++;
                    i23 = i27;
                }
                c0076d3.getClass();
                i23++;
            }
            byte[][] bArr9 = {bArr7[0], bArr7[1], bArr7[2], bArr7[3], bArr7[4], bArr7[5], bArrM11996b, bArr};
            c4558b = this;
            c4558b.f22447c = bArr9[0];
            c4558b.f22448d = bArr9[1];
            c4558b.f22449e = bArr9[2];
            c4558b.f22450f = bArr9[3];
            c4558b.f22451s = bArr9[4];
            c4558b.f22443H = bArr9[5];
            c4558b.f22444L = bArr9[6];
            c4558b.f22445M = bArr9[7];
            i11 = 0;
        } else {
            c4558b = this;
            byte[] bArrM2659t = AbstractC1064d.m2659t(0, 32, bArr);
            c4558b.f22447c = bArrM2659t;
            c4558b.f22448d = AbstractC1064d.m2659t(32, 64, bArr);
            c4558b.f22449e = AbstractC1064d.m2659t(64, 128, bArr);
            int i46 = (i12 * i13) + 128;
            byte[] bArrM2659t2 = AbstractC1064d.m2659t(128, i46, bArr);
            c4558b.f22450f = bArrM2659t2;
            int i47 = (i14 * i13) + i46;
            byte[] bArrM2659t3 = AbstractC1064d.m2659t(i46, i47, bArr);
            c4558b.f22451s = bArrM2659t3;
            byte[] bArrM2659t4 = AbstractC1064d.m2659t(i47, (i14 * 416) + i47, bArr);
            c4558b.f22443H = bArrM2659t4;
            C8642l c8642l2 = new C8642l(c4543i);
            C0076d[] c0076dArr4 = (C0076d[]) new C0009b(c4543i).f33b;
            C0076d[] c0076dArr5 = (C0076d[]) new C4208e(c4543i).f21324b;
            C4208e c4208e3 = new C4208e(c4543i);
            C4208e c4208e4 = new C4208e(c4543i);
            for (int i48 = 0; i48 < i12; i48++) {
                c0076dArr4[i48].m231z(i48 * i13, bArrM2659t2);
            }
            for (int i49 = 0; i49 < i14; i49++) {
                c0076dArr5[i49].m231z(i49 * i13, bArrM2659t3);
            }
            int i51 = 0;
            while (i51 < i14) {
                C0076d c0076d4 = ((C0076d[]) c4208e4.f21324b)[i51];
                int i52 = i51 * 416;
                c0076d4.getClass();
                int i53 = 0;
                while (i53 < 32) {
                    int i54 = (i53 * 13) + i52;
                    int i55 = i53 * 8;
                    int i56 = bArrM2659t4[i54] & 255;
                    int i57 = i51;
                    int i58 = bArrM2659t4[i54 + 1] & 255;
                    int i59 = (i56 | (i58 << 8)) & 8191;
                    int[] iArr4 = (int[]) c0076d4.f178b;
                    iArr4[i55] = i59;
                    int i60 = i55 + 1;
                    int i61 = (i58 >> 5) | ((bArrM2659t4[i54 + 2] & 255) << 3);
                    int i62 = bArrM2659t4[i54 + 3] & 255;
                    iArr4[i60] = (i61 | (i62 << 11)) & 8191;
                    int i63 = i55 + 2;
                    int i64 = i62 >> 2;
                    int i65 = bArrM2659t4[i54 + 4] & 255;
                    iArr4[i63] = (i64 | (i65 << 6)) & 8191;
                    int i66 = i55 + 3;
                    int i67 = (i65 >> 7) | ((bArrM2659t4[i54 + 5] & 255) << 1);
                    int i68 = bArrM2659t4[i54 + 6] & 255;
                    iArr4[i66] = (i67 | (i68 << 9)) & 8191;
                    int i69 = i55 + 4;
                    int i70 = (i68 >> 4) | ((bArrM2659t4[i54 + 7] & 255) << 4);
                    int i71 = bArrM2659t4[i54 + 8] & 255;
                    iArr4[i69] = (i70 | (i71 << 12)) & 8191;
                    int i72 = i55 + 5;
                    int i73 = i71 >> 1;
                    int i74 = bArrM2659t4[i54 + 9] & 255;
                    iArr4[i72] = (i73 | (i74 << 7)) & 8191;
                    int i75 = i55 + 6;
                    int i76 = (i74 >> 6) | ((bArrM2659t4[i54 + 10] & 255) << 2);
                    int i77 = bArrM2659t4[i54 + 11] & 255;
                    iArr4[i75] = (i76 | (i77 << 10)) & 8191;
                    int i78 = i55 + 7;
                    iArr4[i78] = ((i77 >> 3) | ((bArrM2659t4[i54 + 12] & 255) << 5)) & 8191;
                    iArr4[i55] = 4096 - iArr4[i55];
                    iArr4[i60] = 4096 - iArr4[i60];
                    iArr4[i63] = 4096 - iArr4[i63];
                    iArr4[i66] = 4096 - iArr4[i66];
                    iArr4[i69] = 4096 - iArr4[i69];
                    iArr4[i72] = 4096 - iArr4[i72];
                    iArr4[i75] = 4096 - iArr4[i75];
                    iArr4[i78] = 4096 - iArr4[i78];
                    i53++;
                    i51 = i57;
                }
                i51++;
            }
            c8642l2.m17795O(bArrM2659t);
            C0009b c0009b2 = new C0009b(c4543i);
            for (int i79 = 0; i79 < c0076dArr4.length; i79++) {
                System.arraycopy((int[]) c0076dArr4[i79].f178b, 0, (int[]) ((C0076d[]) c0009b2.f33b)[i79].f178b, 0, 256);
            }
            i11 = 0;
            c0009b2.m23H();
            c8642l2.m17796Q(c4208e3, c0009b2);
            c4208e3.m11667Z();
            c4208e3.m11664U();
            int i80 = 0;
            while (true) {
                C0076d[] c0076dArr6 = (C0076d[]) c4208e3.f21324b;
                if (i80 >= c0076dArr6.length) {
                    break;
                }
                C0076d c0076d5 = c0076dArr6[i80];
                C0076d c0076d6 = c0076dArr5[i80];
                for (int i81 = 0; i81 < 256; i81++) {
                    int[] iArr5 = (int[]) c0076d5.f178b;
                    iArr5[i81] = iArr5[i81] + ((int[]) c0076d6.f178b)[i81];
                }
                c0076d5.getClass();
                i80++;
            }
            c4208e3.m11659O();
            c4208e3.m11666Y(c4208e4);
            c4558b.f22444L = AbstractC4560d.m11996b(c4208e3, c4543i);
            c4558b.f22445M = null;
        }
        if (c4559c != null && !AbstractC1064d.m2657r(c4558b.f22444L, AbstractC1064d.m2647h(c4559c.f22453d))) {
            throw new IllegalArgumentException("passed in public key does not match private values");
        }
        c4558b.f22446Q = c4558b.f22445M == null ? 2 : i11;
    }

    public final byte[] getEncoded() {
        return AbstractC1064d.m2655p(new byte[][]{this.f22447c, this.f22448d, this.f22449e, this.f22450f, this.f22451s, this.f22443H});
    }
}
