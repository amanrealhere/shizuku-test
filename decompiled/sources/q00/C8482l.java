package q00;

import b50.AbstractC1062b;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: renamed from: q00.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C8482l {

    /* JADX INFO: renamed from: d */
    public static final BigInteger f35971d = BigInteger.valueOf(1);

    /* JADX INFO: renamed from: e */
    public static final BigInteger f35972e = BigInteger.valueOf(2);

    /* JADX INFO: renamed from: a */
    public int f35973a;

    /* JADX INFO: renamed from: b */
    public int f35974b;

    /* JADX INFO: renamed from: c */
    public SecureRandom f35975c;

    /* JADX INFO: renamed from: a */
    public final int m17595a(int i11, int i12, BigInteger[] bigIntegerArr, int i13) {
        int i14;
        BigInteger bigInteger;
        BigInteger[] bigIntegerArr2;
        BigInteger bigInteger2;
        int i15;
        BigInteger[] bigIntegerArr3;
        BigInteger bigInteger3;
        int iNextInt = i11;
        while (true) {
            if (iNextInt >= 0 && iNextInt <= 65536) {
                break;
            }
            iNextInt = this.f35975c.nextInt() / SpenSettingSelectionInfo.FIND_TYPE_VIDEO;
        }
        int iNextInt2 = i12;
        while (true) {
            i14 = 1;
            if (iNextInt2 >= 0 && iNextInt2 <= 65536 && iNextInt2 / 2 != 0) {
                break;
            }
            iNextInt2 = (this.f35975c.nextInt() / SpenSettingSelectionInfo.FIND_TYPE_VIDEO) + 1;
        }
        BigInteger bigInteger4 = new BigInteger(Integer.toString(iNextInt2));
        BigInteger bigInteger5 = new BigInteger("19381");
        BigInteger bigInteger6 = new BigInteger(Integer.toString(iNextInt));
        int i16 = 0;
        BigInteger[] bigIntegerArr4 = {bigInteger6};
        int[] iArr = {i13};
        int i17 = 0;
        int i18 = 0;
        while (iArr[i17] >= 17) {
            int length = iArr.length + 1;
            int[] iArr2 = new int[length];
            System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            iArr = new int[length];
            System.arraycopy(iArr2, 0, iArr, 0, length);
            i18 = i17 + 1;
            iArr[i18] = iArr[i17] / 2;
            i17 = i18;
        }
        BigInteger[] bigIntegerArr5 = new BigInteger[i18 + 1];
        int i19 = 16;
        bigIntegerArr5[i18] = new BigInteger("8003", 16);
        int i21 = i18 - 1;
        int i22 = 0;
        while (i22 < i18) {
            int i23 = iArr[i21] / i19;
            while (true) {
                int length2 = bigIntegerArr4.length;
                BigInteger[] bigIntegerArr6 = new BigInteger[length2];
                System.arraycopy(bigIntegerArr4, i16, bigIntegerArr6, i16, bigIntegerArr4.length);
                bigIntegerArr2 = new BigInteger[i23 + 1];
                System.arraycopy(bigIntegerArr6, i16, bigIntegerArr2, i16, length2);
                int i24 = i16;
                while (true) {
                    bigInteger2 = f35972e;
                    if (i24 >= i23) {
                        break;
                    }
                    int i25 = i24 + 1;
                    bigIntegerArr2[i25] = bigIntegerArr2[i24].multiply(bigInteger5).add(bigInteger4).mod(bigInteger2.pow(i19));
                    i24 = i25;
                }
                BigInteger bigInteger7 = new BigInteger("0");
                int i26 = i16;
                while (i26 < i23) {
                    bigInteger7 = bigInteger7.add(bigIntegerArr2[i26].multiply(bigInteger2.pow(i26 * 16)));
                    i26++;
                    i16 = i16;
                }
                i15 = i16;
                bigIntegerArr2[i15] = bigIntegerArr2[i23];
                int i27 = i21 + 1;
                BigInteger bigIntegerAdd = bigInteger2.pow(iArr[i21] - i14).divide(bigIntegerArr5[i27]).add(bigInteger2.pow(iArr[i21] - i14).multiply(bigInteger7).divide(bigIntegerArr5[i27].multiply(bigInteger2.pow(i23 * 16))));
                BigInteger bigIntegerMod = bigIntegerAdd.mod(bigInteger2);
                BigInteger bigInteger8 = f35971d;
                if (bigIntegerMod.compareTo(bigInteger8) == 0) {
                    bigIntegerAdd = bigIntegerAdd.add(bigInteger8);
                }
                int i28 = i15;
                while (true) {
                    bigIntegerArr3 = bigIntegerArr5;
                    long j11 = i28;
                    bigInteger3 = bigInteger4;
                    BigInteger bigIntegerAdd2 = bigIntegerArr5[i27].multiply(bigIntegerAdd.add(BigInteger.valueOf(j11))).add(bigInteger8);
                    bigIntegerArr3[i21] = bigIntegerAdd2;
                    if (bigIntegerAdd2.compareTo(bigInteger2.pow(iArr[i21])) != 1) {
                        if (bigInteger2.modPow(bigIntegerArr3[i27].multiply(bigIntegerAdd.add(BigInteger.valueOf(j11))), bigIntegerArr3[i21]).compareTo(bigInteger8) == 0 && bigInteger2.modPow(bigIntegerAdd.add(BigInteger.valueOf(j11)), bigIntegerArr3[i21]).compareTo(bigInteger8) != 0) {
                            break;
                        }
                        i28 += 2;
                        bigIntegerArr5 = bigIntegerArr3;
                        bigInteger4 = bigInteger3;
                    } else {
                        i16 = i15;
                        bigIntegerArr5 = bigIntegerArr3;
                        bigIntegerArr4 = bigIntegerArr2;
                        i14 = 1;
                        bigInteger4 = bigInteger3;
                        i19 = 16;
                    }
                }
            }
            i21--;
            if (i21 < 0) {
                bigIntegerArr[i15] = bigIntegerArr3[i15];
                bigIntegerArr[1] = bigIntegerArr3[1];
                bigInteger = bigIntegerArr2[i15];
                return bigInteger.intValue();
            }
            i22++;
            i14 = 1;
            i19 = 16;
            i16 = i15;
            bigIntegerArr5 = bigIntegerArr3;
            bigIntegerArr4 = bigIntegerArr2;
            bigInteger4 = bigInteger3;
        }
        bigInteger = bigIntegerArr4[i16];
        return bigInteger.intValue();
    }

    /* JADX INFO: renamed from: b */
    public final long m17596b(long j11, long j12, BigInteger[] bigIntegerArr, int i11) {
        BigInteger bigInteger;
        BigInteger[] bigIntegerArr2;
        BigInteger bigInteger2;
        int i12;
        int[] iArr;
        BigInteger bigInteger3;
        long jNextInt = j11;
        while (true) {
            if (jNextInt >= 0 && jNextInt <= 4294967296L) {
                break;
            }
            jNextInt = ((long) this.f35975c.nextInt()) * 2;
        }
        long jNextInt2 = j12;
        while (true) {
            if (jNextInt2 >= 0 && jNextInt2 <= 4294967296L && jNextInt2 / 2 != 0) {
                break;
            }
            jNextInt2 = (((long) this.f35975c.nextInt()) * 2) + 1;
        }
        BigInteger bigInteger4 = new BigInteger(Long.toString(jNextInt2));
        BigInteger bigInteger5 = new BigInteger("97781173");
        int i13 = 1;
        BigInteger bigInteger6 = new BigInteger(Long.toString(jNextInt));
        int i14 = 0;
        BigInteger[] bigIntegerArr3 = {bigInteger6};
        int[] iArr2 = {i11};
        int i15 = 0;
        int i16 = 0;
        while (iArr2[i15] >= 33) {
            int length = iArr2.length + 1;
            int[] iArr3 = new int[length];
            System.arraycopy(iArr2, 0, iArr3, 0, iArr2.length);
            iArr2 = new int[length];
            System.arraycopy(iArr3, 0, iArr2, 0, length);
            i16 = i15 + 1;
            iArr2[i16] = iArr2[i15] / 2;
            i15 = i16;
        }
        BigInteger[] bigIntegerArr4 = new BigInteger[i16 + 1];
        bigIntegerArr4[i16] = new BigInteger("8000000B", 16);
        int i17 = i16 - 1;
        int i18 = 0;
        while (i18 < i16) {
            int i19 = 32;
            int i21 = iArr2[i17] / 32;
            while (true) {
                int length2 = bigIntegerArr3.length;
                BigInteger[] bigIntegerArr5 = new BigInteger[length2];
                System.arraycopy(bigIntegerArr3, i14, bigIntegerArr5, i14, bigIntegerArr3.length);
                bigIntegerArr2 = new BigInteger[i21 + 1];
                System.arraycopy(bigIntegerArr5, i14, bigIntegerArr2, i14, length2);
                int i22 = i14;
                while (true) {
                    bigInteger2 = f35972e;
                    if (i22 >= i21) {
                        break;
                    }
                    int i23 = i22 + 1;
                    bigIntegerArr2[i23] = bigIntegerArr2[i22].multiply(bigInteger5).add(bigInteger4).mod(bigInteger2.pow(i19));
                    i22 = i23;
                }
                BigInteger bigInteger7 = new BigInteger("0");
                int i24 = i14;
                while (i24 < i21) {
                    bigInteger7 = bigInteger7.add(bigIntegerArr2[i24].multiply(bigInteger2.pow(i24 * 32)));
                    i24++;
                    i14 = i14;
                }
                i12 = i14;
                bigIntegerArr2[i12] = bigIntegerArr2[i21];
                int i25 = i17 + 1;
                BigInteger bigIntegerAdd = bigInteger2.pow(iArr2[i17] - i13).divide(bigIntegerArr4[i25]).add(bigInteger2.pow(iArr2[i17] - i13).multiply(bigInteger7).divide(bigIntegerArr4[i25].multiply(bigInteger2.pow(i21 * 32))));
                BigInteger bigIntegerMod = bigIntegerAdd.mod(bigInteger2);
                BigInteger bigInteger8 = f35971d;
                if (bigIntegerMod.compareTo(bigInteger8) == 0) {
                    bigIntegerAdd = bigIntegerAdd.add(bigInteger8);
                }
                int i26 = i12;
                while (true) {
                    iArr = iArr2;
                    bigInteger3 = bigInteger5;
                    long j13 = i26;
                    BigInteger bigIntegerAdd2 = bigIntegerArr4[i25].multiply(bigIntegerAdd.add(BigInteger.valueOf(j13))).add(bigInteger8);
                    bigIntegerArr4[i17] = bigIntegerAdd2;
                    if (bigIntegerAdd2.compareTo(bigInteger2.pow(iArr[i17])) != 1) {
                        if (bigInteger2.modPow(bigIntegerArr4[i25].multiply(bigIntegerAdd.add(BigInteger.valueOf(j13))), bigIntegerArr4[i17]).compareTo(bigInteger8) == 0 && bigInteger2.modPow(bigIntegerAdd.add(BigInteger.valueOf(j13)), bigIntegerArr4[i17]).compareTo(bigInteger8) != 0) {
                            break;
                        }
                        i26 += 2;
                        bigInteger5 = bigInteger3;
                        iArr2 = iArr;
                    } else {
                        i14 = i12;
                        bigInteger5 = bigInteger3;
                        iArr2 = iArr;
                        bigIntegerArr3 = bigIntegerArr2;
                        i13 = 1;
                        i19 = 32;
                    }
                }
            }
            i17--;
            if (i17 < 0) {
                bigIntegerArr[i12] = bigIntegerArr4[i12];
                bigIntegerArr[1] = bigIntegerArr4[1];
                bigInteger = bigIntegerArr2[i12];
                return bigInteger.longValue();
            }
            i18++;
            i13 = 1;
            i14 = i12;
            bigInteger5 = bigInteger3;
            iArr2 = iArr;
            bigIntegerArr3 = bigIntegerArr2;
        }
        bigInteger = bigIntegerArr3[i14];
        return bigInteger.longValue();
    }

    /* JADX INFO: renamed from: c */
    public final BigInteger m17597c(BigInteger bigInteger, BigInteger bigInteger2) {
        BigInteger bigInteger3 = f35971d;
        BigInteger bigIntegerSubtract = bigInteger.subtract(bigInteger3);
        BigInteger bigIntegerDivide = bigIntegerSubtract.divide(bigInteger2);
        int iBitLength = bigInteger.bitLength();
        while (true) {
            BigInteger bigIntegerM2606d = AbstractC1062b.m2606d(iBitLength, this.f35975c);
            if (bigIntegerM2606d.compareTo(bigInteger3) > 0 && bigIntegerM2606d.compareTo(bigIntegerSubtract) < 0) {
                BigInteger bigIntegerModPow = bigIntegerM2606d.modPow(bigIntegerDivide, bigInteger);
                if (bigIntegerModPow.compareTo(bigInteger3) != 0) {
                    return bigIntegerModPow;
                }
            }
        }
    }
}
