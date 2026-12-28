package g50;

import ac.C0222h;
import com.samsung.android.imagetranslation.common.Config;
import com.samsung.android.lvmmanager.utils.LvmCommonValues;
import com.samsung.android.motionphoto.utils.p066ex.Constants;
import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.sdk.cover.ScoverState;
import com.samsung.android.sivs.p073ai.sdkcommon.language.LlmServiceConst;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.io.IOException;

/* JADX INFO: renamed from: g50.d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5074d {

    /* JADX INFO: renamed from: a */
    public static final int[] f23823a = {0, 0, 0, 0, 0, 0, 0, 0, 0, 4, 4, 0, 0, 4, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 8, 12, 16, 12, 12, 20, 12, 16, 24, 28, 12, 12, 32, 12, 36, 12, 44, 44, 44, 44, 44, 44, 44, 44, 44, 44, 32, 32, 24, 40, 28, 12, 12, 48, 52, 52, 52, 48, 52, 52, 52, 48, 52, 52, 52, 52, 52, 48, 52, 52, 52, 52, 52, 48, 52, 52, 52, 52, 52, 24, 12, 28, 12, 12, 12, 56, 60, 60, 60, 56, 60, 60, 60, 56, 60, 60, 60, 60, 60, 56, 60, 60, 60, 60, 60, 56, 60, 60, 60, 60, 60, 24, 12, 28, 12, 0, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 1, 1, 1, 1, 1, 1, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 1, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 0, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 
    40, 40, 40, 40, 40, 40, 40, 40, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 56, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4, 5, 5, 5, 5, 6, 6, 6, 6, 7, 7, 7, 7, 8, 8, 8, 8, 9, 9, 9, 9, 10, 10, 10, 10, 11, 11, 11, 11, 12, 12, 12, 12, 13, 13, 13, 13, 14, 14, 14, 14, 15, 15, 15, 15, 16, 16, 16, 16, 17, 17, 17, 17, 18, 18, 18, 18, 19, 19, 19, 19, 20, 20, 20, 20, 21, 21, 21, 21, 22, 22, 22, 22, 23, 23, 23, 23, 24, 24, 24, 24, 25, 25, 25, 25, 26, 26, 26, 26, 27, 27, 27, 27, 28, 28, 28, 28, 29, 29, 29, 29, 30, 30, 30, 30, 31, 31, 31, 31, 32, 32, 32, 32, 33, 33, 33, 33, 34, 34, 34, 34, 35, 35, 35, 35, 36, 36, 36, 36, 37, 37, 37, 37, 38, 38, 38, 38, 39, 39, 39, 39, 40, 40, 40, 40, 41, 41, 41, 41, 42, 42, 42, 42, 43, 43, 43, 43, 44, 44, 44, 44, 45, 45, 45, 45, 46, 46, 46, 46, 47, 47, 47, 47, 48, 48, 48, 48, 49, 49, 49, 49, 50, 50, 50, 50, 51, 51, 51, 51, 52, 52, 52, 52, 53, 53, 53, 53, 54, 54, 54, 54, 55, 55, 55, 55, 56, 56, 56, 56, 57, 57, 57, 57, 58, 58, 58, 58, 59, 59, 59, 59, 60, 60, 60, 60, 61, 61, 61, 61, 62, 62, 62, 62, 63, 63, 63, 63, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};

    /* JADX INFO: renamed from: b */
    public static final int[] f23824b = {SpenSettingSelectionInfo.FIND_TYPE_FORMULA, LvmCommonValues.INPUT_MAJOR_LENGTH, Constants.XMP_RESERVED_SIZE, LvmCommonValues.INPUT_MAJOR_LENGTH, 0, 256, 768, 512};

    /* JADX INFO: renamed from: c */
    public static final int[] f23825c = {1, 2, 3, 4, 0, 5, 17, 6, 16, 7, 8, 9, 10, 11, 12, 13, 14, 15};

    /* JADX INFO: renamed from: d */
    public static final int[] f23826d = {3, 2, 1, 0, 3, 3, 3, 3, 3, 3, 2, 2, 2, 2, 2, 2};

    /* JADX INFO: renamed from: e */
    public static final int[] f23827e = {0, 0, 0, 0, -1, 1, -2, 2, -3, 3, -1, 1, -2, 2, -3, 3};

    /* JADX INFO: renamed from: f */
    public static final int[] f23828f = {SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH, 131076, 131075, 196610, SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH, 131076, 131075, 262145, SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH, 131076, 131075, 196610, SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH, 131076, 131075, 262149};

    /* JADX INFO: renamed from: g */
    public static final int[] f23829g = {0, 0, 0, 0, 0, SpenSettingSelectionInfo.FIND_TYPE_WEB, 9216, 21504, 35840, 44032, 53248, 63488, 74752, 87040, 93696, 100864, 104704, 106752, 108928, 113536, 115968, 118528, 119872, 121280, 122016};

    /* JADX INFO: renamed from: h */
    public static final int[] f23830h = {0, 0, 0, 0, 10, 10, 11, 11, 10, 10, 10, 10, 10, 9, 9, 8, 7, 7, 8, 7, 7, 6, 6, 5, 5};

    /* JADX INFO: renamed from: i */
    public static final int[] f23831i = {1, 5, 9, 13, 17, 25, 33, 41, 49, 65, 81, 97, 113, 145, 177, 209, 241, 305, 369, 497, 753, 1265, 2289, 4337, 8433, 16625};

    /* JADX INFO: renamed from: j */
    public static final int[] f23832j = {2, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4, 5, 5, 5, 5, 6, 6, 7, 8, 9, 10, 11, 12, 13, 24};

    /* JADX INFO: renamed from: k */
    public static final int[] f23833k = {0, 1, 2, 3, 4, 5, 6, 8, 10, 14, 18, 26, 34, 50, 66, 98, MOCRLang.THAI, 194, 322, 578, 1090, 2114, 6210, 22594};

    /* JADX INFO: renamed from: l */
    public static final int[] f23834l = {0, 0, 0, 0, 0, 0, 1, 1, 2, 2, 3, 3, 4, 4, 5, 5, 6, 7, 8, 9, 10, 12, 14, 24};

    /* JADX INFO: renamed from: m */
    public static final int[] f23835m = {2, 3, 4, 5, 6, 7, 8, 9, 10, 12, 14, 18, 22, 30, 38, 54, 70, LlmServiceConst.Error.Code.DEVICE_INIT_ERROR, 134, 198, 326, 582, 1094, 2118};

    /* JADX INFO: renamed from: n */
    public static final int[] f23836n = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 2, 2, 3, 3, 4, 4, 5, 5, 6, 7, 8, 9, 10, 24};

    /* JADX INFO: renamed from: o */
    public static final int[] f23837o = {0, 0, 8, 8, 0, 16, 8, 16, 16};

    /* JADX INFO: renamed from: p */
    public static final int[] f23838p = {0, 8, 0, 8, 16, 0, 16, 8, 16};

    /* JADX INFO: renamed from: q */
    public static final byte[] f23839q = new byte[SpenSettingSelectionInfo.FIND_TYPE_FORMULA];

    /* JADX INFO: renamed from: r */
    public static final int[] f23840r = new int[SpenSettingSelectionInfo.FIND_TYPE_FORMULA];

    /* JADX INFO: renamed from: a */
    public static void m12537a(int i11, int i12, int[] iArr, int[] iArr2, int i13) {
        int i14;
        int i15;
        int i16;
        int[] iArr3 = new int[i13];
        int[] iArr4 = new int[16];
        int[] iArr5 = new int[16];
        int i17 = 0;
        for (int i18 = 0; i18 < i13; i18++) {
            int i19 = iArr2[i18];
            iArr4[i19] = iArr4[i19] + 1;
        }
        iArr5[1] = 0;
        int i21 = 1;
        while (i21 < 15) {
            int i22 = i21 + 1;
            iArr5[i22] = iArr5[i21] + iArr4[i21];
            i21 = i22;
        }
        for (int i23 = 0; i23 < i13; i23++) {
            int i24 = iArr2[i23];
            if (i24 != 0) {
                int i25 = iArr5[i24];
                iArr5[i24] = i25 + 1;
                iArr3[i25] = i23;
            }
        }
        int i26 = 1 << i12;
        if (iArr5[15] == 1) {
            for (int i27 = 0; i27 < i26; i27++) {
                iArr[i11 + i27] = iArr3[0];
            }
            return;
        }
        int i28 = 2;
        int i29 = 2;
        int i31 = 0;
        int i32 = 1;
        while (i32 <= i12) {
            while (iArr4[i32] > 0) {
                int i33 = i11 + i17;
                int i34 = i31 + 1;
                int i35 = (i32 << 16) | iArr3[i31];
                int i36 = i26;
                do {
                    i36 -= i29;
                    iArr[i33 + i36] = i35;
                } while (i36 > 0);
                int i37 = 1 << (i32 - 1);
                while ((i17 & i37) != 0) {
                    i37 >>= 1;
                }
                i17 = (i17 & (i37 - 1)) + i37;
                iArr4[i32] = iArr4[i32] - 1;
                i31 = i34;
            }
            i32++;
            i29 <<= 1;
        }
        int i38 = i26 - 1;
        int i39 = i12 + 1;
        int i41 = -1;
        int i42 = i11;
        while (i39 <= 15) {
            while (iArr4[i39] > 0) {
                int i43 = i17 & i38;
                if (i43 != i41) {
                    int i44 = i42 + i26;
                    int i45 = 1 << (i39 - i12);
                    int i46 = i39;
                    while (i46 < 15) {
                        int i47 = i45 - iArr4[i46];
                        if (i47 <= 0) {
                            break;
                        }
                        i46++;
                        i45 = i47 << 1;
                    }
                    int i48 = i46 - i12;
                    iArr[i11 + i43] = ((i48 + i12) << 16) | ((i44 - i11) - i43);
                    i14 = i43;
                    i16 = i44;
                    i15 = 1 << i48;
                } else {
                    i14 = i41;
                    i15 = i26;
                    i16 = i42;
                }
                int i49 = i16 + (i17 >> i12);
                int i51 = i31 + 1;
                int i52 = ((i39 - i12) << 16) | iArr3[i31];
                int i53 = i15;
                do {
                    i53 -= i28;
                    iArr[i49 + i53] = i52;
                } while (i53 > 0);
                int i54 = 1 << (i39 - 1);
                while ((i17 & i54) != 0) {
                    i54 >>= 1;
                }
                i17 = (i17 & (i54 - 1)) + i54;
                iArr4[i39] = iArr4[i39] - 1;
                i26 = i15;
                i42 = i16;
                i41 = i14;
                i31 = i51;
            }
            i39++;
            i28 <<= 1;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m12538b(C5076f c5076f, int i11) {
        int i12;
        C5071a c5071a = c5076f.f23869c;
        int[] iArr = c5076f.f23882p;
        int i13 = i11 * 2;
        C5071a.m12533b(c5071a);
        int[] iArr2 = c5076f.f23871e;
        int i14 = i11 * Config.MAX_UPSCALE_LENGTH;
        int iM12543g = m12543g(iArr2, i14, c5071a);
        int[] iArr3 = c5076f.f23880n;
        int[] iArr4 = c5076f.f23872f;
        C5071a.m12533b(c5071a);
        int iM12543g2 = m12543g(iArr4, i14, c5071a);
        iArr3[i11] = C5071a.m12535d(c5071a, f23832j[iM12543g2]) + f23831i[iM12543g2];
        if (iM12543g == 1) {
            i12 = iArr[i13 + 1] + 1;
        } else {
            i12 = iM12543g == 0 ? iArr[i13] : iM12543g - 2;
        }
        int i15 = c5076f.f23881o[i11];
        if (i12 >= i15) {
            i12 -= i15;
        }
        int i16 = i13 + 1;
        iArr[i13] = iArr[i16];
        iArr[i16] = i12;
    }

    /* JADX INFO: renamed from: c */
    public static int m12539c(int i11, byte[] bArr, C5071a c5071a) {
        int iM12535d;
        C5071a.m12536e(c5071a);
        if (C5071a.m12535d(c5071a, 1) != 0) {
            int iM12535d2 = C5071a.m12535d(c5071a, 3);
            iM12535d = iM12535d2 == 0 ? 1 : C5071a.m12535d(c5071a, iM12535d2) + (1 << iM12535d2);
        } else {
            iM12535d = 0;
        }
        int i12 = iM12535d + 1;
        if (i12 == 1) {
            int i13 = 0;
            while (i13 < i11) {
                int iMin = Math.min(i13 + SpenSettingSelectionInfo.FIND_TYPE_FORMULA, i11) - i13;
                System.arraycopy(f23839q, 0, bArr, i13, iMin);
                i13 += iMin;
            }
        } else {
            int iM12535d3 = C5071a.m12535d(c5071a, 1) == 1 ? C5071a.m12535d(c5071a, 4) + 1 : 0;
            int[] iArr = new int[Config.MAX_UPSCALE_LENGTH];
            m12542f(i12 + iM12535d3, iArr, 0, c5071a);
            int i14 = 0;
            while (i14 < i11) {
                C5071a.m12536e(c5071a);
                C5071a.m12533b(c5071a);
                int iM12543g = m12543g(iArr, 0, c5071a);
                if (iM12543g == 0) {
                    bArr[i14] = 0;
                } else if (iM12543g <= iM12535d3) {
                    for (int iM12535d4 = C5071a.m12535d(c5071a, iM12543g) + (1 << iM12543g); iM12535d4 != 0; iM12535d4--) {
                        if (i14 >= i11) {
                            throw new C5073c("Corrupted context map");
                        }
                        bArr[i14] = 0;
                        i14++;
                    }
                } else {
                    bArr[i14] = (byte) (iM12543g - iM12535d3);
                }
                i14++;
            }
            if (C5071a.m12535d(c5071a, 1) == 1) {
                int[] iArr2 = new int[256];
                for (int i15 = 0; i15 < 256; i15++) {
                    iArr2[i15] = i15;
                }
                for (int i16 = 0; i16 < i11; i16++) {
                    int i17 = bArr[i16] & 255;
                    int i18 = iArr2[i17];
                    bArr[i16] = (byte) i18;
                    if (i17 != 0) {
                        while (i17 > 0) {
                            iArr2[i17] = iArr2[i17 - 1];
                            i17--;
                        }
                        iArr2[0] = i18;
                    }
                }
            }
        }
        return i12;
    }

    /* JADX INFO: renamed from: d */
    public static void m12540d(C5076f c5076f) {
        m12538b(c5076f, 0);
        int i11 = c5076f.f23882p[1];
        int i12 = i11 << 6;
        c5076f.f23842A = i12;
        c5076f.f23888v = ((int[]) c5076f.f23877k.f678d)[c5076f.f23892z[i12] & 255];
        byte b9 = c5076f.f23891y[i11];
        int[] iArr = f23824b;
        c5076f.f23844C = iArr[b9];
        c5076f.f23845D = iArr[b9 + 1];
    }

    /* JADX WARN: Code duplicated, block: B:156:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:157:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:159:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:162:0x040d  */
    /* JADX WARN: Code duplicated, block: B:166:0x044b A[LOOP:7: B:166:0x044b->B:175:0x0494, LOOP_START, PHI: r11
      0x044b: PHI (r11v66 char) = (r11v40 char), (r11v68 char) binds: [B:165:0x0449, B:175:0x0494] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:168:0x0451  */
    /* JADX WARN: Code duplicated, block: B:170:0x0458  */
    /* JADX WARN: Code duplicated, block: B:175:0x0494 A[LOOP:7: B:166:0x044b->B:175:0x0494, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:176:0x0496  */
    /* JADX WARN: Code duplicated, block: B:179:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:181:0x04b7  */
    /* JADX WARN: Code duplicated, block: B:185:0x050d A[LOOP:8: B:177:0x04a8->B:185:0x050d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:189:0x0519  */
    /* JADX WARN: Code duplicated, block: B:191:0x0522  */
    /* JADX WARN: Code duplicated, block: B:192:0x0527  */
    /* JADX WARN: Code duplicated, block: B:194:0x052b  */
    /* JADX WARN: Code duplicated, block: B:196:0x0533  */
    /* JADX WARN: Code duplicated, block: B:199:0x055a  */
    /* JADX WARN: Code duplicated, block: B:200:0x055c  */
    /* JADX WARN: Code duplicated, block: B:203:0x056f  */
    /* JADX WARN: Code duplicated, block: B:206:0x05a0  */
    /* JADX WARN: Code duplicated, block: B:207:0x05b1  */
    /* JADX WARN: Code duplicated, block: B:210:0x05b7  */
    /* JADX WARN: Code duplicated, block: B:212:0x05bd  */
    /* JADX WARN: Code duplicated, block: B:215:0x05c4  */
    /* JADX WARN: Code duplicated, block: B:218:0x05ce  */
    /* JADX WARN: Code duplicated, block: B:219:0x05d4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:220:0x05d6  */
    /* JADX WARN: Code duplicated, block: B:223:0x05e4  */
    /* JADX WARN: Code duplicated, block: B:226:0x05fb  */
    /* JADX WARN: Code duplicated, block: B:235:0x0626  */
    /* JADX WARN: Code duplicated, block: B:240:0x0655  */
    /* JADX WARN: Code duplicated, block: B:258:0x06ac  */
    /* JADX WARN: Code duplicated, block: B:400:0x0660 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:401:0x065a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:419:0x061e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:420:0x0643 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:421:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:422:? A[LOOP:6: B:233:0x0620->B:422:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:424:0x0483 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:425:0x0491 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:426:0x04fe A[SYNTHETIC] */
    /* JADX INFO: renamed from: e */
    public static void m12541e(C5076f c5076f) {
        int i11;
        int i12;
        int i13;
        int i14;
        int iM12535d;
        int i15;
        char c11;
        int i16;
        int i17;
        int iM12543g;
        int i18;
        int i19;
        int i21;
        int i22;
        int[] iArr;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int iM12543g2;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        int i38 = c5076f.f23867a;
        int[] iArr2 = c5076f.f23882p;
        C0222h c0222h = c5076f.f23879m;
        C0222h c0222h2 = c5076f.f23877k;
        C0222h c0222h3 = c5076f.f23878l;
        C5071a c5071a = c5076f.f23869c;
        int[] iArr3 = c5076f.f23880n;
        if (i38 == 0) {
            throw new IllegalStateException("Can't decompress until initialized");
        }
        if (i38 == 11) {
            throw new IllegalStateException("Can't decompress after close");
        }
        int i39 = 1;
        int i41 = c5076f.f23857P - 1;
        byte[] bArr = c5076f.f23870d;
        while (true) {
            int i42 = c5076f.f23867a;
            int i43 = i39;
            if (i42 == 10) {
                if (i42 == 10) {
                    if (c5076f.f23873g < 0) {
                        throw new C5073c("Invalid metablock length");
                    }
                    int i44 = (64 - c5071a.f23816g) & 7;
                    if (i44 != 0 && C5071a.m12535d(c5071a, i44) != 0) {
                        throw new C5073c("Corrupted padding bits");
                    }
                    C5071a.m12532a(c5071a, true);
                    return;
                }
                return;
            }
            if (i42 != 12) {
                int i45 = 4;
                switch (i42) {
                    case 1:
                        if (c5076f.f23873g < 0) {
                            throw new C5073c("Invalid metablock length");
                        }
                        if (c5076f.f23874h) {
                            c5076f.f23868b = 10;
                            c5076f.f23865X = c5076f.f23884r;
                            c5076f.f23864W = 0;
                            c5076f.f23867a = 12;
                        } else {
                            c0222h2.f677c = null;
                            c0222h2.f678d = null;
                            c0222h3.f677c = null;
                            c0222h3.f678d = null;
                            c0222h.f677c = null;
                            c0222h.f678d = null;
                            C5071a.m12536e(c5071a);
                            boolean z9 = C5071a.m12535d(c5071a, 1) == 1;
                            c5076f.f23874h = z9;
                            c5076f.f23873g = 0;
                            c5076f.f23875i = false;
                            c5076f.f23876j = false;
                            if (!z9 || C5071a.m12535d(c5071a, 1) == 0) {
                                int iM12535d2 = C5071a.m12535d(c5071a, 2) + 4;
                                if (iM12535d2 == 7) {
                                    c5076f.f23876j = true;
                                    if (C5071a.m12535d(c5071a, 1) != 0) {
                                        throw new C5073c("Corrupted reserved bit");
                                    }
                                    int iM12535d3 = C5071a.m12535d(c5071a, 2);
                                    if (iM12535d3 == 0) {
                                        i11 = 4;
                                    } else {
                                        for (int i46 = 0; i46 < iM12535d3; i46++) {
                                            int iM12535d4 = C5071a.m12535d(c5071a, 8);
                                            if (iM12535d4 == 0 && i46 + 1 == iM12535d3 && iM12535d3 > 1) {
                                                throw new C5073c("Exuberant nibble");
                                            }
                                            c5076f.f23873g = (iM12535d4 << (i46 * 8)) | c5076f.f23873g;
                                        }
                                    }
                                } else {
                                    for (int i47 = 0; i47 < iM12535d2; i47++) {
                                        int iM12535d5 = C5071a.m12535d(c5071a, 4);
                                        if (iM12535d5 == 0 && i47 + 1 == iM12535d2 && iM12535d2 > 4) {
                                            throw new C5073c("Exuberant nibble");
                                        }
                                        c5076f.f23873g = (iM12535d5 << (i47 * 4)) | c5076f.f23873g;
                                    }
                                }
                                i11 = 4;
                                c5076f.f23873g++;
                                if (!c5076f.f23874h) {
                                    c5076f.f23875i = C5071a.m12535d(c5071a, 1) == 1;
                                }
                            } else {
                                i11 = 4;
                            }
                            if (c5076f.f23873g != 0 || c5076f.f23876j) {
                                if (c5076f.f23875i || c5076f.f23876j) {
                                    int i48 = (64 - c5071a.f23816g) & 7;
                                    if (i48 != 0 && C5071a.m12535d(c5071a, i48) != 0) {
                                        throw new C5073c("Corrupted padding bits");
                                    }
                                    c5076f.f23867a = c5076f.f23876j ? i11 : 5;
                                } else {
                                    c5076f.f23867a = 2;
                                }
                                if (!c5076f.f23876j) {
                                    long j11 = c5076f.f23858Q + ((long) c5076f.f23873g);
                                    c5076f.f23858Q = j11;
                                    int i49 = c5076f.f23857P;
                                    int i51 = c5076f.f23856O;
                                    if (i49 < i51) {
                                        if (i51 > j11) {
                                            int length = ((int) j11) + c5076f.f23859R.length;
                                            while (true) {
                                                int i52 = i51 >> 1;
                                                if (i52 > length) {
                                                    i51 = i52;
                                                } else if (!c5076f.f23874h && i51 < 16384 && c5076f.f23856O >= 16384) {
                                                    i51 = 16384;
                                                }
                                            }
                                        }
                                        int i53 = c5076f.f23857P;
                                        if (i51 > i53) {
                                            byte[] bArr2 = new byte[i51 + 37];
                                            byte[] bArr3 = c5076f.f23870d;
                                            if (bArr3 != null) {
                                                System.arraycopy(bArr3, 0, bArr2, 0, i53);
                                            } else {
                                                byte[] bArr4 = c5076f.f23859R;
                                                if (bArr4.length != 0) {
                                                    int length2 = bArr4.length;
                                                    int i54 = c5076f.f23855N;
                                                    if (length2 > i54) {
                                                        int i55 = length2 - i54;
                                                        length2 = i54;
                                                        i12 = i55;
                                                    } else {
                                                        i12 = 0;
                                                    }
                                                    System.arraycopy(bArr4, i12, bArr2, 0, length2);
                                                    c5076f.f23884r = length2;
                                                    c5076f.f23860S = length2;
                                                }
                                            }
                                            c5076f.f23870d = bArr2;
                                            c5076f.f23857P = i51;
                                        }
                                    }
                                }
                            }
                        }
                        i41 = c5076f.f23857P - 1;
                        bArr = c5076f.f23870d;
                        i39 = 1;
                        break;
                        break;
                    case 2:
                        int i56 = i43;
                        int[] iArr4 = c5076f.f23872f;
                        int[] iArr5 = c5076f.f23881o;
                        int i57 = 0;
                        while (i57 < 3) {
                            if (C5071a.m12535d(c5071a, i56) != 0) {
                                int iM12535d6 = C5071a.m12535d(c5071a, 3);
                                iM12535d = iM12535d6 == 0 ? i56 : C5071a.m12535d(c5071a, iM12535d6) + (i56 << iM12535d6);
                            } else {
                                iM12535d = 0;
                            }
                            iArr5[i57] = iM12535d + 1;
                            iArr3[i57] = 268435456;
                            int i58 = iArr5[i57];
                            if (i58 > i56) {
                                int[] iArr6 = c5076f.f23871e;
                                int i59 = i57 * Config.MAX_UPSCALE_LENGTH;
                                m12542f(i58 + 2, iArr6, i59, c5071a);
                                m12542f(26, iArr4, i59, c5071a);
                                C5071a.m12533b(c5071a);
                                int iM12543g3 = m12543g(iArr4, i59, c5071a);
                                iArr3[i57] = C5071a.m12535d(c5071a, f23832j[iM12543g3]) + f23831i[iM12543g3];
                            }
                            i57++;
                            i56 = 1;
                        }
                        C5071a.m12536e(c5071a);
                        c5076f.f23851J = C5071a.m12535d(c5071a, 2);
                        int iM12535d7 = C5071a.m12535d(c5071a, 4);
                        int i60 = c5076f.f23851J;
                        int i61 = (iM12535d7 << i60) + 16;
                        c5076f.f23849H = i61;
                        c5076f.f23850I = (1 << i60) - 1;
                        int i62 = i61 + (48 << i60);
                        char c12 = 0;
                        c5076f.f23891y = new byte[iArr5[0]];
                        int i63 = 0;
                        while (true) {
                            int i64 = iArr5[c12];
                            if (i63 >= i64) {
                                int i65 = i64 << 6;
                                byte[] bArr5 = new byte[i65];
                                c5076f.f23892z = bArr5;
                                int iM12539c = m12539c(i65, bArr5, c5071a);
                                c5076f.f23887u = true;
                                int i66 = 0;
                                while (true) {
                                    if (i66 < (iArr5[0] << 6)) {
                                        i13 = i45;
                                        if (c5076f.f23892z[i66] != (i66 >> 6)) {
                                            c5076f.f23887u = false;
                                        } else {
                                            i66++;
                                            i45 = i13;
                                        }
                                    } else {
                                        i13 = i45;
                                    }
                                }
                                int i67 = iArr5[2] << 2;
                                byte[] bArr6 = new byte[i67];
                                c5076f.f23848G = bArr6;
                                int iM12539c2 = m12539c(i67, bArr6, c5071a);
                                c0222h2.f676b = 256;
                                c0222h2.f677c = new int[iM12539c * Config.MAX_UPSCALE_LENGTH];
                                c0222h2.f678d = new int[iM12539c];
                                int i68 = iArr5[1];
                                c0222h3.f676b = 704;
                                c0222h3.f677c = new int[i68 * Config.MAX_UPSCALE_LENGTH];
                                c0222h3.f678d = new int[i68];
                                c0222h.f676b = i62;
                                c0222h.f677c = new int[iM12539c2 * Config.MAX_UPSCALE_LENGTH];
                                c0222h.f678d = new int[iM12539c2];
                                C0222h.m528j(c0222h2, c5071a);
                                C0222h.m528j(c0222h3, c5071a);
                                C0222h.m528j(c0222h, c5071a);
                                c5076f.f23842A = 0;
                                c5076f.f23843B = 0;
                                byte b9 = c5076f.f23891y[0];
                                int[] iArr7 = f23824b;
                                c5076f.f23844C = iArr7[b9];
                                i14 = 1;
                                c5076f.f23845D = iArr7[b9 + 1];
                                c5076f.f23888v = ((int[]) c0222h2.f678d)[0];
                                c5076f.f23846E = ((int[]) c0222h3.f678d)[0];
                                iArr2[i13] = 1;
                                iArr2[2] = 1;
                                iArr2[0] = 1;
                                iArr2[5] = 0;
                                iArr2[3] = 0;
                                iArr2[1] = 0;
                                c5076f.f23867a = 3;
                                if (c5076f.f23873g <= 0) {
                                    C5071a.m12536e(c5071a);
                                    if (iArr3[i14] == 0) {
                                        m12538b(c5076f, i14);
                                        c5076f.f23846E = ((int[]) c0222h3.f678d)[iArr2[3]];
                                    }
                                    iArr3[i14] = iArr3[i14] - i14;
                                    C5071a.m12533b(c5071a);
                                    int iM12543g4 = m12543g((int[]) c0222h3.f677c, c5076f.f23846E, c5071a);
                                    i15 = iM12543g4 >>> 6;
                                    c5076f.f23847F = 0;
                                    if (i15 >= 2) {
                                        i15 -= 2;
                                        c5076f.f23847F = -1;
                                    }
                                    int i69 = f23837o[i15] + ((iM12543g4 >>> 3) & 7);
                                    int i70 = f23838p[i15] + (iM12543g4 & 7);
                                    c5076f.f23890x = C5071a.m12535d(c5071a, f23834l[i69]) + f23833k[i69];
                                    c5076f.f23853L = C5071a.m12535d(c5071a, f23836n[i70]) + f23835m[i70];
                                    c11 = 0;
                                    c5076f.f23889w = 0;
                                    c5076f.f23867a = 6;
                                    if (!c5076f.f23887u) {
                                        int i71 = c5076f.f23884r;
                                        i16 = bArr[(i71 - 1) & i41] & 255;
                                        i17 = bArr[(i71 - 2) & i41] & 255;
                                        while (true) {
                                            if (c5076f.f23889w < c5076f.f23890x) {
                                                C5071a.m12536e(c5071a);
                                                if (iArr3[0] == 0) {
                                                    m12540d(c5076f);
                                                }
                                                byte[] bArr7 = c5076f.f23892z;
                                                int i72 = c5076f.f23842A;
                                                int i73 = c5076f.f23844C + i16;
                                                int[] iArr8 = f23823a;
                                                int i74 = bArr7[i72 + (iArr8[c5076f.f23845D + i17] | iArr8[i73])] & 255;
                                                iArr3[0] = iArr3[0] - 1;
                                                C5071a.m12533b(c5071a);
                                                iM12543g = m12543g((int[]) c0222h2.f677c, ((int[]) c0222h2.f678d)[i74], c5071a);
                                                i18 = c5076f.f23884r;
                                                bArr[i18] = (byte) iM12543g;
                                                c5076f.f23889w++;
                                                c5076f.f23884r = i18 + 1;
                                                if (i18 == i41) {
                                                    i19 = 6;
                                                    c5076f.f23868b = 6;
                                                    c5076f.f23865X = c5076f.f23857P;
                                                    c5076f.f23864W = 0;
                                                    c5076f.f23867a = 12;
                                                } else {
                                                    int i75 = i16;
                                                    i16 = iM12543g;
                                                    i17 = i75;
                                                }
                                            }
                                        }
                                        if (c5076f.f23867a == i19) {
                                            i21 = c5076f.f23873g - c5076f.f23890x;
                                            c5076f.f23873g = i21;
                                            if (i21 <= 0) {
                                                if (c5076f.f23847F < 0) {
                                                    C5071a.m12536e(c5071a);
                                                    if (iArr3[2] == 0) {
                                                        m12538b(c5076f, 2);
                                                        c5076f.f23843B = iArr2[5] << 2;
                                                    }
                                                    iArr3[2] = iArr3[2] - 1;
                                                    C5071a.m12533b(c5071a);
                                                    int[] iArr9 = (int[]) c0222h.f677c;
                                                    int[] iArr10 = (int[]) c0222h.f678d;
                                                    byte[] bArr8 = c5076f.f23848G;
                                                    int i76 = c5076f.f23843B;
                                                    i28 = c5076f.f23853L;
                                                    if (i28 > i13) {
                                                        i29 = 3;
                                                    } else {
                                                        i29 = i28 - 2;
                                                    }
                                                    iM12543g2 = m12543g(iArr9, iArr10[bArr8[i76 + i29] & 255], c5071a);
                                                    c5076f.f23847F = iM12543g2;
                                                    i31 = c5076f.f23849H;
                                                    if (iM12543g2 >= i31) {
                                                        int i77 = iM12543g2 - i31;
                                                        int i78 = c5076f.f23850I & i77;
                                                        int i79 = i77 >>> c5076f.f23851J;
                                                        c5076f.f23847F = i79;
                                                        int i80 = (i79 >>> 1) + 1;
                                                        c5076f.f23847F = i31 + i78 + ((C5071a.m12535d(c5071a, i80) + ((((i79 & 1) + 2) << i80) - 4)) << c5076f.f23851J);
                                                    }
                                                }
                                                i22 = c5076f.f23847F;
                                                iArr = c5076f.f23883q;
                                                i23 = c5076f.f23886t;
                                                if (i22 < 16) {
                                                    i24 = iArr[(f23826d[i22] + i23) & 3] + f23827e[i22];
                                                } else {
                                                    i24 = i22 - 15;
                                                }
                                                c5076f.f23852K = i24;
                                                if (i24 >= 0) {
                                                    throw new C5073c("Negative distance");
                                                }
                                                i25 = c5076f.f23885s;
                                                i26 = c5076f.f23855N;
                                                if (i25 != i26 || (i27 = c5076f.f23884r) >= i26) {
                                                    c5076f.f23885s = i26;
                                                } else {
                                                    c5076f.f23885s = i27;
                                                }
                                                c5076f.f23854M = c5076f.f23884r;
                                                if (i24 > c5076f.f23885s) {
                                                    if (i22 > 0) {
                                                        iArr[i23 & 3] = i24;
                                                        c5076f.f23886t = i23 + 1;
                                                    }
                                                    if (c5076f.f23853L <= c5076f.f23873g) {
                                                        throw new C5073c("Invalid backward reference");
                                                    }
                                                    c5076f.f23889w = 0;
                                                    c5076f.f23867a = 7;
                                                    int i81 = c5076f.f23884r;
                                                    i33 = (i81 - c5076f.f23852K) & i41;
                                                    i34 = c5076f.f23853L - c5076f.f23889w;
                                                    if (i33 + i34 < i41 || i81 + i34 >= i41) {
                                                        while (true) {
                                                            i35 = c5076f.f23889w;
                                                            if (i35 < c5076f.f23853L) {
                                                                i36 = c5076f.f23884r;
                                                                bArr[i36] = bArr[(i36 - c5076f.f23852K) & i41];
                                                                c5076f.f23873g--;
                                                                c5076f.f23889w = i35 + 1;
                                                                c5076f.f23884r = i36 + 1;
                                                                if (i36 == i41) {
                                                                    i37 = 7;
                                                                    c5076f.f23868b = 7;
                                                                    c5076f.f23865X = c5076f.f23857P;
                                                                    c5076f.f23864W = 0;
                                                                    c5076f.f23867a = 12;
                                                                }
                                                            }
                                                        }
                                                        if (c5076f.f23867a == i37) {
                                                            c5076f.f23867a = 3;
                                                        }
                                                    } else {
                                                        int i82 = 0;
                                                        while (i82 < i34) {
                                                            bArr[i81] = bArr[i33];
                                                            i82++;
                                                            i81++;
                                                            i33++;
                                                        }
                                                        c5076f.f23889w += i34;
                                                        c5076f.f23873g -= i34;
                                                        c5076f.f23884r += i34;
                                                    }
                                                    i37 = 7;
                                                    if (c5076f.f23867a == i37) {
                                                        c5076f.f23867a = 3;
                                                    }
                                                } else {
                                                    c5076f.f23867a = 9;
                                                }
                                            } else {
                                                c5076f.f23867a = 3;
                                            }
                                        }
                                        break;
                                    } else {
                                        while (c5076f.f23889w < c5076f.f23890x) {
                                            C5071a.m12536e(c5071a);
                                            if (iArr3[c11] == 0) {
                                                m12540d(c5076f);
                                            }
                                            iArr3[c11] = iArr3[c11] - 1;
                                            C5071a.m12533b(c5071a);
                                            bArr[c5076f.f23884r] = (byte) m12543g((int[]) c0222h2.f677c, c5076f.f23888v, c5071a);
                                            c5076f.f23889w++;
                                            i32 = c5076f.f23884r;
                                            c5076f.f23884r = i32 + 1;
                                            if (i32 == i41) {
                                                c5076f.f23868b = 6;
                                                c5076f.f23865X = c5076f.f23857P;
                                                c5076f.f23864W = 0;
                                                c5076f.f23867a = 12;
                                            } else {
                                                c11 = 0;
                                            }
                                        }
                                    }
                                    i19 = 6;
                                    if (c5076f.f23867a == i19) {
                                        i21 = c5076f.f23873g - c5076f.f23890x;
                                        c5076f.f23873g = i21;
                                        if (i21 <= 0) {
                                            if (c5076f.f23847F < 0) {
                                                C5071a.m12536e(c5071a);
                                                if (iArr3[2] == 0) {
                                                    m12538b(c5076f, 2);
                                                    c5076f.f23843B = iArr2[5] << 2;
                                                }
                                                iArr3[2] = iArr3[2] - 1;
                                                C5071a.m12533b(c5071a);
                                                int[] iArr11 = (int[]) c0222h.f677c;
                                                int[] iArr12 = (int[]) c0222h.f678d;
                                                byte[] bArr9 = c5076f.f23848G;
                                                int i710 = c5076f.f23843B;
                                                i28 = c5076f.f23853L;
                                                if (i28 > i13) {
                                                    i29 = 3;
                                                } else {
                                                    i29 = i28 - 2;
                                                }
                                                iM12543g2 = m12543g(iArr11, iArr12[bArr9[i710 + i29] & 255], c5071a);
                                                c5076f.f23847F = iM12543g2;
                                                i31 = c5076f.f23849H;
                                                if (iM12543g2 >= i31) {
                                                    int i711 = iM12543g2 - i31;
                                                    int i712 = c5076f.f23850I & i711;
                                                    int i713 = i711 >>> c5076f.f23851J;
                                                    c5076f.f23847F = i713;
                                                    int i83 = (i713 >>> 1) + 1;
                                                    c5076f.f23847F = i31 + i712 + ((C5071a.m12535d(c5071a, i83) + ((((i713 & 1) + 2) << i83) - 4)) << c5076f.f23851J);
                                                }
                                            }
                                            i22 = c5076f.f23847F;
                                            iArr = c5076f.f23883q;
                                            i23 = c5076f.f23886t;
                                            if (i22 < 16) {
                                                i24 = iArr[(f23826d[i22] + i23) & 3] + f23827e[i22];
                                            } else {
                                                i24 = i22 - 15;
                                            }
                                            c5076f.f23852K = i24;
                                            if (i24 >= 0) {
                                                throw new C5073c("Negative distance");
                                            }
                                            i25 = c5076f.f23885s;
                                            i26 = c5076f.f23855N;
                                            if (i25 != i26) {
                                                c5076f.f23885s = i26;
                                            } else {
                                                c5076f.f23885s = i26;
                                            }
                                            c5076f.f23854M = c5076f.f23884r;
                                            if (i24 > c5076f.f23885s) {
                                                if (i22 > 0) {
                                                    iArr[i23 & 3] = i24;
                                                    c5076f.f23886t = i23 + 1;
                                                }
                                                if (c5076f.f23853L <= c5076f.f23873g) {
                                                    throw new C5073c("Invalid backward reference");
                                                }
                                                c5076f.f23889w = 0;
                                                c5076f.f23867a = 7;
                                                int i84 = c5076f.f23884r;
                                                i33 = (i84 - c5076f.f23852K) & i41;
                                                i34 = c5076f.f23853L - c5076f.f23889w;
                                                if (i33 + i34 < i41) {
                                                    while (true) {
                                                        i35 = c5076f.f23889w;
                                                        if (i35 < c5076f.f23853L) {
                                                            i36 = c5076f.f23884r;
                                                            bArr[i36] = bArr[(i36 - c5076f.f23852K) & i41];
                                                            c5076f.f23873g--;
                                                            c5076f.f23889w = i35 + 1;
                                                            c5076f.f23884r = i36 + 1;
                                                            if (i36 == i41) {
                                                                i37 = 7;
                                                                c5076f.f23868b = 7;
                                                                c5076f.f23865X = c5076f.f23857P;
                                                                c5076f.f23864W = 0;
                                                                c5076f.f23867a = 12;
                                                            }
                                                        } else {
                                                            i37 = 7;
                                                        }
                                                    }
                                                } else {
                                                    while (true) {
                                                        i35 = c5076f.f23889w;
                                                        if (i35 < c5076f.f23853L) {
                                                            i36 = c5076f.f23884r;
                                                            bArr[i36] = bArr[(i36 - c5076f.f23852K) & i41];
                                                            c5076f.f23873g--;
                                                            c5076f.f23889w = i35 + 1;
                                                            c5076f.f23884r = i36 + 1;
                                                            if (i36 == i41) {
                                                                i37 = 7;
                                                                c5076f.f23868b = 7;
                                                                c5076f.f23865X = c5076f.f23857P;
                                                                c5076f.f23864W = 0;
                                                                c5076f.f23867a = 12;
                                                            }
                                                        } else {
                                                            i37 = 7;
                                                        }
                                                    }
                                                }
                                                if (c5076f.f23867a == i37) {
                                                    c5076f.f23867a = 3;
                                                }
                                            } else {
                                                c5076f.f23867a = 9;
                                            }
                                        } else {
                                            c5076f.f23867a = 3;
                                        }
                                    }
                                } else {
                                    c5076f.f23867a = i14;
                                }
                            } else {
                                int iMin = Math.min(i63 + 96, i64);
                                while (i63 < iMin) {
                                    c5076f.f23891y[i63] = (byte) (C5071a.m12535d(c5071a, 2) << 1);
                                    i63++;
                                }
                                C5071a.m12536e(c5071a);
                                c12 = 0;
                            }
                            break;
                        }
                        break;
                    case 3:
                        i13 = 4;
                        i14 = i43;
                        if (c5076f.f23873g <= 0) {
                            C5071a.m12536e(c5071a);
                            if (iArr3[i14] == 0) {
                                m12538b(c5076f, i14);
                                c5076f.f23846E = ((int[]) c0222h3.f678d)[iArr2[3]];
                            }
                            iArr3[i14] = iArr3[i14] - i14;
                            C5071a.m12533b(c5071a);
                            int iM12543g5 = m12543g((int[]) c0222h3.f677c, c5076f.f23846E, c5071a);
                            i15 = iM12543g5 >>> 6;
                            c5076f.f23847F = 0;
                            if (i15 >= 2) {
                                i15 -= 2;
                                c5076f.f23847F = -1;
                            }
                            int i610 = f23837o[i15] + ((iM12543g5 >>> 3) & 7);
                            int i714 = f23838p[i15] + (iM12543g5 & 7);
                            c5076f.f23890x = C5071a.m12535d(c5071a, f23834l[i610]) + f23833k[i610];
                            c5076f.f23853L = C5071a.m12535d(c5071a, f23836n[i714]) + f23835m[i714];
                            c11 = 0;
                            c5076f.f23889w = 0;
                            c5076f.f23867a = 6;
                            if (!c5076f.f23887u) {
                                int i715 = c5076f.f23884r;
                                i16 = bArr[(i715 - 1) & i41] & 255;
                                i17 = bArr[(i715 - 2) & i41] & 255;
                                while (true) {
                                    if (c5076f.f23889w < c5076f.f23890x) {
                                        C5071a.m12536e(c5071a);
                                        if (iArr3[0] == 0) {
                                            m12540d(c5076f);
                                        }
                                        byte[] bArr10 = c5076f.f23892z;
                                        int i716 = c5076f.f23842A;
                                        int i717 = c5076f.f23844C + i16;
                                        int[] iArr13 = f23823a;
                                        int i718 = bArr10[i716 + (iArr13[c5076f.f23845D + i17] | iArr13[i717])] & 255;
                                        iArr3[0] = iArr3[0] - 1;
                                        C5071a.m12533b(c5071a);
                                        iM12543g = m12543g((int[]) c0222h2.f677c, ((int[]) c0222h2.f678d)[i718], c5071a);
                                        i18 = c5076f.f23884r;
                                        bArr[i18] = (byte) iM12543g;
                                        c5076f.f23889w++;
                                        c5076f.f23884r = i18 + 1;
                                        if (i18 == i41) {
                                            i19 = 6;
                                            c5076f.f23868b = 6;
                                            c5076f.f23865X = c5076f.f23857P;
                                            c5076f.f23864W = 0;
                                            c5076f.f23867a = 12;
                                        } else {
                                            int i719 = i16;
                                            i16 = iM12543g;
                                            i17 = i719;
                                        }
                                    }
                                }
                                if (c5076f.f23867a == i19) {
                                    i21 = c5076f.f23873g - c5076f.f23890x;
                                    c5076f.f23873g = i21;
                                    if (i21 <= 0) {
                                        if (c5076f.f23847F < 0) {
                                            C5071a.m12536e(c5071a);
                                            if (iArr3[2] == 0) {
                                                m12538b(c5076f, 2);
                                                c5076f.f23843B = iArr2[5] << 2;
                                            }
                                            iArr3[2] = iArr3[2] - 1;
                                            C5071a.m12533b(c5071a);
                                            int[] iArr14 = (int[]) c0222h.f677c;
                                            int[] iArr15 = (int[]) c0222h.f678d;
                                            byte[] bArr11 = c5076f.f23848G;
                                            int i7110 = c5076f.f23843B;
                                            i28 = c5076f.f23853L;
                                            if (i28 > i13) {
                                                i29 = 3;
                                            } else {
                                                i29 = i28 - 2;
                                            }
                                            iM12543g2 = m12543g(iArr14, iArr15[bArr11[i7110 + i29] & 255], c5071a);
                                            c5076f.f23847F = iM12543g2;
                                            i31 = c5076f.f23849H;
                                            if (iM12543g2 >= i31) {
                                                int i7111 = iM12543g2 - i31;
                                                int i7112 = c5076f.f23850I & i7111;
                                                int i7113 = i7111 >>> c5076f.f23851J;
                                                c5076f.f23847F = i7113;
                                                int i85 = (i7113 >>> 1) + 1;
                                                c5076f.f23847F = i31 + i7112 + ((C5071a.m12535d(c5071a, i85) + ((((i7113 & 1) + 2) << i85) - 4)) << c5076f.f23851J);
                                            }
                                        }
                                        i22 = c5076f.f23847F;
                                        iArr = c5076f.f23883q;
                                        i23 = c5076f.f23886t;
                                        if (i22 < 16) {
                                            i24 = iArr[(f23826d[i22] + i23) & 3] + f23827e[i22];
                                        } else {
                                            i24 = i22 - 15;
                                        }
                                        c5076f.f23852K = i24;
                                        if (i24 >= 0) {
                                            throw new C5073c("Negative distance");
                                        }
                                        i25 = c5076f.f23885s;
                                        i26 = c5076f.f23855N;
                                        if (i25 != i26) {
                                            c5076f.f23885s = i26;
                                        } else {
                                            c5076f.f23885s = i26;
                                        }
                                        c5076f.f23854M = c5076f.f23884r;
                                        if (i24 > c5076f.f23885s) {
                                            if (i22 > 0) {
                                                iArr[i23 & 3] = i24;
                                                c5076f.f23886t = i23 + 1;
                                            }
                                            if (c5076f.f23853L <= c5076f.f23873g) {
                                                throw new C5073c("Invalid backward reference");
                                            }
                                            c5076f.f23889w = 0;
                                            c5076f.f23867a = 7;
                                            int i86 = c5076f.f23884r;
                                            i33 = (i86 - c5076f.f23852K) & i41;
                                            i34 = c5076f.f23853L - c5076f.f23889w;
                                            if (i33 + i34 < i41) {
                                                while (true) {
                                                    i35 = c5076f.f23889w;
                                                    if (i35 < c5076f.f23853L) {
                                                        i36 = c5076f.f23884r;
                                                        bArr[i36] = bArr[(i36 - c5076f.f23852K) & i41];
                                                        c5076f.f23873g--;
                                                        c5076f.f23889w = i35 + 1;
                                                        c5076f.f23884r = i36 + 1;
                                                        if (i36 == i41) {
                                                            i37 = 7;
                                                            c5076f.f23868b = 7;
                                                            c5076f.f23865X = c5076f.f23857P;
                                                            c5076f.f23864W = 0;
                                                            c5076f.f23867a = 12;
                                                        }
                                                    } else {
                                                        i37 = 7;
                                                    }
                                                }
                                            } else {
                                                while (true) {
                                                    i35 = c5076f.f23889w;
                                                    if (i35 < c5076f.f23853L) {
                                                        i36 = c5076f.f23884r;
                                                        bArr[i36] = bArr[(i36 - c5076f.f23852K) & i41];
                                                        c5076f.f23873g--;
                                                        c5076f.f23889w = i35 + 1;
                                                        c5076f.f23884r = i36 + 1;
                                                        if (i36 == i41) {
                                                            i37 = 7;
                                                            c5076f.f23868b = 7;
                                                            c5076f.f23865X = c5076f.f23857P;
                                                            c5076f.f23864W = 0;
                                                            c5076f.f23867a = 12;
                                                        }
                                                    } else {
                                                        i37 = 7;
                                                    }
                                                }
                                            }
                                            if (c5076f.f23867a == i37) {
                                                c5076f.f23867a = 3;
                                            }
                                        } else {
                                            c5076f.f23867a = 9;
                                        }
                                    } else {
                                        c5076f.f23867a = 3;
                                    }
                                }
                                break;
                            } else {
                                while (c5076f.f23889w < c5076f.f23890x) {
                                    C5071a.m12536e(c5071a);
                                    if (iArr3[c11] == 0) {
                                        m12540d(c5076f);
                                    }
                                    iArr3[c11] = iArr3[c11] - 1;
                                    C5071a.m12533b(c5071a);
                                    bArr[c5076f.f23884r] = (byte) m12543g((int[]) c0222h2.f677c, c5076f.f23888v, c5071a);
                                    c5076f.f23889w++;
                                    i32 = c5076f.f23884r;
                                    c5076f.f23884r = i32 + 1;
                                    if (i32 == i41) {
                                        c5076f.f23868b = 6;
                                        c5076f.f23865X = c5076f.f23857P;
                                        c5076f.f23864W = 0;
                                        c5076f.f23867a = 12;
                                    } else {
                                        c11 = 0;
                                    }
                                }
                            }
                            i19 = 6;
                            if (c5076f.f23867a == i19) {
                                i21 = c5076f.f23873g - c5076f.f23890x;
                                c5076f.f23873g = i21;
                                if (i21 <= 0) {
                                    if (c5076f.f23847F < 0) {
                                        C5071a.m12536e(c5071a);
                                        if (iArr3[2] == 0) {
                                            m12538b(c5076f, 2);
                                            c5076f.f23843B = iArr2[5] << 2;
                                        }
                                        iArr3[2] = iArr3[2] - 1;
                                        C5071a.m12533b(c5071a);
                                        int[] iArr16 = (int[]) c0222h.f677c;
                                        int[] iArr17 = (int[]) c0222h.f678d;
                                        byte[] bArr12 = c5076f.f23848G;
                                        int i7114 = c5076f.f23843B;
                                        i28 = c5076f.f23853L;
                                        if (i28 > i13) {
                                            i29 = 3;
                                        } else {
                                            i29 = i28 - 2;
                                        }
                                        iM12543g2 = m12543g(iArr16, iArr17[bArr12[i7114 + i29] & 255], c5071a);
                                        c5076f.f23847F = iM12543g2;
                                        i31 = c5076f.f23849H;
                                        if (iM12543g2 >= i31) {
                                            int i7115 = iM12543g2 - i31;
                                            int i7116 = c5076f.f23850I & i7115;
                                            int i7117 = i7115 >>> c5076f.f23851J;
                                            c5076f.f23847F = i7117;
                                            int i87 = (i7117 >>> 1) + 1;
                                            c5076f.f23847F = i31 + i7116 + ((C5071a.m12535d(c5071a, i87) + ((((i7117 & 1) + 2) << i87) - 4)) << c5076f.f23851J);
                                        }
                                    }
                                    i22 = c5076f.f23847F;
                                    iArr = c5076f.f23883q;
                                    i23 = c5076f.f23886t;
                                    if (i22 < 16) {
                                        i24 = iArr[(f23826d[i22] + i23) & 3] + f23827e[i22];
                                    } else {
                                        i24 = i22 - 15;
                                    }
                                    c5076f.f23852K = i24;
                                    if (i24 >= 0) {
                                        throw new C5073c("Negative distance");
                                    }
                                    i25 = c5076f.f23885s;
                                    i26 = c5076f.f23855N;
                                    if (i25 != i26) {
                                        c5076f.f23885s = i26;
                                    } else {
                                        c5076f.f23885s = i26;
                                    }
                                    c5076f.f23854M = c5076f.f23884r;
                                    if (i24 > c5076f.f23885s) {
                                        if (i22 > 0) {
                                            iArr[i23 & 3] = i24;
                                            c5076f.f23886t = i23 + 1;
                                        }
                                        if (c5076f.f23853L <= c5076f.f23873g) {
                                            throw new C5073c("Invalid backward reference");
                                        }
                                        c5076f.f23889w = 0;
                                        c5076f.f23867a = 7;
                                        int i88 = c5076f.f23884r;
                                        i33 = (i88 - c5076f.f23852K) & i41;
                                        i34 = c5076f.f23853L - c5076f.f23889w;
                                        if (i33 + i34 < i41) {
                                            while (true) {
                                                i35 = c5076f.f23889w;
                                                if (i35 < c5076f.f23853L) {
                                                    i36 = c5076f.f23884r;
                                                    bArr[i36] = bArr[(i36 - c5076f.f23852K) & i41];
                                                    c5076f.f23873g--;
                                                    c5076f.f23889w = i35 + 1;
                                                    c5076f.f23884r = i36 + 1;
                                                    if (i36 == i41) {
                                                        i37 = 7;
                                                        c5076f.f23868b = 7;
                                                        c5076f.f23865X = c5076f.f23857P;
                                                        c5076f.f23864W = 0;
                                                        c5076f.f23867a = 12;
                                                    }
                                                } else {
                                                    i37 = 7;
                                                }
                                            }
                                        } else {
                                            while (true) {
                                                i35 = c5076f.f23889w;
                                                if (i35 < c5076f.f23853L) {
                                                    i36 = c5076f.f23884r;
                                                    bArr[i36] = bArr[(i36 - c5076f.f23852K) & i41];
                                                    c5076f.f23873g--;
                                                    c5076f.f23889w = i35 + 1;
                                                    c5076f.f23884r = i36 + 1;
                                                    if (i36 == i41) {
                                                        i37 = 7;
                                                        c5076f.f23868b = 7;
                                                        c5076f.f23865X = c5076f.f23857P;
                                                        c5076f.f23864W = 0;
                                                        c5076f.f23867a = 12;
                                                    }
                                                } else {
                                                    i37 = 7;
                                                }
                                            }
                                        }
                                        if (c5076f.f23867a == i37) {
                                            c5076f.f23867a = 3;
                                        }
                                    } else {
                                        c5076f.f23867a = 9;
                                    }
                                } else {
                                    c5076f.f23867a = 3;
                                }
                            }
                        } else {
                            c5076f.f23867a = i14;
                        }
                        break;
                    case 4:
                        bArr = bArr;
                        while (c5076f.f23873g > 0) {
                            C5071a.m12536e(c5071a);
                            C5071a.m12535d(c5071a, 8);
                            c5076f.f23873g--;
                        }
                        c5076f.f23867a = 1;
                        break;
                    case 5:
                        byte[] bArr13 = c5076f.f23870d;
                        int i89 = c5076f.f23873g;
                        if (i89 > 0) {
                            int iMin2 = Math.min(c5076f.f23857P - c5076f.f23884r, i89);
                            int i90 = c5076f.f23884r;
                            if ((c5071a.f23816g & 7) != 0) {
                                throw new C5073c("Unaligned copyBytes");
                            }
                            int i91 = iMin2;
                            while (true) {
                                int i92 = c5071a.f23816g;
                                if (i92 != 64 && i91 != 0) {
                                    bArr13[i90] = (byte) (c5071a.f23815f >>> i92);
                                    c5071a.f23816g = i92 + 8;
                                    i91--;
                                    i90++;
                                    iMin2 = iMin2;
                                    bArr = bArr;
                                }
                            }
                            int i93 = iMin2;
                            bArr = bArr;
                            if (i91 != 0) {
                                int iMin3 = Math.min(C5071a.m12534c(c5071a), i91 >> 2);
                                if (iMin3 > 0) {
                                    int i94 = iMin3 << 2;
                                    System.arraycopy(c5071a.f23810a, c5071a.f23817h << 2, bArr13, i90, i94);
                                    i90 += i94;
                                    i91 -= i94;
                                    c5071a.f23817h += iMin3;
                                }
                                if (i91 != 0) {
                                    if (C5071a.m12534c(c5071a) > 0) {
                                        C5071a.m12533b(c5071a);
                                        while (i91 != 0) {
                                            long j12 = c5071a.f23815f;
                                            int i95 = c5071a.f23816g;
                                            bArr13[i90] = (byte) (j12 >>> i95);
                                            c5071a.f23816g = i95 + 8;
                                            i91--;
                                            i90++;
                                        }
                                        C5071a.m12532a(c5071a, false);
                                    } else {
                                        while (i91 > 0) {
                                            try {
                                                int i96 = c5071a.f23813d.read(bArr13, i90, i91);
                                                if (i96 == -1) {
                                                    throw new C5073c("Unexpected end of input");
                                                }
                                                i90 += i96;
                                                i91 -= i96;
                                            } catch (IOException e2) {
                                                throw new C5073c("Failed to read input", e2);
                                            }
                                        }
                                    }
                                }
                            }
                            c5076f.f23873g -= i93;
                            int i97 = c5076f.f23884r + i93;
                            c5076f.f23884r = i97;
                            int i98 = c5076f.f23857P;
                            if (i97 == i98) {
                                c5076f.f23868b = 5;
                                c5076f.f23865X = i98;
                                c5076f.f23864W = 0;
                                c5076f.f23867a = 12;
                            } else {
                                if (c5071a.f23816g == 64) {
                                    C5071a.m12536e(c5071a);
                                    C5071a.m12532a(c5071a, false);
                                    C5071a.m12533b(c5071a);
                                    C5071a.m12533b(c5071a);
                                }
                                c5076f.f23867a = 1;
                            }
                        } else {
                            if (c5071a.f23816g == 64) {
                                C5071a.m12536e(c5071a);
                                C5071a.m12532a(c5071a, false);
                                C5071a.m12533b(c5071a);
                                C5071a.m12533b(c5071a);
                            }
                            c5076f.f23867a = i43;
                            bArr = bArr;
                        }
                        break;
                    case 6:
                        i13 = 4;
                        bArr = bArr;
                        c11 = 0;
                        if (!c5076f.f23887u) {
                            int i7118 = c5076f.f23884r;
                            i16 = bArr[(i7118 - 1) & i41] & 255;
                            i17 = bArr[(i7118 - 2) & i41] & 255;
                            while (true) {
                                if (c5076f.f23889w < c5076f.f23890x) {
                                    C5071a.m12536e(c5071a);
                                    if (iArr3[0] == 0) {
                                        m12540d(c5076f);
                                    }
                                    byte[] bArr14 = c5076f.f23892z;
                                    int i7119 = c5076f.f23842A;
                                    int i7120 = c5076f.f23844C + i16;
                                    int[] iArr18 = f23823a;
                                    int i7121 = bArr14[i7119 + (iArr18[c5076f.f23845D + i17] | iArr18[i7120])] & 255;
                                    iArr3[0] = iArr3[0] - 1;
                                    C5071a.m12533b(c5071a);
                                    iM12543g = m12543g((int[]) c0222h2.f677c, ((int[]) c0222h2.f678d)[i7121], c5071a);
                                    i18 = c5076f.f23884r;
                                    bArr[i18] = (byte) iM12543g;
                                    c5076f.f23889w++;
                                    c5076f.f23884r = i18 + 1;
                                    if (i18 == i41) {
                                        i19 = 6;
                                        c5076f.f23868b = 6;
                                        c5076f.f23865X = c5076f.f23857P;
                                        c5076f.f23864W = 0;
                                        c5076f.f23867a = 12;
                                    } else {
                                        int i7122 = i16;
                                        i16 = iM12543g;
                                        i17 = i7122;
                                    }
                                }
                            }
                            if (c5076f.f23867a == i19) {
                                i21 = c5076f.f23873g - c5076f.f23890x;
                                c5076f.f23873g = i21;
                                if (i21 <= 0) {
                                    if (c5076f.f23847F < 0) {
                                        C5071a.m12536e(c5071a);
                                        if (iArr3[2] == 0) {
                                            m12538b(c5076f, 2);
                                            c5076f.f23843B = iArr2[5] << 2;
                                        }
                                        iArr3[2] = iArr3[2] - 1;
                                        C5071a.m12533b(c5071a);
                                        int[] iArr19 = (int[]) c0222h.f677c;
                                        int[] iArr110 = (int[]) c0222h.f678d;
                                        byte[] bArr15 = c5076f.f23848G;
                                        int i71110 = c5076f.f23843B;
                                        i28 = c5076f.f23853L;
                                        if (i28 > i13) {
                                            i29 = 3;
                                        } else {
                                            i29 = i28 - 2;
                                        }
                                        iM12543g2 = m12543g(iArr19, iArr110[bArr15[i71110 + i29] & 255], c5071a);
                                        c5076f.f23847F = iM12543g2;
                                        i31 = c5076f.f23849H;
                                        if (iM12543g2 >= i31) {
                                            int i71111 = iM12543g2 - i31;
                                            int i71112 = c5076f.f23850I & i71111;
                                            int i71113 = i71111 >>> c5076f.f23851J;
                                            c5076f.f23847F = i71113;
                                            int i810 = (i71113 >>> 1) + 1;
                                            c5076f.f23847F = i31 + i71112 + ((C5071a.m12535d(c5071a, i810) + ((((i71113 & 1) + 2) << i810) - 4)) << c5076f.f23851J);
                                        }
                                    }
                                    i22 = c5076f.f23847F;
                                    iArr = c5076f.f23883q;
                                    i23 = c5076f.f23886t;
                                    if (i22 < 16) {
                                        i24 = iArr[(f23826d[i22] + i23) & 3] + f23827e[i22];
                                    } else {
                                        i24 = i22 - 15;
                                    }
                                    c5076f.f23852K = i24;
                                    if (i24 >= 0) {
                                        throw new C5073c("Negative distance");
                                    }
                                    i25 = c5076f.f23885s;
                                    i26 = c5076f.f23855N;
                                    if (i25 != i26) {
                                        c5076f.f23885s = i26;
                                    } else {
                                        c5076f.f23885s = i26;
                                    }
                                    c5076f.f23854M = c5076f.f23884r;
                                    if (i24 > c5076f.f23885s) {
                                        if (i22 > 0) {
                                            iArr[i23 & 3] = i24;
                                            c5076f.f23886t = i23 + 1;
                                        }
                                        if (c5076f.f23853L <= c5076f.f23873g) {
                                            throw new C5073c("Invalid backward reference");
                                        }
                                        c5076f.f23889w = 0;
                                        c5076f.f23867a = 7;
                                        int i811 = c5076f.f23884r;
                                        i33 = (i811 - c5076f.f23852K) & i41;
                                        i34 = c5076f.f23853L - c5076f.f23889w;
                                        if (i33 + i34 < i41) {
                                            while (true) {
                                                i35 = c5076f.f23889w;
                                                if (i35 < c5076f.f23853L) {
                                                    i36 = c5076f.f23884r;
                                                    bArr[i36] = bArr[(i36 - c5076f.f23852K) & i41];
                                                    c5076f.f23873g--;
                                                    c5076f.f23889w = i35 + 1;
                                                    c5076f.f23884r = i36 + 1;
                                                    if (i36 == i41) {
                                                        i37 = 7;
                                                        c5076f.f23868b = 7;
                                                        c5076f.f23865X = c5076f.f23857P;
                                                        c5076f.f23864W = 0;
                                                        c5076f.f23867a = 12;
                                                    }
                                                } else {
                                                    i37 = 7;
                                                }
                                            }
                                        } else {
                                            while (true) {
                                                i35 = c5076f.f23889w;
                                                if (i35 < c5076f.f23853L) {
                                                    i36 = c5076f.f23884r;
                                                    bArr[i36] = bArr[(i36 - c5076f.f23852K) & i41];
                                                    c5076f.f23873g--;
                                                    c5076f.f23889w = i35 + 1;
                                                    c5076f.f23884r = i36 + 1;
                                                    if (i36 == i41) {
                                                        i37 = 7;
                                                        c5076f.f23868b = 7;
                                                        c5076f.f23865X = c5076f.f23857P;
                                                        c5076f.f23864W = 0;
                                                        c5076f.f23867a = 12;
                                                    }
                                                } else {
                                                    i37 = 7;
                                                }
                                            }
                                        }
                                        if (c5076f.f23867a == i37) {
                                            c5076f.f23867a = 3;
                                        }
                                    } else {
                                        c5076f.f23867a = 9;
                                    }
                                } else {
                                    c5076f.f23867a = 3;
                                }
                            }
                            break;
                        } else {
                            while (c5076f.f23889w < c5076f.f23890x) {
                                C5071a.m12536e(c5071a);
                                if (iArr3[c11] == 0) {
                                    m12540d(c5076f);
                                }
                                iArr3[c11] = iArr3[c11] - 1;
                                C5071a.m12533b(c5071a);
                                bArr[c5076f.f23884r] = (byte) m12543g((int[]) c0222h2.f677c, c5076f.f23888v, c5071a);
                                c5076f.f23889w++;
                                i32 = c5076f.f23884r;
                                c5076f.f23884r = i32 + 1;
                                if (i32 == i41) {
                                    c5076f.f23868b = 6;
                                    c5076f.f23865X = c5076f.f23857P;
                                    c5076f.f23864W = 0;
                                    c5076f.f23867a = 12;
                                } else {
                                    c11 = 0;
                                }
                            }
                        }
                        i19 = 6;
                        if (c5076f.f23867a == i19) {
                            i21 = c5076f.f23873g - c5076f.f23890x;
                            c5076f.f23873g = i21;
                            if (i21 <= 0) {
                                if (c5076f.f23847F < 0) {
                                    C5071a.m12536e(c5071a);
                                    if (iArr3[2] == 0) {
                                        m12538b(c5076f, 2);
                                        c5076f.f23843B = iArr2[5] << 2;
                                    }
                                    iArr3[2] = iArr3[2] - 1;
                                    C5071a.m12533b(c5071a);
                                    int[] iArr111 = (int[]) c0222h.f677c;
                                    int[] iArr112 = (int[]) c0222h.f678d;
                                    byte[] bArr16 = c5076f.f23848G;
                                    int i71114 = c5076f.f23843B;
                                    i28 = c5076f.f23853L;
                                    if (i28 > i13) {
                                        i29 = 3;
                                    } else {
                                        i29 = i28 - 2;
                                    }
                                    iM12543g2 = m12543g(iArr111, iArr112[bArr16[i71114 + i29] & 255], c5071a);
                                    c5076f.f23847F = iM12543g2;
                                    i31 = c5076f.f23849H;
                                    if (iM12543g2 >= i31) {
                                        int i71115 = iM12543g2 - i31;
                                        int i71116 = c5076f.f23850I & i71115;
                                        int i71117 = i71115 >>> c5076f.f23851J;
                                        c5076f.f23847F = i71117;
                                        int i812 = (i71117 >>> 1) + 1;
                                        c5076f.f23847F = i31 + i71116 + ((C5071a.m12535d(c5071a, i812) + ((((i71117 & 1) + 2) << i812) - 4)) << c5076f.f23851J);
                                    }
                                }
                                i22 = c5076f.f23847F;
                                iArr = c5076f.f23883q;
                                i23 = c5076f.f23886t;
                                if (i22 < 16) {
                                    i24 = iArr[(f23826d[i22] + i23) & 3] + f23827e[i22];
                                } else {
                                    i24 = i22 - 15;
                                }
                                c5076f.f23852K = i24;
                                if (i24 >= 0) {
                                    throw new C5073c("Negative distance");
                                }
                                i25 = c5076f.f23885s;
                                i26 = c5076f.f23855N;
                                if (i25 != i26) {
                                    c5076f.f23885s = i26;
                                } else {
                                    c5076f.f23885s = i26;
                                }
                                c5076f.f23854M = c5076f.f23884r;
                                if (i24 > c5076f.f23885s) {
                                    if (i22 > 0) {
                                        iArr[i23 & 3] = i24;
                                        c5076f.f23886t = i23 + 1;
                                    }
                                    if (c5076f.f23853L <= c5076f.f23873g) {
                                        throw new C5073c("Invalid backward reference");
                                    }
                                    c5076f.f23889w = 0;
                                    c5076f.f23867a = 7;
                                    int i813 = c5076f.f23884r;
                                    i33 = (i813 - c5076f.f23852K) & i41;
                                    i34 = c5076f.f23853L - c5076f.f23889w;
                                    if (i33 + i34 < i41) {
                                        while (true) {
                                            i35 = c5076f.f23889w;
                                            if (i35 < c5076f.f23853L) {
                                                i36 = c5076f.f23884r;
                                                bArr[i36] = bArr[(i36 - c5076f.f23852K) & i41];
                                                c5076f.f23873g--;
                                                c5076f.f23889w = i35 + 1;
                                                c5076f.f23884r = i36 + 1;
                                                if (i36 == i41) {
                                                    i37 = 7;
                                                    c5076f.f23868b = 7;
                                                    c5076f.f23865X = c5076f.f23857P;
                                                    c5076f.f23864W = 0;
                                                    c5076f.f23867a = 12;
                                                }
                                            } else {
                                                i37 = 7;
                                            }
                                        }
                                    } else {
                                        while (true) {
                                            i35 = c5076f.f23889w;
                                            if (i35 < c5076f.f23853L) {
                                                i36 = c5076f.f23884r;
                                                bArr[i36] = bArr[(i36 - c5076f.f23852K) & i41];
                                                c5076f.f23873g--;
                                                c5076f.f23889w = i35 + 1;
                                                c5076f.f23884r = i36 + 1;
                                                if (i36 == i41) {
                                                    i37 = 7;
                                                    c5076f.f23868b = 7;
                                                    c5076f.f23865X = c5076f.f23857P;
                                                    c5076f.f23864W = 0;
                                                    c5076f.f23867a = 12;
                                                }
                                            } else {
                                                i37 = 7;
                                            }
                                        }
                                    }
                                    if (c5076f.f23867a == i37) {
                                        c5076f.f23867a = 3;
                                    }
                                } else {
                                    c5076f.f23867a = 9;
                                }
                            } else {
                                c5076f.f23867a = 3;
                            }
                        }
                        break;
                    case 7:
                        bArr = bArr;
                        int i814 = c5076f.f23884r;
                        i33 = (i814 - c5076f.f23852K) & i41;
                        i34 = c5076f.f23853L - c5076f.f23889w;
                        if (i33 + i34 < i41) {
                            while (true) {
                                i35 = c5076f.f23889w;
                                if (i35 < c5076f.f23853L) {
                                    i36 = c5076f.f23884r;
                                    bArr[i36] = bArr[(i36 - c5076f.f23852K) & i41];
                                    c5076f.f23873g--;
                                    c5076f.f23889w = i35 + 1;
                                    c5076f.f23884r = i36 + 1;
                                    if (i36 == i41) {
                                        i37 = 7;
                                        c5076f.f23868b = 7;
                                        c5076f.f23865X = c5076f.f23857P;
                                        c5076f.f23864W = 0;
                                        c5076f.f23867a = 12;
                                    }
                                } else {
                                    i37 = 7;
                                }
                            }
                        } else {
                            while (true) {
                                i35 = c5076f.f23889w;
                                if (i35 < c5076f.f23853L) {
                                    i36 = c5076f.f23884r;
                                    bArr[i36] = bArr[(i36 - c5076f.f23852K) & i41];
                                    c5076f.f23873g--;
                                    c5076f.f23889w = i35 + 1;
                                    c5076f.f23884r = i36 + 1;
                                    if (i36 == i41) {
                                        i37 = 7;
                                        c5076f.f23868b = 7;
                                        c5076f.f23865X = c5076f.f23857P;
                                        c5076f.f23864W = 0;
                                        c5076f.f23867a = 12;
                                    }
                                } else {
                                    i37 = 7;
                                }
                            }
                        }
                        if (c5076f.f23867a == i37) {
                            c5076f.f23867a = 3;
                        }
                        break;
                    case 8:
                        int i99 = c5076f.f23857P;
                        System.arraycopy(bArr, i99, bArr, 0, c5076f.f23854M - i99);
                        c5076f.f23867a = 3;
                        bArr = bArr;
                        break;
                    case 9:
                        int i100 = c5076f.f23853L;
                        if (i100 < 4 || i100 > 24) {
                            throw new C5073c("Invalid backward reference");
                        }
                        int i101 = f23829g[i100];
                        int i102 = (c5076f.f23852K - c5076f.f23885s) - 1;
                        int i103 = f23830h[i100];
                        int i104 = i102 & ((i43 << i103) - 1);
                        int i105 = i102 >>> i103;
                        int i106 = (i104 * i100) + i101;
                        C5077g[] c5077gArr = C5077g.f23893d;
                        if (i105 >= c5077gArr.length) {
                            throw new C5073c("Invalid backward reference");
                        }
                        int i107 = c5076f.f23854M;
                        byte[] bArr17 = AbstractC5075e.f23841a;
                        C5077g c5077g = c5077gArr[i105];
                        int i108 = i107;
                        for (byte b11 : c5077g.f23894a) {
                            bArr[i108] = b11;
                            i108++;
                        }
                        int i109 = c5077g.f23895b;
                        int i110 = i109 >= 12 ? i109 - 11 : 0;
                        if (i110 > i100) {
                            i110 = i100;
                        }
                        int i111 = i106 + i110;
                        int i112 = (i100 - i110) - (i109 <= 9 ? i109 : 0);
                        int i113 = i112;
                        while (i113 > 0) {
                            bArr[i108] = bArr17[i111];
                            i113--;
                            i108++;
                            i111++;
                        }
                        if (i109 == 11 || i109 == 10) {
                            int i114 = i108 - i112;
                            if (i109 == 10) {
                                i112 = i43;
                            }
                            while (i112 > 0) {
                                byte b12 = bArr[i114];
                                int i115 = b12 & 255;
                                if (i115 < 192) {
                                    if (i115 >= 97 && i115 <= 122) {
                                        bArr[i114] = (byte) (b12 ^ 32);
                                    }
                                    i114++;
                                    i112--;
                                } else if (i115 < 224) {
                                    int i116 = i114 + 1;
                                    bArr[i116] = (byte) (bArr[i116] ^ 32);
                                    i114 += 2;
                                    i112 -= 2;
                                } else {
                                    int i117 = i114 + 2;
                                    bArr[i117] = (byte) (bArr[i117] ^ 5);
                                    i114 += 3;
                                    i112 -= 3;
                                }
                            }
                        }
                        for (byte b13 : c5077g.f23896c) {
                            bArr[i108] = b13;
                            i108++;
                        }
                        int i118 = i108 - i107;
                        int i119 = c5076f.f23854M + i118;
                        c5076f.f23854M = i119;
                        c5076f.f23884r += i118;
                        c5076f.f23873g -= i118;
                        int i120 = c5076f.f23857P;
                        if (i119 >= i120) {
                            c5076f.f23868b = 8;
                            c5076f.f23865X = i120;
                            c5076f.f23864W = 0;
                            c5076f.f23867a = 12;
                        } else {
                            c5076f.f23867a = 3;
                        }
                        bArr = bArr;
                        break;
                        break;
                    default:
                        throw new C5073c("Unexpected state " + c5076f.f23867a);
                }
            } else {
                bArr = bArr;
                int i121 = c5076f.f23860S;
                if (i121 != 0) {
                    c5076f.f23864W += i121;
                    c5076f.f23860S = 0;
                }
                int iMin4 = Math.min(c5076f.f23862U - c5076f.f23863V, c5076f.f23865X - c5076f.f23864W);
                if (iMin4 != 0) {
                    System.arraycopy(c5076f.f23870d, c5076f.f23864W, c5076f.f23866Y, c5076f.f23861T + c5076f.f23863V, iMin4);
                    c5076f.f23863V += iMin4;
                    c5076f.f23864W += iMin4;
                }
                if (c5076f.f23863V >= c5076f.f23862U) {
                    return;
                }
                int i122 = c5076f.f23884r;
                int i123 = c5076f.f23855N;
                if (i122 >= i123) {
                    c5076f.f23885s = i123;
                }
                c5076f.f23884r = i122 & i41;
                c5076f.f23867a = c5076f.f23868b;
            }
            bArr = bArr;
            i39 = 1;
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m12542f(int i11, int[] iArr, int i12, C5071a c5071a) {
        int i13;
        int i14;
        int i15;
        C5071a.m12536e(c5071a);
        int[] iArr2 = new int[i11];
        int iM12535d = C5071a.m12535d(c5071a, 2);
        char c11 = 3;
        boolean z9 = false;
        boolean z11 = true;
        if (iM12535d == 1) {
            int i16 = i11 - 1;
            int[] iArr3 = new int[4];
            int iM12535d2 = C5071a.m12535d(c5071a, 2) + 1;
            int i17 = 0;
            while (i16 != 0) {
                i16 >>= 1;
                i17++;
            }
            for (int i18 = 0; i18 < iM12535d2; i18++) {
                int iM12535d3 = C5071a.m12535d(c5071a, i17) % i11;
                iArr3[i18] = iM12535d3;
                iArr2[iM12535d3] = 2;
            }
            iArr2[iArr3[0]] = 1;
            if (iM12535d2 != 1) {
                if (iM12535d2 == 2) {
                    int i19 = iArr3[0];
                    int i21 = iArr3[1];
                    z9 = i19 != i21;
                    iArr2[i21] = 1;
                } else if (iM12535d2 != 3) {
                    int i22 = iArr3[0];
                    int i23 = iArr3[1];
                    boolean z12 = (i22 == i23 || i22 == (i14 = iArr3[2]) || i22 == (i15 = iArr3[3]) || i23 == i14 || i23 == i15 || i14 == i15) ? false : true;
                    if (C5071a.m12535d(c5071a, 1) == 1) {
                        iArr2[iArr3[2]] = 3;
                        iArr2[iArr3[3]] = 3;
                    } else {
                        iArr2[iArr3[0]] = 2;
                    }
                    z11 = z12;
                } else {
                    int i24 = iArr3[0];
                    int i25 = iArr3[1];
                    if (i24 != i25 && i24 != (i13 = iArr3[2]) && i25 != i13) {
                        z9 = true;
                    }
                }
                z11 = z9;
            }
        } else {
            int[] iArr4 = new int[18];
            int i26 = 0;
            int i27 = 32;
            while (iM12535d < 18 && i27 > 0) {
                int i28 = f23825c[iM12535d];
                C5071a.m12533b(c5071a);
                long j11 = c5071a.f23815f;
                char c12 = c11;
                int i29 = c5071a.f23816g;
                int i31 = f23828f[((int) (j11 >>> i29)) & 15];
                c5071a.f23816g = i29 + (i31 >> 16);
                int i32 = i31 & 65535;
                iArr4[i28] = i32;
                if (i32 != 0) {
                    i27 -= 32 >> i32;
                    i26++;
                }
                iM12535d++;
                c11 = c12;
            }
            if (i26 != 1 && i27 != 0) {
                z11 = false;
            }
            int[] iArr5 = new int[32];
            m12537a(0, 5, iArr5, iArr4, 18);
            int i33 = 8;
            int i34 = 0;
            int i35 = 0;
            int i36 = 0;
            int i37 = SpenSettingSelectionInfo.FIND_TYPE_VIDEO;
            while (i34 < i11 && i37 > 0) {
                C5071a.m12536e(c5071a);
                C5071a.m12533b(c5071a);
                long j12 = c5071a.f23815f;
                int i38 = c5071a.f23816g;
                int i39 = iArr5[((int) (j12 >>> i38)) & 31];
                c5071a.f23816g = i38 + (i39 >> 16);
                int i41 = i39 & 65535;
                if (i41 < 16) {
                    int i42 = i34 + 1;
                    iArr2[i34] = i41;
                    if (i41 != 0) {
                        i37 -= SpenSettingSelectionInfo.FIND_TYPE_VIDEO >> i41;
                        i33 = i41;
                    }
                    i34 = i42;
                    i36 = 0;
                } else {
                    int i43 = i41 - 14;
                    int i44 = i41 == 16 ? i33 : 0;
                    if (i35 != i44) {
                        i35 = i44;
                        i36 = 0;
                    }
                    int iM12535d4 = C5071a.m12535d(c5071a, i43) + 3 + (i36 > 0 ? (i36 - 2) << i43 : i36);
                    int i45 = iM12535d4 - i36;
                    if (i34 + i45 > i11) {
                        throw new C5073c("symbol + repeatDelta > numSymbols");
                    }
                    int i46 = 0;
                    while (i46 < i45) {
                        iArr2[i34] = i35;
                        i46++;
                        i34++;
                    }
                    if (i35 != 0) {
                        i37 -= i45 << (15 - i35);
                    }
                    i36 = iM12535d4;
                }
            }
            if (i37 != 0) {
                throw new C5073c("Unused space");
            }
            int i47 = i11 - i34;
            int i48 = 0;
            while (i48 < i47) {
                int iMin = Math.min(i48 + SpenSettingSelectionInfo.FIND_TYPE_FORMULA, i47) - i48;
                System.arraycopy(f23840r, 0, iArr2, i34 + i48, iMin);
                i48 += iMin;
            }
        }
        if (!z11) {
            throw new C5073c("Can't readHuffmanCode");
        }
        m12537a(i12, 8, iArr, iArr2, i11);
    }

    /* JADX INFO: renamed from: g */
    public static int m12543g(int[] iArr, int i11, C5071a c5071a) {
        long j11 = c5071a.f23815f;
        int i12 = c5071a.f23816g;
        int i13 = (int) (j11 >>> i12);
        int i14 = i11 + (i13 & ScoverState.TYPE_NFC_SMART_COVER);
        int i15 = iArr[i14];
        int i16 = i15 >> 16;
        int i17 = i15 & 65535;
        if (i16 <= 8) {
            c5071a.f23816g = i12 + i16;
            return i17;
        }
        int i18 = iArr[i14 + i17 + ((i13 & ((1 << i16) - 1)) >>> 8)];
        c5071a.f23816g = (i18 >> 16) + 8 + i12;
        return i18 & 65535;
    }
}
