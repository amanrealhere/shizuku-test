package p578y9;

import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6870s;
import lu.C6872u;

/* JADX INFO: renamed from: y9.od */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12560od {
    /* JADX INFO: renamed from: a */
    public static final C6870s m22082a(String str) {
        int i11;
        AbstractC12524md.m22040a(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i12 = 0;
        char cCharAt = str.charAt(0);
        if (AbstractC6405j.m14279g(cCharAt, 48) < 0) {
            i11 = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        } else {
            i11 = 0;
        }
        int iDivideUnsigned = 119304647;
        while (i11 < length) {
            int iDigit = Character.digit((int) str.charAt(i11), 10);
            if (iDigit < 0) {
                return null;
            }
            if (Integer.compareUnsigned(i12, iDivideUnsigned) > 0) {
                if (iDivideUnsigned != 119304647) {
                    return null;
                }
                iDivideUnsigned = Integer.divideUnsigned(-1, 10);
                if (Integer.compareUnsigned(i12, iDivideUnsigned) > 0) {
                    return null;
                }
            }
            int i13 = i12 * 10;
            int i14 = iDigit + i13;
            if (Integer.compareUnsigned(i14, i13) < 0) {
                return null;
            }
            i11++;
            i12 = i14;
        }
        return new C6870s(i12);
    }

    /* JADX INFO: renamed from: b */
    public static final C6872u m22083b(String str) {
        AbstractC6405j.m14278f(str, "<this>");
        AbstractC12524md.m22040a(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i11 = 0;
        char cCharAt = str.charAt(0);
        if (AbstractC6405j.m14279g(cCharAt, 48) < 0) {
            i11 = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        }
        long j11 = 10;
        long j12 = 0;
        long jDivideUnsigned = 512409557603043100L;
        while (i11 < length) {
            int iDigit = Character.digit((int) str.charAt(i11), 10);
            if (iDigit < 0) {
                return null;
            }
            if (Long.compareUnsigned(j12, jDivideUnsigned) > 0) {
                if (jDivideUnsigned != 512409557603043100L) {
                    return null;
                }
                jDivideUnsigned = Long.divideUnsigned(-1L, j11);
                if (Long.compareUnsigned(j12, jDivideUnsigned) > 0) {
                    return null;
                }
            }
            long j13 = j12 * j11;
            long j14 = (((long) iDigit) & SeslTokenColorPrimitives.basic_token_gray_white) + j13;
            if (Long.compareUnsigned(j14, j13) < 0) {
                return null;
            }
            i11++;
            j12 = j14;
        }
        return new C6872u(j12);
    }
}
