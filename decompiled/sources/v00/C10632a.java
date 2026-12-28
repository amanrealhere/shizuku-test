package v00;

import a50.AbstractC0117d;
import c10.C1358j0;
import com.samsung.android.sdk.cover.ScoverState;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.util.Arrays;
import l00.C6489h0;

/* JADX INFO: renamed from: v00.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C10632a {

    /* JADX INFO: renamed from: q */
    public static final short[] f42469q = {5638, 15915, 23689, 28571, 31116, 32217, 32613, 32731, 32760, 32766, Short.MAX_VALUE};

    /* JADX INFO: renamed from: r */
    public static final short[] f42470r = {9142, 23462, 30338, 32361, 32725, 32765, Short.MAX_VALUE};

    /* JADX INFO: renamed from: a */
    public final int f42471a;

    /* JADX INFO: renamed from: b */
    public final int f42472b;

    /* JADX INFO: renamed from: c */
    public final int f42473c;

    /* JADX INFO: renamed from: d */
    public final int f42474d;

    /* JADX INFO: renamed from: e */
    public final int f42475e;

    /* JADX INFO: renamed from: f */
    public final int f42476f;

    /* JADX INFO: renamed from: g */
    public final short[] f42477g;

    /* JADX INFO: renamed from: h */
    public final int f42478h;

    /* JADX INFO: renamed from: i */
    public final int f42479i;

    /* JADX INFO: renamed from: j */
    public final int f42480j;

    /* JADX INFO: renamed from: k */
    public final int f42481k;

    /* JADX INFO: renamed from: l */
    public final int f42482l;

    /* JADX INFO: renamed from: m */
    public final int f42483m;

    /* JADX INFO: renamed from: n */
    public final int f42484n;

    /* JADX INFO: renamed from: o */
    public final C6489h0 f42485o;

    /* JADX INFO: renamed from: p */
    public final AbstractC0117d f42486p;

    public C10632a(int i11, int i12, boolean z9, boolean z11) {
        this.f42472b = i11;
        int i13 = SpenSettingSelectionInfo.FIND_TYPE_LINK;
        this.f42471a = SpenSettingSelectionInfo.FIND_TYPE_LINK;
        this.f42473c = i12;
        int i14 = i12 * 64;
        int i15 = z11 ? i12 * 128 : i14;
        int i16 = i14 / 8;
        this.f42478h = i16;
        this.f42479i = i15 / 8;
        this.f42480j = i16;
        this.f42481k = i16;
        this.f42482l = i16;
        this.f42483m = i16;
        int i17 = z11 ? i16 * 2 : 0;
        this.f42484n = i17;
        int i18 = (i11 * 128) / 8;
        this.f42476f = 128 + i18 + i17;
        int i19 = i18 + 16;
        this.f42475e = i19;
        this.f42474d = (16 * i11) + i16 + i19 + i16;
        this.f42477g = i11 == 976 ? f42469q : f42470r;
        this.f42485o = new C6489h0(256);
        this.f42486p = z9 ? new C10633b(i11, i13, 0) : new C10633b(i11, i13, 1);
    }

    /* JADX INFO: renamed from: b */
    public static C10632a m19945b(C1358j0 c1358j0) {
        return new C10632a(c1358j0.f5550b, c1358j0.f5551c, c1358j0.f5553e, c1358j0.f5552d);
    }

    /* JADX INFO: renamed from: e */
    public static short[] m19946e(short[] sArr, int i11) {
        short[] sArr2 = new short[i11 * 8];
        for (int i12 = 0; i12 < i11; i12++) {
            for (int i13 = 0; i13 < 8; i13++) {
                sArr2[(i12 * 8) + i13] = sArr[(i13 * i11) + i12];
            }
        }
        return sArr2;
    }

    /* JADX INFO: renamed from: a */
    public final short[] m19947a(byte[] bArr) {
        int i11;
        short[] sArr = new short[64];
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < 8; i14++) {
            for (int i15 = 0; i15 < 8; i15++) {
                int i16 = 0;
                int i17 = 0;
                while (true) {
                    i11 = this.f42473c;
                    if (i16 < i11) {
                        i17 += (1 & (bArr[i12] >>> i13)) << i16;
                        int i18 = i13 + 1;
                        i12 += i18 >>> 3;
                        i13 = i18 & 7;
                        i16++;
                    }
                }
                sArr[(i14 * 8) + i15] = (short) ((this.f42471a / (1 << i11)) * i17);
            }
        }
        return sArr;
    }

    /* JADX INFO: renamed from: c */
    public final short[] m19948c(short[] sArr, short[] sArr2, int i11, int i12) {
        int i13 = this.f42471a - 1;
        short[] sArr3 = new short[i11 * i12];
        for (int i14 = 0; i14 < i11; i14++) {
            for (int i15 = 0; i15 < i12; i15++) {
                int i16 = (i14 * i12) + i15;
                sArr3[i16] = (short) ((sArr[i16] + sArr2[i16]) & i13);
            }
        }
        return sArr3;
    }

    /* JADX INFO: renamed from: d */
    public final short[] m19949d(short[] sArr, int i11, int i12, short[] sArr2, int i13) {
        int i14 = this.f42471a - 1;
        short[] sArr3 = new short[i11 * i13];
        int[] iArr = new int[i13];
        for (int i15 = 0; i15 < i11; i15++) {
            Arrays.fill(iArr, 0);
            int i16 = i15 * i12;
            for (int i17 = 0; i17 < i12; i17++) {
                short s5 = sArr[i16 + i17];
                int i18 = i17 * i13;
                for (int i19 = 0; i19 < i13; i19++) {
                    iArr[i19] = (sArr2[i18 + i19] * s5) + iArr[i19];
                }
            }
            int i21 = i15 * i13;
            for (int i22 = 0; i22 < i13; i22++) {
                sArr3[i21 + i22] = (short) (iArr[i22] & i14);
            }
        }
        return sArr3;
    }

    /* JADX INFO: renamed from: f */
    public final byte[] m19950f(short[] sArr) {
        int length = sArr.length;
        int i11 = (16 * length) / 8;
        byte[] bArr = new byte[i11];
        short s5 = 0;
        short s6 = 0;
        byte b9 = 0;
        short s11 = 0;
        while (s5 < i11 && (s6 < length || (s6 == length && b9 > 0))) {
            byte b11 = 0;
            while (b11 < 8) {
                int i12 = 8 - b11;
                int iMin = Math.min(i12, (int) b9);
                int i13 = b9 - iMin;
                bArr[s5] = (byte) (bArr[s5] + (((byte) (((short) ((1 << iMin) - 1)) & (s11 >> i13))) << (i12 - iMin)));
                b11 = (byte) (b11 + iMin);
                b9 = (byte) i13;
                if (b9 == 0) {
                    if (s6 >= length) {
                        break;
                    }
                    short s12 = sArr[s6];
                    s6 = (short) (s6 + 1);
                    s11 = s12;
                    b9 = (byte) 16;
                }
            }
            if (b11 == 8) {
                s5 = (short) (s5 + 1);
            }
        }
        return bArr;
    }

    /* JADX INFO: renamed from: g */
    public final short[] m19951g(short[] sArr, int i11, int i12, int i13) {
        int i14 = i12 * i13;
        short[] sArr2 = new short[i14];
        for (int i15 = 0; i15 < i14; i15++) {
            short s5 = sArr[i11 + i15];
            int i16 = (65535 & s5) >>> 1;
            int i17 = s5 & 1;
            int i18 = 0;
            int i19 = 0;
            while (true) {
                short[] sArr3 = this.f42477g;
                if (i18 < sArr3.length - 1) {
                    i19 += (sArr3[i18] - i16) >>> 31;
                    i18++;
                }
            }
            sArr2[i15] = (short) (((-i17) ^ i19) + i17);
        }
        return sArr2;
    }

    /* JADX INFO: renamed from: h */
    public final short[] m19952h(int i11, int i12, byte[] bArr) {
        int i13 = i11 * i12;
        short[] sArr = new short[i13];
        short s5 = 0;
        short s6 = 0;
        byte b9 = 0;
        byte b11 = 0;
        while (s5 < i13 && (s6 < bArr.length || (s6 == bArr.length && b9 > 0))) {
            byte b12 = 0;
            while (b12 < 16) {
                int iMin = Math.min(16 - b12, (int) b9);
                short s11 = (short) (((1 << iMin) - 1) & 65535);
                sArr[s5] = (short) (65535 & ((sArr[s5] & 65535) + ((((byte) ((((b11 & 255) >>> ((b9 & 255) - iMin)) & (s11 & 65535)) & ScoverState.TYPE_NFC_SMART_COVER)) & 255) << ((16 - (b12 & 255)) - iMin))));
                b12 = (byte) (b12 + iMin);
                b9 = (byte) (b9 - iMin);
                b11 = (byte) (b11 & (~(s11 << b9)));
                if (b9 == 0) {
                    if (s6 >= bArr.length) {
                        break;
                    }
                    byte b13 = bArr[s6];
                    s6 = (short) (s6 + 1);
                    b11 = b13;
                    b9 = 8;
                }
            }
            if (b12 == 16) {
                s5 = (short) (s5 + 1);
            }
        }
        return sArr;
    }
}
