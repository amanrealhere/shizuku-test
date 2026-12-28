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

/* JADX INFO: renamed from: m20.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C7098g extends AbstractC6001d {

    /* JADX INFO: renamed from: j */
    public static final BigInteger f30310j = C7100h.f30315s;

    /* JADX INFO: renamed from: k */
    public static final AbstractC5996a0[] f30311k = {new C7100h(InterfaceC5995a.f26860y0)};

    /* JADX INFO: renamed from: i */
    public final C6012o f30312i;

    public C7098g() {
        super(f30310j);
        AbstractC5996a0 abstractC5996a0 = null;
        this.f30312i = new C6012o(this, abstractC5996a0, abstractC5996a0, 6);
        this.f26891b = new C7100h(new BigInteger(1, AbstractC1559c.m3438c("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFAC70")));
        this.f26892c = new C7100h(new BigInteger(1, AbstractC1559c.m3438c("B4E134D3FB59EB8BAB57274904664D5AF50388BA")));
        this.f26893d = new BigInteger(1, AbstractC1559c.m3438c("0100000000000000000000351EE786A818F3A1A16B"));
        this.f26894e = BigInteger.valueOf(1L);
        this.f26895f = 2;
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: a */
    public final AbstractC6005h mo13755a() {
        return new C7098g();
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: b */
    public final AbstractC5996a0 mo13756b(AbstractC6013p[] abstractC6013pArr, int i11) {
        int[] iArr = new int[i11 * 10];
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            AbstractC6013p abstractC6013p = abstractC6013pArr[i13];
            AbstractC11853q7.m21172c(i12, ((C7100h) abstractC6013p.f26912b).f30316f, iArr);
            AbstractC11853q7.m21172c(i12 + 5, ((C7100h) abstractC6013p.f26913c).f30316f, iArr);
            i12 += 10;
        }
        return new C6313a(this, i11, iArr, 5);
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: e */
    public final AbstractC6013p mo13758e(AbstractC5996a0 abstractC5996a0, AbstractC5996a0 abstractC5996a1) {
        return new C6012o(this, abstractC5996a0, abstractC5996a1, f30311k, 6);
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: f */
    public final AbstractC6013p mo13759f(AbstractC5996a0 abstractC5996a0, AbstractC5996a0 abstractC5996a1, AbstractC5996a0[] abstractC5996a0Arr) {
        return new C6012o(this, abstractC5996a0, abstractC5996a1, abstractC5996a0Arr, 6);
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: j */
    public final AbstractC5996a0 mo13760j(BigInteger bigInteger) {
        return new C7100h(bigInteger);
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
        return this.f30312i;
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
            } while (AbstractC11949y7.m21357v(5, iArr, AbstractC7088b.f30272g) == 0);
        } while (AbstractC11949y7.m21346k(5, iArr) != 0);
        return new C7100h(iArr);
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: s */
    public final boolean mo13763s(int i11) {
        return i11 == 2;
    }

    @Override // j20.AbstractC6001d
    /* JADX INFO: renamed from: u */
    public final BigInteger mo13753u() {
        return f30310j;
    }
}
