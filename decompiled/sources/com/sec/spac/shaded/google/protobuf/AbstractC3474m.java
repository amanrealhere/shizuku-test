package com.sec.spac.shaded.google.protobuf;

import androidx.datastore.preferences.protobuf.C0371k;

/* JADX INFO: renamed from: com.sec.spac.shaded.google.protobuf.m */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3474m {

    /* JADX INFO: renamed from: e */
    public static final EnumC3470l f19242e = EnumC3470l.CONTROL;

    /* JADX INFO: renamed from: a */
    public int f19243a;

    /* JADX INFO: renamed from: b */
    public int f19244b;

    /* JADX INFO: renamed from: c */
    public int f19245c = 100;

    /* JADX INFO: renamed from: d */
    public C0371k f19246d;

    /* JADX INFO: renamed from: b */
    public static int m10640b(int i11) {
        return (-(i11 & 1)) ^ (i11 >>> 1);
    }

    /* JADX INFO: renamed from: c */
    public static long m10641c(long j11) {
        return (-(j11 & 1)) ^ (j11 >>> 1);
    }

    /* JADX INFO: renamed from: f */
    public static C3462j m10642f(byte[] bArr, int i11, int i12, boolean z9) {
        int i13;
        C3462j c3462j;
        C3462j c3462j2;
        int iOrdinal = f19242e.ordinal();
        try {
            if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    c3462j2 = new C3462j(bArr, i11, i12, z9, 2);
                    i13 = i12;
                } else {
                    i13 = i12;
                    c3462j = new C3462j(bArr, i11, i13, z9, 1);
                }
                c3462j2.mo10604h(i13);
                return c3462j2;
            }
            i13 = i12;
            c3462j = new C3462j(bArr, i11, i13, z9, 0);
            c3462j2.mo10604h(i13);
            return c3462j2;
        } catch (C3499s0 e2) {
            throw new IllegalArgumentException(e2);
        }
        c3462j2 = c3462j;
    }

    /* JADX INFO: renamed from: A */
    public abstract boolean mo10589A(int i11);

    /* JADX INFO: renamed from: B */
    public final void m10643B() {
        boolean zMo10589A;
        do {
            int iMo10620x = mo10620x();
            if (iMo10620x == 0) {
                return;
            }
            int i11 = this.f19243a;
            int i12 = this.f19244b;
            if (i11 + i12 >= this.f19245c) {
                throw new C3499s0("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            }
            this.f19244b = i12 + 1;
            zMo10589A = mo10589A(iMo10620x);
            this.f19244b--;
        } while (zMo10589A);
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo10600a(int i11);

    /* JADX INFO: renamed from: d */
    public abstract int mo10601d();

    /* JADX INFO: renamed from: e */
    public abstract boolean mo10602e();

    /* JADX INFO: renamed from: g */
    public abstract void mo10603g(int i11);

    /* JADX INFO: renamed from: h */
    public abstract int mo10604h(int i11);

    /* JADX INFO: renamed from: i */
    public abstract boolean mo10605i();

    /* JADX INFO: renamed from: j */
    public abstract C3454h mo10606j();

    /* JADX INFO: renamed from: k */
    public abstract double mo10607k();

    /* JADX INFO: renamed from: l */
    public abstract int mo10608l();

    /* JADX INFO: renamed from: m */
    public abstract int mo10609m();

    /* JADX INFO: renamed from: n */
    public abstract long mo10610n();

    /* JADX INFO: renamed from: o */
    public abstract float mo10611o();

    /* JADX INFO: renamed from: p */
    public abstract int mo10612p();

    /* JADX INFO: renamed from: q */
    public abstract long mo10613q();

    /* JADX INFO: renamed from: r */
    public abstract int mo10614r();

    /* JADX INFO: renamed from: s */
    public abstract long mo10615s();

    /* JADX INFO: renamed from: t */
    public abstract int mo10616t();

    /* JADX INFO: renamed from: u */
    public abstract long mo10617u();

    /* JADX INFO: renamed from: v */
    public abstract String mo10618v();

    /* JADX INFO: renamed from: w */
    public abstract String mo10619w();

    /* JADX INFO: renamed from: x */
    public abstract int mo10620x();

    /* JADX INFO: renamed from: y */
    public abstract int mo10621y();

    /* JADX INFO: renamed from: z */
    public abstract long mo10622z();
}
