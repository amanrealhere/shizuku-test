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
import p545x9.AbstractC11889t7;
import p545x9.AbstractC11949y7;

/* JADX INFO: renamed from: m20.s */
/* JADX INFO: loaded from: classes2.dex */
public final class C7122s extends AbstractC6001d {

    /* JADX INFO: renamed from: j */
    public static final BigInteger f30361j = C7124t.f30366s;

    /* JADX INFO: renamed from: k */
    public static final AbstractC5996a0[] f30362k = {new C7124t(InterfaceC5995a.f26860y0)};

    /* JADX INFO: renamed from: i */
    public final C6012o f30363i;

    public C7122s() {
        super(f30361j);
        AbstractC5996a0 abstractC5996a0 = null;
        this.f30363i = new C6012o(this, abstractC5996a0, abstractC5996a0, 12);
        this.f26891b = new C7124t(new BigInteger(1, AbstractC1559c.m3438c("FFFFFFFF00000001000000000000000000000000FFFFFFFFFFFFFFFFFFFFFFFC")));
        this.f26892c = new C7124t(new BigInteger(1, AbstractC1559c.m3438c("5AC635D8AA3A93E7B3EBBD55769886BC651D06B0CC53B0F63BCE3C3E27D2604B")));
        this.f26893d = new BigInteger(1, AbstractC1559c.m3438c("FFFFFFFF00000000FFFFFFFFFFFFFFFFBCE6FAADA7179E84F3B9CAC2FC632551"));
        this.f26894e = BigInteger.valueOf(1L);
        this.f26895f = 2;
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: a */
    public final AbstractC6005h mo13755a() {
        return new C7122s();
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: b */
    public final AbstractC5996a0 mo13756b(AbstractC6013p[] abstractC6013pArr, int i11) {
        int[] iArr = new int[i11 * 16];
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            AbstractC6013p abstractC6013p = abstractC6013pArr[i13];
            AbstractC11889t7.m21267e(i12, ((C7124t) abstractC6013p.f26912b).f30367f, iArr);
            AbstractC11889t7.m21267e(i12 + 8, ((C7124t) abstractC6013p.f26913c).f30367f, iArr);
            i12 += 16;
        }
        return new C6313a(this, i11, iArr, 11);
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: e */
    public final AbstractC6013p mo13758e(AbstractC5996a0 abstractC5996a0, AbstractC5996a0 abstractC5996a1) {
        return new C6012o(this, abstractC5996a0, abstractC5996a1, f30362k, 12);
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: f */
    public final AbstractC6013p mo13759f(AbstractC5996a0 abstractC5996a0, AbstractC5996a0 abstractC5996a1, AbstractC5996a0[] abstractC5996a0Arr) {
        return new C6012o(this, abstractC5996a0, abstractC5996a1, abstractC5996a0Arr, 12);
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: j */
    public final AbstractC5996a0 mo13760j(BigInteger bigInteger) {
        return new C7124t(bigInteger);
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: k */
    public final int mo13767k() {
        return 32;
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: l */
    public final int mo13761l() {
        return 256;
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: m */
    public final AbstractC6013p mo13762m() {
        return this.f30363i;
    }

    @Override // j20.AbstractC6001d, j20.AbstractC6005h
    /* JADX INFO: renamed from: r */
    public final AbstractC5996a0 mo13750r(SecureRandom secureRandom) {
        int[] iArr = new int[8];
        do {
            byte[] bArr = new byte[32];
            do {
                secureRandom.nextBytes(bArr);
                AbstractC1064d.m2623K(bArr, 0, iArr, 0, 8);
            } while (AbstractC11949y7.m21357v(8, iArr, AbstractC7088b.f30290y) == 0);
        } while (AbstractC11949y7.m21346k(8, iArr) != 0);
        return new C7124t(iArr);
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: s */
    public final boolean mo13763s(int i11) {
        return i11 == 2;
    }

    @Override // j20.AbstractC6001d
    /* JADX INFO: renamed from: u */
    public final BigInteger mo13753u() {
        return f30361j;
    }
}
