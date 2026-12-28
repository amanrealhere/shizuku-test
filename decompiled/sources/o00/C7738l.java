package o00;

import android.R;
import b50.AbstractC1064d;
import c10.C1388t0;
import com.arcsoft.libarccommon.parameters.ASVLOFFSCREEN;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.OCDHelperConstant;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import com.samsung.android.spen.pen.engine.writingview.SpenWritingView;
import h00.AbstractC5254o;
import h00.C5231c0;
import h00.C5248l;
import h00.C5258q;
import h00.EnumC5244j;
import h00.InterfaceC5232d;
import h00.InterfaceC5238g;
import net.zetetic.database.sqlcipher.SQLiteDatabase;
import p257k3.AbstractC6317a;

/* JADX INFO: renamed from: o00.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C7738l extends AbstractC7736k implements InterfaceC5232d {

    /* JADX INFO: renamed from: V1 */
    public static final short[] f32360V1 = {128, 64, 32, 16, 8, 4, 2, 1};

    /* JADX INFO: renamed from: h2 */
    public static final int[] f32361h2 = {8388608, OCDHelperConstant.TEMP_TO_CHECK_OBJECT_CAPTURE, 2097152, SpenSettingSelectionInfo.FIND_TYPE_MATH, SpenSettingSelectionInfo.FIND_TYPE_PLOT, SpenSettingSelectionInfo.FIND_TYPE_UNKNOWN, SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH, SpenSettingSelectionInfo.FIND_TYPE_LINK, SpenSettingSelectionInfo.FIND_TYPE_VIDEO, 16384, SpenSettingSelectionInfo.FIND_TYPE_PAINTING, SpenSettingSelectionInfo.FIND_TYPE_WEB, SpenSettingSelectionInfo.FIND_TYPE_TABLE, SpenSettingSelectionInfo.FIND_TYPE_FORMULA, 512, 256, 128, 64, 32, 16, 8, 4, 2, 1};

    /* JADX INFO: renamed from: i2 */
    public static final byte[] f32362i2 = {56, 48, 40, 32, 24, 16, 8, 0, 57, 49, 41, 33, 25, 17, 9, 1, 58, 50, 42, 34, 26, 18, 10, 2, 59, 51, 43, 35, 62, 54, 46, 38, 30, 22, 14, 6, 61, 53, 45, 37, 29, 21, 13, 5, 60, 52, 44, 36, 28, 20, 12, 4, 27, 19, 11, 3};

    /* JADX INFO: renamed from: j2 */
    public static final byte[] f32363j2 = {1, 2, 4, 6, 8, 10, 12, 14, 15, 17, 19, 21, 23, 25, 27, 28};

    /* JADX INFO: renamed from: k2 */
    public static final byte[] f32364k2 = {13, 16, 10, 23, 0, 4, 2, 27, 14, 5, 20, 9, 22, 18, 11, 3, 25, 7, 15, 6, 26, 19, 12, 1, 40, 51, 30, 36, 46, 54, 29, 39, 50, 44, 32, 47, 43, 48, 38, 55, 33, 52, 45, 41, 49, 35, 28, 31};

    /* JADX INFO: renamed from: l2 */
    public static final int[] f32365l2 = {R.attr.transitionName, 0, SpenSettingSelectionInfo.FIND_TYPE_LINK, R.attr.fillColor, R.attr.manageSpaceActivity, 66564, 4, SpenSettingSelectionInfo.FIND_TYPE_LINK, SpenSettingSelectionInfo.FIND_TYPE_FORMULA, R.attr.transitionName, R.attr.fillColor, SpenSettingSelectionInfo.FIND_TYPE_FORMULA, 16778244, R.attr.manageSpaceActivity, SpenWritingView.CAPTURE_BACKGROUND, 4, 1028, 16778240, 16778240, 66560, 66560, R.attr.theme, R.attr.theme, 16778244, 65540, 16777220, 16777220, 65540, 0, 1028, 66564, SpenWritingView.CAPTURE_BACKGROUND, SpenSettingSelectionInfo.FIND_TYPE_LINK, R.attr.fillColor, 4, R.attr.theme, R.attr.transitionName, SpenWritingView.CAPTURE_BACKGROUND, SpenWritingView.CAPTURE_BACKGROUND, SpenSettingSelectionInfo.FIND_TYPE_FORMULA, R.attr.manageSpaceActivity, SpenSettingSelectionInfo.FIND_TYPE_LINK, 66560, 16777220, SpenSettingSelectionInfo.FIND_TYPE_FORMULA, 4, 16778244, 66564, R.attr.fillColor, 65540, R.attr.theme, 16778244, 16777220, 1028, 66564, R.attr.transitionName, 1028, 16778240, 16778240, 0, 65540, 66560, 0, R.attr.manageSpaceActivity};

    /* JADX INFO: renamed from: m2 */
    public static final int[] f32366m2 = {-2146402272, -2147450880, SpenSettingSelectionInfo.FIND_TYPE_VIDEO, 1081376, SpenSettingSelectionInfo.FIND_TYPE_MATH, 32, -2146435040, -2147450848, -2147483616, -2146402272, -2146402304, Integer.MIN_VALUE, -2147450880, SpenSettingSelectionInfo.FIND_TYPE_MATH, 32, -2146435040, 1081344, 1048608, -2147450848, 0, Integer.MIN_VALUE, SpenSettingSelectionInfo.FIND_TYPE_VIDEO, 1081376, -2146435072, 1048608, -2147483616, 0, 1081344, 32800, -2146402304, -2146435072, 32800, 0, 1081376, -2146435040, SpenSettingSelectionInfo.FIND_TYPE_MATH, -2147450848, -2146435072, -2146402304, SpenSettingSelectionInfo.FIND_TYPE_VIDEO, -2146435072, -2147450880, 32, -2146402272, 1081376, 32, SpenSettingSelectionInfo.FIND_TYPE_VIDEO, Integer.MIN_VALUE, 32800, -2146402304, SpenSettingSelectionInfo.FIND_TYPE_MATH, -2147483616, 1048608, -2147450848, -2147483616, 1048608, 1081344, 0, -2147450880, 32800, Integer.MIN_VALUE, -2146435040, -2146402272, 1081344};

    /* JADX INFO: renamed from: n2 */
    public static final int[] f32367n2 = {520, 134349312, 0, 134348808, 134218240, 0, 131592, 134218240, 131080, 134217736, 134217736, SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH, 134349320, 131080, 134348800, 520, 134217728, 8, 134349312, 512, 131584, 134348800, 134348808, 131592, 134218248, 131584, SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH, 134218248, 8, 134349320, 512, 134217728, 134349312, 134217728, 131080, 520, SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH, 134349312, 134218240, 0, 512, 131080, 134349320, 134218240, 134217736, 512, 0, 134348808, 134218248, SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH, 134217728, 134349320, 8, 131592, 131584, 134217736, 134348800, 134218248, 520, 134348800, 131592, 8, 134348808, 131584};

    /* JADX INFO: renamed from: o2 */
    public static final int[] f32368o2 = {8396801, 8321, 8321, 128, 8396928, 8388737, 8388609, 8193, 0, 8396800, 8396800, 8396929, 129, 0, 8388736, 8388609, 1, SpenSettingSelectionInfo.FIND_TYPE_PAINTING, 8388608, 8396801, 128, 8388608, 8193, 8320, 8388737, 1, 8320, 8388736, SpenSettingSelectionInfo.FIND_TYPE_PAINTING, 8396928, 8396929, 129, 8388736, 8388609, 8396800, 8396929, 129, 0, 0, 8396800, 8320, 8388736, 8388737, 1, 8396801, 8321, 8321, 128, 8396929, 129, 1, SpenSettingSelectionInfo.FIND_TYPE_PAINTING, 8388609, 8193, 8396928, 8388737, 8193, 8320, 8388608, 8396801, 128, 8388608, SpenSettingSelectionInfo.FIND_TYPE_PAINTING, 8396928};

    /* JADX INFO: renamed from: p2 */
    public static final int[] f32369p2 = {256, 34078976, 34078720, 1107296512, SpenSettingSelectionInfo.FIND_TYPE_PLOT, 256, 1073741824, 34078720, 1074266368, SpenSettingSelectionInfo.FIND_TYPE_PLOT, 33554688, 1074266368, 1107296512, 1107820544, 524544, 1073741824, 33554432, 1074266112, 1074266112, 0, 1073742080, 1107820800, 1107820800, 33554688, 1107820544, 1073742080, 0, 1107296256, 34078976, 33554432, 1107296256, 524544, SpenSettingSelectionInfo.FIND_TYPE_PLOT, 1107296512, 256, 33554432, 1073741824, 34078720, 1107296512, 1074266368, 33554688, 1073741824, 1107820544, 34078976, 1074266368, 256, 33554432, 1107820544, 1107820800, 524544, 1107296256, 1107820800, 34078720, 0, 1074266112, 1107296256, 524544, 33554688, 1073742080, SpenSettingSelectionInfo.FIND_TYPE_PLOT, 0, 1074266112, 34078976, 1073742080};

    /* JADX INFO: renamed from: q2 */
    public static final int[] f32370q2 = {536870928, 541065216, 16384, 541081616, 541065216, 16, 541081616, OCDHelperConstant.TEMP_TO_CHECK_OBJECT_CAPTURE, 536887296, 4210704, OCDHelperConstant.TEMP_TO_CHECK_OBJECT_CAPTURE, 536870928, 4194320, 536887296, SQLiteDatabase.ENABLE_WRITE_AHEAD_LOGGING, 16400, 0, 4194320, 536887312, 16384, 4210688, 536887312, 16, 541065232, 541065232, 0, 4210704, 541081600, 16400, 4210688, 541081600, SQLiteDatabase.ENABLE_WRITE_AHEAD_LOGGING, 536887296, 16, 541065232, 4210688, 541081616, OCDHelperConstant.TEMP_TO_CHECK_OBJECT_CAPTURE, 16400, 536870928, OCDHelperConstant.TEMP_TO_CHECK_OBJECT_CAPTURE, 536887296, SQLiteDatabase.ENABLE_WRITE_AHEAD_LOGGING, 16400, 536870928, 541081616, 4210688, 541065216, 4210704, 541081600, 0, 541065232, 16, 16384, 541065216, 4210704, 16384, 4194320, 536887312, 0, 541081600, SQLiteDatabase.ENABLE_WRITE_AHEAD_LOGGING, 4194320, 536887312};

    /* JADX INFO: renamed from: r2 */
    public static final int[] f32371r2 = {2097152, 69206018, 67110914, 0, SpenSettingSelectionInfo.FIND_TYPE_TABLE, 67110914, 2099202, 69208064, 69208066, 2097152, 0, 67108866, 2, 67108864, 69206018, ASVLOFFSCREEN.ASVL_PAF_NV21, 67110912, 2099202, 2097154, 67110912, 67108866, 69206016, 69208064, 2097154, 69206016, SpenSettingSelectionInfo.FIND_TYPE_TABLE, ASVLOFFSCREEN.ASVL_PAF_NV21, 69208066, 2099200, 2, 67108864, 2099200, 67108864, 2099200, 2097152, 67110914, 67110914, 69206018, 69206018, 2, 2097154, 67108864, 67110912, 2097152, 69208064, ASVLOFFSCREEN.ASVL_PAF_NV21, 2099202, 69208064, ASVLOFFSCREEN.ASVL_PAF_NV21, 67108866, 69208066, 69206016, 2099200, 0, 2, 69208066, 0, 2099202, 69206016, SpenSettingSelectionInfo.FIND_TYPE_TABLE, 67108866, 67110912, SpenSettingSelectionInfo.FIND_TYPE_TABLE, 2097154};

    /* JADX INFO: renamed from: s2 */
    public static final int[] f32372s2 = {268439616, SpenSettingSelectionInfo.FIND_TYPE_WEB, SpenSettingSelectionInfo.FIND_TYPE_UNKNOWN, 268701760, 268435456, 268439616, 64, 268435456, 262208, 268697600, 268701760, 266240, 268701696, 266304, SpenSettingSelectionInfo.FIND_TYPE_WEB, 64, 268697600, 268435520, 268439552, 4160, 266240, 262208, 268697664, 268701696, 4160, 0, 0, 268697664, 268435520, 268439552, 266304, SpenSettingSelectionInfo.FIND_TYPE_UNKNOWN, 266304, SpenSettingSelectionInfo.FIND_TYPE_UNKNOWN, 268701696, SpenSettingSelectionInfo.FIND_TYPE_WEB, 64, 268697664, SpenSettingSelectionInfo.FIND_TYPE_WEB, 266304, 268439552, 64, 268435520, 268697600, 268697664, 268435456, SpenSettingSelectionInfo.FIND_TYPE_UNKNOWN, 268439616, 0, 268701760, 262208, 268435520, 268697600, 268439552, 268439616, 0, 268701760, 266240, 266240, 4160, 4160, 262208, 268435456, 268701696};

    /* JADX INFO: renamed from: Z */
    public int[] f32373Z = null;

    public C7738l() {
        ((C5248l) AbstractC5254o.f24436e.get()).getClass();
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: a */
    public final void mo11668a(boolean z9, InterfaceC5238g interfaceC5238g) {
        if (!(interfaceC5238g instanceof C1388t0)) {
            throw new IllegalArgumentException(AbstractC6317a.m14166j(interfaceC5238g, "invalid parameter passed to DES init - "));
        }
        byte[] bArr = ((C1388t0) interfaceC5238g).f5653a;
        if (bArr.length > 8) {
            throw new IllegalArgumentException("DES key too long - should be 8 bytes");
        }
        this.f32373Z = mo16361d(bArr, z9);
        if (interfaceC5238g instanceof EnumC5244j) {
            throw new IllegalArgumentException("params should not be CryptoServicePurpose");
        }
        ((C5248l) AbstractC5254o.f24436e.get()).getClass();
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: b */
    public final String mo11669b() {
        return "DES";
    }

    @Override // o00.AbstractC7736k
    /* JADX INFO: renamed from: c */
    public final void mo16360c(int[] iArr, byte[] bArr, int i11, byte[] bArr2, int i12) {
        int iM2643d = AbstractC1064d.m2643d(i11, bArr);
        int iM2643d2 = AbstractC1064d.m2643d(i11 + 4, bArr);
        int i13 = ((iM2643d >>> 4) ^ iM2643d2) & 252645135;
        int i14 = iM2643d2 ^ i13;
        int i15 = (i13 << 4) ^ iM2643d;
        int i16 = ((i15 >>> 16) ^ i14) & 65535;
        int i17 = i14 ^ i16;
        int i18 = i15 ^ (i16 << 16);
        int i19 = ((i17 >>> 2) ^ i18) & 858993459;
        int i21 = i18 ^ i19;
        int i22 = i17 ^ (i19 << 2);
        int i23 = ((i22 >>> 8) ^ i21) & 16711935;
        int i24 = i21 ^ i23;
        int i25 = i22 ^ (i23 << 8);
        int i26 = (i25 >>> 31) | (i25 << 1);
        int i27 = (i24 ^ i26) & (-1431655766);
        int i28 = i24 ^ i27;
        int i29 = i26 ^ i27;
        int i31 = (i28 >>> 31) | (i28 << 1);
        for (int i32 = 0; i32 < 8; i32++) {
            int i33 = i32 * 4;
            int i34 = ((i29 << 28) | (i29 >>> 4)) ^ iArr[i33];
            int[] iArr2 = f32371r2;
            int i35 = iArr2[i34 & 63];
            int[] iArr3 = f32369p2;
            int i36 = i35 | iArr3[(i34 >>> 8) & 63];
            int[] iArr4 = f32367n2;
            int i37 = i36 | iArr4[(i34 >>> 16) & 63];
            int[] iArr5 = f32365l2;
            int i38 = iArr5[(i34 >>> 24) & 63] | i37;
            int i39 = iArr[i33 + 1] ^ i29;
            int[] iArr6 = f32372s2;
            int i41 = i38 | iArr6[i39 & 63];
            int[] iArr7 = f32370q2;
            int i42 = i41 | iArr7[(i39 >>> 8) & 63];
            int[] iArr8 = f32368o2;
            int i43 = i42 | iArr8[(i39 >>> 16) & 63];
            int[] iArr9 = f32366m2;
            i31 ^= i43 | iArr9[(i39 >>> 24) & 63];
            int i44 = ((i31 << 28) | (i31 >>> 4)) ^ iArr[i33 + 2];
            int i45 = iArr5[(i44 >>> 24) & 63] | iArr2[i44 & 63] | iArr3[(i44 >>> 8) & 63] | iArr4[(i44 >>> 16) & 63];
            int i46 = iArr[i33 + 3] ^ i31;
            i29 ^= (((i45 | iArr6[i46 & 63]) | iArr7[(i46 >>> 8) & 63]) | iArr8[(i46 >>> 16) & 63]) | iArr9[(i46 >>> 24) & 63];
        }
        int i47 = (i29 >>> 1) | (i29 << 31);
        int i48 = (i31 ^ i47) & (-1431655766);
        int i49 = i31 ^ i48;
        int i51 = i47 ^ i48;
        int i52 = (i49 >>> 1) | (i49 << 31);
        int i53 = ((i52 >>> 8) ^ i51) & 16711935;
        int i54 = i51 ^ i53;
        int i55 = i52 ^ (i53 << 8);
        int i56 = ((i55 >>> 2) ^ i54) & 858993459;
        int i57 = i54 ^ i56;
        int i58 = i55 ^ (i56 << 2);
        int i59 = ((i57 >>> 16) ^ i58) & 65535;
        int i60 = i58 ^ i59;
        int i61 = i57 ^ (i59 << 16);
        int i62 = ((i61 >>> 4) ^ i60) & 252645135;
        AbstractC1064d.m2615C(i61 ^ (i62 << 4), i12, bArr2);
        AbstractC1064d.m2615C(i60 ^ i62, i12 + 4, bArr2);
    }

    @Override // o00.AbstractC7736k
    /* JADX INFO: renamed from: d */
    public final int[] mo16361d(byte[] bArr, boolean z9) {
        byte[] bArr2;
        int i11;
        int[] iArr = new int[32];
        boolean[] zArr = new boolean[56];
        boolean[] zArr2 = new boolean[56];
        int i12 = 0;
        while (true) {
            boolean z11 = true;
            if (i12 >= 56) {
                break;
            }
            byte b9 = f32362i2[i12];
            if ((f32360V1[b9 & 7] & bArr[b9 >>> 3]) == 0) {
                z11 = false;
            }
            zArr[i12] = z11;
            i12++;
        }
        for (int i13 = 0; i13 < 16; i13++) {
            int i14 = z9 ? i13 << 1 : (15 - i13) << 1;
            int i15 = i14 + 1;
            iArr[i15] = 0;
            iArr[i14] = 0;
            int i16 = 0;
            while (true) {
                bArr2 = f32363j2;
                if (i16 >= 28) {
                    break;
                }
                int i17 = bArr2[i13] + i16;
                if (i17 < 28) {
                    zArr2[i16] = zArr[i17];
                } else {
                    zArr2[i16] = zArr[i17 - 28];
                }
                i16++;
            }
            for (i11 = 28; i11 < 56; i11++) {
                int i18 = bArr2[i13] + i11;
                if (i18 < 56) {
                    zArr2[i11] = zArr[i18];
                } else {
                    zArr2[i11] = zArr[i18 - 28];
                }
            }
            for (int i19 = 0; i19 < 24; i19++) {
                byte[] bArr3 = f32364k2;
                boolean z12 = zArr2[bArr3[i19]];
                int[] iArr2 = f32361h2;
                if (z12) {
                    iArr[i14] = iArr[i14] | iArr2[i19];
                }
                if (zArr2[bArr3[i19 + 24]]) {
                    iArr[i15] = iArr[i15] | iArr2[i19];
                }
            }
        }
        for (int i21 = 0; i21 != 32; i21 += 2) {
            int i22 = iArr[i21];
            int i23 = i21 + 1;
            int i24 = iArr[i23];
            iArr[i21] = ((16515072 & i24) >>> 10) | ((i22 & 16515072) << 6) | ((i22 & 4032) << 10) | ((i24 & 4032) >>> 6);
            iArr[i23] = ((i22 & 63) << 16) | ((i22 & 258048) << 12) | ((258048 & i24) >>> 4) | (i24 & 63);
        }
        return iArr;
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: p */
    public final int mo11673p() {
        return 8;
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: q */
    public final int mo11674q(byte[] bArr, byte[] bArr2, int i11, int i12) {
        int[] iArr = this.f32373Z;
        if (iArr == null) {
            throw new IllegalStateException("DES engine not initialised");
        }
        if (i11 + 8 > bArr.length) {
            throw new C5258q("input buffer too short");
        }
        if (i12 + 8 > bArr2.length) {
            throw new C5231c0("output buffer too short");
        }
        mo16360c(iArr, bArr, i11, bArr2, i12);
        return 8;
    }

    @Override // h00.InterfaceC5232d
    public final void reset() {
    }
}
