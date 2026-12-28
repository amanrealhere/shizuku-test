package p028b5;

import p084d5.AbstractC3933g;

/* JADX INFO: renamed from: b5.w0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1054w0 {

    /* JADX INFO: renamed from: a */
    public static final C1046s0 f4757a = new C1046s0();

    /* JADX INFO: renamed from: b */
    public static final String f4758b;

    /* JADX INFO: renamed from: c */
    public static final String f4759c;

    /* JADX INFO: renamed from: d */
    public static final String f4760d;

    static {
        int i11 = AbstractC3933g.f20530a;
        f4758b = Integer.toString(0, 36);
        f4759c = Integer.toString(1, 36);
        f4760d = Integer.toString(2, 36);
    }

    /* JADX INFO: renamed from: a */
    public int mo2595a() {
        return m2600h() ? -1 : 0;
    }

    /* JADX INFO: renamed from: b */
    public int mo2596b() {
        if (m2600h()) {
            return -1;
        }
        return mo2591g() - 1;
    }

    /* JADX INFO: renamed from: c */
    public int mo2597c(int i11) {
        if (i11 == mo2596b()) {
            return -1;
        }
        return i11 + 1;
    }

    /* JADX INFO: renamed from: d */
    public abstract C1048t0 mo2588d(int i11, C1048t0 c1048t0);

    /* JADX INFO: renamed from: e */
    public abstract int mo2589e();

    public boolean equals(Object obj) {
        int iMo2596b;
        if (this == obj) {
            return true;
        }
        if (obj instanceof AbstractC1054w0) {
            AbstractC1054w0 abstractC1054w0 = (AbstractC1054w0) obj;
            if (abstractC1054w0.mo2591g() == mo2591g() && abstractC1054w0.mo2589e() == mo2589e()) {
                C1052v0 c1052v0 = new C1052v0();
                C1048t0 c1048t0 = new C1048t0();
                C1052v0 c1052v1 = new C1052v0();
                C1048t0 c1048t1 = new C1048t0();
                for (int i11 = 0; i11 < mo2591g(); i11++) {
                    if (mo2590f(i11, c1052v0).equals(abstractC1054w0.mo2590f(i11, c1052v1))) {
                    }
                }
                for (int i12 = 0; i12 < mo2589e(); i12++) {
                    if (mo2588d(i12, c1048t0).equals(abstractC1054w0.mo2588d(i12, c1048t1))) {
                    }
                }
                int iMo2595a = mo2595a();
                if (iMo2595a == abstractC1054w0.mo2595a() && (iMo2596b = mo2596b()) == abstractC1054w0.mo2596b()) {
                    while (iMo2595a != iMo2596b) {
                        int iMo2597c = mo2597c(iMo2595a);
                        if (iMo2597c == abstractC1054w0.mo2597c(iMo2595a)) {
                            iMo2595a = iMo2597c;
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public abstract C1052v0 mo2590f(int i11, C1052v0 c1052v0);

    /* JADX INFO: renamed from: g */
    public abstract int mo2591g();

    /* JADX INFO: renamed from: h */
    public final boolean m2600h() {
        return mo2591g() == 0;
    }

    public int hashCode() {
        C1052v0 c1052v0 = new C1052v0();
        C1048t0 c1048t0 = new C1048t0();
        int iMo2591g = mo2591g() + 217;
        for (int i11 = 0; i11 < mo2591g(); i11++) {
            iMo2591g = (iMo2591g * 31) + mo2590f(i11, c1052v0).hashCode();
        }
        int iMo2589e = mo2589e() + (iMo2591g * 31);
        for (int i12 = 0; i12 < mo2589e(); i12++) {
            iMo2589e = (iMo2589e * 31) + mo2588d(i12, c1048t0).hashCode();
        }
        int iMo2595a = mo2595a();
        while (iMo2595a != -1) {
            iMo2589e = (iMo2589e * 31) + iMo2595a;
            iMo2595a = mo2597c(iMo2595a);
        }
        return iMo2589e;
    }
}
