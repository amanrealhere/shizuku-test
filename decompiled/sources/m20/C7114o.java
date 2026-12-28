package m20;

import b50.AbstractC1064d;
import c50.AbstractC1559c;
import j20.AbstractC5996a0;
import j20.AbstractC6001d;
import j20.AbstractC6005h;
import j20.AbstractC6013p;
import j20.C6012o;
import j20.InterfaceC5995a;
import java.math.BigInteger;
import java.security.SecureRandom;
import k20.C6313a;
import p545x9.AbstractC11877s7;
import p545x9.AbstractC11949y7;

/* JADX INFO: renamed from: m20.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C7114o extends AbstractC6001d {

    /* JADX INFO: renamed from: j */
    public static final BigInteger f30345j = C7116p.f30349s;

    /* JADX INFO: renamed from: k */
    public static final AbstractC5996a0[] f30346k = {new C7116p(InterfaceC5995a.f26860y0)};

    /* JADX INFO: renamed from: i */
    public final C6012o f30347i;

    public C7114o() {
        super(f30345j);
        AbstractC5996a0 abstractC5996a0 = null;
        this.f30347i = new C6012o(this, abstractC5996a0, abstractC5996a0, 10);
        this.f26891b = new C7116p(new BigInteger(1, AbstractC1559c.m3438c("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFFFFFFFFFE")));
        this.f26892c = new C7116p(new BigInteger(1, AbstractC1559c.m3438c("B4050A850C04B3ABF54132565044B0B7D7BFD8BA270B39432355FFB4")));
        this.f26893d = new BigInteger(1, AbstractC1559c.m3438c("FFFFFFFFFFFFFFFFFFFFFFFFFFFF16A2E0B8F03E13DD29455C5C2A3D"));
        this.f26894e = BigInteger.valueOf(1L);
        this.f26895f = 2;
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: a */
    public final AbstractC6005h mo13755a() {
        return new C7114o();
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: b */
    public final AbstractC5996a0 mo13756b(AbstractC6013p[] abstractC6013pArr, int i11) {
        int[] iArr = new int[i11 * 14];
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            AbstractC6013p abstractC6013p = abstractC6013pArr[i13];
            AbstractC11877s7.m21233e(i12, ((C7116p) abstractC6013p.f26912b).f30350f, iArr);
            AbstractC11877s7.m21233e(i12 + 7, ((C7116p) abstractC6013p.f26913c).f30350f, iArr);
            i12 += 14;
        }
        return new C6313a(this, i11, iArr, 9);
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: e */
    public final AbstractC6013p mo13758e(AbstractC5996a0 abstractC5996a0, AbstractC5996a0 abstractC5996a1) {
        return new C6012o(this, abstractC5996a0, abstractC5996a1, f30346k, 10);
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: f */
    public final AbstractC6013p mo13759f(AbstractC5996a0 abstractC5996a0, AbstractC5996a0 abstractC5996a1, AbstractC5996a0[] abstractC5996a0Arr) {
        return new C6012o(this, abstractC5996a0, abstractC5996a1, abstractC5996a0Arr, 10);
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: j */
    public final AbstractC5996a0 mo13760j(BigInteger bigInteger) {
        return new C7116p(bigInteger);
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: k */
    public final int mo13767k() {
        return 28;
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: l */
    public final int mo13761l() {
        return 224;
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: m */
    public final AbstractC6013p mo13762m() {
        return this.f30347i;
    }

    @Override // j20.AbstractC6001d, j20.AbstractC6005h
    /* JADX INFO: renamed from: r */
    public final AbstractC5996a0 mo13750r(SecureRandom secureRandom) {
        int[] iArr = new int[7];
        do {
            byte[] bArr = new byte[28];
            do {
                secureRandom.nextBytes(bArr);
                AbstractC1064d.m2623K(bArr, 0, iArr, 0, 7);
            } while (AbstractC11949y7.m21357v(7, iArr, AbstractC7088b.f30284s) == 0);
        } while (AbstractC11949y7.m21346k(7, iArr) != 0);
        return new C7116p(iArr);
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: s */
    public final boolean mo13763s(int i11) {
        return i11 == 2;
    }

    @Override // j20.AbstractC6001d
    /* JADX INFO: renamed from: u */
    public final BigInteger mo13753u() {
        return f30345j;
    }
}
