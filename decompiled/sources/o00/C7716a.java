package o00;

import b50.AbstractC1064d;
import c10.C1388t0;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.OCDHelperConstant;
import com.samsung.android.sdk.cover.ScoverState;
import com.samsung.android.sivs.p073ai.sdkcommon.language.LlmServiceConst;
import h00.AbstractC5254o;
import h00.AbstractC5260s;
import h00.C5231c0;
import h00.C5248l;
import h00.C5258q;
import h00.EnumC5244j;
import h00.InterfaceC5238g;
import java.lang.reflect.Array;
import p257k3.AbstractC6317a;

/* JADX INFO: renamed from: o00.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C7716a extends AbstractC5260s {

    /* JADX INFO: renamed from: a */
    public int f32226a;

    /* JADX INFO: renamed from: b */
    public int[][] f32227b;

    /* JADX INFO: renamed from: c */
    public boolean f32228c;

    /* JADX INFO: renamed from: d */
    public byte[] f32229d;

    /* JADX INFO: renamed from: e */
    public static final byte[] f32223e = {99, 124, 119, 123, -14, 107, 111, -59, 48, 1, 103, 43, -2, -41, -85, 118, -54, -126, -55, 125, -6, 89, 71, -16, -83, -44, -94, -81, -100, -92, 114, -64, -73, -3, -109, 38, 54, 63, -9, -52, 52, -91, -27, -15, 113, -40, 49, 21, 4, -57, 35, -61, 24, -106, 5, -102, 7, 18, -128, -30, -21, 39, -78, 117, 9, -125, 44, 26, 27, 110, 90, -96, 82, 59, -42, -77, 41, -29, 47, -124, 83, -47, 0, -19, 32, -4, -79, 91, 106, -53, -66, 57, 74, 76, 88, -49, -48, -17, -86, -5, 67, 77, 51, -123, 69, -7, 2, 127, 80, 60, -97, -88, 81, -93, 64, -113, -110, -99, 56, -11, -68, -74, -38, 33, 16, -1, -13, -46, -51, 12, 19, -20, 95, -105, 68, 23, -60, -89, 126, 61, 100, 93, 25, 115, 96, -127, 79, -36, 34, 42, -112, -120, 70, -18, -72, 20, -34, 94, 11, -37, -32, 50, 58, 10, 73, 6, 36, 92, -62, -45, -84, 98, -111, -107, -28, 121, -25, -56, 55, 109, -115, -43, 78, -87, 108, 86, -12, -22, 101, 122, -82, 8, -70, 120, 37, 46, 28, -90, -76, -58, -24, -35, 116, 31, 75, -67, -117, -118, 112, 62, -75, 102, 72, 3, -10, 14, 97, 53, 87, -71, -122, -63, 29, -98, -31, -8, -104, 17, 105, -39, -114, -108, -101, 30, -121, -23, -50, 85, 40, -33, -116, -95, -119, 13, -65, -26, 66, 104, 65, -103, 45, 15, -80, 84, -69, 22};

    /* JADX INFO: renamed from: f */
    public static final byte[] f32224f = {82, 9, 106, -43, 48, 54, -91, 56, -65, 64, -93, -98, -127, -13, -41, -5, 124, -29, 57, -126, -101, 47, -1, -121, 52, -114, 67, 68, -60, -34, -23, -53, 84, 123, -108, 50, -90, -62, 35, 61, -18, 76, -107, 11, 66, -6, -61, 78, 8, 46, -95, 102, 40, -39, 36, -78, 118, 91, -94, 73, 109, -117, -47, 37, 114, -8, -10, 100, -122, 104, -104, 22, -44, -92, 92, -52, 93, 101, -74, -110, 108, 112, 72, 80, -3, -19, -71, -38, 94, 21, 70, 87, -89, -115, -99, -124, -112, -40, -85, 0, -116, -68, -45, 10, -9, -28, 88, 5, -72, -77, 69, 6, -48, 44, 30, -113, -54, 63, 15, 2, -63, -81, -67, 3, 1, 19, -118, 107, 58, -111, 17, 65, 79, 103, -36, -22, -105, -14, -49, -50, -16, -76, -26, 115, -106, -84, 116, 34, -25, -83, 53, -123, -30, -7, 55, -24, 28, 117, -33, 110, 71, -15, 26, 113, 29, 41, -59, -119, 111, -73, 98, 14, -86, 24, -66, 27, -4, 86, 62, 75, -58, -46, 121, 32, -102, -37, -64, -2, 120, -51, 90, -12, 31, -35, -88, 51, -120, 7, -57, 49, -79, 18, 16, 89, 39, -128, -20, 95, 96, 81, 127, -87, 25, -75, 74, 13, 45, -27, 122, -97, -109, -55, -100, -17, -96, -32, 59, 77, -82, 42, -11, -80, -56, -21, -69, 60, -125, 83, -103, 97, 23, 43, 4, 126, -70, 119, -42, 38, -31, 105, 20, 99, 85, 33, 12, 125};

    /* JADX INFO: renamed from: s */
    public static final int[] f32225s = {1, 2, 4, 8, 16, 32, 64, 128, 27, 54, OCDHelperConstant.EFFECT_HEAVY_CLICK_TIC, 216, 171, 77, 154, 47, 94, 188, 99, 198, 151, 53, 106, 212, 179, 125, LlmServiceConst.Error.Code.DEVICE_EXCEED_RATE_LIMIT, 239, 197, 145};

    /* JADX INFO: renamed from: H */
    public static final int[] f32221H = {-1520213050, -2072216328, -1720223762, -1921287178, 234025727, -1117033514, -1318096930, 1422247313, 1345335392, 50397442, -1452841010, 2099981142, 436141799, 1658312629, -424957107, -1703512340, 1170918031, -1652391393, 1086966153, -2021818886, 368769775, -346465870, -918075506, 200339707, -324162239, 1742001331, -39673249, -357585083, -1080255453, -140204973, -1770884380, 1539358875, -1028147339, 486407649, -1366060227, 1780885068, 1513502316, 1094664062, 49805301, 1338821763, 1546925160, -190470831, 887481809, 150073849, -1821281822, 1943591083, 1395732834, 1058346282, 201589768, 1388824469, 1696801606, 1589887901, 672667696, -1583966665, 251987210, -1248159185, 151455502, 907153956, -1686077413, 1038279391, 652995533, 1764173646, -843926913, -1619692054, 453576978, -1635548387, 1949051992, 773462580, 756751158, -1301385508, -296068428, -73359269, -162377052, 1295727478, 1641469623, -827083907, 2066295122, 1055122397, 1898917726, -1752923117, -179088474, 1758581177, 0, 753790401, 1612718144, 536673507, -927878791, -312779850, -1100322092, 1187761037, -641810841, 1262041458, -565556588, -733197160, -396863312, 1255133061, 1808847035, 720367557, -441800113, 385612781, -985447546, -682799718, 1429418854, -1803188975, -817543798, 284817897, 100794884, -2122350594, -263171936, 1144798328, -1163944155, -475486133, -212774494, -22830243, -1069531008, -1970303227, -1382903233, -1130521311, 1211644016, 83228145, -541279133, -1044990345, 1977277103, 1663115586, 806359072, 452984805, 250868733, 1842533055, 1288555905, 336333848, 890442534, 804056259, -513843266, -1567123659, -867941240, 957814574, 1472513171, -223893675, -2105639172, 1195195770, -1402706744, -413311558, 723065138, -1787595802, -1604296512, -1736343271, -783331426, 2145180835, 1713513028, 2116692564, -1416589253, -2088204277, -901364084, 703524551, -742868885, 1007948840, 2044649127, -497131844, 487262998, 1994120109, 1004593371, 1446130276, 1312438900, 503974420, -615954030, 168166924, 1814307912, -463709000, 1573044895, 1859376061, -273896381, -1503501628, -1466855111, -1533700815, 937747667, -1954973198, 854058965, 1137232011, 1496790894, -1217565222, -1936880383, 1691735473, -766620004, -525751991, -1267962664, -95005012, 133494003, 636152527, -1352309302, -1904575756, -374428089, 403179536, -709182865, -2005370640, 1864705354, 1915629148, 605822008, -240736681, -944458637, 1371981463, 602466507, 2094914977, -1670089496, 555687742, -582268010, -591544991, -2037675251, -2054518257, -1871679264, 1111375484, -994724495, -1436129588, -666351472, 84083462, 32962295, 302911004, -1553899070, 1597322602, -111716434, -793134743, -1853454825, 1489093017, 656219450, -1180787161, 954327513, 335083755, -1281845205, 856756514, -1150719534, 1893325225, -1987146233, -1483434957, -1231316179, 572399164, -1836611819, 552200649, 1238290055, -11184726, 2015897680, 2061492133, -1886614525, -123625127, -2138470135, 386731290, -624967835, 837215959, -968736124, -1201116976, -1019133566, -1332111063, 1999449434, 286199582, -877612933, -61582168, -692339859, 974525996};

    /* JADX INFO: renamed from: L */
    public static final int[] f32222L = {1353184337, 1399144830, -1012656358, -1772214470, -882136261, -247096033, -1420232020, -1828461749, 1442459680, -160598355, -1854485368, 625738485, -52959921, -674551099, -2143013594, -1885117771, 1230680542, 1729870373, -1743852987, -507445667, 41234371, 317738113, -1550367091, -956705941, -413167869, -1784901099, -344298049, -631680363, 763608788, -752782248, 694804553, 1154009486, 1787413109, 2021232372, 1799248025, -579749593, -1236278850, 397248752, 1722556617, -1271214467, 407560035, -2110711067, 1613975959, 1165972322, -529046351, -2068943941, 480281086, -1809118983, 1483229296, 436028815, -2022908268, -1208452270, 601060267, -503166094, 1468997603, 715871590, 120122290, 63092015, -1703164538, -1526188077, -226023376, -1297760477, -1167457534, 1552029421, 723308426, -1833666137, -252573709, -1578997426, -839591323, -708967162, 526529745, -1963022652, -1655493068, -1604979806, 853641733, 1978398372, 971801355, -1427152832, 111112542, 1360031421, -108388034, 1023860118, -1375387939, 1186850381, -1249028975, 90031217, 1876166148, -15380384, 620468249, -1746289194, -868007799, 2006899047, -1119688528, -2004121337, 945494503, -605108103, 1191869601, -384875908, -920746760, 0, -2088337399, 1223502642, -1401941730, 1316117100, -67170563, 1446544655, 517320253, 658058550, 1691946762, 564550760, -783000677, 976107044, -1318647284, 266819475, -761860428, -1634624741, 1338359936, -1574904735, 1766553434, 370807324, 179999714, -450191168, 1138762300, 488053522, 185403662, -1379431438, -1180125651, -928440812, -2061897385, 1275557295, -1143105042, -44007517, -1624899081, -1124765092, -985962940, 880737115, 1982415755, -590994485, 1761406390, 1676797112, -891538985, 277177154, 1076008723, 538035844, 2099530373, -130171950, 288553390, 1839278535, 1261411869, -214912292, -330136051, -790380169, 1813426987, -1715900247, -95906799, 577038663, -997393240, 440397984, -668172970, -275762398, -951170681, -1043253031, -22885748, 906744984, -813566554, 685669029, 646887386, -1530942145, -459458004, 227702864, -1681105046, 1648787028, -1038905866, -390539120, 1593260334, -173030526, -1098883681, 2090061929, -1456614033, -1290656305, 999926984, -1484974064, 1852021992, 2075868123, 158869197, -199730834, 28809964, -1466282109, 1701746150, 2129067946, 147831841, -420997649, -644094022, -835293366, -737566742, -696471511, -1347247055, 824393514, 815048134, -1067015627, 935087732, -1496677636, -1328508704, 366520115, 1251476721, -136647615, 240176511, 804688151, -1915335306, 1303441219, 1414376140, -553347356, -474623586, 461924940, -1205916479, 2136040774, 82468509, 1563790337, 1937016826, 776014843, 1511876531, 1389550482, 861278441, 323475053, -1939744870, 2047648055, -1911228327, -1992551445, -299390514, 902390199, -303751967, 1018251130, 1507840668, 1064563285, 2043548696, -1086863501, -355600557, 1537932639, 342834655, -2032450440, -2114736182, 1053059257, 741614648, 1598071746, 1925389590, 203809468, -1958134744, 1100287487, 1895934009, -558691320, -1662733096, -1866377628, 1636092795, 1890988757, 1952214088, 1113045200};

    /* JADX INFO: renamed from: e */
    public static C7716a m16260e() {
        C7716a c7716a = new C7716a();
        c7716a.f32227b = null;
        ((C5248l) AbstractC5254o.f24436e.get()).getClass();
        return c7716a;
    }

    /* JADX INFO: renamed from: f */
    public static int m16261f(int i11, int i12) {
        return (i11 << (-i12)) | (i11 >>> i12);
    }

    /* JADX INFO: renamed from: g */
    public static int m16262g(int i11) {
        int i12 = i11 & ScoverState.TYPE_NFC_SMART_COVER;
        byte[] bArr = f32223e;
        return (bArr[(i11 >> 24) & ScoverState.TYPE_NFC_SMART_COVER] << 24) | (bArr[i12] & 255) | ((bArr[(i11 >> 8) & ScoverState.TYPE_NFC_SMART_COVER] & 255) << 8) | ((bArr[(i11 >> 16) & ScoverState.TYPE_NFC_SMART_COVER] & 255) << 16);
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: a */
    public final void mo11668a(boolean z9, InterfaceC5238g interfaceC5238g) {
        int i11;
        if (!(interfaceC5238g instanceof C1388t0)) {
            throw new IllegalArgumentException(AbstractC6317a.m14166j(interfaceC5238g, "invalid parameter passed to AES init - "));
        }
        byte[] bArr = ((C1388t0) interfaceC5238g).f5653a;
        int length = bArr.length;
        if (length < 16 || length > 32 || (length & 7) != 0) {
            throw new IllegalArgumentException("Key length not 128/192/256 bits.");
        }
        int i12 = length >>> 2;
        this.f32226a = i12 + 6;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i12 + 7, 4);
        char c11 = 3;
        if (i12 == 4) {
            i11 = 1;
            int iM2621I = AbstractC1064d.m2621I(0, bArr);
            iArr[0][0] = iM2621I;
            int iM2621I2 = AbstractC1064d.m2621I(4, bArr);
            iArr[0][1] = iM2621I2;
            int iM2621I3 = AbstractC1064d.m2621I(8, bArr);
            iArr[0][2] = iM2621I3;
            int iM2621I4 = AbstractC1064d.m2621I(12, bArr);
            iArr[0][3] = iM2621I4;
            for (int i13 = 1; i13 <= 10; i13++) {
                iM2621I ^= m16262g(m16261f(iM2621I4, 8)) ^ f32225s[i13 - 1];
                int[] iArr2 = iArr[i13];
                iArr2[0] = iM2621I;
                iM2621I2 ^= iM2621I;
                iArr2[1] = iM2621I2;
                iM2621I3 ^= iM2621I2;
                iArr2[2] = iM2621I3;
                iM2621I4 ^= iM2621I3;
                iArr2[3] = iM2621I4;
            }
        } else if (i12 == 6) {
            i11 = 1;
            int iM2621I5 = AbstractC1064d.m2621I(0, bArr);
            iArr[0][0] = iM2621I5;
            int iM2621I6 = AbstractC1064d.m2621I(4, bArr);
            iArr[0][1] = iM2621I6;
            int iM2621I7 = AbstractC1064d.m2621I(8, bArr);
            iArr[0][2] = iM2621I7;
            int iM2621I8 = AbstractC1064d.m2621I(12, bArr);
            iArr[0][3] = iM2621I8;
            int iM2621I9 = AbstractC1064d.m2621I(16, bArr);
            int iM2621I10 = AbstractC1064d.m2621I(20, bArr);
            int i14 = 1;
            int i15 = 1;
            while (true) {
                int[] iArr3 = iArr[i14];
                iArr3[0] = iM2621I9;
                iArr3[1] = iM2621I10;
                int iM16262g = iM2621I5 ^ (m16262g(m16261f(iM2621I10, 8)) ^ i15);
                int[] iArr4 = iArr[i14];
                iArr4[2] = iM16262g;
                int i16 = iM2621I6 ^ iM16262g;
                iArr4[3] = i16;
                int i17 = iM2621I7 ^ i16;
                int[] iArr5 = iArr[i14 + 1];
                iArr5[0] = i17;
                int i18 = iM2621I8 ^ i17;
                iArr5[1] = i18;
                int i19 = iM2621I9 ^ i18;
                iArr5[2] = i19;
                int i21 = iM2621I10 ^ i19;
                iArr5[3] = i21;
                int iM16262g2 = m16262g(m16261f(i21, 8)) ^ (i15 << 1);
                i15 <<= 2;
                iM2621I5 = iM16262g ^ iM16262g2;
                int[] iArr6 = iArr[i14 + 2];
                iArr6[0] = iM2621I5;
                iM2621I6 = i16 ^ iM2621I5;
                iArr6[1] = iM2621I6;
                iM2621I7 = i17 ^ iM2621I6;
                iArr6[2] = iM2621I7;
                iM2621I8 = i18 ^ iM2621I7;
                iArr6[3] = iM2621I8;
                i14 += 3;
                if (i14 >= 13) {
                    break;
                }
                iM2621I9 = i19 ^ iM2621I8;
                iM2621I10 = i21 ^ iM2621I9;
            }
        } else {
            if (i12 != 8) {
                throw new IllegalStateException("Should never get here");
            }
            int iM2621I11 = AbstractC1064d.m2621I(0, bArr);
            iArr[0][0] = iM2621I11;
            int iM2621I12 = AbstractC1064d.m2621I(4, bArr);
            iArr[0][1] = iM2621I12;
            int iM2621I13 = AbstractC1064d.m2621I(8, bArr);
            iArr[0][2] = iM2621I13;
            int iM2621I14 = AbstractC1064d.m2621I(12, bArr);
            iArr[0][3] = iM2621I14;
            int iM2621I15 = AbstractC1064d.m2621I(16, bArr);
            iArr[1][0] = iM2621I15;
            int iM2621I16 = AbstractC1064d.m2621I(20, bArr);
            iArr[1][1] = iM2621I16;
            int iM2621I17 = AbstractC1064d.m2621I(24, bArr);
            iArr[1][2] = iM2621I17;
            i11 = 1;
            int iM2621I18 = AbstractC1064d.m2621I(28, bArr);
            iArr[1][3] = iM2621I18;
            int i22 = 2;
            int i23 = 1;
            while (true) {
                int iM16262g3 = m16262g(m16261f(iM2621I18, 8)) ^ i23;
                i23 <<= 1;
                iM2621I11 ^= iM16262g3;
                int[] iArr7 = iArr[i22];
                iArr7[0] = iM2621I11;
                iM2621I12 ^= iM2621I11;
                iArr7[1] = iM2621I12;
                iM2621I13 ^= iM2621I12;
                iArr7[2] = iM2621I13;
                iM2621I14 ^= iM2621I13;
                iArr7[c11] = iM2621I14;
                char c12 = c11;
                int i24 = i22 + 1;
                if (i24 >= 15) {
                    break;
                }
                iM2621I15 ^= m16262g(iM2621I14);
                int[] iArr8 = iArr[i24];
                iArr8[0] = iM2621I15;
                iM2621I16 ^= iM2621I15;
                iArr8[1] = iM2621I16;
                iM2621I17 ^= iM2621I16;
                iArr8[2] = iM2621I17;
                iM2621I18 ^= iM2621I17;
                iArr8[c12] = iM2621I18;
                i22 += 2;
                c11 = c12;
            }
        }
        if (!z9) {
            for (int i25 = i11; i25 < this.f32226a; i25++) {
                for (int i26 = 0; i26 < 4; i26++) {
                    int[] iArr9 = iArr[i25];
                    int i27 = iArr9[i26];
                    int iM16261f = m16261f(i27, 8) ^ i27;
                    int i28 = i27 ^ (((2139062143 & iM16261f) << 1) ^ ((((-2139062144) & iM16261f) >>> 7) * 27));
                    int i29 = (-1061109568) & i28;
                    int i31 = i29 ^ (i29 >>> 1);
                    int i32 = iM16261f ^ ((((1061109567 & i28) << 2) ^ (i31 >>> 2)) ^ (i31 >>> 5));
                    iArr9[i26] = i28 ^ (i32 ^ m16261f(i32, 16));
                }
            }
        }
        this.f32227b = iArr;
        this.f32228c = z9;
        if (z9) {
            this.f32229d = AbstractC1064d.m2647h(f32223e);
        } else {
            this.f32229d = AbstractC1064d.m2647h(f32224f);
        }
        if (interfaceC5238g instanceof EnumC5244j) {
            throw new IllegalArgumentException("params should not be CryptoServicePurpose");
        }
        ((C5248l) AbstractC5254o.f24436e.get()).getClass();
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: b */
    public final String mo11669b() {
        return "AES";
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: p */
    public final int mo11673p() {
        return 16;
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: q */
    public final int mo11674q(byte[] bArr, byte[] bArr2, int i11, int i12) {
        int[][] iArr = this.f32227b;
        if (iArr == null) {
            throw new IllegalStateException("AES engine not initialised");
        }
        int i13 = 16;
        if (i11 > bArr.length - 16) {
            throw new C5258q("input buffer too short");
        }
        if (i12 > bArr2.length - 16) {
            throw new C5231c0("output buffer too short");
        }
        char c11 = 2;
        int i14 = 1;
        char c12 = 0;
        int i15 = 8;
        int i16 = 24;
        if (this.f32228c) {
            int iM2621I = AbstractC1064d.m2621I(i11, bArr);
            int iM2621I2 = AbstractC1064d.m2621I(i11 + 4, bArr);
            int iM2621I3 = AbstractC1064d.m2621I(i11 + 8, bArr);
            int iM2621I4 = AbstractC1064d.m2621I(i11 + 12, bArr);
            int[] iArr2 = iArr[0];
            int i17 = iM2621I ^ iArr2[0];
            int iM16261f = iM2621I2 ^ iArr2[1];
            int iM16261f2 = iM2621I3 ^ iArr2[2];
            int iM16261f3 = iM2621I4 ^ iArr2[3];
            int i18 = 1;
            while (true) {
                int i19 = this.f32226a - i14;
                int[] iArr3 = f32221H;
                if (i18 >= i19) {
                    char c13 = c11;
                    int i21 = i14;
                    char c14 = c12;
                    int iM16261f4 = (((iArr3[i17 & ScoverState.TYPE_NFC_SMART_COVER] ^ m16261f(iArr3[(iM16261f >> 8) & ScoverState.TYPE_NFC_SMART_COVER], 24)) ^ m16261f(iArr3[(iM16261f2 >> 16) & ScoverState.TYPE_NFC_SMART_COVER], 16)) ^ m16261f(iArr3[(iM16261f3 >> 24) & ScoverState.TYPE_NFC_SMART_COVER], 8)) ^ iArr[i18][c14];
                    int iM16261f5 = (((iArr3[iM16261f & ScoverState.TYPE_NFC_SMART_COVER] ^ m16261f(iArr3[(iM16261f2 >> 8) & ScoverState.TYPE_NFC_SMART_COVER], 24)) ^ m16261f(iArr3[(iM16261f3 >> 16) & ScoverState.TYPE_NFC_SMART_COVER], 16)) ^ m16261f(iArr3[(i17 >> 24) & ScoverState.TYPE_NFC_SMART_COVER], 8)) ^ iArr[i18][i21];
                    int iM16261f6 = (((iArr3[iM16261f2 & ScoverState.TYPE_NFC_SMART_COVER] ^ m16261f(iArr3[(iM16261f3 >> 8) & ScoverState.TYPE_NFC_SMART_COVER], 24)) ^ m16261f(iArr3[(i17 >> 16) & ScoverState.TYPE_NFC_SMART_COVER], 16)) ^ m16261f(iArr3[(iM16261f >> 24) & ScoverState.TYPE_NFC_SMART_COVER], 8)) ^ iArr[i18][c13];
                    int iM16261f7 = ((iArr3[iM16261f3 & ScoverState.TYPE_NFC_SMART_COVER] ^ m16261f(iArr3[(i17 >> 8) & ScoverState.TYPE_NFC_SMART_COVER], 24)) ^ m16261f(iArr3[(iM16261f >> 16) & ScoverState.TYPE_NFC_SMART_COVER], 16)) ^ m16261f(iArr3[(iM16261f2 >> 24) & ScoverState.TYPE_NFC_SMART_COVER], 8);
                    int i22 = i18 + 1;
                    int i23 = iM16261f7 ^ iArr[i18][3];
                    int i24 = iM16261f4 & ScoverState.TYPE_NFC_SMART_COVER;
                    byte[] bArr3 = f32223e;
                    int i25 = (bArr3[i24] & 255) ^ ((bArr3[(iM16261f5 >> 8) & ScoverState.TYPE_NFC_SMART_COVER] & 255) << 8);
                    byte[] bArr4 = this.f32229d;
                    int i26 = (i25 ^ ((bArr4[(iM16261f6 >> 16) & ScoverState.TYPE_NFC_SMART_COVER] & 255) << 16)) ^ (bArr4[(i23 >> 24) & ScoverState.TYPE_NFC_SMART_COVER] << 24);
                    int[] iArr4 = iArr[i22];
                    int i27 = i26 ^ iArr4[c14];
                    int i28 = ((((bArr4[iM16261f5 & ScoverState.TYPE_NFC_SMART_COVER] & 255) ^ ((bArr3[(iM16261f6 >> 8) & ScoverState.TYPE_NFC_SMART_COVER] & 255) << 8)) ^ ((bArr3[(i23 >> 16) & ScoverState.TYPE_NFC_SMART_COVER] & 255) << 16)) ^ (bArr4[(iM16261f4 >> 24) & ScoverState.TYPE_NFC_SMART_COVER] << 24)) ^ iArr4[i21];
                    int i29 = ((((bArr4[iM16261f6 & ScoverState.TYPE_NFC_SMART_COVER] & 255) ^ ((bArr3[(i23 >> 8) & ScoverState.TYPE_NFC_SMART_COVER] & 255) << 8)) ^ ((bArr3[(iM16261f4 >> 16) & ScoverState.TYPE_NFC_SMART_COVER] & 255) << 16)) ^ (bArr3[(iM16261f5 >> 24) & ScoverState.TYPE_NFC_SMART_COVER] << 24)) ^ iArr4[c13];
                    int i31 = ((((bArr4[(iM16261f5 >> 16) & ScoverState.TYPE_NFC_SMART_COVER] & 255) << 16) ^ ((bArr4[i23 & ScoverState.TYPE_NFC_SMART_COVER] & 255) ^ ((bArr4[(iM16261f4 >> 8) & ScoverState.TYPE_NFC_SMART_COVER] & 255) << 8))) ^ (bArr3[(iM16261f6 >> 24) & ScoverState.TYPE_NFC_SMART_COVER] << 24)) ^ iArr4[3];
                    AbstractC1064d.m2618F(i27, i12, bArr2);
                    AbstractC1064d.m2618F(i28, i12 + 4, bArr2);
                    AbstractC1064d.m2618F(i29, i12 + 8, bArr2);
                    AbstractC1064d.m2618F(i31, i12 + 12, bArr2);
                    return 16;
                }
                char c15 = c11;
                int iM16261f8 = (((iArr3[i17 & ScoverState.TYPE_NFC_SMART_COVER] ^ m16261f(iArr3[(iM16261f >> 8) & ScoverState.TYPE_NFC_SMART_COVER], 24)) ^ m16261f(iArr3[(iM16261f2 >> 16) & ScoverState.TYPE_NFC_SMART_COVER], i13)) ^ m16261f(iArr3[(iM16261f3 >> 24) & ScoverState.TYPE_NFC_SMART_COVER], i15)) ^ iArr[i18][c12];
                char c16 = c12;
                int iM16261f9 = (((iArr3[iM16261f & ScoverState.TYPE_NFC_SMART_COVER] ^ m16261f(iArr3[(iM16261f2 >> 8) & ScoverState.TYPE_NFC_SMART_COVER], 24)) ^ m16261f(iArr3[(iM16261f3 >> 16) & ScoverState.TYPE_NFC_SMART_COVER], i13)) ^ m16261f(iArr3[(i17 >> 24) & ScoverState.TYPE_NFC_SMART_COVER], i15)) ^ iArr[i18][i14];
                int i32 = i14;
                int iM16261f10 = (((m16261f(iArr3[(iM16261f3 >> 8) & ScoverState.TYPE_NFC_SMART_COVER], 24) ^ iArr3[iM16261f2 & ScoverState.TYPE_NFC_SMART_COVER]) ^ m16261f(iArr3[(i17 >> 16) & ScoverState.TYPE_NFC_SMART_COVER], i13)) ^ m16261f(iArr3[(iM16261f >> 24) & ScoverState.TYPE_NFC_SMART_COVER], i15)) ^ iArr[i18][c15];
                int iM16261f11 = ((iArr3[iM16261f3 & ScoverState.TYPE_NFC_SMART_COVER] ^ m16261f(iArr3[(i17 >> 8) & ScoverState.TYPE_NFC_SMART_COVER], 24)) ^ m16261f(iArr3[(iM16261f >> 16) & ScoverState.TYPE_NFC_SMART_COVER], i13)) ^ m16261f(iArr3[(iM16261f2 >> 24) & ScoverState.TYPE_NFC_SMART_COVER], i15);
                int i33 = i18 + 1;
                int i34 = iM16261f11 ^ iArr[i18][3];
                int iM16261f12 = (((iArr3[iM16261f8 & ScoverState.TYPE_NFC_SMART_COVER] ^ m16261f(iArr3[(iM16261f9 >> 8) & ScoverState.TYPE_NFC_SMART_COVER], 24)) ^ m16261f(iArr3[(iM16261f10 >> 16) & ScoverState.TYPE_NFC_SMART_COVER], i13)) ^ m16261f(iArr3[(i34 >> 24) & ScoverState.TYPE_NFC_SMART_COVER], i15)) ^ iArr[i33][c16];
                iM16261f = (((iArr3[iM16261f9 & ScoverState.TYPE_NFC_SMART_COVER] ^ m16261f(iArr3[(iM16261f10 >> 8) & ScoverState.TYPE_NFC_SMART_COVER], 24)) ^ m16261f(iArr3[(i34 >> 16) & ScoverState.TYPE_NFC_SMART_COVER], i13)) ^ m16261f(iArr3[(iM16261f8 >> 24) & ScoverState.TYPE_NFC_SMART_COVER], i15)) ^ iArr[i33][i32];
                iM16261f2 = iArr[i33][c15] ^ (((m16261f(iArr3[(i34 >> 8) & ScoverState.TYPE_NFC_SMART_COVER], 24) ^ iArr3[iM16261f10 & ScoverState.TYPE_NFC_SMART_COVER]) ^ m16261f(iArr3[(iM16261f8 >> 16) & ScoverState.TYPE_NFC_SMART_COVER], i13)) ^ m16261f(iArr3[(iM16261f9 >> 24) & ScoverState.TYPE_NFC_SMART_COVER], 8));
                i18 += 2;
                iM16261f3 = (((iArr3[i34 & ScoverState.TYPE_NFC_SMART_COVER] ^ m16261f(iArr3[(iM16261f8 >> 8) & ScoverState.TYPE_NFC_SMART_COVER], 24)) ^ m16261f(iArr3[(iM16261f9 >> 16) & ScoverState.TYPE_NFC_SMART_COVER], i13)) ^ m16261f(iArr3[(iM16261f10 >> 24) & ScoverState.TYPE_NFC_SMART_COVER], 8)) ^ iArr[i33][3];
                i17 = iM16261f12;
                c11 = c15;
                c12 = c16;
                i14 = i32;
                i13 = 16;
                i15 = 8;
            }
        } else {
            int i35 = 1;
            int iM2621I5 = AbstractC1064d.m2621I(i11, bArr);
            int iM2621I6 = AbstractC1064d.m2621I(i11 + 4, bArr);
            int iM2621I7 = AbstractC1064d.m2621I(i11 + 8, bArr);
            int iM2621I8 = AbstractC1064d.m2621I(i11 + 12, bArr);
            int i36 = this.f32226a;
            int[] iArr5 = iArr[i36];
            int i37 = iM2621I5 ^ iArr5[0];
            int i38 = iM2621I6 ^ iArr5[1];
            int i39 = iM2621I7 ^ iArr5[2];
            int i41 = i36 - 1;
            int iM16261f13 = iM2621I8 ^ iArr5[3];
            while (true) {
                int[] iArr6 = f32222L;
                if (i41 <= i35) {
                    int iM16261f14 = (((iArr6[i37 & ScoverState.TYPE_NFC_SMART_COVER] ^ m16261f(iArr6[(iM16261f13 >> 8) & ScoverState.TYPE_NFC_SMART_COVER], 24)) ^ m16261f(iArr6[(i39 >> 16) & ScoverState.TYPE_NFC_SMART_COVER], 16)) ^ m16261f(iArr6[(i38 >> 24) & ScoverState.TYPE_NFC_SMART_COVER], 8)) ^ iArr[i41][0];
                    int iM16261f15 = (((iArr6[i38 & ScoverState.TYPE_NFC_SMART_COVER] ^ m16261f(iArr6[(i37 >> 8) & ScoverState.TYPE_NFC_SMART_COVER], 24)) ^ m16261f(iArr6[(iM16261f13 >> 16) & ScoverState.TYPE_NFC_SMART_COVER], 16)) ^ m16261f(iArr6[(i39 >> 24) & ScoverState.TYPE_NFC_SMART_COVER], 8)) ^ iArr[i41][1];
                    int iM16261f16 = (((iArr6[i39 & ScoverState.TYPE_NFC_SMART_COVER] ^ m16261f(iArr6[(i38 >> 8) & ScoverState.TYPE_NFC_SMART_COVER], 24)) ^ m16261f(iArr6[(i37 >> 16) & ScoverState.TYPE_NFC_SMART_COVER], 16)) ^ m16261f(iArr6[(iM16261f13 >> 24) & ScoverState.TYPE_NFC_SMART_COVER], 8)) ^ iArr[i41][2];
                    int iM16261f17 = (((iArr6[iM16261f13 & ScoverState.TYPE_NFC_SMART_COVER] ^ m16261f(iArr6[(i39 >> 8) & ScoverState.TYPE_NFC_SMART_COVER], 24)) ^ m16261f(iArr6[(i38 >> 16) & ScoverState.TYPE_NFC_SMART_COVER], 16)) ^ m16261f(iArr6[(i37 >> 24) & ScoverState.TYPE_NFC_SMART_COVER], 8)) ^ iArr[i41][3];
                    int i42 = iM16261f14 & ScoverState.TYPE_NFC_SMART_COVER;
                    byte[] bArr5 = f32224f;
                    int i43 = bArr5[i42] & 255;
                    byte[] bArr6 = this.f32229d;
                    int i44 = ((i43 ^ ((bArr6[(iM16261f17 >> 8) & ScoverState.TYPE_NFC_SMART_COVER] & 255) << 8)) ^ ((bArr6[(iM16261f16 >> 16) & ScoverState.TYPE_NFC_SMART_COVER] & 255) << 16)) ^ (bArr5[(iM16261f15 >> 24) & ScoverState.TYPE_NFC_SMART_COVER] << 24);
                    int[] iArr7 = iArr[0];
                    int i45 = i44 ^ iArr7[0];
                    int i46 = ((((bArr6[iM16261f15 & ScoverState.TYPE_NFC_SMART_COVER] & 255) ^ ((bArr6[(iM16261f14 >> 8) & ScoverState.TYPE_NFC_SMART_COVER] & 255) << 8)) ^ ((bArr5[(iM16261f17 >> 16) & ScoverState.TYPE_NFC_SMART_COVER] & 255) << 16)) ^ (bArr6[(iM16261f16 >> 24) & ScoverState.TYPE_NFC_SMART_COVER] << 24)) ^ iArr7[1];
                    int i47 = ((((bArr6[iM16261f16 & ScoverState.TYPE_NFC_SMART_COVER] & 255) ^ ((bArr5[(iM16261f15 >> 8) & ScoverState.TYPE_NFC_SMART_COVER] & 255) << 8)) ^ ((bArr5[(iM16261f14 >> 16) & ScoverState.TYPE_NFC_SMART_COVER] & 255) << 16)) ^ (bArr6[(iM16261f17 >> 24) & ScoverState.TYPE_NFC_SMART_COVER] << 24)) ^ iArr7[2];
                    int i48 = ((bArr6[(iM16261f14 >> 24) & ScoverState.TYPE_NFC_SMART_COVER] << 24) ^ (((bArr5[iM16261f17 & ScoverState.TYPE_NFC_SMART_COVER] & 255) ^ ((bArr6[(iM16261f16 >> 8) & ScoverState.TYPE_NFC_SMART_COVER] & 255) << 8)) ^ ((bArr6[(iM16261f15 >> 16) & ScoverState.TYPE_NFC_SMART_COVER] & 255) << 16))) ^ iArr7[3];
                    AbstractC1064d.m2618F(i45, i12, bArr2);
                    AbstractC1064d.m2618F(i46, i12 + 4, bArr2);
                    AbstractC1064d.m2618F(i47, i12 + 8, bArr2);
                    AbstractC1064d.m2618F(i48, i12 + 12, bArr2);
                    return 16;
                }
                int iM16261f18 = (((iArr6[i37 & ScoverState.TYPE_NFC_SMART_COVER] ^ m16261f(iArr6[(iM16261f13 >> 8) & ScoverState.TYPE_NFC_SMART_COVER], i16)) ^ m16261f(iArr6[(i39 >> 16) & ScoverState.TYPE_NFC_SMART_COVER], 16)) ^ m16261f(iArr6[(i38 >> 24) & ScoverState.TYPE_NFC_SMART_COVER], 8)) ^ iArr[i41][0];
                int iM16261f19 = (((iArr6[i38 & ScoverState.TYPE_NFC_SMART_COVER] ^ m16261f(iArr6[(i37 >> 8) & ScoverState.TYPE_NFC_SMART_COVER], i16)) ^ m16261f(iArr6[(iM16261f13 >> 16) & ScoverState.TYPE_NFC_SMART_COVER], 16)) ^ m16261f(iArr6[(i39 >> 24) & ScoverState.TYPE_NFC_SMART_COVER], 8)) ^ iArr[i41][1];
                int iM16261f20 = (((iArr6[i39 & ScoverState.TYPE_NFC_SMART_COVER] ^ m16261f(iArr6[(i38 >> 8) & ScoverState.TYPE_NFC_SMART_COVER], i16)) ^ m16261f(iArr6[(i37 >> 16) & ScoverState.TYPE_NFC_SMART_COVER], 16)) ^ m16261f(iArr6[(iM16261f13 >> 24) & ScoverState.TYPE_NFC_SMART_COVER], 8)) ^ iArr[i41][2];
                int iM16261f21 = ((iArr6[iM16261f13 & ScoverState.TYPE_NFC_SMART_COVER] ^ m16261f(iArr6[(i39 >> 8) & ScoverState.TYPE_NFC_SMART_COVER], i16)) ^ m16261f(iArr6[(i38 >> 16) & ScoverState.TYPE_NFC_SMART_COVER], 16)) ^ m16261f(iArr6[(i37 >> 24) & ScoverState.TYPE_NFC_SMART_COVER], 8);
                int i49 = i41 - 1;
                int i51 = iM16261f21 ^ iArr[i41][3];
                int iM16261f22 = (((iArr6[iM16261f18 & ScoverState.TYPE_NFC_SMART_COVER] ^ m16261f(iArr6[(i51 >> 8) & ScoverState.TYPE_NFC_SMART_COVER], i16)) ^ m16261f(iArr6[(iM16261f20 >> 16) & ScoverState.TYPE_NFC_SMART_COVER], 16)) ^ m16261f(iArr6[(iM16261f19 >> 24) & ScoverState.TYPE_NFC_SMART_COVER], 8)) ^ iArr[i49][0];
                int iM16261f23 = (((iArr6[iM16261f19 & ScoverState.TYPE_NFC_SMART_COVER] ^ m16261f(iArr6[(iM16261f18 >> 8) & ScoverState.TYPE_NFC_SMART_COVER], i16)) ^ m16261f(iArr6[(i51 >> 16) & ScoverState.TYPE_NFC_SMART_COVER], 16)) ^ m16261f(iArr6[(iM16261f20 >> 24) & ScoverState.TYPE_NFC_SMART_COVER], 8)) ^ iArr[i49][1];
                int iM16261f24 = (((iArr6[iM16261f20 & ScoverState.TYPE_NFC_SMART_COVER] ^ m16261f(iArr6[(iM16261f19 >> 8) & ScoverState.TYPE_NFC_SMART_COVER], i16)) ^ m16261f(iArr6[(iM16261f18 >> 16) & ScoverState.TYPE_NFC_SMART_COVER], 16)) ^ m16261f(iArr6[(i51 >> 24) & ScoverState.TYPE_NFC_SMART_COVER], 8)) ^ iArr[i49][2];
                i41 -= 2;
                iM16261f13 = (((iArr6[i51 & ScoverState.TYPE_NFC_SMART_COVER] ^ m16261f(iArr6[(iM16261f20 >> 8) & ScoverState.TYPE_NFC_SMART_COVER], 24)) ^ m16261f(iArr6[(iM16261f19 >> 16) & ScoverState.TYPE_NFC_SMART_COVER], 16)) ^ m16261f(iArr6[(iM16261f18 >> 24) & ScoverState.TYPE_NFC_SMART_COVER], 8)) ^ iArr[i49][3];
                i37 = iM16261f22;
                i38 = iM16261f23;
                i39 = iM16261f24;
                i16 = 24;
                i35 = 1;
            }
        }
    }

    @Override // h00.InterfaceC5232d
    public final void reset() {
    }
}
