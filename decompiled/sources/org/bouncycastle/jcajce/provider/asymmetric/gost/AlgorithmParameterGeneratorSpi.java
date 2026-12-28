package org.bouncycastle.jcajce.provider.asymmetric.gost;

import c10.C1370n0;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import h00.AbstractC5254o;
import h20.C5292i;
import h20.C5294k;
import java.math.BigInteger;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.Provider;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.jcajce.provider.asymmetric.util.BaseAlgorithmParameterGeneratorSpi;
import q00.C8482l;

/* JADX INFO: loaded from: classes2.dex */
public class AlgorithmParameterGeneratorSpi extends BaseAlgorithmParameterGeneratorSpi {

    /* JADX INFO: renamed from: b */
    public SecureRandom f33154b;

    /* JADX INFO: renamed from: c */
    public int f33155c = SpenSettingSelectionInfo.FIND_TYPE_FORMULA;

    @Override // java.security.AlgorithmParameterGeneratorSpi
    public final AlgorithmParameters engineGenerateParameters() {
        BigInteger[] bigIntegerArr;
        C1370n0 c1370n0;
        BigInteger bigIntegerAdd;
        int i11;
        int i12;
        int i13;
        BigInteger bigIntegerAdd2;
        C8482l c8482l = new C8482l();
        SecureRandom secureRandom = this.f33154b;
        if (secureRandom != null) {
            c8482l.f35973a = this.f33155c;
            c8482l.f35974b = 2;
            c8482l.f35975c = secureRandom;
        } else {
            int i14 = this.f33155c;
            SecureRandom secureRandomM12722b = AbstractC5254o.m12722b();
            c8482l.f35973a = i14;
            c8482l.f35974b = 2;
            c8482l.f35975c = secureRandomM12722b;
        }
        BigInteger bigInteger = C8482l.f35972e;
        BigInteger bigInteger2 = C8482l.f35971d;
        BigInteger[] bigIntegerArr2 = new BigInteger[2];
        int i15 = 1023;
        String str = "0";
        if (c8482l.f35974b == 1) {
            int iNextInt = c8482l.f35975c.nextInt();
            int iNextInt2 = c8482l.f35975c.nextInt();
            int i16 = c8482l.f35973a;
            if (i16 == 512) {
                i11 = 0;
                c8482l.m17595a(iNextInt, iNextInt2, bigIntegerArr2, 512);
            } else {
                if (i16 != 1024) {
                    throw new IllegalArgumentException("Ooops! key size 512 or 1024 bit.");
                }
                while (true) {
                    if (iNextInt >= 0 && iNextInt <= 65536) {
                        break;
                    }
                    iNextInt = c8482l.f35975c.nextInt() / SpenSettingSelectionInfo.FIND_TYPE_VIDEO;
                    i15 = 1023;
                }
                while (true) {
                    if (iNextInt2 >= 0 && iNextInt2 <= 65536 && iNextInt2 / 2 != 0) {
                        break;
                    }
                    iNextInt2 = (c8482l.f35975c.nextInt() / SpenSettingSelectionInfo.FIND_TYPE_VIDEO) + 1;
                    i15 = 1023;
                }
                BigInteger[] bigIntegerArr3 = new BigInteger[2];
                BigInteger bigInteger3 = new BigInteger(Integer.toString(iNextInt2));
                i11 = 0;
                BigInteger bigInteger4 = new BigInteger("19381");
                int iM17595a = c8482l.m17595a(iNextInt, iNextInt2, bigIntegerArr3, 256);
                BigInteger bigInteger5 = bigIntegerArr3[0];
                int iM17595a2 = c8482l.m17595a(iM17595a, iNextInt2, bigIntegerArr3, 512);
                BigInteger bigInteger6 = bigIntegerArr3[0];
                BigInteger[] bigIntegerArr4 = new BigInteger[65];
                bigIntegerArr4[0] = new BigInteger(Integer.toString(iM17595a2));
                loop2: while (true) {
                    int i17 = 0;
                    while (true) {
                        i12 = 64;
                        if (i17 >= 64) {
                            break;
                        }
                        int i18 = i17 + 1;
                        bigIntegerArr4[i18] = bigIntegerArr4[i17].multiply(bigInteger4).add(bigInteger3).mod(bigInteger.pow(16));
                        i17 = i18;
                    }
                    BigInteger bigInteger7 = new BigInteger("0");
                    int i19 = 0;
                    while (true) {
                        i13 = i12;
                        if (i19 >= i12) {
                            break;
                        }
                        bigInteger7 = bigInteger7.add(bigIntegerArr4[i19].multiply(bigInteger.pow(i19 * 16)));
                        i19++;
                        i12 = i13;
                    }
                    bigIntegerArr4[0] = bigIntegerArr4[i13];
                    BigInteger bigIntegerAdd3 = bigInteger.pow(i15).divide(bigInteger5.multiply(bigInteger6)).add(bigInteger.pow(i15).multiply(bigInteger7).divide(bigInteger5.multiply(bigInteger6).multiply(bigInteger.pow(SpenSettingSelectionInfo.FIND_TYPE_FORMULA))));
                    if (bigIntegerAdd3.mod(bigInteger).compareTo(bigInteger2) == 0) {
                        bigIntegerAdd3 = bigIntegerAdd3.add(bigInteger2);
                    }
                    BigInteger bigInteger8 = bigIntegerAdd3;
                    int i21 = 0;
                    while (true) {
                        long j11 = i21;
                        int i22 = i21;
                        bigIntegerAdd2 = bigInteger5.multiply(bigInteger6).multiply(bigInteger8.add(BigInteger.valueOf(j11))).add(bigInteger2);
                        BigInteger[] bigIntegerArr5 = bigIntegerArr4;
                        if (bigIntegerAdd2.compareTo(bigInteger.pow(SpenSettingSelectionInfo.FIND_TYPE_FORMULA)) != 1) {
                            if (bigInteger.modPow(bigInteger5.multiply(bigInteger6).multiply(bigInteger8.add(BigInteger.valueOf(j11))), bigIntegerAdd2).compareTo(bigInteger2) == 0 && bigInteger.modPow(bigInteger5.multiply(bigInteger8.add(BigInteger.valueOf(j11))), bigIntegerAdd2).compareTo(bigInteger2) != 0) {
                                break loop2;
                            }
                            i21 = i22 + 2;
                            bigIntegerArr4 = bigIntegerArr5;
                        } else {
                            bigIntegerArr4 = bigIntegerArr5;
                            i15 = 1023;
                        }
                    }
                }
                bigIntegerArr2[0] = bigIntegerAdd2;
                bigIntegerArr2[1] = bigInteger5;
            }
            BigInteger bigInteger9 = bigIntegerArr2[i11];
            BigInteger bigInteger10 = bigIntegerArr2[1];
            c1370n0 = new C1370n0(bigInteger9, bigInteger10, c8482l.m17597c(bigInteger9, bigInteger10), i11);
        } else {
            long jNextLong = c8482l.f35975c.nextLong();
            long jNextLong2 = c8482l.f35975c.nextLong();
            int i23 = c8482l.f35973a;
            if (i23 == 512) {
                bigIntegerArr = bigIntegerArr2;
                c8482l.m17596b(jNextLong, jNextLong2, bigIntegerArr, 512);
            } else {
                if (i23 != 1024) {
                    throw new IllegalStateException("Ooops! key size 512 or 1024 bit.");
                }
                while (true) {
                    if (jNextLong >= 0 && jNextLong <= 4294967296L) {
                        break;
                    }
                    String str2 = str;
                    jNextLong = ((long) c8482l.f35975c.nextInt()) * 2;
                    str = str2;
                }
                while (true) {
                    if (jNextLong2 >= 0 && jNextLong2 <= 4294967296L && jNextLong2 / 2 != 0) {
                        break;
                    }
                    long j12 = jNextLong;
                    String str3 = str;
                    jNextLong2 = 1 + (((long) c8482l.f35975c.nextInt()) * 2);
                    str = str3;
                    jNextLong = j12;
                }
                long j13 = jNextLong;
                BigInteger[] bigIntegerArr6 = new BigInteger[2];
                BigInteger bigInteger11 = new BigInteger(Long.toString(jNextLong2));
                BigInteger bigInteger12 = new BigInteger("97781173");
                long j14 = jNextLong2;
                long jM17596b = c8482l.m17596b(j13, j14, bigIntegerArr6, 256);
                BigInteger bigInteger13 = bigIntegerArr6[0];
                long jM17596b2 = c8482l.m17596b(jM17596b, j14, bigIntegerArr6, 512);
                BigInteger bigInteger14 = bigIntegerArr6[0];
                BigInteger[] bigIntegerArr7 = new BigInteger[33];
                bigIntegerArr7[0] = new BigInteger(Long.toString(jM17596b2));
                loop8: while (true) {
                    int i24 = 0;
                    while (i24 < 32) {
                        int i25 = i24 + 1;
                        bigIntegerArr7[i25] = bigIntegerArr7[i24].multiply(bigInteger12).add(bigInteger11).mod(bigInteger.pow(32));
                        i24 = i25;
                    }
                    BigInteger bigInteger15 = new BigInteger(str);
                    for (int i26 = 0; i26 < 32; i26++) {
                        bigInteger15 = bigInteger15.add(bigIntegerArr7[i26].multiply(bigInteger.pow(i26 * 32)));
                    }
                    bigIntegerArr7[0] = bigIntegerArr7[32];
                    BigInteger bigIntegerAdd4 = bigInteger.pow(1023).divide(bigInteger13.multiply(bigInteger14)).add(bigInteger.pow(1023).multiply(bigInteger15).divide(bigInteger13.multiply(bigInteger14).multiply(bigInteger.pow(SpenSettingSelectionInfo.FIND_TYPE_FORMULA))));
                    if (bigIntegerAdd4.mod(bigInteger).compareTo(bigInteger2) == 0) {
                        bigIntegerAdd4 = bigIntegerAdd4.add(bigInteger2);
                    }
                    int i27 = 0;
                    while (true) {
                        String str4 = str;
                        long j15 = i27;
                        bigIntegerAdd = bigInteger13.multiply(bigInteger14).multiply(bigIntegerAdd4.add(BigInteger.valueOf(j15))).add(bigInteger2);
                        int i28 = i27;
                        if (bigIntegerAdd.compareTo(bigInteger.pow(SpenSettingSelectionInfo.FIND_TYPE_FORMULA)) != 1) {
                            if (bigInteger.modPow(bigInteger13.multiply(bigInteger14).multiply(bigIntegerAdd4.add(BigInteger.valueOf(j15))), bigIntegerAdd).compareTo(bigInteger2) == 0 && bigInteger.modPow(bigInteger13.multiply(bigIntegerAdd4.add(BigInteger.valueOf(j15))), bigIntegerAdd).compareTo(bigInteger2) != 0) {
                                break loop8;
                            }
                            i27 = i28 + 2;
                            str = str4;
                        } else {
                            str = str4;
                        }
                    }
                }
                bigIntegerArr2[0] = bigIntegerAdd;
                bigIntegerArr2[1] = bigInteger13;
                bigIntegerArr = bigIntegerArr2;
            }
            BigInteger bigInteger16 = bigIntegerArr[0];
            BigInteger bigInteger17 = bigIntegerArr[1];
            c1370n0 = new C1370n0(bigInteger16, bigInteger17, c8482l.m17597c(bigInteger16, bigInteger17), 0);
        }
        try {
            AlgorithmParameters algorithmParameters = AlgorithmParameters.getInstance("GOST3410", (Provider) this.f33302a.f21320b);
            algorithmParameters.init(new C5292i(new C5294k(c1370n0.f5574a, c1370n0.f5575b, c1370n0.f5576c)));
            return algorithmParameters;
        } catch (Exception e2) {
            throw new RuntimeException(e2.getMessage());
        }
    }

    @Override // java.security.AlgorithmParameterGeneratorSpi
    public final void engineInit(int i11, SecureRandom secureRandom) {
        this.f33155c = i11;
        this.f33154b = secureRandom;
    }

    @Override // java.security.AlgorithmParameterGeneratorSpi
    public final void engineInit(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
        throw new InvalidAlgorithmParameterException("No supported AlgorithmParameterSpec for GOST3410 parameter generation.");
    }
}
