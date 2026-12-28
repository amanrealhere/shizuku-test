package o20;

import com.google.protobuf.EnumC1814f0;
import com.samsung.android.sdk.cover.ScoverState;
import com.samsung.android.sdk.routines.p070v3.data.result.CustomCodeBase;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import p545x9.AbstractC11829o7;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: o20.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7789a {

    /* JADX INFO: renamed from: a */
    public static final int[] f32557a = {-19, -1, -1, -1, -1, -1, -1, EnumC1814f0.EDITION_MAX_VALUE};

    /* JADX INFO: renamed from: b */
    public static final int[] f32558b = {-32595792, -7943725, 4688975, 3500415, 6194736, 33281959, -12573105, -1002827, 163343, 5703241};

    /* JADX INFO: renamed from: c */
    public static final int[] f32559c = {-1, -1, -1, -1, -1, -1, -1, -2, -1, -1, -1, -1, -1, -1};

    /* JADX INFO: renamed from: A */
    public static int m16481A(int[] iArr) {
        int i11 = 0;
        for (int i12 = 0; i12 < 10; i12++) {
            i11 |= iArr[i12];
        }
        return ((i11 - 1) & (~i11)) >> 31;
    }

    /* JADX INFO: renamed from: B */
    public static int m16482B(int[] iArr) {
        int i11 = 0;
        for (int i12 = 0; i12 < 16; i12++) {
            i11 |= iArr[i12];
        }
        return ((i11 - 1) & (~i11)) >> 31;
    }

    /* JADX INFO: renamed from: C */
    public static void m16483C(int i11, int[] iArr, int[] iArr2) {
        int i12 = iArr[0];
        int i13 = iArr[1];
        int i14 = iArr[2];
        int i15 = iArr[3];
        int i16 = iArr[4];
        int i17 = iArr[5];
        int i18 = iArr[6];
        int i19 = iArr[7];
        int i21 = iArr[8];
        int i22 = iArr[9];
        int i23 = iArr[10];
        int i24 = iArr[11];
        int i25 = iArr[12];
        int i26 = iArr[13];
        int i27 = iArr[14];
        int i28 = iArr[15];
        long j11 = i11;
        long j12 = ((long) i13) * j11;
        int i29 = ((int) j12) & 268435455;
        long j13 = j12 >>> 28;
        long j14 = ((long) i17) * j11;
        int i31 = ((int) j14) & 268435455;
        long j15 = j14 >>> 28;
        long j16 = ((long) i22) * j11;
        int i32 = ((int) j16) & 268435455;
        long j17 = j16 >>> 28;
        long j18 = ((long) i26) * j11;
        int i33 = ((int) j18) & 268435455;
        long j19 = j18 >>> 28;
        long j21 = (((long) i14) * j11) + j13;
        iArr2[2] = ((int) j21) & 268435455;
        long j22 = j21 >>> 28;
        long j23 = (((long) i18) * j11) + j15;
        iArr2[6] = ((int) j23) & 268435455;
        long j24 = j23 >>> 28;
        long j25 = (((long) i23) * j11) + j17;
        iArr2[10] = ((int) j25) & 268435455;
        long j26 = (((long) i27) * j11) + j19;
        iArr2[14] = ((int) j26) & 268435455;
        long j27 = j26 >>> 28;
        long j28 = (((long) i15) * j11) + j22;
        iArr2[3] = ((int) j28) & 268435455;
        long j29 = (((long) i19) * j11) + j24;
        iArr2[7] = ((int) j29) & 268435455;
        long j31 = (((long) i24) * j11) + (j25 >>> 28);
        iArr2[11] = ((int) j31) & 268435455;
        long j32 = j31 >>> 28;
        long j33 = (((long) i28) * j11) + j27;
        iArr2[15] = ((int) j33) & 268435455;
        long j34 = j33 >>> 28;
        long j35 = (((long) i16) * j11) + (j28 >>> 28);
        iArr2[4] = ((int) j35) & 268435455;
        long j36 = j35 >>> 28;
        long j37 = (((long) i21) * j11) + (j29 >>> 28) + j34;
        iArr2[8] = ((int) j37) & 268435455;
        long j38 = (((long) i25) * j11) + j32;
        iArr2[12] = ((int) j38) & 268435455;
        long j39 = j38 >>> 28;
        long j41 = (((long) i12) * j11) + j34;
        iArr2[0] = ((int) j41) & 268435455;
        iArr2[1] = i29 + ((int) (j41 >>> 28));
        iArr2[5] = i31 + ((int) j36);
        iArr2[9] = i32 + ((int) (j37 >>> 28));
        iArr2[13] = i33 + ((int) j39);
    }

    /* JADX INFO: renamed from: D */
    public static void m16484D(int[] iArr, int[] iArr2) {
        int i11 = iArr[0];
        int i12 = iArr[1];
        int i13 = iArr[2];
        int i14 = iArr[3];
        int i15 = iArr[4];
        int i16 = iArr[5];
        int i17 = iArr[6];
        int i18 = iArr[7];
        int i19 = iArr[8];
        long j11 = 121666;
        long j12 = ((long) i13) * j11;
        int i21 = ((int) j12) & 33554431;
        long j13 = j12 >> 25;
        long j14 = ((long) i15) * j11;
        int i22 = ((int) j14) & 33554431;
        long j15 = ((long) i18) * j11;
        long j16 = ((long) iArr[9]) * j11;
        int i23 = ((int) j16) & 33554431;
        long j17 = (((long) i11) * j11) + ((j16 >> 25) * 38);
        iArr2[0] = ((int) j17) & 67108863;
        long j18 = (((long) i16) * j11) + (j14 >> 25);
        iArr2[5] = ((int) j18) & 67108863;
        long j19 = (((long) i12) * j11) + (j17 >> 26);
        iArr2[1] = ((int) j19) & 67108863;
        long j21 = (((long) i14) * j11) + j13;
        iArr2[3] = ((int) j21) & 67108863;
        long j22 = (((long) i17) * j11) + (j18 >> 26);
        iArr2[6] = ((int) j22) & 67108863;
        long j23 = (((long) i19) * j11) + (j15 >> 25);
        iArr2[8] = ((int) j23) & 67108863;
        iArr2[2] = ((int) (j19 >> 26)) + i21;
        iArr2[4] = i22 + ((int) (j21 >> 26));
        iArr2[7] = (((int) j15) & 33554431) + ((int) (j22 >> 26));
        iArr2[9] = i23 + ((int) (j23 >> 26));
    }

    /* JADX INFO: renamed from: E */
    public static void m16485E(int[] iArr, int[] iArr2, int[] iArr3) {
        int i11 = iArr[0];
        int i12 = iArr2[0];
        int i13 = iArr[1];
        int i14 = iArr2[1];
        int i15 = iArr[2];
        int i16 = iArr2[2];
        int i17 = iArr[3];
        int i18 = iArr2[3];
        int i19 = iArr[4];
        int i21 = iArr2[4];
        int i22 = iArr[5];
        int i23 = iArr2[5];
        int i24 = iArr[6];
        int i25 = iArr2[6];
        int i26 = iArr[7];
        int i27 = iArr2[7];
        int i28 = iArr[8];
        int i29 = iArr2[8];
        int i31 = iArr[9];
        int i32 = iArr2[9];
        long j11 = i11;
        long j12 = i12;
        long j13 = j11 * j12;
        long j14 = i14;
        long j15 = j11 * j14;
        long j16 = i13;
        long j17 = (j16 * j12) + j15;
        long j18 = i16;
        long j19 = (j16 * j14) + (j11 * j18);
        long j21 = i15;
        long j22 = (j21 * j12) + j19;
        long j23 = ((j21 * j14) + (j16 * j18)) << 1;
        long j24 = i18;
        long j25 = j11 * j24;
        long j26 = i17;
        long jM17543d = AbstractC8471a.m17543d(j26, j12, j25, j23);
        long j27 = (j21 * j18) << 1;
        long j28 = i21;
        long j29 = i19;
        long jM17543d2 = AbstractC8471a.m17543d(j29, j12, (j26 * j14) + (j16 * j24) + (j11 * j28), j27);
        long j31 = ((j29 * j14) + ((j26 * j18) + ((j21 * j24) + (j16 * j28)))) << 1;
        long j32 = (j26 * j24) + (((j29 * j18) + (j21 * j28)) << 1);
        long j33 = (j29 * j24) + (j26 * j28);
        long j34 = (j29 * j28) << 1;
        long j35 = i22;
        long j36 = i23;
        long j37 = j35 * j36;
        long j38 = i25;
        long j39 = j35 * j38;
        long j41 = i24;
        long j42 = (j41 * j36) + j39;
        long j43 = i27;
        long j44 = (j41 * j38) + (j35 * j43);
        long j45 = i26;
        long j46 = i29;
        long j47 = j35 * j46;
        long j48 = i28;
        long jM17543d3 = AbstractC8471a.m17543d(j48, j36, j47, ((j45 * j38) + (j41 * j43)) << 1);
        long j49 = i32;
        long j51 = (j48 * j38) + (j41 * j46) + (j35 * j49);
        long j52 = i31;
        long jM17543d4 = AbstractC8471a.m17543d(j52, j36, j51, (j45 * j43) << 1);
        long j53 = j13 - (((j38 * j52) + ((j48 * j43) + ((j45 * j46) + (j41 * j49)))) * 76);
        long j54 = j17 - (((j48 * j46) + (((j43 * j52) + (j45 * j49)) << 1)) * 38);
        long j55 = j22 - (((j52 * j46) + (j48 * j49)) * 38);
        long j56 = jM17543d - ((j49 * j52) * 76);
        long j57 = j31 - j37;
        long j58 = j32 - j42;
        long j59 = j33 - ((j45 * j36) + j44);
        long j60 = j34 - jM17543d3;
        long j61 = i11 + i22;
        long j62 = i12 + i23;
        long j63 = j61 * j62;
        long j64 = i14 + i25;
        long j65 = j61 * j64;
        long j66 = i13 + i24;
        long j67 = (j66 * j62) + j65;
        long j68 = i16 + i27;
        long j69 = i15 + i26;
        long j70 = (j69 * j62) + (j66 * j64) + (j61 * j68);
        long j71 = ((j69 * j64) + (j66 * j68)) << 1;
        long j72 = i18 + i29;
        long j73 = i17 + i28;
        long jM17543d5 = AbstractC8471a.m17543d(j73, j62, j61 * j72, j71);
        long j74 = i21 + i32;
        long j75 = i19 + i31;
        long jM17543d6 = AbstractC8471a.m17543d(j75, j62, (j73 * j64) + (j66 * j72) + (j61 * j74), (j69 * j68) << 1);
        long j76 = ((j64 * j75) + ((j73 * j68) + ((j69 * j72) + (j66 * j74)))) << 1;
        long j77 = (j73 * j72) + (((j68 * j75) + (j69 * j74)) << 1);
        long j78 = (j75 * j72) + (j73 * j74);
        long j79 = (j74 * j75) << 1;
        long j80 = (jM17543d5 - j56) + j60;
        int i33 = ((int) j80) & 67108863;
        long j81 = ((jM17543d6 - jM17543d2) - jM17543d4) + (j80 >> 26);
        int i34 = ((int) j81) & 33554431;
        long j82 = ((((j81 >> 25) + j76) - j57) * 38) + j53;
        iArr3[0] = ((int) j82) & 67108863;
        long j83 = ((j77 - j58) * 38) + j54 + (j82 >> 26);
        iArr3[1] = ((int) j83) & 67108863;
        long j84 = ((j78 - j59) * 38) + j55 + (j83 >> 26);
        iArr3[2] = ((int) j84) & 33554431;
        long j85 = ((j79 - j60) * 38) + j56 + (j84 >> 25);
        iArr3[3] = ((int) j85) & 67108863;
        long jM17543d7 = AbstractC8471a.m17543d(jM17543d4, 38L, jM17543d2, j85 >> 26);
        iArr3[4] = ((int) jM17543d7) & 33554431;
        long j86 = (j63 - j53) + j57 + (jM17543d7 >> 25);
        iArr3[5] = ((int) j86) & 67108863;
        long j87 = (j67 - j54) + j58 + (j86 >> 26);
        iArr3[6] = ((int) j87) & 67108863;
        long j88 = (j70 - j55) + j59 + (j87 >> 26);
        iArr3[7] = ((int) j88) & 33554431;
        long j89 = (j88 >> 25) + ((long) i33);
        iArr3[8] = ((int) j89) & 67108863;
        iArr3[9] = i34 + ((int) (j89 >> 26));
    }

    /* JADX INFO: renamed from: F */
    public static void m16486F(int[] iArr, int[] iArr2, int[] iArr3) {
        int i11 = iArr[0];
        int i12 = iArr[1];
        int i13 = iArr[2];
        int i14 = iArr[3];
        int i15 = iArr[4];
        int i16 = iArr[5];
        int i17 = iArr[6];
        int i18 = iArr[7];
        int i19 = iArr[8];
        int i21 = iArr[9];
        int i22 = iArr[10];
        int i23 = iArr[11];
        int i24 = iArr[12];
        int i25 = iArr[13];
        int i26 = iArr[14];
        int i27 = iArr[15];
        int i28 = iArr2[0];
        int i29 = iArr2[1];
        int i31 = iArr2[2];
        int i32 = iArr2[3];
        int i33 = iArr2[4];
        int i34 = iArr2[5];
        int i35 = iArr2[6];
        int i36 = iArr2[7];
        int i37 = iArr2[8];
        int i38 = iArr2[9];
        int i39 = iArr2[10];
        int i41 = iArr2[11];
        int i42 = iArr2[12];
        int i43 = iArr2[13];
        int i44 = iArr2[14];
        int i45 = iArr2[15];
        int i46 = i11 + i19;
        int i47 = i12 + i21;
        int i48 = i13 + i22;
        int i49 = i14 + i23;
        int i51 = i15 + i24;
        int i52 = i16 + i25;
        int i53 = i17 + i26;
        int i54 = i18 + i27;
        int i55 = i28 + i37;
        int i56 = i29 + i38;
        int i57 = i31 + i39;
        int i58 = i32 + i41;
        int i59 = i33 + i42;
        int i60 = i34 + i43;
        int i61 = i35 + i44;
        int i62 = i36 + i45;
        long j11 = i11;
        long j12 = i28;
        long j13 = j11 * j12;
        long j14 = i18;
        long j15 = i29;
        long j16 = j14 * j15;
        long j17 = i17;
        long j18 = i31;
        long j19 = (j17 * j18) + j16;
        long j21 = i16;
        long j22 = i32;
        long j23 = i15;
        long j24 = i33;
        long j25 = i14;
        long j26 = i34;
        long j27 = (j25 * j26) + (j23 * j24) + (j21 * j22) + j19;
        long j28 = i13;
        long j29 = i35;
        long j31 = i12;
        long j32 = i36;
        long j33 = j31 * j32;
        long j34 = i19;
        long j35 = i37;
        long j36 = j34 * j35;
        long j37 = i27;
        long j38 = i38;
        long j39 = j37 * j38;
        long j41 = i26;
        long j42 = i39;
        long j43 = (j41 * j42) + j39;
        long j44 = i25;
        long j45 = i41;
        long j46 = (j44 * j45) + j43;
        long j47 = i24;
        long j48 = i42;
        long j49 = (j47 * j48) + j46;
        long j51 = i23;
        long j52 = i43;
        long j53 = (j51 * j52) + j49;
        long j54 = i22;
        long j55 = i44;
        long j56 = (j54 * j55) + j53;
        long j57 = i21;
        long j58 = i45;
        long j59 = (j57 * j58) + j56;
        long j60 = i46;
        long j61 = i55;
        long j62 = j60 * j61;
        long j63 = i54;
        long j64 = i56;
        long j65 = j63 * j64;
        long j66 = i53;
        long j67 = i57;
        long j68 = (j66 * j67) + j65;
        long j69 = i52;
        long j70 = i58;
        long j71 = (j69 * j70) + j68;
        long j72 = i51;
        long j73 = i59;
        long j74 = (j72 * j73) + j71;
        long j75 = i49;
        long j76 = i60;
        long j77 = (j75 * j76) + j74;
        long j78 = i48;
        long j79 = i61;
        long j80 = (j78 * j79) + j77;
        long j81 = i47;
        long j82 = i62;
        long j83 = (j81 * j82) + j80;
        long j84 = ((j13 + j36) + j83) - (j33 + ((j28 * j29) + j27));
        int i63 = ((int) j84) & 268435455;
        long j85 = ((j59 + j62) - j13) + j83;
        int i64 = ((int) j85) & 268435455;
        long j86 = j85 >>> 28;
        long j87 = (j11 * j15) + (j31 * j12);
        long j88 = (j54 * j58) + (j51 * j55) + (j47 * j52) + (j44 * j48) + (j41 * j45) + (j37 * j42);
        long j89 = (j60 * j64) + (j81 * j61);
        long j90 = (j78 * j82) + (j75 * j79) + (j72 * j76) + (j69 * j73) + (j66 * j70) + (j63 * j67);
        long j91 = (((j87 + ((j34 * j38) + (j57 * j35))) + j90) - ((j28 * j32) + ((j25 * j29) + ((j23 * j26) + ((j21 * j24) + ((j17 * j22) + (j14 * j18))))))) + (j84 >>> 28);
        int i65 = ((int) j91) & 268435455;
        long j92 = j91 >>> 28;
        long j93 = ((j88 + j89) - j87) + j90 + j86;
        int i66 = ((int) j93) & 268435455;
        long j94 = j93 >>> 28;
        long j95 = (j11 * j18) + (j31 * j15) + (j28 * j12);
        long j96 = (j51 * j58) + (j47 * j55) + (j44 * j52) + (j41 * j48) + (j37 * j45);
        long j97 = (j60 * j67) + (j81 * j64) + (j78 * j61);
        long j98 = (j75 * j82) + (j72 * j79) + (j69 * j76) + (j66 * j73) + (j63 * j70);
        long j99 = (((j95 + ((j34 * j42) + ((j57 * j38) + (j54 * j35)))) + j98) - ((j25 * j32) + ((j23 * j29) + ((j21 * j26) + ((j17 * j24) + (j14 * j22)))))) + j92;
        int i67 = ((int) j99) & 268435455;
        long j100 = j99 >>> 28;
        long j101 = ((j96 + j97) - j95) + j98 + j94;
        int i68 = ((int) j101) & 268435455;
        long j102 = j101 >>> 28;
        long j103 = (j11 * j22) + (j31 * j18) + (j28 * j15) + (j25 * j12);
        long j104 = (j47 * j58) + (j44 * j55) + (j41 * j52) + (j37 * j48);
        long j105 = (j60 * j70) + (j81 * j67) + (j78 * j64) + (j75 * j61);
        long j106 = (j72 * j82) + (j69 * j79) + (j66 * j76) + (j63 * j73);
        long j107 = (((j103 + ((j34 * j45) + ((j57 * j42) + ((j54 * j38) + (j51 * j35))))) + j106) - ((j23 * j32) + ((j21 * j29) + ((j17 * j26) + (j14 * j24))))) + j100;
        int i69 = ((int) j107) & 268435455;
        long j108 = j107 >>> 28;
        long j109 = ((j104 + j105) - j103) + j106 + j102;
        int i70 = ((int) j109) & 268435455;
        long j110 = j109 >>> 28;
        long j111 = (j11 * j24) + (j31 * j22) + (j28 * j18) + (j25 * j15) + (j23 * j12);
        long j112 = (j44 * j58) + (j41 * j55) + (j37 * j52);
        long j113 = (j60 * j73) + (j81 * j70) + (j78 * j67) + (j75 * j64) + (j72 * j61);
        long j114 = (j69 * j82) + (j66 * j79) + (j63 * j76);
        long j115 = (((j111 + ((j34 * j48) + ((j57 * j45) + ((j54 * j42) + ((j51 * j38) + (j47 * j35)))))) + j114) - ((j21 * j32) + ((j17 * j29) + (j14 * j26)))) + j108;
        int i71 = ((int) j115) & 268435455;
        long j116 = j115 >>> 28;
        long j117 = ((j112 + j113) - j111) + j114 + j110;
        int i72 = ((int) j117) & 268435455;
        long j118 = j117 >>> 28;
        long j119 = (j11 * j26) + (j31 * j24) + (j28 * j22) + (j25 * j18) + (j23 * j15) + (j21 * j12);
        long j120 = (j41 * j58) + (j37 * j55);
        long j121 = (j60 * j76) + (j81 * j73) + (j78 * j70) + (j75 * j67) + (j72 * j64) + (j69 * j61);
        long j122 = (j66 * j82) + (j63 * j79);
        long j123 = (((j119 + ((j34 * j52) + ((j57 * j48) + ((j54 * j45) + ((j51 * j42) + ((j47 * j38) + (j44 * j35))))))) + j122) - ((j17 * j32) + (j14 * j29))) + j116;
        int i73 = ((int) j123) & 268435455;
        long j124 = j123 >>> 28;
        long j125 = ((j120 + j121) - j119) + j122 + j118;
        int i74 = ((int) j125) & 268435455;
        long j126 = j125 >>> 28;
        long j127 = (j11 * j29) + (j31 * j26) + (j28 * j24) + (j25 * j22) + (j23 * j18) + (j21 * j15) + (j17 * j12);
        long j128 = j37 * j58;
        long j129 = (j60 * j79) + (j81 * j76) + (j78 * j73) + (j75 * j70) + (j72 * j67) + (j69 * j64) + (j66 * j61);
        long j130 = j63 * j82;
        long j131 = (((j127 + ((j34 * j55) + ((j57 * j52) + ((j54 * j48) + ((j51 * j45) + ((j47 * j42) + ((j44 * j38) + (j41 * j35)))))))) + j130) - (j14 * j32)) + j124;
        int i75 = ((int) j131) & 268435455;
        long j132 = j131 >>> 28;
        long j133 = ((j128 + j129) - j127) + j130 + j126;
        long j134 = j25 * j24;
        long j135 = (j11 * j32) + (j31 * j29) + (j28 * j26) + j134 + (j23 * j22) + (j21 * j18) + (j17 * j15) + (j12 * j14);
        long j136 = (j34 * j58) + (j57 * j55) + (j54 * j52) + (j51 * j48) + (j47 * j45) + (j44 * j42) + (j41 * j38) + (j37 * j35) + j135 + j132;
        int i76 = ((int) j136) & 268435455;
        long j137 = (((j60 * j82) + ((j81 * j79) + ((j78 * j76) + ((j75 * j73) + ((j72 * j70) + ((j69 * j67) + ((j66 * j64) + (j63 * j61)))))))) - j135) + (j133 >>> 28);
        long j138 = j137 >>> 28;
        long j139 = (j136 >>> 28) + j138 + ((long) i64);
        long j140 = j138 + ((long) i63);
        iArr3[0] = ((int) j140) & 268435455;
        iArr3[1] = i65 + ((int) (j140 >>> 28));
        iArr3[2] = i67;
        iArr3[3] = i69;
        iArr3[4] = i71;
        iArr3[5] = i73;
        iArr3[6] = i75;
        iArr3[7] = i76;
        iArr3[8] = ((int) j139) & 268435455;
        iArr3[9] = i66 + ((int) (j139 >>> 28));
        iArr3[10] = i68;
        iArr3[11] = i70;
        iArr3[12] = i72;
        iArr3[13] = i74;
        iArr3[14] = ((int) j133) & 268435455;
        iArr3[15] = ((int) j137) & 268435455;
    }

    /* JADX INFO: renamed from: G */
    public static void m16487G(int[] iArr, int[] iArr2) {
        for (int i11 = 0; i11 < 10; i11++) {
            iArr2[i11] = -iArr[i11];
        }
    }

    /* JADX INFO: renamed from: H */
    public static void m16488H(int[] iArr) {
        int i11 = (iArr[9] >>> 23) & 1;
        m16490J(i11, iArr);
        m16490J(-i11, iArr);
    }

    /* JADX INFO: renamed from: I */
    public static void m16489I(int[] iArr) {
        iArr[0] = 1;
        for (int i11 = 1; i11 < 10; i11++) {
            iArr[i11] = 0;
        }
    }

    /* JADX INFO: renamed from: J */
    public static void m16490J(int i11, int[] iArr) {
        int i12 = iArr[9];
        long j11 = ((long) (((i12 >> 24) + i11) * 19)) + ((long) iArr[0]);
        iArr[0] = ((int) j11) & 67108863;
        long j12 = (j11 >> 26) + ((long) iArr[1]);
        iArr[1] = ((int) j12) & 67108863;
        long j13 = (j12 >> 26) + ((long) iArr[2]);
        iArr[2] = ((int) j13) & 33554431;
        long j14 = (j13 >> 25) + ((long) iArr[3]);
        iArr[3] = ((int) j14) & 67108863;
        long j15 = (j14 >> 26) + ((long) iArr[4]);
        iArr[4] = ((int) j15) & 33554431;
        long j16 = (j15 >> 25) + ((long) iArr[5]);
        iArr[5] = ((int) j16) & 67108863;
        long j17 = (j16 >> 26) + ((long) iArr[6]);
        iArr[6] = ((int) j17) & 67108863;
        long j18 = (j17 >> 26) + ((long) iArr[7]);
        iArr[7] = 33554431 & ((int) j18);
        long j19 = (j18 >> 25) + ((long) iArr[8]);
        iArr[8] = 67108863 & ((int) j19);
        iArr[9] = (16777215 & i12) + ((int) (j19 >> 26));
    }

    /* JADX INFO: renamed from: K */
    public static void m16491K(int i11, int[] iArr) {
        int i12;
        int i13 = iArr[15];
        int i14 = i13 & 268435455;
        long j11 = (i13 >>> 28) + i11;
        int i15 = 0;
        long j12 = j11;
        while (true) {
            if (i15 >= 8) {
                break;
            }
            long j13 = j12 + (SeslTokenColorPrimitives.basic_token_gray_white & ((long) iArr[i15]));
            iArr[i15] = ((int) j13) & 268435455;
            j12 = j13 >> 28;
            i15++;
        }
        long j14 = j12 + j11;
        for (i12 = 8; i12 < 15; i12++) {
            long j15 = j14 + (((long) iArr[i12]) & SeslTokenColorPrimitives.basic_token_gray_white);
            iArr[i12] = ((int) j15) & 268435455;
            j14 = j15 >> 28;
        }
        iArr[15] = i14 + ((int) j14);
    }

    /* JADX INFO: renamed from: L */
    public static void m16492L(int i11, int[] iArr, int[] iArr2) {
        m16493M(iArr, iArr2);
        while (true) {
            i11--;
            if (i11 <= 0) {
                return;
            } else {
                m16493M(iArr2, iArr2);
            }
        }
    }

    /* JADX INFO: renamed from: M */
    public static void m16493M(int[] iArr, int[] iArr2) {
        int i11 = iArr[0];
        int i12 = iArr[1];
        int i13 = iArr[2];
        int i14 = iArr[3];
        int i15 = iArr[4];
        int i16 = iArr[5];
        int i17 = iArr[6];
        int i18 = iArr[7];
        int i19 = iArr[8];
        int i21 = iArr[9];
        long j11 = i11;
        long j12 = j11 * j11;
        long j13 = i12 * 2;
        long j14 = j11 * j13;
        long j15 = i13 * 2;
        long j16 = j11 * j15;
        long j17 = i12;
        long j18 = (j17 * j17) + j16;
        long j19 = i14 * 2;
        long j21 = (j11 * j19) + (j13 * j15);
        long j22 = i15 * 2;
        long j23 = (j17 * j19) + (j11 * j22) + (((long) i13) * j15);
        long j24 = (j15 * j19) + (j13 * j22);
        long j25 = j15 * j22;
        long j26 = i14;
        long j27 = (j26 * j26) + j25;
        long j28 = j26 * j22;
        long j29 = i16;
        long j31 = j29 * j29;
        long j32 = i17 * 2;
        long j33 = j29 * j32;
        long j34 = i18 * 2;
        long j35 = j29 * j34;
        long j36 = i17;
        long j37 = (j36 * j36) + j35;
        long j38 = j32 * j34;
        long j39 = i19 * 2;
        long j41 = i21 * 2;
        long j42 = (j36 * j39) + (j29 * j41) + (((long) i18) * j34);
        long j43 = (j34 * j39) + (j32 * j41);
        long j44 = j34 * j41;
        long j45 = i19;
        long j46 = j12 - (j43 * 38);
        long j47 = j14 - (((j45 * j45) + j44) * 38);
        long j48 = j18 - ((j45 * j41) * 38);
        long j49 = j21 - ((((long) i21) * j41) * 38);
        long j51 = j24 - j31;
        long j52 = j27 - j33;
        long j53 = j28 - j37;
        long j54 = (((long) i15) * j22) - ((j29 * j39) + j38);
        int i22 = i12 + i17;
        int i23 = i13 + i18;
        int i24 = i14 + i19;
        int i25 = i15 + i21;
        long j55 = i11 + i16;
        long j56 = i22 * 2;
        long j57 = j55 * j56;
        long j58 = i23 * 2;
        long j59 = i22;
        long j60 = (j59 * j59) + (j55 * j58);
        long j61 = i24 * 2;
        long j62 = i25 * 2;
        long j63 = i24;
        long j64 = ((long) i25) * j62;
        long j65 = (((j55 * j61) + (j56 * j58)) - j49) + j54;
        int i26 = ((int) j65) & 67108863;
        long j66 = ((((j59 * j61) + ((j55 * j62) + (((long) i23) * j58))) - j23) - j42) + (j65 >> 26);
        int i27 = ((int) j66) & 33554431;
        long j67 = ((((j66 >> 25) + ((j61 * j58) + (j56 * j62))) - j51) * 38) + j46;
        iArr2[0] = ((int) j67) & 67108863;
        long j68 = ((((j63 * j63) + (j58 * j62)) - j52) * 38) + j47 + (j67 >> 26);
        iArr2[1] = ((int) j68) & 67108863;
        long j69 = (((j63 * j62) - j53) * 38) + j48 + (j68 >> 26);
        iArr2[2] = ((int) j69) & 33554431;
        long j70 = ((j64 - j54) * 38) + j49 + (j69 >> 25);
        iArr2[3] = ((int) j70) & 67108863;
        long jM17543d = AbstractC8471a.m17543d(j42, 38L, j23, j70 >> 26);
        iArr2[4] = ((int) jM17543d) & 33554431;
        long j71 = ((j55 * j55) - j46) + j51 + (jM17543d >> 25);
        iArr2[5] = ((int) j71) & 67108863;
        long j72 = (j57 - j47) + j52 + (j71 >> 26);
        iArr2[6] = ((int) j72) & 67108863;
        long j73 = (j60 - j48) + j53 + (j72 >> 26);
        iArr2[7] = ((int) j73) & 33554431;
        long j74 = (j73 >> 25) + ((long) i26);
        iArr2[8] = ((int) j74) & 67108863;
        iArr2[9] = i27 + ((int) (j74 >> 26));
    }

    /* JADX INFO: renamed from: N */
    public static void m16494N(int i11, int[] iArr, int[] iArr2) {
        m16495O(iArr, iArr2);
        while (true) {
            i11--;
            if (i11 <= 0) {
                return;
            } else {
                m16495O(iArr2, iArr2);
            }
        }
    }

    /* JADX INFO: renamed from: O */
    public static void m16495O(int[] iArr, int[] iArr2) {
        int i11 = iArr[0];
        int i12 = iArr[1];
        int i13 = iArr[2];
        int i14 = iArr[3];
        int i15 = iArr[4];
        int i16 = iArr[5];
        int i17 = iArr[6];
        int i18 = iArr[7];
        int i19 = iArr[8];
        int i21 = iArr[9];
        int i22 = iArr[10];
        int i23 = iArr[11];
        int i24 = iArr[12];
        int i25 = iArr[13];
        int i26 = iArr[14];
        int i27 = iArr[15];
        int i28 = i11 * 2;
        int i29 = i12 * 2;
        int i31 = i15 * 2;
        int i32 = i16 * 2;
        int i33 = i17 * 2;
        int i34 = i19 * 2;
        int i35 = i22 * 2;
        int i36 = i23 * 2;
        int i37 = i24 * 2;
        int i38 = i11 + i19;
        int i39 = i12 + i21;
        int i41 = i13 + i22;
        int i42 = i14 + i23;
        int i43 = i15 + i24;
        int i44 = i16 + i25;
        int i45 = i17 + i26;
        int i46 = i38 * 2;
        int i47 = i39 * 2;
        int i48 = i41 * 2;
        int i49 = i42 * 2;
        long j11 = i11;
        long j12 = j11 * j11;
        long j13 = i18;
        long j14 = i29;
        long j15 = j13 * j14;
        long j16 = i17;
        long j17 = i13 * 2;
        long j18 = (j16 * j17) + j15;
        long j19 = i16;
        long j21 = i14 * 2;
        long j22 = (j19 * j21) + j18;
        long j23 = i15;
        long j24 = i19;
        long j25 = j24 * j24;
        long j26 = i27;
        long j27 = i21 * 2;
        long j28 = i26;
        long j29 = i35;
        long j31 = (j28 * j29) + (j26 * j27);
        long j32 = i25;
        long j33 = i36;
        long j34 = i24;
        long j35 = j34 * j34;
        long j36 = i38;
        long j37 = j36 * j36;
        long j38 = i18 + i27;
        long j39 = ((long) i47) & SeslTokenColorPrimitives.basic_token_gray_white;
        long j41 = j38 * j39;
        long j42 = i45;
        long j43 = ((long) i48) & SeslTokenColorPrimitives.basic_token_gray_white;
        long j44 = (j42 * j43) + j41;
        long j45 = i44;
        long j46 = ((long) i49) & SeslTokenColorPrimitives.basic_token_gray_white;
        long j47 = (j45 * j46) + j44;
        long j48 = i43;
        long j49 = (j48 * j48) + j47;
        long j51 = ((j12 + j25) + j49) - ((j23 * j23) + j22);
        int i51 = ((int) j51) & 268435455;
        long j52 = j51 >>> 28;
        long j53 = (((j35 + ((j32 * j33) + j31)) + j37) - j12) + j49;
        int i52 = ((int) j53) & 268435455;
        long j54 = j53 >>> 28;
        long j55 = i12;
        long j56 = i28;
        long j57 = j55 * j56;
        long j58 = i31;
        long j59 = j19 * j58;
        long j60 = i21;
        long j61 = i34;
        long j62 = j60 * j61;
        long j63 = i37;
        long j64 = j32 * j63;
        long j65 = i39;
        long j66 = ((long) i46) & SeslTokenColorPrimitives.basic_token_gray_white;
        long j67 = j65 * j66;
        long j68 = (j42 * j46) + (j38 * j43);
        long j69 = ((long) (i43 * 2)) & SeslTokenColorPrimitives.basic_token_gray_white;
        long j70 = (j45 * j69) + j68;
        long j71 = (((j57 + j62) + j70) - (j59 + ((j16 * j21) + (j13 * j17)))) + j52;
        int i53 = ((int) j71) & 268435455;
        long j72 = j71 >>> 28;
        long j73 = (((j64 + ((j28 * j33) + (j26 * j29))) + j67) - j57) + j70 + j54;
        int i54 = ((int) j73) & 268435455;
        long j74 = j73 >>> 28;
        long j75 = i13;
        long j76 = (j55 * j55) + (j75 * j56);
        long j77 = (j16 * j58) + (j13 * j21);
        long j78 = i22;
        long j79 = (j60 * j60) + (j78 * j61);
        long j80 = (j28 * j63) + (j26 * j33);
        long j81 = i41;
        long j82 = (j65 * j65) + (j81 * j66);
        long j83 = (j45 * j45) + (j42 * j69) + (j38 * j46);
        long j84 = (((j76 + j79) + j83) - ((j19 * j19) + j77)) + j72;
        int i55 = ((int) j84) & 268435455;
        long j85 = j84 >>> 28;
        long j86 = ((((j32 * j32) + j80) + j82) - j76) + j83 + j74;
        int i56 = ((int) j86) & 268435455;
        long j87 = j86 >>> 28;
        long j88 = i14;
        long j89 = (j75 * j14) + (j88 * j56);
        long j90 = j13 * j58;
        long j91 = i32;
        long j92 = (j16 * j91) + j90;
        long j93 = i23;
        long j94 = (j78 * j27) + (j93 * j61);
        long j95 = j26 * j63;
        long j96 = i25 * 2;
        long j97 = (j28 * j96) + j95;
        long j98 = i42;
        long j99 = (j81 * j39) + (j98 * j66);
        long j100 = j69 * j38;
        long j101 = ((long) (i44 * 2)) & SeslTokenColorPrimitives.basic_token_gray_white;
        long j102 = (j42 * j101) + j100;
        long j103 = (((j89 + j94) + j102) - j92) + j85;
        int i57 = ((int) j103) & 268435455;
        long j104 = j103 >>> 28;
        long j105 = ((j97 + j99) - j89) + j102 + j87;
        int i58 = ((int) j105) & 268435455;
        long j106 = j105 >>> 28;
        long j107 = (j75 * j75) + (j88 * j14) + (j23 * j56);
        long j108 = (j28 * j28) + (j96 * j26);
        long j109 = (j81 * j81) + (j98 * j39) + (j48 * j66);
        long j110 = (j42 * j42) + (j38 * j101);
        long j111 = (((j107 + ((j78 * j78) + ((j93 * j27) + (j34 * j61)))) + j110) - ((j16 * j16) + (j13 * j91))) + j104;
        int i59 = ((int) j111) & 268435455;
        long j112 = j111 >>> 28;
        long j113 = ((j108 + j109) - j107) + j110 + j106;
        int i60 = ((int) j113) & 268435455;
        long j114 = j113 >>> 28;
        long j115 = (j88 * j17) + (j23 * j14) + (j19 * j56);
        long j116 = (j93 * j29) + (j34 * j27) + (j32 * j61);
        long j117 = (j98 * j43) + (j48 * j39) + (j45 * j66);
        long j118 = (((long) (i45 * 2)) & SeslTokenColorPrimitives.basic_token_gray_white) * j38;
        long j119 = (((j115 + j116) + j118) - (((long) i33) * j13)) + j112;
        int i61 = ((int) j119) & 268435455;
        long j120 = j119 >>> 28;
        long j121 = (((((long) (i26 * 2)) * j26) + j117) - j115) + j118 + j114;
        int i62 = ((int) j121) & 268435455;
        long j122 = j121 >>> 28;
        long j123 = (j88 * j88) + (j23 * j17) + (j19 * j14) + (j16 * j56);
        long j124 = (j98 * j98) + (j48 * j43) + (j45 * j39) + (j42 * j66);
        long j125 = j38 * j38;
        long j126 = (((j123 + ((j93 * j93) + ((j34 * j29) + ((j32 * j27) + (j28 * j61))))) + j125) - (j13 * j13)) + j120;
        int i63 = ((int) j126) & 268435455;
        long j127 = j126 >>> 28;
        long j128 = (((j26 * j26) + j124) - j123) + j125 + j122;
        long j129 = (j21 * j23) + (j19 * j17) + (j16 * j14) + (j13 * j56);
        long j130 = j32 * j29;
        long j131 = (j34 * j33) + j130 + (j28 * j27) + (j26 * j61);
        long j132 = j131 + j129 + j127;
        int i64 = ((int) j132) & 268435455;
        long j133 = (((j48 * j46) + ((j45 * j43) + ((j42 * j39) + (j38 * j66)))) - j129) + (j128 >>> 28);
        long j134 = j133 >>> 28;
        long j135 = (j132 >>> 28) + j134 + ((long) i52);
        long j136 = j134 + ((long) i51);
        iArr2[0] = ((int) j136) & 268435455;
        iArr2[1] = i53 + ((int) (j136 >>> 28));
        iArr2[2] = i55;
        iArr2[3] = i57;
        iArr2[4] = i59;
        iArr2[5] = i61;
        iArr2[6] = i63;
        iArr2[7] = i64;
        iArr2[8] = ((int) j135) & 268435455;
        iArr2[9] = i54 + ((int) (j135 >>> 28));
        iArr2[10] = i56;
        iArr2[11] = i58;
        iArr2[12] = i60;
        iArr2[13] = i62;
        iArr2[14] = ((int) j128) & 268435455;
        iArr2[15] = ((int) j133) & 268435455;
    }

    /* JADX INFO: renamed from: P */
    public static void m16496P(int[] iArr, int[] iArr2, int[] iArr3) {
        for (int i11 = 0; i11 < 10; i11++) {
            iArr3[i11] = iArr[i11] - iArr2[i11];
        }
    }

    /* JADX INFO: renamed from: Q */
    public static void m16497Q(int[] iArr, int[] iArr2, int[] iArr3) {
        int i11 = iArr[0];
        int i12 = iArr[1];
        int i13 = iArr[2];
        int i14 = iArr[3];
        int i15 = iArr[4];
        int i16 = iArr[5];
        int i17 = iArr[6];
        int i18 = iArr[7];
        int i19 = iArr[8];
        int i21 = iArr[9];
        int i22 = iArr[10];
        int i23 = iArr[11];
        int i24 = iArr[12];
        int i25 = iArr[13];
        int i26 = iArr[14];
        int i27 = iArr[15];
        int i28 = iArr2[0];
        int i29 = iArr2[1];
        int i31 = iArr2[2];
        int i32 = iArr2[3];
        int i33 = iArr2[4];
        int i34 = iArr2[5];
        int i35 = iArr2[6];
        int i36 = iArr2[7];
        int i37 = iArr2[8];
        int i38 = iArr2[9];
        int i39 = iArr2[10];
        int i41 = iArr2[11];
        int i42 = iArr2[12];
        int i43 = iArr2[13];
        int i44 = (i12 + 536870910) - i29;
        int i45 = (i16 + 536870910) - i34;
        int i46 = (i21 + 536870910) - i38;
        int i47 = (i25 + 536870910) - i43;
        int i48 = ((i13 + 536870910) - i31) + (i44 >>> 28);
        int i49 = ((i17 + 536870910) - i35) + (i45 >>> 28);
        int i51 = ((i22 + 536870910) - i39) + (i46 >>> 28);
        int i52 = ((i26 + 536870910) - iArr2[14]) + (i47 >>> 28);
        int i53 = ((i14 + 536870910) - i32) + (i48 >>> 28);
        int i54 = ((i18 + 536870910) - i36) + (i49 >>> 28);
        int i55 = ((i23 + 536870910) - i41) + (i51 >>> 28);
        int i56 = ((i27 + 536870910) - iArr2[15]) + (i52 >>> 28);
        int i57 = i56 >>> 28;
        int i58 = ((i11 + 536870910) - i28) + i57;
        int i59 = ((i15 + 536870910) - i33) + (i53 >>> 28);
        int i60 = ((i19 + 536870908) - i37) + i57 + (i54 >>> 28);
        int i61 = ((i24 + 536870910) - i42) + (i55 >>> 28);
        iArr3[0] = i58 & 268435455;
        iArr3[1] = (i44 & 268435455) + (i58 >>> 28);
        iArr3[2] = i48 & 268435455;
        iArr3[3] = i53 & 268435455;
        iArr3[4] = i59 & 268435455;
        iArr3[5] = (i45 & 268435455) + (i59 >>> 28);
        iArr3[6] = i49 & 268435455;
        iArr3[7] = i54 & 268435455;
        iArr3[8] = i60 & 268435455;
        iArr3[9] = (i46 & 268435455) + (i60 >>> 28);
        iArr3[10] = i51 & 268435455;
        iArr3[11] = i55 & 268435455;
        iArr3[12] = i61 & 268435455;
        iArr3[13] = (i47 & 268435455) + (i61 >>> 28);
        iArr3[14] = i52 & 268435455;
        iArr3[15] = i56 & 268435455;
    }

    /* JADX INFO: renamed from: a */
    public static void m16498a(int[] iArr, int[] iArr2, int[] iArr3) {
        for (int i11 = 0; i11 < 10; i11++) {
            iArr3[i11] = iArr[i11] + iArr2[i11];
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m16499b(int[] iArr, int[] iArr2, int[] iArr3) {
        for (int i11 = 0; i11 < 16; i11++) {
            iArr3[i11] = iArr[i11] + iArr2[i11];
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m16500c(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4) {
        for (int i11 = 0; i11 < 10; i11++) {
            int i12 = iArr[i11];
            int i13 = iArr2[i11];
            iArr3[i11] = i12 + i13;
            iArr4[i11] = i12 - i13;
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m16501d(int[] iArr) {
        int i11 = iArr[0];
        int i12 = iArr[1];
        int i13 = iArr[2];
        int i14 = iArr[3];
        int i15 = iArr[4];
        int i16 = iArr[5];
        int i17 = iArr[6];
        int i18 = iArr[7];
        int i19 = iArr[8];
        int i21 = iArr[9];
        int i22 = iArr[10];
        int i23 = iArr[11];
        int i24 = iArr[12];
        int i25 = iArr[13];
        int i26 = i12 + (i11 >>> 28);
        int i27 = i16 + (i15 >>> 28);
        int i28 = i21 + (i19 >>> 28);
        int i29 = i25 + (i24 >>> 28);
        int i31 = i13 + (i26 >>> 28);
        int i32 = i17 + (i27 >>> 28);
        int i33 = i22 + (i28 >>> 28);
        int i34 = iArr[14] + (i29 >>> 28);
        int i35 = i14 + (i31 >>> 28);
        int i36 = i18 + (i32 >>> 28);
        int i37 = i23 + (i33 >>> 28);
        int i38 = iArr[15] + (i34 >>> 28);
        int i39 = i38 >>> 28;
        int i41 = (i11 & 268435455) + i39;
        int i42 = (i15 & 268435455) + (i35 >>> 28);
        int i43 = (i19 & 268435455) + i39 + (i36 >>> 28);
        int i44 = (i24 & 268435455) + (i37 >>> 28);
        iArr[0] = i41 & 268435455;
        iArr[1] = (i26 & 268435455) + (i41 >>> 28);
        iArr[2] = i31 & 268435455;
        iArr[3] = i35 & 268435455;
        iArr[4] = i42 & 268435455;
        iArr[5] = (i27 & 268435455) + (i42 >>> 28);
        iArr[6] = i32 & 268435455;
        iArr[7] = i36 & 268435455;
        iArr[8] = i43 & 268435455;
        iArr[9] = (i28 & 268435455) + (i43 >>> 28);
        iArr[10] = i33 & 268435455;
        iArr[11] = i37 & 268435455;
        iArr[12] = i44 & 268435455;
        iArr[13] = (i29 & 268435455) + (i44 >>> 28);
        iArr[14] = i34 & 268435455;
        iArr[15] = i38 & 268435455;
    }

    /* JADX INFO: renamed from: e */
    public static void m16502e(int i11, int i12, int[] iArr, int[] iArr2) {
        for (int i13 = 0; i13 < 10; i13++) {
            int i14 = iArr2[i13];
            iArr2[i13] = i14 ^ ((iArr[i12 + i13] ^ i14) & i11);
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m16503f(int i11, int i12, int[] iArr, int[] iArr2) {
        for (int i13 = 0; i13 < 16; i13++) {
            int i14 = iArr2[i13];
            iArr2[i13] = i14 ^ ((iArr[i12 + i13] ^ i14) & i11);
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m16504g(int i11, int[] iArr) {
        int i12 = 0 - i11;
        for (int i13 = 0; i13 < 10; i13++) {
            iArr[i13] = (iArr[i13] ^ i12) - i12;
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m16505h(int i11, int i12, int[] iArr, int[] iArr2) {
        for (int i13 = 0; i13 < 10; i13++) {
            iArr2[i12 + i13] = iArr[i11 + i13];
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m16506i(int i11, int i12, int[] iArr, int[] iArr2) {
        for (int i13 = 0; i13 < 16; i13++) {
            iArr2[i12 + i13] = iArr[i11 + i13];
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m16507j(int i11, int[] iArr, int[] iArr2) {
        int i12 = 0 - i11;
        for (int i13 = 0; i13 < 10; i13++) {
            int i14 = iArr[i13];
            int i15 = iArr2[i13];
            int i16 = (i14 ^ i15) & i12;
            iArr[i13] = i14 ^ i16;
            iArr2[i13] = i15 ^ i16;
        }
    }

    /* JADX INFO: renamed from: k */
    public static void m16508k(int i11, int[] iArr, int[] iArr2) {
        int i12 = 0 - i11;
        for (int i13 = 0; i13 < 16; i13++) {
            int i14 = iArr[i13];
            int i15 = iArr2[i13];
            int i16 = (i14 ^ i15) & i12;
            iArr[i13] = i14 ^ i16;
            iArr2[i13] = i15 ^ i16;
        }
    }

    /* JADX INFO: renamed from: l */
    public static void m16509l(int i11, int i12, int[] iArr, int[] iArr2) {
        int i13 = iArr[i11];
        int i14 = iArr[i11 + 1];
        int i15 = iArr[i11 + 2];
        int i16 = iArr[i11 + 3];
        iArr2[i12] = i13 & 67108863;
        iArr2[i12 + 1] = ((i13 >>> 26) | (i14 << 6)) & 67108863;
        iArr2[i12 + 2] = ((i14 >>> 20) | (i15 << 12)) & 33554431;
        iArr2[i12 + 3] = 67108863 & ((i16 << 19) | (i15 >>> 13));
        iArr2[i12 + 4] = i16 >>> 7;
    }

    /* JADX INFO: renamed from: m */
    public static void m16510m(byte[] bArr, int i11, int i12, int[] iArr) {
        int iM16512o = m16512o(i11, bArr);
        int iM16512o2 = m16512o(i11 + 4, bArr);
        int iM16512o3 = m16512o(i11 + 8, bArr);
        int iM16512o4 = m16512o(i11 + 12, bArr);
        iArr[i12] = iM16512o & 67108863;
        iArr[i12 + 1] = ((iM16512o >>> 26) | (iM16512o2 << 6)) & 67108863;
        iArr[i12 + 2] = ((iM16512o2 >>> 20) | (iM16512o3 << 12)) & 33554431;
        iArr[i12 + 3] = 67108863 & ((iM16512o4 << 19) | (iM16512o3 >>> 13));
        iArr[i12 + 4] = iM16512o4 >>> 7;
    }

    /* JADX INFO: renamed from: n */
    public static void m16511n(int i11, int i12, int[] iArr, int[] iArr2) {
        int i13 = iArr[i11];
        int i14 = iArr[i11 + 1];
        int i15 = iArr[i11 + 2];
        int i16 = iArr[i11 + 3];
        int i17 = iArr[i11 + 4];
        int i18 = iArr[i11 + 5];
        int i19 = iArr[i11 + 6];
        iArr2[i12] = i13 & 268435455;
        iArr2[i12 + 1] = ((i13 >>> 28) | (i14 << 4)) & 268435455;
        iArr2[i12 + 2] = ((i14 >>> 24) | (i15 << 8)) & 268435455;
        iArr2[i12 + 3] = ((i15 >>> 20) | (i16 << 12)) & 268435455;
        iArr2[i12 + 4] = ((i16 >>> 16) | (i17 << 16)) & 268435455;
        iArr2[i12 + 5] = ((i17 >>> 12) | (i18 << 20)) & 268435455;
        iArr2[i12 + 6] = 268435455 & ((i18 >>> 8) | (i19 << 24));
        iArr2[i12 + 7] = i19 >>> 4;
    }

    /* JADX INFO: renamed from: o */
    public static int m16512o(int i11, byte[] bArr) {
        return (bArr[i11 + 3] << 24) | (bArr[i11] & 255) | ((bArr[i11 + 1] & 255) << 8) | ((bArr[i11 + 2] & 255) << 16);
    }

    /* JADX INFO: renamed from: p */
    public static int m16513p(int i11, byte[] bArr) {
        return (bArr[i11 + 3] << 24) | (bArr[i11] & 255) | ((bArr[i11 + 1] & 255) << 8) | ((bArr[i11 + 2] & 255) << 16);
    }

    /* JADX INFO: renamed from: q */
    public static void m16514q(byte[] bArr, int[] iArr) {
        m16515r(bArr, 0, 0, iArr);
        m16515r(bArr, 7, 2, iArr);
        m16515r(bArr, 14, 4, iArr);
        m16515r(bArr, 21, 6, iArr);
        m16515r(bArr, 28, 8, iArr);
        m16515r(bArr, 35, 10, iArr);
        m16515r(bArr, 42, 12, iArr);
        m16515r(bArr, 49, 14, iArr);
    }

    /* JADX INFO: renamed from: r */
    public static void m16515r(byte[] bArr, int i11, int i12, int[] iArr) {
        int iM16513p = m16513p(i11, bArr);
        int i13 = ((bArr[i11 + 6] & ScoverState.TYPE_NFC_SMART_COVER) << 16) | (bArr[i11 + 4] & ScoverState.TYPE_NFC_SMART_COVER) | ((bArr[i11 + 5] & ScoverState.TYPE_NFC_SMART_COVER) << 8);
        iArr[i12] = 268435455 & iM16513p;
        iArr[i12 + 1] = (i13 << 4) | (iM16513p >>> 28);
    }

    /* JADX INFO: renamed from: s */
    public static void m16516s(int i11, byte[] bArr, int[] iArr) {
        m16521x(bArr, 0, i11, iArr);
        m16521x(bArr, 2, i11 + 7, iArr);
        m16521x(bArr, 4, i11 + 14, iArr);
        m16521x(bArr, 6, i11 + 21, iArr);
        m16521x(bArr, 8, i11 + 28, iArr);
        m16521x(bArr, 10, i11 + 35, iArr);
        m16521x(bArr, 12, i11 + 42, iArr);
        m16521x(bArr, 14, i11 + 49, iArr);
    }

    /* JADX INFO: renamed from: t */
    public static void m16517t(int i11, int i12, int[] iArr, int[] iArr2) {
        int i13 = iArr[i11];
        int i14 = iArr[i11 + 1];
        int i15 = iArr[i11 + 2];
        int i16 = iArr[i11 + 3];
        int i17 = iArr[i11 + 4];
        iArr2[i12] = (i14 << 26) | i13;
        iArr2[i12 + 1] = (i14 >>> 6) | (i15 << 20);
        iArr2[i12 + 2] = (i15 >>> 12) | (i16 << 13);
        iArr2[i12 + 3] = (i17 << 7) | (i16 >>> 19);
    }

    /* JADX INFO: renamed from: u */
    public static void m16518u(byte[] bArr, int i11, int i12, int[] iArr) {
        int i13 = iArr[i11];
        int i14 = iArr[i11 + 1];
        int i15 = iArr[i11 + 2];
        int i16 = iArr[i11 + 3];
        int i17 = iArr[i11 + 4];
        m16520w((i14 << 26) | i13, i12, bArr);
        m16520w((i14 >>> 6) | (i15 << 20), i12 + 4, bArr);
        m16520w((i15 >>> 12) | (i16 << 13), i12 + 8, bArr);
        m16520w((i17 << 7) | (i16 >>> 19), i12 + 12, bArr);
    }

    /* JADX INFO: renamed from: v */
    public static void m16519v(int i11, int i12, int[] iArr, int[] iArr2) {
        int i13 = iArr[i11];
        int i14 = iArr[i11 + 1];
        int i15 = iArr[i11 + 2];
        int i16 = iArr[i11 + 3];
        int i17 = iArr[i11 + 4];
        int i18 = iArr[i11 + 5];
        int i19 = iArr[i11 + 6];
        int i21 = iArr[i11 + 7];
        iArr2[i12] = (i14 << 28) | i13;
        iArr2[i12 + 1] = (i14 >>> 4) | (i15 << 24);
        iArr2[i12 + 2] = (i15 >>> 8) | (i16 << 20);
        iArr2[i12 + 3] = (i16 >>> 12) | (i17 << 16);
        iArr2[i12 + 4] = (i17 >>> 16) | (i18 << 12);
        iArr2[i12 + 5] = (i18 >>> 20) | (i19 << 8);
        iArr2[i12 + 6] = (i21 << 4) | (i19 >>> 24);
    }

    /* JADX INFO: renamed from: w */
    public static void m16520w(int i11, int i12, byte[] bArr) {
        bArr[i12] = (byte) i11;
        bArr[i12 + 1] = (byte) (i11 >>> 8);
        bArr[i12 + 2] = (byte) (i11 >>> 16);
        bArr[i12 + 3] = (byte) (i11 >>> 24);
    }

    /* JADX INFO: renamed from: x */
    public static void m16521x(byte[] bArr, int i11, int i12, int[] iArr) {
        int i13 = iArr[i11];
        int i14 = iArr[i11 + 1];
        int i15 = (i14 << 28) | i13;
        bArr[i12] = (byte) i15;
        bArr[i12 + 1] = (byte) (i15 >>> 8);
        bArr[i12 + 2] = (byte) (i15 >>> 16);
        bArr[i12 + 3] = (byte) (i15 >>> 24);
        bArr[i12 + 4] = (byte) (i14 >>> 4);
        bArr[i12 + 5] = (byte) (i14 >>> 12);
        bArr[i12 + 6] = (byte) (i14 >>> 20);
    }

    /* JADX INFO: renamed from: y */
    public static void m16522y(int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[10];
        int[] iArr4 = new int[8];
        m16505h(0, 0, iArr, iArr3);
        m16488H(iArr3);
        m16517t(0, 0, iArr3, iArr4);
        m16517t(5, 4, iArr3, iArr4);
        AbstractC11829o7.m21142k(f32557a, iArr4, iArr4);
        m16509l(0, 0, iArr4, iArr2);
        m16509l(4, 5, iArr4, iArr2);
        iArr2[9] = iArr2[9] & CustomCodeBase.CUSTOM_CODE_VALUE_MASK;
    }

    /* JADX INFO: renamed from: z */
    public static void m16523z(int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[16];
        int[] iArr4 = new int[14];
        m16506i(0, 0, iArr, iArr3);
        m16491K(1, iArr3);
        m16491K(-1, iArr3);
        m16519v(0, 0, iArr3, iArr4);
        m16519v(8, 7, iArr3, iArr4);
        AbstractC11829o7.m21142k(f32559c, iArr4, iArr4);
        m16511n(0, 0, iArr4, iArr2);
        m16511n(7, 8, iArr4, iArr2);
    }
}
