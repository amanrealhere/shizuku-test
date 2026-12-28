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
import p545x9.AbstractC11949y7;

/* JADX INFO: renamed from: m20.u */
/* JADX INFO: loaded from: classes2.dex */
public final class C7126u extends AbstractC6001d {

    /* JADX INFO: renamed from: j */
    public static final BigInteger f30369j = C7128v.f30374s;

    /* JADX INFO: renamed from: k */
    public static final AbstractC5996a0[] f30370k = {new C7128v(InterfaceC5995a.f26860y0)};

    /* JADX INFO: renamed from: i */
    public final C6012o f30371i;

    public C7126u() {
        super(f30369j);
        AbstractC5996a0 abstractC5996a0 = null;
        this.f30371i = new C6012o(this, abstractC5996a0, abstractC5996a0, 13);
        this.f26891b = new C7128v(new BigInteger(1, AbstractC1559c.m3438c("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFF0000000000000000FFFFFFFC")));
        this.f26892c = new C7128v(new BigInteger(1, AbstractC1559c.m3438c("B3312FA7E23EE7E4988E056BE3F82D19181D9C6EFE8141120314088F5013875AC656398D8A2ED19D2A85C8EDD3EC2AEF")));
        this.f26893d = new BigInteger(1, AbstractC1559c.m3438c("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFC7634D81F4372DDF581A0DB248B0A77AECEC196ACCC52973"));
        this.f26894e = BigInteger.valueOf(1L);
        this.f26895f = 2;
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: a */
    public final AbstractC6005h mo13755a() {
        return new C7126u();
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: b */
    public final AbstractC5996a0 mo13756b(AbstractC6013p[] abstractC6013pArr, int i11) {
        int[] iArr = new int[i11 * 24];
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            AbstractC6013p abstractC6013p = abstractC6013pArr[i13];
            System.arraycopy(((C7128v) abstractC6013p.f26912b).f30375f, 0, iArr, i12, 12);
            System.arraycopy(((C7128v) abstractC6013p.f26913c).f30375f, 0, iArr, i12 + 12, 12);
            i12 += 24;
        }
        return new C6313a(this, i11, iArr, 12);
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: e */
    public final AbstractC6013p mo13758e(AbstractC5996a0 abstractC5996a0, AbstractC5996a0 abstractC5996a1) {
        return new C6012o(this, abstractC5996a0, abstractC5996a1, f30370k, 13);
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: f */
    public final AbstractC6013p mo13759f(AbstractC5996a0 abstractC5996a0, AbstractC5996a0 abstractC5996a1, AbstractC5996a0[] abstractC5996a0Arr) {
        return new C6012o(this, abstractC5996a0, abstractC5996a1, abstractC5996a0Arr, 13);
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: j */
    public final AbstractC5996a0 mo13760j(BigInteger bigInteger) {
        return new C7128v(bigInteger);
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: k */
    public final int mo13767k() {
        return 48;
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: l */
    public final int mo13761l() {
        return 384;
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: m */
    public final AbstractC6013p mo13762m() {
        return this.f30371i;
    }

    @Override // j20.AbstractC6001d, j20.AbstractC6005h
    /* JADX INFO: renamed from: r */
    public final AbstractC5996a0 mo13750r(SecureRandom secureRandom) {
        int[] iArr = new int[12];
        do {
            byte[] bArr = new byte[48];
            do {
                secureRandom.nextBytes(bArr);
                AbstractC1064d.m2623K(bArr, 0, iArr, 0, 12);
            } while (AbstractC11949y7.m21357v(12, iArr, AbstractC7088b.f30258A) == 0);
        } while (AbstractC11949y7.m21346k(12, iArr) != 0);
        return new C7128v(iArr);
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: s */
    public final boolean mo13763s(int i11) {
        return i11 == 2;
    }

    @Override // j20.AbstractC6001d
    /* JADX INFO: renamed from: u */
    public final BigInteger mo13753u() {
        return f30369j;
    }
}
