package j20;

import com.samsung.android.ocr.AbstractC2834b;
import java.math.BigInteger;

/* JADX INFO: renamed from: j20.w */
/* JADX INFO: loaded from: classes2.dex */
public final class C6020w {

    /* JADX INFO: renamed from: a */
    public final BigInteger f26924a;

    /* JADX INFO: renamed from: b */
    public final int f26925b;

    public C6020w(int i11, BigInteger bigInteger) {
        if (i11 < 0) {
            throw new IllegalArgumentException("scale may not be negative");
        }
        this.f26924a = bigInteger;
        this.f26925b = i11;
    }

    /* JADX INFO: renamed from: a */
    public final C6020w m13834a(C6020w c6020w) {
        int i11 = c6020w.f26925b;
        int i12 = this.f26925b;
        if (i12 == i11) {
            return new C6020w(i12, this.f26924a.add(c6020w.f26924a));
        }
        throw new IllegalArgumentException("Only SimpleBigDecimal of same scale allowed in arithmetic operations");
    }

    /* JADX INFO: renamed from: b */
    public final int m13835b(BigInteger bigInteger) {
        return this.f26924a.compareTo(bigInteger.shiftLeft(this.f26925b));
    }

    /* JADX INFO: renamed from: c */
    public final BigInteger m13836c() {
        BigInteger bigInteger = InterfaceC5995a.f26860y0;
        C6020w c6020w = new C6020w(1, bigInteger);
        int i11 = this.f26925b;
        if (i11 < 0) {
            throw new IllegalArgumentException("scale may not be negative");
        }
        if (i11 != 1) {
            c6020w = new C6020w(i11, bigInteger.shiftLeft(i11 - 1));
        }
        C6020w c6020wM13834a = m13834a(c6020w);
        return c6020wM13834a.f26924a.shiftRight(c6020wM13834a.f26925b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6020w)) {
            return false;
        }
        C6020w c6020w = (C6020w) obj;
        return this.f26924a.equals(c6020w.f26924a) && this.f26925b == c6020w.f26925b;
    }

    public final int hashCode() {
        return this.f26925b ^ this.f26924a.hashCode();
    }

    public final String toString() {
        BigInteger bigInteger = this.f26924a;
        int i11 = this.f26925b;
        if (i11 == 0) {
            return bigInteger.toString();
        }
        BigInteger bigIntegerShiftRight = bigInteger.shiftRight(i11);
        BigInteger bigIntegerSubtract = bigInteger.subtract(bigIntegerShiftRight.shiftLeft(i11));
        if (bigInteger.signum() == -1) {
            bigIntegerSubtract = InterfaceC5995a.f26860y0.shiftLeft(i11).subtract(bigIntegerSubtract);
        }
        if (bigIntegerShiftRight.signum() == -1 && !bigIntegerSubtract.equals(InterfaceC5995a.f26859x0)) {
            bigIntegerShiftRight = bigIntegerShiftRight.add(InterfaceC5995a.f26860y0);
        }
        String string = bigIntegerShiftRight.toString();
        char[] cArr = new char[i11];
        String string2 = bigIntegerSubtract.toString(2);
        int length = string2.length();
        int i12 = i11 - length;
        for (int i13 = 0; i13 < i12; i13++) {
            cArr[i13] = '0';
        }
        for (int i14 = 0; i14 < length; i14++) {
            cArr[i12 + i14] = string2.charAt(i14);
        }
        return AbstractC2834b.m8493j(string, ".", new String(cArr));
    }
}
