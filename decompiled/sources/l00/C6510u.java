package l00;

import b50.AbstractC1064d;
import b50.AbstractC1071k;
import h00.AbstractC5254o;
import h00.EnumC5244j;
import h00.InterfaceC5257p0;
import h00.InterfaceC5263v;

/* JADX INFO: renamed from: l00.u */
/* JADX INFO: loaded from: classes2.dex */
public final class C6510u implements InterfaceC5257p0, InterfaceC5263v {

    /* JADX INFO: renamed from: X */
    public static final byte[] f28536X = AbstractC1071k.m2676d("ParallelHash");

    /* JADX INFO: renamed from: H */
    public boolean f28537H;

    /* JADX INFO: renamed from: L */
    public int f28538L;

    /* JADX INFO: renamed from: M */
    public int f28539M;

    /* JADX INFO: renamed from: Q */
    public final EnumC5244j f28540Q;

    /* JADX INFO: renamed from: a */
    public final C6480d f28541a;

    /* JADX INFO: renamed from: b */
    public final C6480d f28542b;

    /* JADX INFO: renamed from: c */
    public final int f28543c;

    /* JADX INFO: renamed from: d */
    public final int f28544d;

    /* JADX INFO: renamed from: e */
    public final int f28545e;

    /* JADX INFO: renamed from: f */
    public final byte[] f28546f;

    /* JADX INFO: renamed from: s */
    public final byte[] f28547s;

    public C6510u(int i11, int i12) {
        EnumC5244j enumC5244j = EnumC5244j.ANY;
        this.f28541a = new C6480d(i11, f28536X, null);
        this.f28542b = new C6480d(i11, new byte[0], new byte[0]);
        this.f28543c = i11;
        this.f28545e = 128;
        this.f28544d = (i12 + 7) / 8;
        this.f28546f = new byte[128];
        this.f28547s = new byte[(i11 * 2) / 8];
        this.f28540Q = enumC5244j;
        AbstractC6503o0.m14460a(this);
        AbstractC5254o.m12721a();
        reset();
    }

    /* JADX INFO: renamed from: a */
    public final void m14477a(int i11) {
        int i12 = this.f28539M;
        C6480d c6480d = this.f28541a;
        if (i12 != 0) {
            C6480d c6480d2 = this.f28542b;
            c6480d2.m14448k(0, i12, this.f28546f);
            byte[] bArr = this.f28547s;
            c6480d2.mo12729h(0, bArr.length, bArr);
            c6480d.m14448k(0, bArr.length, bArr);
            this.f28538L++;
            this.f28539M = 0;
        }
        byte[] bArrM14462c = AbstractC6503o0.m14462c(this.f28538L);
        byte[] bArrM14462c2 = AbstractC6503o0.m14462c(i11 * 8);
        c6480d.m14448k(0, bArrM14462c.length, bArrM14462c);
        c6480d.m14448k(0, bArrM14462c2.length, bArrM14462c2);
        this.f28537H = false;
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: b */
    public final String mo11224b() {
        return "ParallelHash" + this.f28541a.mo11224b().substring(6);
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: c */
    public final int mo11225c(int i11, byte[] bArr) {
        boolean z9 = this.f28537H;
        int i12 = this.f28544d;
        if (z9) {
            m14477a(i12);
        }
        int iMo12729h = this.f28541a.mo12729h(i11, i12, bArr);
        reset();
        return iMo12729h;
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: d */
    public final void mo11226d(byte b9) {
        int i11 = this.f28539M;
        int i12 = i11 + 1;
        this.f28539M = i12;
        byte[] bArr = this.f28546f;
        bArr[i11] = b9;
        if (i12 == bArr.length) {
            C6480d c6480d = this.f28542b;
            c6480d.m14448k(0, i12, bArr);
            byte[] bArr2 = this.f28547s;
            c6480d.mo12729h(0, bArr2.length, bArr2);
            this.f28541a.m14448k(0, bArr2.length, bArr2);
            this.f28538L++;
            this.f28539M = 0;
        }
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: e */
    public final void mo11227e(int i11, int i12, byte[] bArr) {
        int i13;
        byte[] bArr2;
        int i14;
        int iMax = Math.max(0, i12);
        int i15 = this.f28539M;
        C6480d c6480d = this.f28541a;
        byte[] bArr3 = this.f28547s;
        C6480d c6480d2 = this.f28542b;
        if (i15 != 0) {
            i13 = 0;
            while (true) {
                bArr2 = this.f28546f;
                if (i13 >= iMax || (i14 = this.f28539M) == bArr2.length) {
                    break;
                }
                this.f28539M = i14 + 1;
                bArr2[i14] = bArr[i13 + i11];
                i13++;
            }
            int i16 = this.f28539M;
            if (i16 == bArr2.length) {
                c6480d2.m14448k(0, i16, bArr2);
                c6480d2.mo12729h(0, bArr3.length, bArr3);
                c6480d.m14448k(0, bArr3.length, bArr3);
                this.f28538L++;
                this.f28539M = 0;
            }
        } else {
            i13 = 0;
        }
        if (i13 < iMax) {
            while (true) {
                int i17 = iMax - i13;
                int i18 = this.f28545e;
                if (i17 < i18) {
                    break;
                }
                c6480d2.m14448k(i11 + i13, i18, bArr);
                c6480d2.mo12729h(0, bArr3.length, bArr3);
                c6480d.m14448k(0, bArr3.length, bArr3);
                this.f28538L++;
                i13 += i18;
            }
        }
        while (i13 < iMax) {
            mo11226d(bArr[i13 + i11]);
            i13++;
        }
    }

    @Override // h00.InterfaceC5264w
    /* JADX INFO: renamed from: g */
    public final int mo12732g() {
        return this.f28541a.mo12732g();
    }

    @Override // h00.InterfaceC5257p0
    /* JADX INFO: renamed from: h */
    public final int mo12729h(int i11, int i12, byte[] bArr) {
        if (this.f28537H) {
            m14477a(this.f28544d);
        }
        int iMo12729h = this.f28541a.mo12729h(0, i12, bArr);
        reset();
        return iMo12729h;
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: i */
    public final int mo11228i() {
        return this.f28544d;
    }

    @Override // h00.InterfaceC5263v
    public final void reset() {
        C6480d c6480d = this.f28541a;
        c6480d.reset();
        AbstractC1064d.m2646g(this.f28546f);
        byte[] bArrM14461b = AbstractC6503o0.m14461b(this.f28545e);
        c6480d.m14448k(0, bArrM14461b.length, bArrM14461b);
        this.f28538L = 0;
        this.f28539M = 0;
        this.f28537H = true;
    }

    public C6510u(C6510u c6510u) {
        this.f28541a = new C6480d(c6510u.f28541a);
        this.f28542b = new C6480d(c6510u.f28542b);
        this.f28543c = c6510u.f28543c;
        this.f28545e = c6510u.f28545e;
        this.f28544d = c6510u.f28544d;
        this.f28546f = AbstractC1064d.m2647h(c6510u.f28546f);
        this.f28547s = AbstractC1064d.m2647h(c6510u.f28547s);
        this.f28540Q = c6510u.f28540Q;
        this.f28537H = c6510u.f28537H;
        this.f28538L = c6510u.f28538L;
        this.f28539M = c6510u.f28539M;
        AbstractC6503o0.m14460a(this);
        AbstractC5254o.m12721a();
    }
}
