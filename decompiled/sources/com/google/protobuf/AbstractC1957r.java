package com.google.protobuf;

import androidx.datastore.preferences.protobuf.C0371k;

/* JADX INFO: renamed from: com.google.protobuf.r */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1957r {

    /* JADX INFO: renamed from: a */
    public int f8021a;

    /* JADX INFO: renamed from: b */
    public int f8022b = 100;

    /* JADX INFO: renamed from: c */
    public C0371k f8023c;

    /* JADX INFO: renamed from: c */
    public static int m4542c(int i11) {
        return (-(i11 & 1)) ^ (i11 >>> 1);
    }

    /* JADX INFO: renamed from: d */
    public static long m4543d(long j11) {
        return (-(j11 & 1)) ^ (j11 >>> 1);
    }

    /* JADX INFO: renamed from: h */
    public static C1921o m4544h(byte[] bArr, int i11, int i12, boolean z9) {
        C1921o c1921o = new C1921o(bArr, i11, i12, z9);
        try {
            c1921o.mo4373j(i12);
            return c1921o;
        } catch (C1760a7 e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    /* JADX INFO: renamed from: A */
    public abstract long mo4355A();

    /* JADX INFO: renamed from: B */
    public abstract String mo4356B();

    /* JADX INFO: renamed from: C */
    public abstract String mo4357C();

    /* JADX INFO: renamed from: D */
    public abstract int mo4358D();

    /* JADX INFO: renamed from: E */
    public abstract int mo4359E();

    /* JADX INFO: renamed from: F */
    public abstract long mo4360F();

    /* JADX INFO: renamed from: G */
    public abstract boolean mo4361G(int i11);

    /* JADX INFO: renamed from: H */
    public final void m4545H() {
        boolean zMo4361G;
        do {
            int iMo4358D = mo4358D();
            if (iMo4358D == 0) {
                return;
            }
            m4546b();
            this.f8021a++;
            zMo4361G = mo4361G(iMo4358D);
            this.f8021a--;
        } while (zMo4361G);
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo4368a(int i11);

    /* JADX INFO: renamed from: b */
    public final void m4546b() {
        if (this.f8021a >= this.f8022b) {
            throw new C1760a7("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
    }

    /* JADX INFO: renamed from: e */
    public abstract int mo4369e();

    /* JADX INFO: renamed from: f */
    public abstract int mo4370f();

    /* JADX INFO: renamed from: g */
    public abstract boolean mo4371g();

    /* JADX INFO: renamed from: i */
    public abstract void mo4372i(int i11);

    /* JADX INFO: renamed from: j */
    public abstract int mo4373j(int i11);

    /* JADX INFO: renamed from: k */
    public abstract boolean mo4374k();

    /* JADX INFO: renamed from: l */
    public abstract C1897m mo4375l();

    /* JADX INFO: renamed from: m */
    public abstract double mo4376m();

    /* JADX INFO: renamed from: n */
    public abstract int mo4377n();

    /* JADX INFO: renamed from: o */
    public abstract int mo4378o();

    /* JADX INFO: renamed from: p */
    public abstract long mo4379p();

    /* JADX INFO: renamed from: q */
    public abstract float mo4380q();

    /* JADX INFO: renamed from: r */
    public abstract void mo4381r(int i11, InterfaceC1858i8 interfaceC1858i8, C1795d5 c1795d5);

    /* JADX INFO: renamed from: s */
    public abstract int mo4382s();

    /* JADX INFO: renamed from: t */
    public abstract long mo4383t();

    /* JADX INFO: renamed from: u */
    public abstract InterfaceC1870j8 mo4384u(InterfaceC2026w8 interfaceC2026w8, C1795d5 c1795d5);

    /* JADX INFO: renamed from: v */
    public abstract void mo4385v(InterfaceC1858i8 interfaceC1858i8, C1795d5 c1795d5);

    /* JADX INFO: renamed from: w */
    public abstract int mo4386w();

    /* JADX INFO: renamed from: x */
    public abstract int mo4387x();

    /* JADX INFO: renamed from: y */
    public abstract long mo4388y();

    /* JADX INFO: renamed from: z */
    public abstract int mo4389z();
}
