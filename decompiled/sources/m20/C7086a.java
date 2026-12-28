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
import p545x9.AbstractC11841p7;
import p545x9.AbstractC11949y7;

/* JADX INFO: renamed from: m20.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C7086a extends AbstractC6001d {

    /* JADX INFO: renamed from: j */
    public static final BigInteger f30253j = C7090c.f30293s;

    /* JADX INFO: renamed from: k */
    public static final AbstractC5996a0[] f30254k = {new C7090c(InterfaceC5995a.f26860y0)};

    /* JADX INFO: renamed from: i */
    public final C6012o f30255i;

    public C7086a() {
        super(f30253j);
        AbstractC5996a0 abstractC5996a0 = null;
        this.f30255i = new C6012o(this, abstractC5996a0, abstractC5996a0, 3);
        this.f26891b = new C7090c(new BigInteger(1, AbstractC1559c.m3438c("FFFFFFFDFFFFFFFFFFFFFFFFFFFFFFFC")));
        this.f26892c = new C7090c(new BigInteger(1, AbstractC1559c.m3438c("E87579C11079F43DD824993C2CEE5ED3")));
        this.f26893d = new BigInteger(1, AbstractC1559c.m3438c("FFFFFFFE0000000075A30D1B9038A115"));
        this.f26894e = BigInteger.valueOf(1L);
        this.f26895f = 2;
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: a */
    public final AbstractC6005h mo13755a() {
        return new C7086a();
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: b */
    public final AbstractC5996a0 mo13756b(AbstractC6013p[] abstractC6013pArr, int i11) {
        int[] iArr = new int[i11 * 8];
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            AbstractC6013p abstractC6013p = abstractC6013pArr[i13];
            AbstractC11841p7.m21153b(i12, ((C7090c) abstractC6013p.f26912b).f30294f, iArr);
            AbstractC11841p7.m21153b(i12 + 4, ((C7090c) abstractC6013p.f26913c).f30294f, iArr);
            i12 += 8;
        }
        return new C6313a(this, i11, iArr, 2);
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: e */
    public final AbstractC6013p mo13758e(AbstractC5996a0 abstractC5996a0, AbstractC5996a0 abstractC5996a1) {
        return new C6012o(this, abstractC5996a0, abstractC5996a1, f30254k, 3);
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: f */
    public final AbstractC6013p mo13759f(AbstractC5996a0 abstractC5996a0, AbstractC5996a0 abstractC5996a1, AbstractC5996a0[] abstractC5996a0Arr) {
        return new C6012o(this, abstractC5996a0, abstractC5996a1, abstractC5996a0Arr, 3);
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: j */
    public final AbstractC5996a0 mo13760j(BigInteger bigInteger) {
        return new C7090c(bigInteger);
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: k */
    public final int mo13767k() {
        return 16;
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: l */
    public final int mo13761l() {
        return 128;
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: m */
    public final AbstractC6013p mo13762m() {
        return this.f30255i;
    }

    @Override // j20.AbstractC6001d, j20.AbstractC6005h
    /* JADX INFO: renamed from: r */
    public final AbstractC5996a0 mo13750r(SecureRandom secureRandom) {
        int[] iArr = new int[4];
        do {
            byte[] bArr = new byte[16];
            do {
                secureRandom.nextBytes(bArr);
                AbstractC1064d.m2623K(bArr, 0, iArr, 0, 4);
            } while (AbstractC11949y7.m21357v(4, iArr, AbstractC7088b.f30266a) == 0);
        } while (AbstractC11949y7.m21346k(4, iArr) != 0);
        return new C7090c(iArr);
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: s */
    public final boolean mo13763s(int i11) {
        return i11 == 2;
    }

    @Override // j20.AbstractC6001d
    /* JADX INFO: renamed from: u */
    public final BigInteger mo13753u() {
        return f30253j;
    }
}
