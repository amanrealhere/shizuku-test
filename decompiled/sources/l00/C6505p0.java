package l00;

import b50.AbstractC1064d;
import b50.InterfaceC1065e;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.OCDHelperConstant;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.sdk.cover.ScoverState;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import com.samsung.android.sivs.p073ai.sdkcommon.language.LlmServiceConst;
import h00.AbstractC5254o;
import h00.EnumC5244j;
import h00.InterfaceC5264w;
import java.util.Arrays;

/* JADX INFO: renamed from: l00.p0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6505p0 implements InterfaceC5264w, InterfaceC1065e {

    /* JADX INFO: renamed from: l2 */
    public static final short[] f28511l2;

    /* JADX INFO: renamed from: H */
    public final long[] f28512H;

    /* JADX INFO: renamed from: L */
    public final long[] f28513L;

    /* JADX INFO: renamed from: M */
    public final long[] f28514M;

    /* JADX INFO: renamed from: a */
    public final long[] f28515a;

    /* JADX INFO: renamed from: b */
    public final EnumC5244j f28516b;

    /* JADX INFO: renamed from: c */
    public final byte[] f28517c;

    /* JADX INFO: renamed from: d */
    public int f28518d;

    /* JADX INFO: renamed from: e */
    public final short[] f28519e;

    /* JADX INFO: renamed from: f */
    public final long[] f28520f;

    /* JADX INFO: renamed from: s */
    public final long[] f28521s;

    /* JADX INFO: renamed from: Q */
    public static final int[] f28502Q = {24, 35, 198, 232, 135, LlmServiceConst.Error.Code.DEVICE_WATCH_NOT_SUPPORT_TASK_ERROR, 1, 79, 54, 166, MOCRLang.ARMENIAN, 245, 121, 111, 145, 82, 96, 188, 155, 142, 163, 12, 123, 53, 29, 224, 215, 194, 46, 75, 254, 87, 21, 119, 55, 229, 159, 240, 74, 218, 88, 201, 41, 10, 177, MOCRLang.GURMUKHI, 107, 133, 189, 93, 16, 244, 203, 62, 5, Configuration.ScreenAiEngineConfiguration.FORCEAIVERSIONOVER20271_FIELD_NUMBER, 228, 39, 65, 139, 167, 125, 149, 216, 251, 238, 124, LlmServiceConst.Error.Code.DEVICE_INIT_ERROR, 221, 23, 71, 158, 202, 45, 191, 7, 173, 90, 131, 51, 99, 2, MOCRLang.MALAYALAM, 113, 200, 25, 73, 217, 242, 227, 91, 136, 154, 38, 50, 176, 233, 15, 213, 128, MOCRLang.GREEK, 205, 52, 72, ScoverState.TYPE_NFC_SMART_COVER, 122, 144, 95, 32, Configuration.ScreenAiEngineConfiguration.FORCEAFTERONEUI95_FIELD_NUMBER, 26, 174, 180, 84, 147, 34, 100, 241, 115, 18, 64, 8, 195, 236, 219, MOCRLang.PUNJABI, 141, 61, 151, 0, 207, 43, 118, MOCRLang.THAI, 214, 27, LlmServiceConst.Error.Code.DEVICE_WATCH_DATA_LAYER_ERROR, 175, 106, 80, 69, 243, 48, 239, 63, 85, 162, 234, 101, 186, 47, 192, 222, 28, 253, 77, 146, 117, 6, 138, 178, 230, 14, 31, 98, 212, 168, 150, 249, 197, 37, 89, 132, 114, 57, 76, 94, MOCRLang.KANNADA, 56, MOCRLang.BENGALI, 209, 165, 226, 97, 179, 33, 156, 30, 67, 199, 252, 4, 81, 153, 109, 13, LlmServiceConst.Error.Code.DEVICE_EXCEED_RATE_LIMIT, 223, 126, 36, 59, 171, 206, 17, 143, 78, LlmServiceConst.Error.Code.DEVICE_WATCH_INTERNAL_ERROR, 235, 60, 129, 148, 247, 185, 19, 44, 211, 231, MOCRLang.TELUGU, 196, 3, 86, 68, 127, 169, 42, 187, 193, 83, MOCRLang.LAO, 11, 157, OCDHelperConstant.EFFECT_HEAVY_CLICK_TIC, 49, 116, 246, 70, 172, 137, 20, 225, 22, 58, 105, 9, 112, LlmServiceConst.Error.Code.DEVICE_WATCH_ON_DEVICE_PACKAGE_ERROR, 208, 237, 204, 66, 152, 164, 40, 92, 248, 134};

    /* JADX INFO: renamed from: X */
    public static final long[] f28504X = new long[256];

    /* JADX INFO: renamed from: Y */
    public static final long[] f28505Y = new long[256];

    /* JADX INFO: renamed from: Z */
    public static final long[] f28506Z = new long[256];

    /* JADX INFO: renamed from: V1 */
    public static final long[] f28503V1 = new long[256];

    /* JADX INFO: renamed from: h2 */
    public static final long[] f28507h2 = new long[256];

    /* JADX INFO: renamed from: i2 */
    public static final long[] f28508i2 = new long[256];

    /* JADX INFO: renamed from: j2 */
    public static final long[] f28509j2 = new long[256];

    /* JADX INFO: renamed from: k2 */
    public static final long[] f28510k2 = new long[256];

    static {
        short[] sArr = new short[32];
        f28511l2 = sArr;
        sArr[31] = 8;
        for (int i11 = 0; i11 < 256; i11++) {
            int i12 = f28502Q[i11];
            int i13 = ((-(i12 >>> 7)) & 285) ^ (i12 << 1);
            int i14 = ((-(i13 >>> 7)) & 285) ^ (i13 << 1);
            int i15 = i14 ^ i12;
            int i16 = ((-(i14 >>> 7)) & 285) ^ (i14 << 1);
            int i17 = i16 ^ i12;
            f28504X[i11] = m14466a(i12, i12, i14, i12, i16, i15, i13, i17);
            f28505Y[i11] = m14466a(i17, i12, i12, i14, i12, i16, i15, i13);
            f28506Z[i11] = m14466a(i13, i17, i12, i12, i14, i12, i16, i15);
            f28503V1[i11] = m14466a(i15, i13, i17, i12, i12, i14, i12, i16);
            f28507h2[i11] = m14466a(i16, i15, i13, i17, i12, i12, i14, i12);
            f28508i2[i11] = m14466a(i12, i16, i15, i13, i17, i12, i12, i14);
            f28509j2[i11] = m14466a(i14, i12, i16, i15, i13, i17, i12, i12);
            f28510k2[i11] = m14466a(i12, i14, i12, i16, i15, i13, i17, i12);
        }
    }

    public C6505p0() {
        EnumC5244j enumC5244j = EnumC5244j.ANY;
        long[] jArr = new long[11];
        this.f28515a = jArr;
        this.f28517c = new byte[64];
        this.f28518d = 0;
        this.f28519e = new short[32];
        this.f28520f = new long[8];
        this.f28521s = new long[8];
        this.f28512H = new long[8];
        this.f28513L = new long[8];
        this.f28514M = new long[8];
        jArr[0] = 0;
        for (int i11 = 1; i11 <= 10; i11++) {
            int i12 = (i11 - 1) * 8;
            this.f28515a[i11] = (((((((f28504X[i12] & (-72057594037927936L)) ^ (f28505Y[i12 + 1] & 71776119061217280L)) ^ (f28506Z[i12 + 2] & 280375465082880L)) ^ (f28503V1[i12 + 3] & 1095216660480L)) ^ (f28507h2[i12 + 4] & SeslTokenColorPrimitives.basic_token_gray_black)) ^ (f28508i2[i12 + 5] & 16711680)) ^ (f28509j2[i12 + 6] & 65280)) ^ (f28510k2[i12 + 7] & 255);
        }
        this.f28516b = enumC5244j;
        AbstractC6503o0.m14460a(this);
        AbstractC5254o.m12721a();
    }

    /* JADX INFO: renamed from: a */
    public static long m14466a(int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        return (((((((((long) i12) << 48) ^ (((long) i11) << 56)) ^ (((long) i13) << 40)) ^ (((long) i14) << 32)) ^ (((long) i15) << 24)) ^ (((long) i16) << 16)) ^ (((long) i17) << 8)) ^ ((long) i18);
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: b */
    public final String mo11224b() {
        return "Whirlpool";
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: c */
    public final int mo11225c(int i11, byte[] bArr) {
        byte[] bArr2 = new byte[32];
        int i12 = 0;
        for (int i13 = 0; i13 < 32; i13++) {
            bArr2[i13] = (byte) (this.f28519e[i13] & 255);
        }
        int i14 = this.f28518d;
        byte[] bArr3 = this.f28517c;
        bArr3[i14] = (byte) (bArr3[i14] | 128);
        int i15 = i14 + 1;
        this.f28518d = i15;
        if (i15 == bArr3.length) {
            m14467j();
        }
        if (this.f28518d > 32) {
            while (this.f28518d != 0) {
                mo11226d((byte) 0);
            }
        }
        while (this.f28518d <= 32) {
            mo11226d((byte) 0);
        }
        System.arraycopy(bArr2, 0, bArr3, 32, 32);
        m14467j();
        while (true) {
            long[] jArr = this.f28520f;
            if (i12 >= jArr.length) {
                reset();
                return 64;
            }
            AbstractC1064d.m2629Q(jArr[i12], i11, bArr);
            i11 += 8;
            i12++;
        }
    }

    @Override // b50.InterfaceC1065e
    public final InterfaceC1065e copy() {
        return new C6505p0(this);
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: d */
    public final void mo11226d(byte b9) {
        int i11 = this.f28518d;
        byte[] bArr = this.f28517c;
        bArr[i11] = b9;
        int i12 = i11 + 1;
        this.f28518d = i12;
        if (i12 == bArr.length) {
            m14467j();
        }
        short[] sArr = this.f28519e;
        int i13 = 0;
        for (int length = sArr.length - 1; length >= 0; length--) {
            int i14 = (sArr[length] & 255) + f28511l2[length] + i13;
            i13 = i14 >>> 8;
            sArr[length] = (short) (i14 & ScoverState.TYPE_NFC_SMART_COVER);
        }
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: e */
    public final void mo11227e(int i11, int i12, byte[] bArr) {
        while (i12 > 0) {
            mo11226d(bArr[i11]);
            i11++;
            i12--;
        }
    }

    @Override // b50.InterfaceC1065e
    /* JADX INFO: renamed from: f */
    public final void mo2666f(InterfaceC1065e interfaceC1065e) {
        C6505p0 c6505p0 = (C6505p0) interfaceC1065e;
        long[] jArr = c6505p0.f28515a;
        long[] jArr2 = this.f28515a;
        System.arraycopy(jArr, 0, jArr2, 0, jArr2.length);
        byte[] bArr = c6505p0.f28517c;
        byte[] bArr2 = this.f28517c;
        System.arraycopy(bArr, 0, bArr2, 0, bArr2.length);
        this.f28518d = c6505p0.f28518d;
        short[] sArr = c6505p0.f28519e;
        short[] sArr2 = this.f28519e;
        System.arraycopy(sArr, 0, sArr2, 0, sArr2.length);
        long[] jArr3 = c6505p0.f28520f;
        long[] jArr4 = this.f28520f;
        System.arraycopy(jArr3, 0, jArr4, 0, jArr4.length);
        long[] jArr5 = c6505p0.f28521s;
        long[] jArr6 = this.f28521s;
        System.arraycopy(jArr5, 0, jArr6, 0, jArr6.length);
        long[] jArr7 = c6505p0.f28512H;
        long[] jArr8 = this.f28512H;
        System.arraycopy(jArr7, 0, jArr8, 0, jArr8.length);
        long[] jArr9 = c6505p0.f28513L;
        long[] jArr10 = this.f28513L;
        System.arraycopy(jArr9, 0, jArr10, 0, jArr10.length);
        long[] jArr11 = c6505p0.f28514M;
        long[] jArr12 = this.f28514M;
        System.arraycopy(jArr11, 0, jArr12, 0, jArr12.length);
    }

    @Override // h00.InterfaceC5264w
    /* JADX INFO: renamed from: g */
    public final int mo12732g() {
        return 64;
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: i */
    public final int mo11228i() {
        return 64;
    }

    /* JADX INFO: renamed from: j */
    public final void m14467j() {
        long[] jArr;
        int i11;
        byte[] bArr;
        long[] jArr2;
        long[] jArr3;
        long[] jArr4;
        long[] jArr5;
        long[] jArr6;
        long[] jArr7;
        long[] jArr8;
        long[] jArr9;
        long[] jArr10;
        long[] jArr11;
        long[] jArr12;
        long[] jArr13;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        while (true) {
            jArr = this.f28513L;
            int length = jArr.length;
            i11 = 8;
            bArr = this.f28517c;
            if (i13 >= length) {
                break;
            }
            jArr[i13] = AbstractC1064d.m2644e(i14, bArr);
            i14 += 8;
            i13++;
        }
        int i15 = 0;
        while (true) {
            jArr2 = this.f28520f;
            jArr3 = this.f28514M;
            jArr4 = this.f28521s;
            if (i15 >= 8) {
                break;
            }
            long j11 = jArr[i15];
            long j12 = jArr2[i15];
            jArr4[i15] = j12;
            jArr3[i15] = j11 ^ j12;
            i15++;
        }
        int i16 = 1;
        while (i16 <= 10) {
            int i17 = i12;
            while (true) {
                jArr5 = f28510k2;
                jArr6 = f28509j2;
                jArr7 = f28508i2;
                jArr8 = f28507h2;
                jArr9 = f28503V1;
                jArr10 = f28506Z;
                jArr11 = f28505Y;
                jArr12 = f28504X;
                jArr13 = this.f28512H;
                if (i17 >= i11) {
                    break;
                }
                jArr13[i17] = 0;
                long j13 = jArr12[((int) (jArr4[i17 & 7] >>> 56)) & ScoverState.TYPE_NFC_SMART_COVER];
                jArr13[i17] = j13;
                int i18 = i11;
                long j14 = jArr11[((int) (jArr4[(i17 - 1) & 7] >>> 48)) & ScoverState.TYPE_NFC_SMART_COVER] ^ j13;
                jArr13[i17] = j14;
                long j15 = j14 ^ jArr10[((int) (jArr4[(i17 - 2) & 7] >>> 40)) & ScoverState.TYPE_NFC_SMART_COVER];
                jArr13[i17] = j15;
                long j16 = j15 ^ jArr9[((int) (jArr4[(i17 - 3) & 7] >>> 32)) & ScoverState.TYPE_NFC_SMART_COVER];
                jArr13[i17] = j16;
                long j17 = j16 ^ jArr8[((int) (jArr4[(i17 - 4) & 7] >>> 24)) & ScoverState.TYPE_NFC_SMART_COVER];
                jArr13[i17] = j17;
                long j18 = j17 ^ jArr7[((int) (jArr4[(i17 - 5) & 7] >>> 16)) & ScoverState.TYPE_NFC_SMART_COVER];
                jArr13[i17] = j18;
                long j19 = j18 ^ jArr6[((int) (jArr4[(i17 - 6) & 7] >>> i18)) & ScoverState.TYPE_NFC_SMART_COVER];
                jArr13[i17] = j19;
                jArr13[i17] = j19 ^ jArr5[((int) jArr4[(i17 - 7) & 7]) & ScoverState.TYPE_NFC_SMART_COVER];
                i17++;
                bArr = bArr;
                i11 = i18;
            }
            int i19 = i11;
            byte[] bArr2 = bArr;
            System.arraycopy(jArr13, i12, jArr4, i12, jArr4.length);
            jArr4[i12] = jArr4[i12] ^ this.f28515a[i16];
            int i21 = i12;
            for (int i22 = i19; i21 < i22; i22 = 8) {
                long j21 = jArr4[i21];
                jArr13[i21] = j21;
                long j22 = jArr12[((int) (jArr3[i21 & 7] >>> 56)) & ScoverState.TYPE_NFC_SMART_COVER] ^ j21;
                jArr13[i21] = j22;
                long j23 = j22 ^ jArr11[((int) (jArr3[(i21 - 1) & 7] >>> 48)) & ScoverState.TYPE_NFC_SMART_COVER];
                jArr13[i21] = j23;
                long j24 = j23 ^ jArr10[((int) (jArr3[(i21 - 2) & 7] >>> 40)) & ScoverState.TYPE_NFC_SMART_COVER];
                jArr13[i21] = j24;
                long j25 = j24 ^ jArr9[((int) (jArr3[(i21 - 3) & 7] >>> 32)) & ScoverState.TYPE_NFC_SMART_COVER];
                jArr13[i21] = j25;
                long j26 = j25 ^ jArr8[((int) (jArr3[(i21 - 4) & 7] >>> 24)) & ScoverState.TYPE_NFC_SMART_COVER];
                jArr13[i21] = j26;
                long j27 = j26 ^ jArr7[((int) (jArr3[(i21 - 5) & 7] >>> 16)) & ScoverState.TYPE_NFC_SMART_COVER];
                jArr13[i21] = j27;
                long j28 = j27 ^ jArr6[((int) (jArr3[(i21 - 6) & 7] >>> 8)) & ScoverState.TYPE_NFC_SMART_COVER];
                jArr13[i21] = j28;
                jArr13[i21] = j28 ^ jArr5[((int) jArr3[(i21 - 7) & 7]) & ScoverState.TYPE_NFC_SMART_COVER];
                i21++;
                i16 = i16;
            }
            System.arraycopy(jArr13, 0, jArr3, 0, jArr3.length);
            i16++;
            bArr = bArr2;
            i12 = 0;
            i11 = 8;
        }
        byte[] bArr3 = bArr;
        int i23 = i11;
        for (int i24 = 0; i24 < i23; i24++) {
            jArr2[i24] = jArr2[i24] ^ (jArr3[i24] ^ jArr[i24]);
        }
        this.f28518d = 0;
        Arrays.fill(bArr3, (byte) 0);
    }

    @Override // h00.InterfaceC5263v
    public final void reset() {
        this.f28518d = 0;
        Arrays.fill(this.f28519e, (short) 0);
        Arrays.fill(this.f28517c, (byte) 0);
        Arrays.fill(this.f28520f, 0L);
        Arrays.fill(this.f28521s, 0L);
        Arrays.fill(this.f28512H, 0L);
        Arrays.fill(this.f28513L, 0L);
        Arrays.fill(this.f28514M, 0L);
    }

    public C6505p0(C6505p0 c6505p0) {
        this.f28515a = new long[11];
        this.f28517c = new byte[64];
        this.f28518d = 0;
        this.f28519e = new short[32];
        this.f28520f = new long[8];
        this.f28521s = new long[8];
        this.f28512H = new long[8];
        this.f28513L = new long[8];
        this.f28514M = new long[8];
        this.f28516b = c6505p0.f28516b;
        mo2666f(c6505p0);
        AbstractC6503o0.m14460a(this);
        AbstractC5254o.m12721a();
    }
}
