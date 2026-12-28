package m20;

import b50.AbstractC1064d;
import c50.AbstractC1559c;
import com.samsung.android.ocr.MOCRLang;
import j20.AbstractC5996a0;
import j20.AbstractC6001d;
import j20.AbstractC6005h;
import j20.AbstractC6013p;
import j20.C6012o;
import j20.InterfaceC5995a;
import java.math.BigInteger;
import java.security.SecureRandom;
import k20.C6313a;
import p545x9.AbstractC11853q7;
import p545x9.AbstractC11949y7;

/* JADX INFO: renamed from: m20.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C7094e extends AbstractC6001d {

    /* JADX INFO: renamed from: j */
    public static final BigInteger f30302j = C7096f.f30306s;

    /* JADX INFO: renamed from: k */
    public static final AbstractC5996a0[] f30303k = {new C7096f(InterfaceC5995a.f26860y0)};

    /* JADX INFO: renamed from: i */
    public final C6012o f30304i;

    public C7094e() {
        super(f30302j);
        AbstractC5996a0 abstractC5996a0 = null;
        this.f30304i = new C6012o(this, abstractC5996a0, abstractC5996a0, 5);
        this.f26891b = new C7096f(new BigInteger(1, AbstractC1559c.m3438c("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF7FFFFFFC")));
        this.f26892c = new C7096f(new BigInteger(1, AbstractC1559c.m3438c("1C97BEFC54BD7A8B65ACF89F81D4D4ADC565FA45")));
        this.f26893d = new BigInteger(1, AbstractC1559c.m3438c("0100000000000000000001F4C8F927AED3CA752257"));
        this.f26894e = BigInteger.valueOf(1L);
        this.f26895f = 2;
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: a */
    public final AbstractC6005h mo13755a() {
        return new C7094e();
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: b */
    public final AbstractC5996a0 mo13756b(AbstractC6013p[] abstractC6013pArr, int i11) {
        int[] iArr = new int[i11 * 10];
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            AbstractC6013p abstractC6013p = abstractC6013pArr[i13];
            AbstractC11853q7.m21172c(i12, ((C7096f) abstractC6013p.f26912b).f30307f, iArr);
            AbstractC11853q7.m21172c(i12 + 5, ((C7096f) abstractC6013p.f26913c).f30307f, iArr);
            i12 += 10;
        }
        return new C6313a(this, i11, iArr, 4);
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: e */
    public final AbstractC6013p mo13758e(AbstractC5996a0 abstractC5996a0, AbstractC5996a0 abstractC5996a1) {
        return new C6012o(this, abstractC5996a0, abstractC5996a1, f30303k, 5);
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: f */
    public final AbstractC6013p mo13759f(AbstractC5996a0 abstractC5996a0, AbstractC5996a0 abstractC5996a1, AbstractC5996a0[] abstractC5996a0Arr) {
        return new C6012o(this, abstractC5996a0, abstractC5996a1, abstractC5996a0Arr, 5);
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: j */
    public final AbstractC5996a0 mo13760j(BigInteger bigInteger) {
        return new C7096f(bigInteger);
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: k */
    public final int mo13767k() {
        return 20;
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: l */
    public final int mo13761l() {
        return MOCRLang.GURMUKHI;
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: m */
    public final AbstractC6013p mo13762m() {
        return this.f30304i;
    }

    @Override // j20.AbstractC6001d, j20.AbstractC6005h
    /* JADX INFO: renamed from: r */
    public final AbstractC5996a0 mo13750r(SecureRandom secureRandom) {
        int[] iArr = new int[5];
        do {
            byte[] bArr = new byte[20];
            do {
                secureRandom.nextBytes(bArr);
                AbstractC1064d.m2623K(bArr, 0, iArr, 0, 5);
            } while (AbstractC11949y7.m21357v(5, iArr, AbstractC7088b.f30269d) == 0);
        } while (AbstractC11949y7.m21346k(5, iArr) != 0);
        return new C7096f(iArr);
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: s */
    public final boolean mo13763s(int i11) {
        return i11 == 2;
    }

    @Override // j20.AbstractC6001d
    /* JADX INFO: renamed from: u */
    public final BigInteger mo13753u() {
        return f30302j;
    }
}
