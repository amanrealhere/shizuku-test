package l20;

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

/* JADX INFO: renamed from: l20.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C6546a extends AbstractC6001d {

    /* JADX INFO: renamed from: j */
    public static final BigInteger f28670j = C6548c.f28675s;

    /* JADX INFO: renamed from: k */
    public static final AbstractC5996a0[] f28671k = {new C6548c(InterfaceC5995a.f26860y0)};

    /* JADX INFO: renamed from: i */
    public final C6012o f28672i;

    public C6546a() {
        super(f28670j);
        AbstractC5996a0 abstractC5996a0 = null;
        this.f28672i = new C6012o(this, abstractC5996a0, abstractC5996a0, 2);
        this.f26891b = new C6548c(new BigInteger(1, AbstractC1559c.m3438c("FFFFFFFEFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF00000000FFFFFFFFFFFFFFFC")));
        this.f26892c = new C6548c(new BigInteger(1, AbstractC1559c.m3438c("28E9FA9E9D9F5E344D5A9E4BCF6509A7F39789F515AB8F92DDBCBD414D940E93")));
        this.f26893d = new BigInteger(1, AbstractC1559c.m3438c("FFFFFFFEFFFFFFFFFFFFFFFFFFFFFFFF7203DF6B21C6052B53BBF40939D54123"));
        this.f26894e = BigInteger.valueOf(1L);
        this.f26895f = 2;
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: a */
    public final AbstractC6005h mo13755a() {
        return new C6546a();
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: b */
    public final AbstractC5996a0 mo13756b(AbstractC6013p[] abstractC6013pArr, int i11) {
        int[] iArr = new int[i11 * 16];
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            AbstractC6013p abstractC6013p = abstractC6013pArr[i13];
            AbstractC11889t7.m21267e(i12, ((C6548c) abstractC6013p.f26912b).f28676f, iArr);
            AbstractC11889t7.m21267e(i12 + 8, ((C6548c) abstractC6013p.f26913c).f28676f, iArr);
            i12 += 16;
        }
        return new C6313a(this, i11, iArr, 1);
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: e */
    public final AbstractC6013p mo13758e(AbstractC5996a0 abstractC5996a0, AbstractC5996a0 abstractC5996a1) {
        return new C6012o(this, abstractC5996a0, abstractC5996a1, 2);
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: f */
    public final AbstractC6013p mo13759f(AbstractC5996a0 abstractC5996a0, AbstractC5996a0 abstractC5996a1, AbstractC5996a0[] abstractC5996a0Arr) {
        return new C6012o(this, abstractC5996a0, abstractC5996a1, abstractC5996a0Arr, 2);
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: j */
    public final AbstractC5996a0 mo13760j(BigInteger bigInteger) {
        return new C6548c(bigInteger);
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: l */
    public final int mo13761l() {
        return f28670j.bitLength();
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: m */
    public final AbstractC6013p mo13762m() {
        return this.f28672i;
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
            } while (AbstractC11949y7.m21357v(8, iArr, AbstractC6547b.f28673a) == 0);
        } while (AbstractC11949y7.m21346k(8, iArr) != 0);
        return new C6548c(iArr);
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: s */
    public final boolean mo13763s(int i11) {
        return i11 == 2;
    }

    @Override // j20.AbstractC6001d
    /* JADX INFO: renamed from: u */
    public final BigInteger mo13753u() {
        return f28670j;
    }
}
