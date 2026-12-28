package p028b5;

import ac.AbstractC0220f;
import ac.C0231q;
import p084d5.AbstractC3927a;

/* JADX INFO: renamed from: b5.u0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1050u0 extends AbstractC1054w0 {

    /* JADX INFO: renamed from: e */
    public final AbstractC0220f f4706e;

    /* JADX INFO: renamed from: f */
    public final AbstractC0220f f4707f;

    /* JADX INFO: renamed from: g */
    public final int[] f4708g;

    /* JADX INFO: renamed from: h */
    public final int[] f4709h;

    public C1050u0(C0231q c0231q, C0231q c0231q2, int[] iArr) {
        AbstractC3927a.m11352c(c0231q.f703d == iArr.length);
        this.f4706e = c0231q;
        this.f4707f = c0231q2;
        this.f4708g = iArr;
        this.f4709h = new int[iArr.length];
        for (int i11 = 0; i11 < iArr.length; i11++) {
            this.f4709h[iArr[i11]] = i11;
        }
    }

    @Override // p028b5.AbstractC1054w0
    /* JADX INFO: renamed from: a */
    public final int mo2595a() {
        if (m2600h()) {
            return -1;
        }
        return this.f4708g[0];
    }

    @Override // p028b5.AbstractC1054w0
    /* JADX INFO: renamed from: b */
    public final int mo2596b() {
        if (m2600h()) {
            return -1;
        }
        return this.f4708g[this.f4706e.size() - 1];
    }

    @Override // p028b5.AbstractC1054w0
    /* JADX INFO: renamed from: c */
    public final int mo2597c(int i11) {
        if (i11 == mo2596b()) {
            return -1;
        }
        return this.f4708g[this.f4709h[i11] + 1];
    }

    @Override // p028b5.AbstractC1054w0
    /* JADX INFO: renamed from: d */
    public final C1048t0 mo2588d(int i11, C1048t0 c1048t0) {
        C1048t0 c1048t1 = (C1048t0) this.f4707f.get(i11);
        Object obj = c1048t1.f4684a;
        int i12 = c1048t1.f4685b;
        long j11 = c1048t1.f4686c;
        long j12 = c1048t1.f4687d;
        C1006b c1006b = c1048t1.f4689f;
        boolean z9 = c1048t1.f4688e;
        c1048t0.f4684a = obj;
        c1048t0.f4685b = i12;
        c1048t0.f4686c = j11;
        c1048t0.f4687d = j12;
        c1048t0.f4689f = c1006b;
        c1048t0.f4688e = z9;
        return c1048t0;
    }

    @Override // p028b5.AbstractC1054w0
    /* JADX INFO: renamed from: e */
    public final int mo2589e() {
        return this.f4707f.size();
    }

    @Override // p028b5.AbstractC1054w0
    /* JADX INFO: renamed from: f */
    public final C1052v0 mo2590f(int i11, C1052v0 c1052v0) {
        C1052v0 c1052v1 = (C1052v0) this.f4706e.get(i11);
        c1052v0.m2598a(c1052v1.f4731a, c1052v1.f4733c, c1052v1.f4734d, c1052v1.f4735e, c1052v1.f4736f, c1052v1.f4737g, c1052v1.f4738h, c1052v1.f4739i, c1052v1.f4741k, c1052v1.f4742l, c1052v1.f4743m, c1052v1.f4744n, c1052v1.f4745o);
        c1052v0.f4740j = c1052v1.f4740j;
        return c1052v0;
    }

    @Override // p028b5.AbstractC1054w0
    /* JADX INFO: renamed from: g */
    public final int mo2591g() {
        return this.f4706e.size();
    }
}
