package androidx.datastore.preferences.protobuf;

import com.google.protobuf.AbstractC1861j;
import com.google.protobuf.AbstractC1957r;
import com.google.protobuf.AbstractC1962r4;
import com.google.protobuf.AbstractC1963r5;
import com.google.protobuf.AbstractC1965r7;
import com.google.protobuf.AbstractC2048y6;
import com.google.protobuf.ByteString;
import com.google.protobuf.C1760a7;
import com.google.protobuf.C1795d5;
import com.google.protobuf.C1976s6;
import com.google.protobuf.C2060z6;
import com.google.protobuf.EnumC1814f0;
import com.google.protobuf.InterfaceC1835g9;
import com.google.protobuf.InterfaceC1905m7;
import com.sec.spac.shaded.google.protobuf.AbstractC3435c0;
import com.sec.spac.shaded.google.protobuf.AbstractC3442e;
import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.AbstractC3458i;
import com.sec.spac.shaded.google.protobuf.AbstractC3474m;
import com.sec.spac.shaded.google.protobuf.AbstractC3478n;
import com.sec.spac.shaded.google.protobuf.AbstractC3487p0;
import com.sec.spac.shaded.google.protobuf.AbstractC3494r;
import com.sec.spac.shaded.google.protobuf.AbstractC3519y0;
import com.sec.spac.shaded.google.protobuf.C3459i0;
import com.sec.spac.shaded.google.protobuf.C3468k1;
import com.sec.spac.shaded.google.protobuf.C3495r0;
import com.sec.spac.shaded.google.protobuf.C3499s0;
import com.sec.spac.shaded.google.protobuf.C3512w;
import com.sec.spac.shaded.google.protobuf.EnumC3501s2;
import com.sec.spac.shaded.google.protobuf.InterfaceC3480n1;
import com.sec.spac.shaded.google.protobuf.InterfaceC3483o0;
import h00.InterfaceC5263v;
import java.nio.charset.Charset;
import java.security.SecureRandom;
import java.util.List;
import p028b5.C1021g;
import p084d5.AbstractC3927a;
import p410qz.C8783q;
import p465u0.C9970d0;
import p562xt.InterfaceC12092a;
import v30.AbstractC10665f;
import v30.C10671l;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.k */
/* JADX INFO: loaded from: classes.dex */
public final class C0371k {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1674a;

    /* JADX INFO: renamed from: b */
    public int f1675b;

    /* JADX INFO: renamed from: c */
    public int f1676c;

    /* JADX INFO: renamed from: d */
    public int f1677d;

    /* JADX INFO: renamed from: e */
    public Object f1678e;

    public /* synthetic */ C0371k() {
        this.f1674a = 5;
    }

    /* JADX INFO: renamed from: N0 */
    public static void m1011N0(int i11) throws C3499s0 {
        if ((i11 & 3) != 0) {
            throw C3499s0.m10736f();
        }
    }

    /* JADX INFO: renamed from: O0 */
    public static void m1012O0(int i11) throws C1760a7 {
        if ((i11 & 3) != 0) {
            throw C1760a7.m3917g();
        }
    }

    /* JADX INFO: renamed from: P0 */
    public static void m1013P0(int i11) throws C3499s0 {
        if ((i11 & 7) != 0) {
            throw C3499s0.m10736f();
        }
    }

    /* JADX INFO: renamed from: Q0 */
    public static void m1014Q0(int i11) throws C1760a7 {
        if ((i11 & 7) != 0) {
            throw C1760a7.m3917g();
        }
    }

    /* JADX INFO: renamed from: A */
    public void m1015A(InterfaceC3483o0 interfaceC3483o0) throws C3499s0 {
        int iMo10620x;
        int iMo10620x2;
        AbstractC3474m abstractC3474m = (AbstractC3474m) this.f1678e;
        if (!(interfaceC3483o0 instanceof AbstractC3494r)) {
            int i11 = this.f1675b & 7;
            if (i11 == 1) {
                do {
                    interfaceC3483o0.add(Double.valueOf(abstractC3474m.mo10607k()));
                    if (abstractC3474m.mo10602e()) {
                        return;
                    } else {
                        iMo10620x = abstractC3474m.mo10620x();
                    }
                } while (iMo10620x == this.f1675b);
                this.f1677d = iMo10620x;
                return;
            }
            if (i11 != 2) {
                throw C3499s0.m10733c();
            }
            int iMo10621y = abstractC3474m.mo10621y();
            m1013P0(iMo10621y);
            int iMo10601d = abstractC3474m.mo10601d() + iMo10621y;
            do {
                interfaceC3483o0.add(Double.valueOf(abstractC3474m.mo10607k()));
            } while (abstractC3474m.mo10601d() < iMo10601d);
            return;
        }
        AbstractC3494r abstractC3494r = (AbstractC3494r) interfaceC3483o0;
        int i12 = this.f1675b & 7;
        if (i12 == 1) {
            do {
                abstractC3494r.m10724f(abstractC3474m.mo10607k());
                if (abstractC3474m.mo10602e()) {
                    return;
                } else {
                    iMo10620x2 = abstractC3474m.mo10620x();
                }
            } while (iMo10620x2 == this.f1675b);
            this.f1677d = iMo10620x2;
            return;
        }
        if (i12 != 2) {
            throw C3499s0.m10733c();
        }
        int iMo10621y2 = abstractC3474m.mo10621y();
        m1013P0(iMo10621y2);
        int iMo10601d2 = abstractC3474m.mo10601d() + iMo10621y2;
        do {
            abstractC3494r.m10724f(abstractC3474m.mo10607k());
        } while (abstractC3474m.mo10601d() < iMo10601d2);
    }

    /* JADX INFO: renamed from: A0 */
    public void m1016A0(InterfaceC0345b0 interfaceC0345b0) throws C0354e0, C3499s0 {
        int iMo990u;
        AbstractC0365i abstractC0365i = (AbstractC0365i) this.f1678e;
        int i11 = this.f1675b & 7;
        if (i11 == 0) {
            do {
                ((C0346b1) interfaceC0345b0).add(Integer.valueOf(abstractC0365i.mo991v()));
                if (abstractC0365i.mo972c()) {
                    return;
                } else {
                    iMo990u = abstractC0365i.mo990u();
                }
            } while (iMo990u == this.f1675b);
            this.f1677d = iMo990u;
            return;
        }
        if (i11 != 2) {
            throw C0354e0.m919b();
        }
        int iMo971b = abstractC0365i.mo971b() + abstractC0365i.mo991v();
        do {
            ((C0346b1) interfaceC0345b0).add(Integer.valueOf(abstractC0365i.mo991v()));
        } while (abstractC0365i.mo971b() < iMo971b);
        m1032I0(iMo971b);
    }

    /* JADX INFO: renamed from: B */
    public void m1017B(List list) throws C1760a7 {
        int iMo4358D;
        int iMo4358D2;
        AbstractC1957r abstractC1957r = (AbstractC1957r) this.f1678e;
        if (!(list instanceof AbstractC1962r4)) {
            int i11 = this.f1675b & 7;
            if (i11 == 1) {
                do {
                    list.add(Double.valueOf(abstractC1957r.mo4376m()));
                    if (abstractC1957r.mo4371g()) {
                        return;
                    } else {
                        iMo4358D = abstractC1957r.mo4358D();
                    }
                } while (iMo4358D == this.f1675b);
                this.f1677d = iMo4358D;
                return;
            }
            if (i11 != 2) {
                throw C1760a7.m3914d();
            }
            int iMo4359E = abstractC1957r.mo4359E();
            m1014Q0(iMo4359E);
            int iMo4370f = abstractC1957r.mo4370f() + iMo4359E;
            do {
                list.add(Double.valueOf(abstractC1957r.mo4376m()));
            } while (abstractC1957r.mo4370f() < iMo4370f);
            return;
        }
        AbstractC1962r4 abstractC1962r4 = (AbstractC1962r4) list;
        int i12 = this.f1675b & 7;
        if (i12 == 1) {
            do {
                abstractC1962r4.m4556h(abstractC1957r.mo4376m());
                if (abstractC1957r.mo4371g()) {
                    return;
                } else {
                    iMo4358D2 = abstractC1957r.mo4358D();
                }
            } while (iMo4358D2 == this.f1675b);
            this.f1677d = iMo4358D2;
            return;
        }
        if (i12 != 2) {
            throw C1760a7.m3914d();
        }
        int iMo4359E2 = abstractC1957r.mo4359E();
        m1014Q0(iMo4359E2);
        int iMo4370f2 = abstractC1957r.mo4370f() + iMo4359E2;
        do {
            abstractC1962r4.m4556h(abstractC1957r.mo4376m());
        } while (abstractC1957r.mo4370f() < iMo4370f2);
    }

    /* JADX INFO: renamed from: B0 */
    public void m1018B0(InterfaceC3483o0 interfaceC3483o0) throws C0354e0, C3499s0 {
        int iMo10620x;
        int iMo10620x2;
        AbstractC3474m abstractC3474m = (AbstractC3474m) this.f1678e;
        if (!(interfaceC3483o0 instanceof C3459i0)) {
            int i11 = this.f1675b & 7;
            if (i11 == 0) {
                do {
                    interfaceC3483o0.add(Integer.valueOf(abstractC3474m.mo10621y()));
                    if (abstractC3474m.mo10602e()) {
                        return;
                    } else {
                        iMo10620x = abstractC3474m.mo10620x();
                    }
                } while (iMo10620x == this.f1675b);
                this.f1677d = iMo10620x;
                return;
            }
            if (i11 != 2) {
                throw C3499s0.m10733c();
            }
            int iMo10601d = abstractC3474m.mo10601d() + abstractC3474m.mo10621y();
            do {
                interfaceC3483o0.add(Integer.valueOf(abstractC3474m.mo10621y()));
            } while (abstractC3474m.mo10601d() < iMo10601d);
            m1032I0(iMo10601d);
            return;
        }
        C3459i0 c3459i0 = (C3459i0) interfaceC3483o0;
        int i12 = this.f1675b & 7;
        if (i12 == 0) {
            do {
                c3459i0.m10586f(abstractC3474m.mo10621y());
                if (abstractC3474m.mo10602e()) {
                    return;
                } else {
                    iMo10620x2 = abstractC3474m.mo10620x();
                }
            } while (iMo10620x2 == this.f1675b);
            this.f1677d = iMo10620x2;
            return;
        }
        if (i12 != 2) {
            throw C3499s0.m10733c();
        }
        int iMo10601d2 = abstractC3474m.mo10601d() + abstractC3474m.mo10621y();
        do {
            c3459i0.m10586f(abstractC3474m.mo10621y());
        } while (abstractC3474m.mo10601d() < iMo10601d2);
        m1032I0(iMo10601d2);
    }

    /* JADX INFO: renamed from: C */
    public int m1019C() throws C2060z6 {
        m1038L0(0);
        return ((AbstractC1957r) this.f1678e).mo4377n();
    }

    /* JADX INFO: renamed from: C0 */
    public void m1020C0(List list) throws C1760a7 {
        int iMo4358D;
        int iMo4358D2;
        AbstractC1957r abstractC1957r = (AbstractC1957r) this.f1678e;
        if (!(list instanceof C1976s6)) {
            int i11 = this.f1675b & 7;
            if (i11 == 0) {
                do {
                    list.add(Integer.valueOf(abstractC1957r.mo4359E()));
                    if (abstractC1957r.mo4371g()) {
                        return;
                    } else {
                        iMo4358D = abstractC1957r.mo4358D();
                    }
                } while (iMo4358D == this.f1675b);
                this.f1677d = iMo4358D;
                return;
            }
            if (i11 != 2) {
                throw C1760a7.m3914d();
            }
            int iMo4370f = abstractC1957r.mo4370f() + abstractC1957r.mo4359E();
            do {
                list.add(Integer.valueOf(abstractC1957r.mo4359E()));
            } while (abstractC1957r.mo4370f() < iMo4370f);
            m1034J0(iMo4370f);
            return;
        }
        C1976s6 c1976s6 = (C1976s6) list;
        int i12 = this.f1675b & 7;
        if (i12 == 0) {
            do {
                c1976s6.m4606h(abstractC1957r.mo4359E());
                if (abstractC1957r.mo4371g()) {
                    return;
                } else {
                    iMo4358D2 = abstractC1957r.mo4358D();
                }
            } while (iMo4358D2 == this.f1675b);
            this.f1677d = iMo4358D2;
            return;
        }
        if (i12 != 2) {
            throw C1760a7.m3914d();
        }
        int iMo4370f2 = abstractC1957r.mo4370f() + abstractC1957r.mo4359E();
        do {
            c1976s6.m4606h(abstractC1957r.mo4359E());
        } while (abstractC1957r.mo4370f() < iMo4370f2);
        m1034J0(iMo4370f2);
    }

    /* JADX INFO: renamed from: D */
    public void m1021D(InterfaceC0345b0 interfaceC0345b0) throws C0354e0, C3499s0 {
        int iMo990u;
        AbstractC0365i abstractC0365i = (AbstractC0365i) this.f1678e;
        int i11 = this.f1675b & 7;
        if (i11 == 0) {
            do {
                ((C0346b1) interfaceC0345b0).add(Integer.valueOf(abstractC0365i.mo978i()));
                if (abstractC0365i.mo972c()) {
                    return;
                } else {
                    iMo990u = abstractC0365i.mo990u();
                }
            } while (iMo990u == this.f1675b);
            this.f1677d = iMo990u;
            return;
        }
        if (i11 != 2) {
            throw C0354e0.m919b();
        }
        int iMo971b = abstractC0365i.mo971b() + abstractC0365i.mo991v();
        do {
            ((C0346b1) interfaceC0345b0).add(Integer.valueOf(abstractC0365i.mo978i()));
        } while (abstractC0365i.mo971b() < iMo971b);
        m1032I0(iMo971b);
    }

    /* JADX INFO: renamed from: D0 */
    public long m1022D0() throws C2060z6 {
        m1038L0(0);
        return ((AbstractC1957r) this.f1678e).mo4360F();
    }

    /* JADX INFO: renamed from: E */
    public void m1023E(InterfaceC3483o0 interfaceC3483o0) throws C0354e0, C3499s0 {
        int iMo10620x;
        int iMo10620x2;
        AbstractC3474m abstractC3474m = (AbstractC3474m) this.f1678e;
        if (!(interfaceC3483o0 instanceof C3459i0)) {
            int i11 = this.f1675b & 7;
            if (i11 == 0) {
                do {
                    interfaceC3483o0.add(Integer.valueOf(abstractC3474m.mo10608l()));
                    if (abstractC3474m.mo10602e()) {
                        return;
                    } else {
                        iMo10620x = abstractC3474m.mo10620x();
                    }
                } while (iMo10620x == this.f1675b);
                this.f1677d = iMo10620x;
                return;
            }
            if (i11 != 2) {
                throw C3499s0.m10733c();
            }
            int iMo10601d = abstractC3474m.mo10601d() + abstractC3474m.mo10621y();
            do {
                interfaceC3483o0.add(Integer.valueOf(abstractC3474m.mo10608l()));
            } while (abstractC3474m.mo10601d() < iMo10601d);
            m1032I0(iMo10601d);
            return;
        }
        C3459i0 c3459i0 = (C3459i0) interfaceC3483o0;
        int i12 = this.f1675b & 7;
        if (i12 == 0) {
            do {
                c3459i0.m10586f(abstractC3474m.mo10608l());
                if (abstractC3474m.mo10602e()) {
                    return;
                } else {
                    iMo10620x2 = abstractC3474m.mo10620x();
                }
            } while (iMo10620x2 == this.f1675b);
            this.f1677d = iMo10620x2;
            return;
        }
        if (i12 != 2) {
            throw C3499s0.m10733c();
        }
        int iMo10601d2 = abstractC3474m.mo10601d() + abstractC3474m.mo10621y();
        do {
            c3459i0.m10586f(abstractC3474m.mo10608l());
        } while (abstractC3474m.mo10601d() < iMo10601d2);
        m1032I0(iMo10601d2);
    }

    /* JADX INFO: renamed from: E0 */
    public void m1024E0(InterfaceC0345b0 interfaceC0345b0) throws C0354e0, C3499s0 {
        int iMo990u;
        AbstractC0365i abstractC0365i = (AbstractC0365i) this.f1678e;
        int i11 = this.f1675b & 7;
        if (i11 == 0) {
            do {
                ((C0346b1) interfaceC0345b0).add(Long.valueOf(abstractC0365i.mo992w()));
                if (abstractC0365i.mo972c()) {
                    return;
                } else {
                    iMo990u = abstractC0365i.mo990u();
                }
            } while (iMo990u == this.f1675b);
            this.f1677d = iMo990u;
            return;
        }
        if (i11 != 2) {
            throw C0354e0.m919b();
        }
        int iMo971b = abstractC0365i.mo971b() + abstractC0365i.mo991v();
        do {
            ((C0346b1) interfaceC0345b0).add(Long.valueOf(abstractC0365i.mo992w()));
        } while (abstractC0365i.mo971b() < iMo971b);
        m1032I0(iMo971b);
    }

    /* JADX INFO: renamed from: F */
    public void m1025F(List list) throws C1760a7 {
        int iMo4358D;
        int iMo4358D2;
        AbstractC1957r abstractC1957r = (AbstractC1957r) this.f1678e;
        if (!(list instanceof C1976s6)) {
            int i11 = this.f1675b & 7;
            if (i11 == 0) {
                do {
                    list.add(Integer.valueOf(abstractC1957r.mo4377n()));
                    if (abstractC1957r.mo4371g()) {
                        return;
                    } else {
                        iMo4358D = abstractC1957r.mo4358D();
                    }
                } while (iMo4358D == this.f1675b);
                this.f1677d = iMo4358D;
                return;
            }
            if (i11 != 2) {
                throw C1760a7.m3914d();
            }
            int iMo4370f = abstractC1957r.mo4370f() + abstractC1957r.mo4359E();
            do {
                list.add(Integer.valueOf(abstractC1957r.mo4377n()));
            } while (abstractC1957r.mo4370f() < iMo4370f);
            m1034J0(iMo4370f);
            return;
        }
        C1976s6 c1976s6 = (C1976s6) list;
        int i12 = this.f1675b & 7;
        if (i12 == 0) {
            do {
                c1976s6.m4606h(abstractC1957r.mo4377n());
                if (abstractC1957r.mo4371g()) {
                    return;
                } else {
                    iMo4358D2 = abstractC1957r.mo4358D();
                }
            } while (iMo4358D2 == this.f1675b);
            this.f1677d = iMo4358D2;
            return;
        }
        if (i12 != 2) {
            throw C1760a7.m3914d();
        }
        int iMo4370f2 = abstractC1957r.mo4370f() + abstractC1957r.mo4359E();
        do {
            c1976s6.m4606h(abstractC1957r.mo4377n());
        } while (abstractC1957r.mo4370f() < iMo4370f2);
        m1034J0(iMo4370f2);
    }

    /* JADX INFO: renamed from: F0 */
    public void m1026F0(InterfaceC3483o0 interfaceC3483o0) throws C0354e0, C3499s0 {
        int iMo10620x;
        int iMo10620x2;
        AbstractC3474m abstractC3474m = (AbstractC3474m) this.f1678e;
        if (!(interfaceC3483o0 instanceof AbstractC3519y0)) {
            int i11 = this.f1675b & 7;
            if (i11 == 0) {
                do {
                    interfaceC3483o0.add(Long.valueOf(abstractC3474m.mo10622z()));
                    if (abstractC3474m.mo10602e()) {
                        return;
                    } else {
                        iMo10620x = abstractC3474m.mo10620x();
                    }
                } while (iMo10620x == this.f1675b);
                this.f1677d = iMo10620x;
                return;
            }
            if (i11 != 2) {
                throw C3499s0.m10733c();
            }
            int iMo10601d = abstractC3474m.mo10601d() + abstractC3474m.mo10621y();
            do {
                interfaceC3483o0.add(Long.valueOf(abstractC3474m.mo10622z()));
            } while (abstractC3474m.mo10601d() < iMo10601d);
            m1032I0(iMo10601d);
            return;
        }
        AbstractC3519y0 abstractC3519y0 = (AbstractC3519y0) interfaceC3483o0;
        int i12 = this.f1675b & 7;
        if (i12 == 0) {
            do {
                abstractC3519y0.m10756f(abstractC3474m.mo10622z());
                if (abstractC3474m.mo10602e()) {
                    return;
                } else {
                    iMo10620x2 = abstractC3474m.mo10620x();
                }
            } while (iMo10620x2 == this.f1675b);
            this.f1677d = iMo10620x2;
            return;
        }
        if (i12 != 2) {
            throw C3499s0.m10733c();
        }
        int iMo10601d2 = abstractC3474m.mo10601d() + abstractC3474m.mo10621y();
        do {
            abstractC3519y0.m10756f(abstractC3474m.mo10622z());
        } while (abstractC3474m.mo10601d() < iMo10601d2);
        m1032I0(iMo10601d2);
    }

    /* JADX INFO: renamed from: G */
    public Object m1027G(EnumC0415y1 enumC0415y1, Class cls, C0383o c0383o) throws C0354e0, C3495r0 {
        AbstractC0365i abstractC0365i = (AbstractC0365i) this.f1678e;
        switch (AbstractC0368j.f1672a[enumC0415y1.ordinal()]) {
            case 1:
                m1036K0(0);
                return Boolean.valueOf(abstractC0365i.mo975f());
            case 2:
                return m1090s();
            case 3:
                m1036K0(1);
                return Double.valueOf(abstractC0365i.mo977h());
            case 4:
                m1036K0(0);
                return Integer.valueOf(abstractC0365i.mo978i());
            case 5:
                m1036K0(5);
                return Integer.valueOf(abstractC0365i.mo979j());
            case 6:
                m1036K0(1);
                return Long.valueOf(abstractC0365i.mo980k());
            case 7:
                m1036K0(5);
                return Float.valueOf(abstractC0365i.mo981l());
            case 8:
                m1036K0(0);
                return Integer.valueOf(abstractC0365i.mo982m());
            case 9:
                m1036K0(0);
                return Long.valueOf(abstractC0365i.mo983n());
            case 10:
                m1036K0(2);
                InterfaceC0352d1 interfaceC0352d1M897a = C0342a1.f1611c.m897a(cls);
                AbstractC0341a0 abstractC0341a0Mo908d = interfaceC0352d1M897a.mo908d();
                m1076l(abstractC0341a0Mo908d, interfaceC0352d1M897a, c0383o);
                interfaceC0352d1M897a.mo906b(abstractC0341a0Mo908d);
                return abstractC0341a0Mo908d;
            case 11:
                m1036K0(5);
                return Integer.valueOf(abstractC0365i.mo984o());
            case 12:
                m1036K0(1);
                return Long.valueOf(abstractC0365i.mo985p());
            case 13:
                m1036K0(0);
                return Integer.valueOf(abstractC0365i.mo986q());
            case 14:
                m1036K0(0);
                return Long.valueOf(abstractC0365i.mo987r());
            case 15:
                m1036K0(2);
                return abstractC0365i.mo989t();
            case 16:
                m1036K0(0);
                return Integer.valueOf(abstractC0365i.mo991v());
            case 17:
                m1036K0(0);
                return Long.valueOf(abstractC0365i.mo992w());
            default:
                throw new IllegalArgumentException("unsupported field type.");
        }
    }

    /* JADX INFO: renamed from: G0 */
    public void m1028G0(List list) throws C1760a7 {
        int iMo4358D;
        int iMo4358D2;
        AbstractC1957r abstractC1957r = (AbstractC1957r) this.f1678e;
        if (!(list instanceof AbstractC1965r7)) {
            int i11 = this.f1675b & 7;
            if (i11 == 0) {
                do {
                    list.add(Long.valueOf(abstractC1957r.mo4360F()));
                    if (abstractC1957r.mo4371g()) {
                        return;
                    } else {
                        iMo4358D = abstractC1957r.mo4358D();
                    }
                } while (iMo4358D == this.f1675b);
                this.f1677d = iMo4358D;
                return;
            }
            if (i11 != 2) {
                throw C1760a7.m3914d();
            }
            int iMo4370f = abstractC1957r.mo4370f() + abstractC1957r.mo4359E();
            do {
                list.add(Long.valueOf(abstractC1957r.mo4360F()));
            } while (abstractC1957r.mo4370f() < iMo4370f);
            m1034J0(iMo4370f);
            return;
        }
        AbstractC1965r7 abstractC1965r7 = (AbstractC1965r7) list;
        int i12 = this.f1675b & 7;
        if (i12 == 0) {
            do {
                abstractC1965r7.m4561h(abstractC1957r.mo4360F());
                if (abstractC1957r.mo4371g()) {
                    return;
                } else {
                    iMo4358D2 = abstractC1957r.mo4358D();
                }
            } while (iMo4358D2 == this.f1675b);
            this.f1677d = iMo4358D2;
            return;
        }
        if (i12 != 2) {
            throw C1760a7.m3914d();
        }
        int iMo4370f2 = abstractC1957r.mo4370f() + abstractC1957r.mo4359E();
        do {
            abstractC1965r7.m4561h(abstractC1957r.mo4360F());
        } while (abstractC1957r.mo4370f() < iMo4370f2);
        m1034J0(iMo4370f2);
    }

    /* JADX INFO: renamed from: H */
    public Object m1029H(EnumC3501s2 enumC3501s2, Class cls, C3512w c3512w) throws C0351d0, C3499s0 {
        AbstractC3474m abstractC3474m = (AbstractC3474m) this.f1678e;
        switch (AbstractC3478n.f19251a[enumC3501s2.ordinal()]) {
            case 1:
                m1036K0(0);
                return Boolean.valueOf(abstractC3474m.mo10605i());
            case 2:
                return m1094u();
            case 3:
                m1036K0(1);
                return Double.valueOf(abstractC3474m.mo10607k());
            case 4:
                m1036K0(0);
                return Integer.valueOf(abstractC3474m.mo10608l());
            case 5:
                m1036K0(5);
                return Integer.valueOf(abstractC3474m.mo10609m());
            case 6:
                m1036K0(1);
                return Long.valueOf(abstractC3474m.mo10610n());
            case 7:
                m1036K0(5);
                return Float.valueOf(abstractC3474m.mo10611o());
            case 8:
                m1036K0(0);
                return Integer.valueOf(abstractC3474m.mo10612p());
            case 9:
                m1036K0(0);
                return Long.valueOf(abstractC3474m.mo10613q());
            case 10:
                m1036K0(2);
                InterfaceC3480n1 interfaceC3480n1M10638a = C3468k1.f19234c.m10638a(cls);
                AbstractC3455h0 abstractC3455h0Mo10495d = interfaceC3480n1M10638a.mo10495d();
                m1080n(abstractC3455h0Mo10495d, interfaceC3480n1M10638a, c3512w);
                interfaceC3480n1M10638a.mo10493b(abstractC3455h0Mo10495d);
                return abstractC3455h0Mo10495d;
            case 11:
                m1036K0(5);
                return Integer.valueOf(abstractC3474m.mo10614r());
            case 12:
                m1036K0(1);
                return Long.valueOf(abstractC3474m.mo10615s());
            case 13:
                m1036K0(0);
                return Integer.valueOf(abstractC3474m.mo10616t());
            case 14:
                m1036K0(0);
                return Long.valueOf(abstractC3474m.mo10617u());
            case 15:
                m1036K0(2);
                return abstractC3474m.mo10619w();
            case 16:
                m1036K0(0);
                return Integer.valueOf(abstractC3474m.mo10621y());
            case 17:
                m1036K0(0);
                return Long.valueOf(abstractC3474m.mo10622z());
            default:
                throw new IllegalArgumentException("unsupported field type.");
        }
    }

    /* JADX INFO: renamed from: H0 */
    public void m1030H0(int i11, int i12, Object[] objArr) {
        int i13;
        Object obj;
        this.f1676c--;
        while (true) {
            int i14 = i11 + 1;
            while (true) {
                i13 = i14 & i12;
                obj = objArr[i13];
                if (obj != null) {
                    int iHashCode = obj.hashCode() * (-1640531527);
                    int i15 = (iHashCode ^ (iHashCode >>> 16)) & i12;
                    if (i11 > i13) {
                        if (i11 >= i15 && i15 > i13) {
                            break;
                        } else {
                            i14 = i13 + 1;
                        }
                    } else if (i11 >= i15 || i15 > i13) {
                        break;
                    } else {
                        i14 = i13 + 1;
                    }
                } else {
                    objArr[i11] = null;
                    return;
                }
            }
            objArr[i11] = obj;
            i11 = i13;
        }
    }

    /* JADX INFO: renamed from: I */
    public int m1031I() throws C2060z6 {
        m1038L0(5);
        return ((AbstractC1957r) this.f1678e).mo4378o();
    }

    /* JADX INFO: renamed from: I0 */
    public void m1032I0(int i11) throws C0354e0, C3499s0 {
        switch (this.f1674a) {
            case 0:
                if (((AbstractC0365i) this.f1678e).mo971b() != i11) {
                    throw C0354e0.m922e();
                }
                return;
            default:
                if (((AbstractC3474m) this.f1678e).mo10601d() != i11) {
                    throw C3499s0.m10737g();
                }
                return;
        }
    }

    /* JADX INFO: renamed from: J */
    public void m1033J(InterfaceC0345b0 interfaceC0345b0) throws C0354e0 {
        int iMo990u;
        AbstractC0365i abstractC0365i = (AbstractC0365i) this.f1678e;
        int i11 = this.f1675b & 7;
        if (i11 == 2) {
            int iMo991v = abstractC0365i.mo991v();
            if ((iMo991v & 3) != 0) {
                throw new C0354e0("Failed to parse the message.");
            }
            int iMo971b = abstractC0365i.mo971b() + iMo991v;
            do {
                ((C0346b1) interfaceC0345b0).add(Integer.valueOf(abstractC0365i.mo979j()));
            } while (abstractC0365i.mo971b() < iMo971b);
            return;
        }
        if (i11 != 5) {
            throw C0354e0.m919b();
        }
        do {
            ((C0346b1) interfaceC0345b0).add(Integer.valueOf(abstractC0365i.mo979j()));
            if (abstractC0365i.mo972c()) {
                return;
            } else {
                iMo990u = abstractC0365i.mo990u();
            }
        } while (iMo990u == this.f1675b);
        this.f1677d = iMo990u;
    }

    /* JADX INFO: renamed from: J0 */
    public void m1034J0(int i11) throws C1760a7 {
        if (((AbstractC1957r) this.f1678e).mo4370f() != i11) {
            throw C1760a7.m3918h();
        }
    }

    /* JADX INFO: renamed from: K */
    public void m1035K(InterfaceC3483o0 interfaceC3483o0) throws C3499s0 {
        int iMo10620x;
        int iMo10620x2;
        AbstractC3474m abstractC3474m = (AbstractC3474m) this.f1678e;
        if (!(interfaceC3483o0 instanceof C3459i0)) {
            int i11 = this.f1675b & 7;
            if (i11 == 2) {
                int iMo10621y = abstractC3474m.mo10621y();
                m1011N0(iMo10621y);
                int iMo10601d = abstractC3474m.mo10601d() + iMo10621y;
                do {
                    interfaceC3483o0.add(Integer.valueOf(abstractC3474m.mo10609m()));
                } while (abstractC3474m.mo10601d() < iMo10601d);
                return;
            }
            if (i11 != 5) {
                throw C3499s0.m10733c();
            }
            do {
                interfaceC3483o0.add(Integer.valueOf(abstractC3474m.mo10609m()));
                if (abstractC3474m.mo10602e()) {
                    return;
                } else {
                    iMo10620x = abstractC3474m.mo10620x();
                }
            } while (iMo10620x == this.f1675b);
            this.f1677d = iMo10620x;
            return;
        }
        C3459i0 c3459i0 = (C3459i0) interfaceC3483o0;
        int i12 = this.f1675b & 7;
        if (i12 == 2) {
            int iMo10621y2 = abstractC3474m.mo10621y();
            m1011N0(iMo10621y2);
            int iMo10601d2 = abstractC3474m.mo10601d() + iMo10621y2;
            do {
                c3459i0.m10586f(abstractC3474m.mo10609m());
            } while (abstractC3474m.mo10601d() < iMo10601d2);
            return;
        }
        if (i12 != 5) {
            throw C3499s0.m10733c();
        }
        do {
            c3459i0.m10586f(abstractC3474m.mo10609m());
            if (abstractC3474m.mo10602e()) {
                return;
            } else {
                iMo10620x2 = abstractC3474m.mo10620x();
            }
        } while (iMo10620x2 == this.f1675b);
        this.f1677d = iMo10620x2;
    }

    /* JADX INFO: renamed from: K0 */
    public void m1036K0(int i11) throws C0351d0, C3495r0 {
        switch (this.f1674a) {
            case 0:
                if ((this.f1675b & 7) != i11) {
                    throw C0354e0.m919b();
                }
                return;
            default:
                if ((this.f1675b & 7) != i11) {
                    throw C3499s0.m10733c();
                }
                return;
        }
    }

    /* JADX INFO: renamed from: L */
    public void m1037L(List list) throws C1760a7 {
        int iMo4358D;
        int iMo4358D2;
        AbstractC1957r abstractC1957r = (AbstractC1957r) this.f1678e;
        if (!(list instanceof C1976s6)) {
            int i11 = this.f1675b & 7;
            if (i11 == 2) {
                int iMo4359E = abstractC1957r.mo4359E();
                m1012O0(iMo4359E);
                int iMo4370f = abstractC1957r.mo4370f() + iMo4359E;
                do {
                    list.add(Integer.valueOf(abstractC1957r.mo4378o()));
                } while (abstractC1957r.mo4370f() < iMo4370f);
                return;
            }
            if (i11 != 5) {
                throw C1760a7.m3914d();
            }
            do {
                list.add(Integer.valueOf(abstractC1957r.mo4378o()));
                if (abstractC1957r.mo4371g()) {
                    return;
                } else {
                    iMo4358D = abstractC1957r.mo4358D();
                }
            } while (iMo4358D == this.f1675b);
            this.f1677d = iMo4358D;
            return;
        }
        C1976s6 c1976s6 = (C1976s6) list;
        int i12 = this.f1675b & 7;
        if (i12 == 2) {
            int iMo4359E2 = abstractC1957r.mo4359E();
            m1012O0(iMo4359E2);
            int iMo4370f2 = abstractC1957r.mo4370f() + iMo4359E2;
            do {
                c1976s6.m4606h(abstractC1957r.mo4378o());
            } while (abstractC1957r.mo4370f() < iMo4370f2);
            return;
        }
        if (i12 != 5) {
            throw C1760a7.m3914d();
        }
        do {
            c1976s6.m4606h(abstractC1957r.mo4378o());
            if (abstractC1957r.mo4371g()) {
                return;
            } else {
                iMo4358D2 = abstractC1957r.mo4358D();
            }
        } while (iMo4358D2 == this.f1675b);
        this.f1677d = iMo4358D2;
    }

    /* JADX INFO: renamed from: L0 */
    public void m1038L0(int i11) throws C2060z6 {
        if ((this.f1675b & 7) != i11) {
            throw C1760a7.m3914d();
        }
    }

    /* JADX INFO: renamed from: M */
    public long m1039M() throws C2060z6 {
        m1038L0(1);
        return ((AbstractC1957r) this.f1678e).mo4379p();
    }

    /* JADX INFO: renamed from: M0 */
    public boolean m1040M0() {
        int i11;
        int i12;
        int i13;
        switch (this.f1674a) {
            case 0:
                AbstractC0365i abstractC0365i = (AbstractC0365i) this.f1678e;
                if (abstractC0365i.mo972c() || (i11 = this.f1675b) == this.f1676c) {
                    return false;
                }
                return abstractC0365i.mo993x(i11);
            case 3:
                AbstractC1957r abstractC1957r = (AbstractC1957r) this.f1678e;
                if (abstractC1957r.mo4371g() || (i12 = this.f1675b) == this.f1676c) {
                    return false;
                }
                return abstractC1957r.mo4361G(i12);
            default:
                AbstractC3474m abstractC3474m = (AbstractC3474m) this.f1678e;
                if (abstractC3474m.mo10602e() || (i13 = this.f1675b) == this.f1676c) {
                    return false;
                }
                return abstractC3474m.mo10589A(i13);
        }
    }

    /* JADX INFO: renamed from: N */
    public void m1041N(InterfaceC0345b0 interfaceC0345b0) throws C0354e0 {
        int iMo990u;
        AbstractC0365i abstractC0365i = (AbstractC0365i) this.f1678e;
        int i11 = this.f1675b & 7;
        if (i11 == 1) {
            do {
                ((C0346b1) interfaceC0345b0).add(Long.valueOf(abstractC0365i.mo980k()));
                if (abstractC0365i.mo972c()) {
                    return;
                } else {
                    iMo990u = abstractC0365i.mo990u();
                }
            } while (iMo990u == this.f1675b);
            this.f1677d = iMo990u;
            return;
        }
        if (i11 != 2) {
            throw C0354e0.m919b();
        }
        int iMo991v = abstractC0365i.mo991v();
        if ((iMo991v & 7) != 0) {
            throw new C0354e0("Failed to parse the message.");
        }
        int iMo971b = abstractC0365i.mo971b() + iMo991v;
        do {
            ((C0346b1) interfaceC0345b0).add(Long.valueOf(abstractC0365i.mo980k()));
        } while (abstractC0365i.mo971b() < iMo971b);
    }

    /* JADX INFO: renamed from: O */
    public void m1042O(InterfaceC3483o0 interfaceC3483o0) throws C3499s0 {
        int iMo10620x;
        int iMo10620x2;
        AbstractC3474m abstractC3474m = (AbstractC3474m) this.f1678e;
        if (!(interfaceC3483o0 instanceof AbstractC3519y0)) {
            int i11 = this.f1675b & 7;
            if (i11 == 1) {
                do {
                    interfaceC3483o0.add(Long.valueOf(abstractC3474m.mo10610n()));
                    if (abstractC3474m.mo10602e()) {
                        return;
                    } else {
                        iMo10620x = abstractC3474m.mo10620x();
                    }
                } while (iMo10620x == this.f1675b);
                this.f1677d = iMo10620x;
                return;
            }
            if (i11 != 2) {
                throw C3499s0.m10733c();
            }
            int iMo10621y = abstractC3474m.mo10621y();
            m1013P0(iMo10621y);
            int iMo10601d = abstractC3474m.mo10601d() + iMo10621y;
            do {
                interfaceC3483o0.add(Long.valueOf(abstractC3474m.mo10610n()));
            } while (abstractC3474m.mo10601d() < iMo10601d);
            return;
        }
        AbstractC3519y0 abstractC3519y0 = (AbstractC3519y0) interfaceC3483o0;
        int i12 = this.f1675b & 7;
        if (i12 == 1) {
            do {
                abstractC3519y0.m10756f(abstractC3474m.mo10610n());
                if (abstractC3474m.mo10602e()) {
                    return;
                } else {
                    iMo10620x2 = abstractC3474m.mo10620x();
                }
            } while (iMo10620x2 == this.f1675b);
            this.f1677d = iMo10620x2;
            return;
        }
        if (i12 != 2) {
            throw C3499s0.m10733c();
        }
        int iMo10621y2 = abstractC3474m.mo10621y();
        m1013P0(iMo10621y2);
        int iMo10601d2 = abstractC3474m.mo10601d() + iMo10621y2;
        do {
            abstractC3519y0.m10756f(abstractC3474m.mo10610n());
        } while (abstractC3474m.mo10601d() < iMo10601d2);
    }

    /* JADX INFO: renamed from: P */
    public void m1043P(List list) throws C1760a7 {
        int iMo4358D;
        int iMo4358D2;
        AbstractC1957r abstractC1957r = (AbstractC1957r) this.f1678e;
        if (!(list instanceof AbstractC1965r7)) {
            int i11 = this.f1675b & 7;
            if (i11 == 1) {
                do {
                    list.add(Long.valueOf(abstractC1957r.mo4379p()));
                    if (abstractC1957r.mo4371g()) {
                        return;
                    } else {
                        iMo4358D = abstractC1957r.mo4358D();
                    }
                } while (iMo4358D == this.f1675b);
                this.f1677d = iMo4358D;
                return;
            }
            if (i11 != 2) {
                throw C1760a7.m3914d();
            }
            int iMo4359E = abstractC1957r.mo4359E();
            m1014Q0(iMo4359E);
            int iMo4370f = abstractC1957r.mo4370f() + iMo4359E;
            do {
                list.add(Long.valueOf(abstractC1957r.mo4379p()));
            } while (abstractC1957r.mo4370f() < iMo4370f);
            return;
        }
        AbstractC1965r7 abstractC1965r7 = (AbstractC1965r7) list;
        int i12 = this.f1675b & 7;
        if (i12 == 1) {
            do {
                abstractC1965r7.m4561h(abstractC1957r.mo4379p());
                if (abstractC1957r.mo4371g()) {
                    return;
                } else {
                    iMo4358D2 = abstractC1957r.mo4358D();
                }
            } while (iMo4358D2 == this.f1675b);
            this.f1677d = iMo4358D2;
            return;
        }
        if (i12 != 2) {
            throw C1760a7.m3914d();
        }
        int iMo4359E2 = abstractC1957r.mo4359E();
        m1014Q0(iMo4359E2);
        int iMo4370f2 = abstractC1957r.mo4370f() + iMo4359E2;
        do {
            abstractC1965r7.m4561h(abstractC1957r.mo4379p());
        } while (abstractC1957r.mo4370f() < iMo4370f2);
    }

    /* JADX INFO: renamed from: Q */
    public float m1044Q() throws C2060z6 {
        m1038L0(5);
        return ((AbstractC1957r) this.f1678e).mo4380q();
    }

    /* JADX INFO: renamed from: R */
    public void m1045R(InterfaceC0345b0 interfaceC0345b0) throws C0354e0 {
        int iMo990u;
        AbstractC0365i abstractC0365i = (AbstractC0365i) this.f1678e;
        int i11 = this.f1675b & 7;
        if (i11 == 2) {
            int iMo991v = abstractC0365i.mo991v();
            if ((iMo991v & 3) != 0) {
                throw new C0354e0("Failed to parse the message.");
            }
            int iMo971b = abstractC0365i.mo971b() + iMo991v;
            do {
                ((C0346b1) interfaceC0345b0).add(Float.valueOf(abstractC0365i.mo981l()));
            } while (abstractC0365i.mo971b() < iMo971b);
            return;
        }
        if (i11 != 5) {
            throw C0354e0.m919b();
        }
        do {
            ((C0346b1) interfaceC0345b0).add(Float.valueOf(abstractC0365i.mo981l()));
            if (abstractC0365i.mo972c()) {
                return;
            } else {
                iMo990u = abstractC0365i.mo990u();
            }
        } while (iMo990u == this.f1675b);
        this.f1677d = iMo990u;
    }

    /* JADX INFO: renamed from: S */
    public void m1046S(InterfaceC3483o0 interfaceC3483o0) throws C3499s0 {
        int iMo10620x;
        int iMo10620x2;
        AbstractC3474m abstractC3474m = (AbstractC3474m) this.f1678e;
        if (!(interfaceC3483o0 instanceof AbstractC3435c0)) {
            int i11 = this.f1675b & 7;
            if (i11 == 2) {
                int iMo10621y = abstractC3474m.mo10621y();
                m1011N0(iMo10621y);
                int iMo10601d = abstractC3474m.mo10601d() + iMo10621y;
                do {
                    interfaceC3483o0.add(Float.valueOf(abstractC3474m.mo10611o()));
                } while (abstractC3474m.mo10601d() < iMo10601d);
                return;
            }
            if (i11 != 5) {
                throw C3499s0.m10733c();
            }
            do {
                interfaceC3483o0.add(Float.valueOf(abstractC3474m.mo10611o()));
                if (abstractC3474m.mo10602e()) {
                    return;
                } else {
                    iMo10620x = abstractC3474m.mo10620x();
                }
            } while (iMo10620x == this.f1675b);
            this.f1677d = iMo10620x;
            return;
        }
        AbstractC3435c0 abstractC3435c0 = (AbstractC3435c0) interfaceC3483o0;
        int i12 = this.f1675b & 7;
        if (i12 == 2) {
            int iMo10621y2 = abstractC3474m.mo10621y();
            m1011N0(iMo10621y2);
            int iMo10601d2 = abstractC3474m.mo10601d() + iMo10621y2;
            do {
                abstractC3435c0.m10447f(abstractC3474m.mo10611o());
            } while (abstractC3474m.mo10601d() < iMo10601d2);
            return;
        }
        if (i12 != 5) {
            throw C3499s0.m10733c();
        }
        do {
            abstractC3435c0.m10447f(abstractC3474m.mo10611o());
            if (abstractC3474m.mo10602e()) {
                return;
            } else {
                iMo10620x2 = abstractC3474m.mo10620x();
            }
        } while (iMo10620x2 == this.f1675b);
        this.f1677d = iMo10620x2;
    }

    /* JADX INFO: renamed from: T */
    public void m1047T(List list) throws C1760a7 {
        int iMo4358D;
        int iMo4358D2;
        AbstractC1957r abstractC1957r = (AbstractC1957r) this.f1678e;
        if (!(list instanceof AbstractC1963r5)) {
            int i11 = this.f1675b & 7;
            if (i11 == 2) {
                int iMo4359E = abstractC1957r.mo4359E();
                m1012O0(iMo4359E);
                int iMo4370f = abstractC1957r.mo4370f() + iMo4359E;
                do {
                    list.add(Float.valueOf(abstractC1957r.mo4380q()));
                } while (abstractC1957r.mo4370f() < iMo4370f);
                return;
            }
            if (i11 != 5) {
                throw C1760a7.m3914d();
            }
            do {
                list.add(Float.valueOf(abstractC1957r.mo4380q()));
                if (abstractC1957r.mo4371g()) {
                    return;
                } else {
                    iMo4358D = abstractC1957r.mo4358D();
                }
            } while (iMo4358D == this.f1675b);
            this.f1677d = iMo4358D;
            return;
        }
        AbstractC1963r5 abstractC1963r5 = (AbstractC1963r5) list;
        int i12 = this.f1675b & 7;
        if (i12 == 2) {
            int iMo4359E2 = abstractC1957r.mo4359E();
            m1012O0(iMo4359E2);
            int iMo4370f2 = abstractC1957r.mo4370f() + iMo4359E2;
            do {
                abstractC1963r5.m4558h(abstractC1957r.mo4380q());
            } while (abstractC1957r.mo4370f() < iMo4370f2);
            return;
        }
        if (i12 != 5) {
            throw C1760a7.m3914d();
        }
        do {
            abstractC1963r5.m4558h(abstractC1957r.mo4380q());
            if (abstractC1957r.mo4371g()) {
                return;
            } else {
                iMo4358D2 = abstractC1957r.mo4358D();
            }
        } while (iMo4358D2 == this.f1675b);
        this.f1677d = iMo4358D2;
    }

    /* JADX INFO: renamed from: U */
    public void m1048U(List list, InterfaceC1835g9 interfaceC1835g9, C1795d5 c1795d5) throws C2060z6 {
        int iMo4358D;
        AbstractC1957r abstractC1957r = (AbstractC1957r) this.f1678e;
        int i11 = this.f1675b;
        if ((i11 & 7) != 3) {
            throw C1760a7.m3914d();
        }
        do {
            Object objMo4054d = interfaceC1835g9.mo4054d();
            m1070i(objMo4054d, interfaceC1835g9, c1795d5);
            interfaceC1835g9.mo4052b(objMo4054d);
            list.add(objMo4054d);
            if (abstractC1957r.mo4371g() || this.f1677d != 0) {
                return;
            } else {
                iMo4358D = abstractC1957r.mo4358D();
            }
        } while (iMo4358D == i11);
        this.f1677d = iMo4358D;
    }

    /* JADX INFO: renamed from: V */
    public int m1049V() throws C2060z6 {
        m1038L0(0);
        return ((AbstractC1957r) this.f1678e).mo4382s();
    }

    /* JADX INFO: renamed from: W */
    public void m1050W(InterfaceC0345b0 interfaceC0345b0) throws C0354e0, C3499s0 {
        int iMo990u;
        AbstractC0365i abstractC0365i = (AbstractC0365i) this.f1678e;
        int i11 = this.f1675b & 7;
        if (i11 == 0) {
            do {
                ((C0346b1) interfaceC0345b0).add(Integer.valueOf(abstractC0365i.mo982m()));
                if (abstractC0365i.mo972c()) {
                    return;
                } else {
                    iMo990u = abstractC0365i.mo990u();
                }
            } while (iMo990u == this.f1675b);
            this.f1677d = iMo990u;
            return;
        }
        if (i11 != 2) {
            throw C0354e0.m919b();
        }
        int iMo971b = abstractC0365i.mo971b() + abstractC0365i.mo991v();
        do {
            ((C0346b1) interfaceC0345b0).add(Integer.valueOf(abstractC0365i.mo982m()));
        } while (abstractC0365i.mo971b() < iMo971b);
        m1032I0(iMo971b);
    }

    /* JADX INFO: renamed from: X */
    public void m1051X(InterfaceC3483o0 interfaceC3483o0) throws C0354e0, C3499s0 {
        int iMo10620x;
        int iMo10620x2;
        AbstractC3474m abstractC3474m = (AbstractC3474m) this.f1678e;
        if (!(interfaceC3483o0 instanceof C3459i0)) {
            int i11 = this.f1675b & 7;
            if (i11 == 0) {
                do {
                    interfaceC3483o0.add(Integer.valueOf(abstractC3474m.mo10612p()));
                    if (abstractC3474m.mo10602e()) {
                        return;
                    } else {
                        iMo10620x = abstractC3474m.mo10620x();
                    }
                } while (iMo10620x == this.f1675b);
                this.f1677d = iMo10620x;
                return;
            }
            if (i11 != 2) {
                throw C3499s0.m10733c();
            }
            int iMo10601d = abstractC3474m.mo10601d() + abstractC3474m.mo10621y();
            do {
                interfaceC3483o0.add(Integer.valueOf(abstractC3474m.mo10612p()));
            } while (abstractC3474m.mo10601d() < iMo10601d);
            m1032I0(iMo10601d);
            return;
        }
        C3459i0 c3459i0 = (C3459i0) interfaceC3483o0;
        int i12 = this.f1675b & 7;
        if (i12 == 0) {
            do {
                c3459i0.m10586f(abstractC3474m.mo10612p());
                if (abstractC3474m.mo10602e()) {
                    return;
                } else {
                    iMo10620x2 = abstractC3474m.mo10620x();
                }
            } while (iMo10620x2 == this.f1675b);
            this.f1677d = iMo10620x2;
            return;
        }
        if (i12 != 2) {
            throw C3499s0.m10733c();
        }
        int iMo10601d2 = abstractC3474m.mo10601d() + abstractC3474m.mo10621y();
        do {
            c3459i0.m10586f(abstractC3474m.mo10612p());
        } while (abstractC3474m.mo10601d() < iMo10601d2);
        m1032I0(iMo10601d2);
    }

    /* JADX INFO: renamed from: Y */
    public void m1052Y(List list) throws C1760a7 {
        int iMo4358D;
        int iMo4358D2;
        AbstractC1957r abstractC1957r = (AbstractC1957r) this.f1678e;
        if (!(list instanceof C1976s6)) {
            int i11 = this.f1675b & 7;
            if (i11 == 0) {
                do {
                    list.add(Integer.valueOf(abstractC1957r.mo4382s()));
                    if (abstractC1957r.mo4371g()) {
                        return;
                    } else {
                        iMo4358D = abstractC1957r.mo4358D();
                    }
                } while (iMo4358D == this.f1675b);
                this.f1677d = iMo4358D;
                return;
            }
            if (i11 != 2) {
                throw C1760a7.m3914d();
            }
            int iMo4370f = abstractC1957r.mo4370f() + abstractC1957r.mo4359E();
            do {
                list.add(Integer.valueOf(abstractC1957r.mo4382s()));
            } while (abstractC1957r.mo4370f() < iMo4370f);
            m1034J0(iMo4370f);
            return;
        }
        C1976s6 c1976s6 = (C1976s6) list;
        int i12 = this.f1675b & 7;
        if (i12 == 0) {
            do {
                c1976s6.m4606h(abstractC1957r.mo4382s());
                if (abstractC1957r.mo4371g()) {
                    return;
                } else {
                    iMo4358D2 = abstractC1957r.mo4358D();
                }
            } while (iMo4358D2 == this.f1675b);
            this.f1677d = iMo4358D2;
            return;
        }
        if (i12 != 2) {
            throw C1760a7.m3914d();
        }
        int iMo4370f2 = abstractC1957r.mo4370f() + abstractC1957r.mo4359E();
        do {
            c1976s6.m4606h(abstractC1957r.mo4382s());
        } while (abstractC1957r.mo4370f() < iMo4370f2);
        m1034J0(iMo4370f2);
    }

    /* JADX INFO: renamed from: Z */
    public long m1053Z() throws C2060z6 {
        m1038L0(0);
        return ((AbstractC1957r) this.f1678e).mo4383t();
    }

    /* JADX INFO: renamed from: a */
    public void m1054a(InterfaceC12092a interfaceC12092a) {
        Object obj;
        Object obj2;
        Object[] objArr = (Object[]) this.f1678e;
        int i11 = this.f1675b;
        int iHashCode = interfaceC12092a.hashCode() * (-1640531527);
        int i12 = (iHashCode ^ (iHashCode >>> 16)) & i11;
        Object obj3 = objArr[i12];
        if (obj3 != null) {
            if (obj3.equals(interfaceC12092a)) {
                return;
            }
            do {
                i12 = (i12 + 1) & i11;
                obj2 = objArr[i12];
                if (obj2 == null) {
                }
            } while (!obj2.equals(interfaceC12092a));
            return;
        }
        objArr[i12] = interfaceC12092a;
        int i13 = this.f1676c + 1;
        this.f1676c = i13;
        if (i13 < this.f1677d) {
            return;
        }
        Object[] objArr2 = (Object[]) this.f1678e;
        int length = objArr2.length;
        int i14 = length << 1;
        int i15 = i14 - 1;
        Object[] objArr3 = new Object[i14];
        while (true) {
            int i16 = i13 - 1;
            if (i13 == 0) {
                this.f1675b = i15;
                this.f1677d = (int) (i14 * 0.75f);
                this.f1678e = objArr3;
                return;
            }
            do {
                length--;
                obj = objArr2[length];
            } while (obj == null);
            int iHashCode2 = obj.hashCode() * (-1640531527);
            int i17 = (iHashCode2 ^ (iHashCode2 >>> 16)) & i15;
            if (objArr3[i17] != null) {
                do {
                    i17 = (i17 + 1) & i15;
                } while (objArr3[i17] != null);
            }
            objArr3[i17] = objArr2[length];
            i13 = i16;
        }
    }

    /* JADX INFO: renamed from: a0 */
    public void m1055a0(InterfaceC0345b0 interfaceC0345b0) throws C0354e0, C3499s0 {
        int iMo990u;
        AbstractC0365i abstractC0365i = (AbstractC0365i) this.f1678e;
        int i11 = this.f1675b & 7;
        if (i11 == 0) {
            do {
                ((C0346b1) interfaceC0345b0).add(Long.valueOf(abstractC0365i.mo983n()));
                if (abstractC0365i.mo972c()) {
                    return;
                } else {
                    iMo990u = abstractC0365i.mo990u();
                }
            } while (iMo990u == this.f1675b);
            this.f1677d = iMo990u;
            return;
        }
        if (i11 != 2) {
            throw C0354e0.m919b();
        }
        int iMo971b = abstractC0365i.mo971b() + abstractC0365i.mo991v();
        do {
            ((C0346b1) interfaceC0345b0).add(Long.valueOf(abstractC0365i.mo983n()));
        } while (abstractC0365i.mo971b() < iMo971b);
        m1032I0(iMo971b);
    }

    /* JADX INFO: renamed from: b */
    public C1021g m1056b() {
        AbstractC3927a.m11352c(this.f1676c <= this.f1677d);
        return new C1021g(this);
    }

    /* JADX INFO: renamed from: b0 */
    public void m1057b0(InterfaceC3483o0 interfaceC3483o0) throws C0354e0, C3499s0 {
        int iMo10620x;
        int iMo10620x2;
        AbstractC3474m abstractC3474m = (AbstractC3474m) this.f1678e;
        if (!(interfaceC3483o0 instanceof AbstractC3519y0)) {
            int i11 = this.f1675b & 7;
            if (i11 == 0) {
                do {
                    interfaceC3483o0.add(Long.valueOf(abstractC3474m.mo10613q()));
                    if (abstractC3474m.mo10602e()) {
                        return;
                    } else {
                        iMo10620x = abstractC3474m.mo10620x();
                    }
                } while (iMo10620x == this.f1675b);
                this.f1677d = iMo10620x;
                return;
            }
            if (i11 != 2) {
                throw C3499s0.m10733c();
            }
            int iMo10601d = abstractC3474m.mo10601d() + abstractC3474m.mo10621y();
            do {
                interfaceC3483o0.add(Long.valueOf(abstractC3474m.mo10613q()));
            } while (abstractC3474m.mo10601d() < iMo10601d);
            m1032I0(iMo10601d);
            return;
        }
        AbstractC3519y0 abstractC3519y0 = (AbstractC3519y0) interfaceC3483o0;
        int i12 = this.f1675b & 7;
        if (i12 == 0) {
            do {
                abstractC3519y0.m10756f(abstractC3474m.mo10613q());
                if (abstractC3474m.mo10602e()) {
                    return;
                } else {
                    iMo10620x2 = abstractC3474m.mo10620x();
                }
            } while (iMo10620x2 == this.f1675b);
            this.f1677d = iMo10620x2;
            return;
        }
        if (i12 != 2) {
            throw C3499s0.m10733c();
        }
        int iMo10601d2 = abstractC3474m.mo10601d() + abstractC3474m.mo10621y();
        do {
            abstractC3519y0.m10756f(abstractC3474m.mo10613q());
        } while (abstractC3474m.mo10601d() < iMo10601d2);
        m1032I0(iMo10601d2);
    }

    /* JADX INFO: renamed from: c */
    public int m1058c() {
        switch (this.f1674a) {
            case 0:
                int i11 = this.f1677d;
                if (i11 != 0) {
                    this.f1675b = i11;
                    this.f1677d = 0;
                } else {
                    this.f1675b = ((AbstractC0365i) this.f1678e).mo990u();
                }
                int i12 = this.f1675b;
                return (i12 == 0 || i12 == this.f1676c) ? EnumC1814f0.EDITION_MAX_VALUE : i12 >>> 3;
            case 3:
                int i13 = this.f1677d;
                if (i13 != 0) {
                    this.f1675b = i13;
                    this.f1677d = 0;
                } else {
                    this.f1675b = ((AbstractC1957r) this.f1678e).mo4358D();
                }
                int i14 = this.f1675b;
                return (i14 == 0 || i14 == this.f1676c) ? EnumC1814f0.EDITION_MAX_VALUE : i14 >>> 3;
            default:
                int i15 = this.f1677d;
                if (i15 != 0) {
                    this.f1675b = i15;
                    this.f1677d = 0;
                } else {
                    this.f1675b = ((AbstractC3474m) this.f1678e).mo10620x();
                }
                int i16 = this.f1675b;
                return (i16 == 0 || i16 == this.f1676c) ? EnumC1814f0.EDITION_MAX_VALUE : i16 >>> 3;
        }
    }

    /* JADX INFO: renamed from: c0 */
    public void m1059c0(List list) throws C1760a7 {
        int iMo4358D;
        int iMo4358D2;
        AbstractC1957r abstractC1957r = (AbstractC1957r) this.f1678e;
        if (!(list instanceof AbstractC1965r7)) {
            int i11 = this.f1675b & 7;
            if (i11 == 0) {
                do {
                    list.add(Long.valueOf(abstractC1957r.mo4383t()));
                    if (abstractC1957r.mo4371g()) {
                        return;
                    } else {
                        iMo4358D = abstractC1957r.mo4358D();
                    }
                } while (iMo4358D == this.f1675b);
                this.f1677d = iMo4358D;
                return;
            }
            if (i11 != 2) {
                throw C1760a7.m3914d();
            }
            int iMo4370f = abstractC1957r.mo4370f() + abstractC1957r.mo4359E();
            do {
                list.add(Long.valueOf(abstractC1957r.mo4383t()));
            } while (abstractC1957r.mo4370f() < iMo4370f);
            m1034J0(iMo4370f);
            return;
        }
        AbstractC1965r7 abstractC1965r7 = (AbstractC1965r7) list;
        int i12 = this.f1675b & 7;
        if (i12 == 0) {
            do {
                abstractC1965r7.m4561h(abstractC1957r.mo4383t());
                if (abstractC1957r.mo4371g()) {
                    return;
                } else {
                    iMo4358D2 = abstractC1957r.mo4358D();
                }
            } while (iMo4358D2 == this.f1675b);
            this.f1677d = iMo4358D2;
            return;
        }
        if (i12 != 2) {
            throw C1760a7.m3914d();
        }
        int iMo4370f2 = abstractC1957r.mo4370f() + abstractC1957r.mo4359E();
        do {
            abstractC1965r7.m4561h(abstractC1957r.mo4383t());
        } while (abstractC1957r.mo4370f() < iMo4370f2);
        m1034J0(iMo4370f2);
    }

    /* JADX INFO: renamed from: d */
    public int m1060d(int i11) {
        return ((C9970d0) this.f1678e).f40840c[this.f1676c + i11];
    }

    /* JADX INFO: renamed from: d0 */
    public void m1061d0(List list, InterfaceC1835g9 interfaceC1835g9, C1795d5 c1795d5) throws C1760a7 {
        int iMo4358D;
        AbstractC1957r abstractC1957r = (AbstractC1957r) this.f1678e;
        int i11 = this.f1675b;
        if ((i11 & 7) != 2) {
            throw C1760a7.m3914d();
        }
        do {
            Object objMo4054d = interfaceC1835g9.mo4054d();
            m1078m(objMo4054d, interfaceC1835g9, c1795d5);
            interfaceC1835g9.mo4052b(objMo4054d);
            list.add(objMo4054d);
            if (abstractC1957r.mo4371g() || this.f1677d != 0) {
                return;
            } else {
                iMo4358D = abstractC1957r.mo4358D();
            }
        } while (iMo4358D == i11);
        this.f1677d = iMo4358D;
    }

    /* JADX INFO: renamed from: e */
    public Object m1062e(int i11) {
        return ((C9970d0) this.f1678e).f40842e[this.f1677d + i11];
    }

    /* JADX INFO: renamed from: e0 */
    public int m1063e0() throws C2060z6 {
        m1038L0(5);
        return ((AbstractC1957r) this.f1678e).mo4387x();
    }

    /* JADX INFO: renamed from: f */
    public int m1064f() {
        return this.f1675b;
    }

    /* JADX INFO: renamed from: f0 */
    public void m1065f0(InterfaceC0345b0 interfaceC0345b0) throws C0354e0 {
        int iMo990u;
        AbstractC0365i abstractC0365i = (AbstractC0365i) this.f1678e;
        int i11 = this.f1675b & 7;
        if (i11 == 2) {
            int iMo991v = abstractC0365i.mo991v();
            if ((iMo991v & 3) != 0) {
                throw new C0354e0("Failed to parse the message.");
            }
            int iMo971b = abstractC0365i.mo971b() + iMo991v;
            do {
                ((C0346b1) interfaceC0345b0).add(Integer.valueOf(abstractC0365i.mo984o()));
            } while (abstractC0365i.mo971b() < iMo971b);
            return;
        }
        if (i11 != 5) {
            throw C0354e0.m919b();
        }
        do {
            ((C0346b1) interfaceC0345b0).add(Integer.valueOf(abstractC0365i.mo984o()));
            if (abstractC0365i.mo972c()) {
                return;
            } else {
                iMo990u = abstractC0365i.mo990u();
            }
        } while (iMo990u == this.f1675b);
        this.f1677d = iMo990u;
    }

    /* JADX INFO: renamed from: g */
    public void m1066g(Object obj, InterfaceC1835g9 interfaceC1835g9, C1795d5 c1795d5) throws C2060z6 {
        m1038L0(3);
        m1070i(obj, interfaceC1835g9, c1795d5);
    }

    /* JADX INFO: renamed from: g0 */
    public void m1067g0(InterfaceC3483o0 interfaceC3483o0) throws C3499s0 {
        int iMo10620x;
        int iMo10620x2;
        AbstractC3474m abstractC3474m = (AbstractC3474m) this.f1678e;
        if (!(interfaceC3483o0 instanceof C3459i0)) {
            int i11 = this.f1675b & 7;
            if (i11 == 2) {
                int iMo10621y = abstractC3474m.mo10621y();
                m1011N0(iMo10621y);
                int iMo10601d = abstractC3474m.mo10601d() + iMo10621y;
                do {
                    interfaceC3483o0.add(Integer.valueOf(abstractC3474m.mo10614r()));
                } while (abstractC3474m.mo10601d() < iMo10601d);
                return;
            }
            if (i11 != 5) {
                throw C3499s0.m10733c();
            }
            do {
                interfaceC3483o0.add(Integer.valueOf(abstractC3474m.mo10614r()));
                if (abstractC3474m.mo10602e()) {
                    return;
                } else {
                    iMo10620x = abstractC3474m.mo10620x();
                }
            } while (iMo10620x == this.f1675b);
            this.f1677d = iMo10620x;
            return;
        }
        C3459i0 c3459i0 = (C3459i0) interfaceC3483o0;
        int i12 = this.f1675b & 7;
        if (i12 == 2) {
            int iMo10621y2 = abstractC3474m.mo10621y();
            m1011N0(iMo10621y2);
            int iMo10601d2 = abstractC3474m.mo10601d() + iMo10621y2;
            do {
                c3459i0.m10586f(abstractC3474m.mo10614r());
            } while (abstractC3474m.mo10601d() < iMo10601d2);
            return;
        }
        if (i12 != 5) {
            throw C3499s0.m10733c();
        }
        do {
            c3459i0.m10586f(abstractC3474m.mo10614r());
            if (abstractC3474m.mo10602e()) {
                return;
            } else {
                iMo10620x2 = abstractC3474m.mo10620x();
            }
        } while (iMo10620x2 == this.f1675b);
        this.f1677d = iMo10620x2;
    }

    /* JADX INFO: renamed from: h */
    public void m1068h(Object obj, InterfaceC0352d1 interfaceC0352d1, C0383o c0383o) {
        int i11 = this.f1676c;
        this.f1676c = ((this.f1675b >>> 3) << 3) | 4;
        try {
            interfaceC0352d1.mo913i(obj, this, c0383o);
            if (this.f1675b != this.f1676c) {
                throw new C0354e0("Failed to parse the message.");
            }
            this.f1676c = i11;
        } catch (Throwable th2) {
            this.f1676c = i11;
            throw th2;
        }
    }

    /* JADX INFO: renamed from: h0 */
    public void m1069h0(List list) throws C1760a7 {
        int iMo4358D;
        int iMo4358D2;
        AbstractC1957r abstractC1957r = (AbstractC1957r) this.f1678e;
        if (!(list instanceof C1976s6)) {
            int i11 = this.f1675b & 7;
            if (i11 == 2) {
                int iMo4359E = abstractC1957r.mo4359E();
                m1012O0(iMo4359E);
                int iMo4370f = abstractC1957r.mo4370f() + iMo4359E;
                do {
                    list.add(Integer.valueOf(abstractC1957r.mo4387x()));
                } while (abstractC1957r.mo4370f() < iMo4370f);
                return;
            }
            if (i11 != 5) {
                throw C1760a7.m3914d();
            }
            do {
                list.add(Integer.valueOf(abstractC1957r.mo4387x()));
                if (abstractC1957r.mo4371g()) {
                    return;
                } else {
                    iMo4358D = abstractC1957r.mo4358D();
                }
            } while (iMo4358D == this.f1675b);
            this.f1677d = iMo4358D;
            return;
        }
        C1976s6 c1976s6 = (C1976s6) list;
        int i12 = this.f1675b & 7;
        if (i12 == 2) {
            int iMo4359E2 = abstractC1957r.mo4359E();
            m1012O0(iMo4359E2);
            int iMo4370f2 = abstractC1957r.mo4370f() + iMo4359E2;
            do {
                c1976s6.m4606h(abstractC1957r.mo4387x());
            } while (abstractC1957r.mo4370f() < iMo4370f2);
            return;
        }
        if (i12 != 5) {
            throw C1760a7.m3914d();
        }
        do {
            c1976s6.m4606h(abstractC1957r.mo4387x());
            if (abstractC1957r.mo4371g()) {
                return;
            } else {
                iMo4358D2 = abstractC1957r.mo4358D();
            }
        } while (iMo4358D2 == this.f1675b);
        this.f1677d = iMo4358D2;
    }

    /* JADX INFO: renamed from: i */
    public void m1070i(Object obj, InterfaceC1835g9 interfaceC1835g9, C1795d5 c1795d5) {
        int i11 = this.f1676c;
        this.f1676c = ((this.f1675b >>> 3) << 3) | 4;
        try {
            interfaceC1835g9.mo4058h(obj, this, c1795d5);
            if (this.f1675b != this.f1676c) {
                throw C1760a7.m3917g();
            }
            this.f1676c = i11;
        } catch (Throwable th2) {
            this.f1676c = i11;
            throw th2;
        }
    }

    /* JADX INFO: renamed from: i0 */
    public long m1071i0() throws C2060z6 {
        m1038L0(1);
        return ((AbstractC1957r) this.f1678e).mo4388y();
    }

    /* JADX INFO: renamed from: j */
    public void m1072j(Object obj, InterfaceC3480n1 interfaceC3480n1, C3512w c3512w) throws C3499s0 {
        AbstractC3474m abstractC3474m = (AbstractC3474m) this.f1678e;
        int i11 = abstractC3474m.f19243a;
        int i12 = abstractC3474m.f19244b;
        if (i11 + i12 >= abstractC3474m.f19245c) {
            throw new C3499s0("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i13 = this.f1676c;
        this.f1676c = ((this.f1675b >>> 3) << 3) | 4;
        abstractC3474m.f19244b = i12 + 1;
        try {
            interfaceC3480n1.mo10501j(obj, this, c3512w);
            if (this.f1675b != this.f1676c) {
                throw C3499s0.m10736f();
            }
            abstractC3474m.f19244b--;
            this.f1676c = i13;
        } catch (Throwable th2) {
            abstractC3474m.f19244b--;
            this.f1676c = i13;
            throw th2;
        }
    }

    /* JADX INFO: renamed from: j0 */
    public void m1073j0(InterfaceC0345b0 interfaceC0345b0) throws C0354e0 {
        int iMo990u;
        AbstractC0365i abstractC0365i = (AbstractC0365i) this.f1678e;
        int i11 = this.f1675b & 7;
        if (i11 == 1) {
            do {
                ((C0346b1) interfaceC0345b0).add(Long.valueOf(abstractC0365i.mo985p()));
                if (abstractC0365i.mo972c()) {
                    return;
                } else {
                    iMo990u = abstractC0365i.mo990u();
                }
            } while (iMo990u == this.f1675b);
            this.f1677d = iMo990u;
            return;
        }
        if (i11 != 2) {
            throw C0354e0.m919b();
        }
        int iMo991v = abstractC0365i.mo991v();
        if ((iMo991v & 7) != 0) {
            throw new C0354e0("Failed to parse the message.");
        }
        int iMo971b = abstractC0365i.mo971b() + iMo991v;
        do {
            ((C0346b1) interfaceC0345b0).add(Long.valueOf(abstractC0365i.mo985p()));
        } while (abstractC0365i.mo971b() < iMo971b);
    }

    /* JADX INFO: renamed from: k */
    public void m1074k(Object obj, InterfaceC1835g9 interfaceC1835g9, C1795d5 c1795d5) throws C1760a7 {
        m1038L0(2);
        m1078m(obj, interfaceC1835g9, c1795d5);
    }

    /* JADX INFO: renamed from: k0 */
    public void m1075k0(InterfaceC3483o0 interfaceC3483o0) throws C3499s0 {
        int iMo10620x;
        int iMo10620x2;
        AbstractC3474m abstractC3474m = (AbstractC3474m) this.f1678e;
        if (!(interfaceC3483o0 instanceof AbstractC3519y0)) {
            int i11 = this.f1675b & 7;
            if (i11 == 1) {
                do {
                    interfaceC3483o0.add(Long.valueOf(abstractC3474m.mo10615s()));
                    if (abstractC3474m.mo10602e()) {
                        return;
                    } else {
                        iMo10620x = abstractC3474m.mo10620x();
                    }
                } while (iMo10620x == this.f1675b);
                this.f1677d = iMo10620x;
                return;
            }
            if (i11 != 2) {
                throw C3499s0.m10733c();
            }
            int iMo10621y = abstractC3474m.mo10621y();
            m1013P0(iMo10621y);
            int iMo10601d = abstractC3474m.mo10601d() + iMo10621y;
            do {
                interfaceC3483o0.add(Long.valueOf(abstractC3474m.mo10615s()));
            } while (abstractC3474m.mo10601d() < iMo10601d);
            return;
        }
        AbstractC3519y0 abstractC3519y0 = (AbstractC3519y0) interfaceC3483o0;
        int i12 = this.f1675b & 7;
        if (i12 == 1) {
            do {
                abstractC3519y0.m10756f(abstractC3474m.mo10615s());
                if (abstractC3474m.mo10602e()) {
                    return;
                } else {
                    iMo10620x2 = abstractC3474m.mo10620x();
                }
            } while (iMo10620x2 == this.f1675b);
            this.f1677d = iMo10620x2;
            return;
        }
        if (i12 != 2) {
            throw C3499s0.m10733c();
        }
        int iMo10621y2 = abstractC3474m.mo10621y();
        m1013P0(iMo10621y2);
        int iMo10601d2 = abstractC3474m.mo10601d() + iMo10621y2;
        do {
            abstractC3519y0.m10756f(abstractC3474m.mo10615s());
        } while (abstractC3474m.mo10601d() < iMo10601d2);
    }

    /* JADX INFO: renamed from: l */
    public void m1076l(Object obj, InterfaceC0352d1 interfaceC0352d1, C0383o c0383o) throws C0354e0 {
        AbstractC0365i abstractC0365i = (AbstractC0365i) this.f1678e;
        int iMo991v = abstractC0365i.mo991v();
        if (abstractC0365i.f1666a >= 100) {
            throw new C0354e0("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int iMo974e = abstractC0365i.mo974e(iMo991v);
        abstractC0365i.f1666a++;
        interfaceC0352d1.mo913i(obj, this, c0383o);
        abstractC0365i.mo970a(0);
        abstractC0365i.f1666a--;
        abstractC0365i.mo973d(iMo974e);
    }

    /* JADX INFO: renamed from: l0 */
    public void m1077l0(List list) throws C1760a7 {
        int iMo4358D;
        int iMo4358D2;
        AbstractC1957r abstractC1957r = (AbstractC1957r) this.f1678e;
        if (!(list instanceof AbstractC1965r7)) {
            int i11 = this.f1675b & 7;
            if (i11 == 1) {
                do {
                    list.add(Long.valueOf(abstractC1957r.mo4388y()));
                    if (abstractC1957r.mo4371g()) {
                        return;
                    } else {
                        iMo4358D = abstractC1957r.mo4358D();
                    }
                } while (iMo4358D == this.f1675b);
                this.f1677d = iMo4358D;
                return;
            }
            if (i11 != 2) {
                throw C1760a7.m3914d();
            }
            int iMo4359E = abstractC1957r.mo4359E();
            m1014Q0(iMo4359E);
            int iMo4370f = abstractC1957r.mo4370f() + iMo4359E;
            do {
                list.add(Long.valueOf(abstractC1957r.mo4388y()));
            } while (abstractC1957r.mo4370f() < iMo4370f);
            return;
        }
        AbstractC1965r7 abstractC1965r7 = (AbstractC1965r7) list;
        int i12 = this.f1675b & 7;
        if (i12 == 1) {
            do {
                abstractC1965r7.m4561h(abstractC1957r.mo4388y());
                if (abstractC1957r.mo4371g()) {
                    return;
                } else {
                    iMo4358D2 = abstractC1957r.mo4358D();
                }
            } while (iMo4358D2 == this.f1675b);
            this.f1677d = iMo4358D2;
            return;
        }
        if (i12 != 2) {
            throw C1760a7.m3914d();
        }
        int iMo4359E2 = abstractC1957r.mo4359E();
        m1014Q0(iMo4359E2);
        int iMo4370f2 = abstractC1957r.mo4370f() + iMo4359E2;
        do {
            abstractC1965r7.m4561h(abstractC1957r.mo4388y());
        } while (abstractC1957r.mo4370f() < iMo4370f2);
    }

    /* JADX INFO: renamed from: m */
    public void m1078m(Object obj, InterfaceC1835g9 interfaceC1835g9, C1795d5 c1795d5) throws C1760a7 {
        AbstractC1957r abstractC1957r = (AbstractC1957r) this.f1678e;
        int iMo4359E = abstractC1957r.mo4359E();
        if (abstractC1957r.f8021a >= abstractC1957r.f8022b) {
            throw new C1760a7("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int iMo4373j = abstractC1957r.mo4373j(iMo4359E);
        abstractC1957r.f8021a++;
        interfaceC1835g9.mo4058h(obj, this, c1795d5);
        abstractC1957r.mo4368a(0);
        abstractC1957r.f8021a--;
        abstractC1957r.mo4372i(iMo4373j);
    }

    /* JADX INFO: renamed from: m0 */
    public int m1079m0() throws C2060z6 {
        m1038L0(0);
        return ((AbstractC1957r) this.f1678e).mo4389z();
    }

    /* JADX INFO: renamed from: n */
    public void m1080n(Object obj, InterfaceC3480n1 interfaceC3480n1, C3512w c3512w) throws C3499s0 {
        AbstractC3474m abstractC3474m = (AbstractC3474m) this.f1678e;
        int iMo10621y = abstractC3474m.mo10621y();
        if (abstractC3474m.f19243a + abstractC3474m.f19244b >= abstractC3474m.f19245c) {
            throw new C3499s0("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int iMo10604h = abstractC3474m.mo10604h(iMo10621y);
        abstractC3474m.f19243a++;
        interfaceC3480n1.mo10501j(obj, this, c3512w);
        abstractC3474m.mo10600a(0);
        abstractC3474m.f19243a--;
        abstractC3474m.mo10603g(iMo10604h);
    }

    /* JADX INFO: renamed from: n0 */
    public void m1081n0(InterfaceC0345b0 interfaceC0345b0) throws C0354e0, C3499s0 {
        int iMo990u;
        AbstractC0365i abstractC0365i = (AbstractC0365i) this.f1678e;
        int i11 = this.f1675b & 7;
        if (i11 == 0) {
            do {
                ((C0346b1) interfaceC0345b0).add(Integer.valueOf(abstractC0365i.mo986q()));
                if (abstractC0365i.mo972c()) {
                    return;
                } else {
                    iMo990u = abstractC0365i.mo990u();
                }
            } while (iMo990u == this.f1675b);
            this.f1677d = iMo990u;
            return;
        }
        if (i11 != 2) {
            throw C0354e0.m919b();
        }
        int iMo971b = abstractC0365i.mo971b() + abstractC0365i.mo991v();
        do {
            ((C0346b1) interfaceC0345b0).add(Integer.valueOf(abstractC0365i.mo986q()));
        } while (abstractC0365i.mo971b() < iMo971b);
        m1032I0(iMo971b);
    }

    /* JADX INFO: renamed from: o */
    public boolean m1082o() throws C2060z6 {
        m1038L0(0);
        return ((AbstractC1957r) this.f1678e).mo4374k();
    }

    /* JADX INFO: renamed from: o0 */
    public void m1083o0(InterfaceC3483o0 interfaceC3483o0) throws C0354e0, C3499s0 {
        int iMo10620x;
        int iMo10620x2;
        AbstractC3474m abstractC3474m = (AbstractC3474m) this.f1678e;
        if (!(interfaceC3483o0 instanceof C3459i0)) {
            int i11 = this.f1675b & 7;
            if (i11 == 0) {
                do {
                    interfaceC3483o0.add(Integer.valueOf(abstractC3474m.mo10616t()));
                    if (abstractC3474m.mo10602e()) {
                        return;
                    } else {
                        iMo10620x = abstractC3474m.mo10620x();
                    }
                } while (iMo10620x == this.f1675b);
                this.f1677d = iMo10620x;
                return;
            }
            if (i11 != 2) {
                throw C3499s0.m10733c();
            }
            int iMo10601d = abstractC3474m.mo10601d() + abstractC3474m.mo10621y();
            do {
                interfaceC3483o0.add(Integer.valueOf(abstractC3474m.mo10616t()));
            } while (abstractC3474m.mo10601d() < iMo10601d);
            m1032I0(iMo10601d);
            return;
        }
        C3459i0 c3459i0 = (C3459i0) interfaceC3483o0;
        int i12 = this.f1675b & 7;
        if (i12 == 0) {
            do {
                c3459i0.m10586f(abstractC3474m.mo10616t());
                if (abstractC3474m.mo10602e()) {
                    return;
                } else {
                    iMo10620x2 = abstractC3474m.mo10620x();
                }
            } while (iMo10620x2 == this.f1675b);
            this.f1677d = iMo10620x2;
            return;
        }
        if (i12 != 2) {
            throw C3499s0.m10733c();
        }
        int iMo10601d2 = abstractC3474m.mo10601d() + abstractC3474m.mo10621y();
        do {
            c3459i0.m10586f(abstractC3474m.mo10616t());
        } while (abstractC3474m.mo10601d() < iMo10601d2);
        m1032I0(iMo10601d2);
    }

    /* JADX INFO: renamed from: p */
    public void m1084p(InterfaceC0345b0 interfaceC0345b0) throws C0354e0, C3499s0 {
        int iMo990u;
        AbstractC0365i abstractC0365i = (AbstractC0365i) this.f1678e;
        int i11 = this.f1675b & 7;
        if (i11 == 0) {
            do {
                ((C0346b1) interfaceC0345b0).add(Boolean.valueOf(abstractC0365i.mo975f()));
                if (abstractC0365i.mo972c()) {
                    return;
                } else {
                    iMo990u = abstractC0365i.mo990u();
                }
            } while (iMo990u == this.f1675b);
            this.f1677d = iMo990u;
            return;
        }
        if (i11 != 2) {
            throw C0354e0.m919b();
        }
        int iMo971b = abstractC0365i.mo971b() + abstractC0365i.mo991v();
        do {
            ((C0346b1) interfaceC0345b0).add(Boolean.valueOf(abstractC0365i.mo975f()));
        } while (abstractC0365i.mo971b() < iMo971b);
        m1032I0(iMo971b);
    }

    /* JADX INFO: renamed from: p0 */
    public void m1085p0(List list) throws C1760a7 {
        int iMo4358D;
        int iMo4358D2;
        AbstractC1957r abstractC1957r = (AbstractC1957r) this.f1678e;
        if (!(list instanceof C1976s6)) {
            int i11 = this.f1675b & 7;
            if (i11 == 0) {
                do {
                    list.add(Integer.valueOf(abstractC1957r.mo4389z()));
                    if (abstractC1957r.mo4371g()) {
                        return;
                    } else {
                        iMo4358D = abstractC1957r.mo4358D();
                    }
                } while (iMo4358D == this.f1675b);
                this.f1677d = iMo4358D;
                return;
            }
            if (i11 != 2) {
                throw C1760a7.m3914d();
            }
            int iMo4370f = abstractC1957r.mo4370f() + abstractC1957r.mo4359E();
            do {
                list.add(Integer.valueOf(abstractC1957r.mo4389z()));
            } while (abstractC1957r.mo4370f() < iMo4370f);
            m1034J0(iMo4370f);
            return;
        }
        C1976s6 c1976s6 = (C1976s6) list;
        int i12 = this.f1675b & 7;
        if (i12 == 0) {
            do {
                c1976s6.m4606h(abstractC1957r.mo4389z());
                if (abstractC1957r.mo4371g()) {
                    return;
                } else {
                    iMo4358D2 = abstractC1957r.mo4358D();
                }
            } while (iMo4358D2 == this.f1675b);
            this.f1677d = iMo4358D2;
            return;
        }
        if (i12 != 2) {
            throw C1760a7.m3914d();
        }
        int iMo4370f2 = abstractC1957r.mo4370f() + abstractC1957r.mo4359E();
        do {
            c1976s6.m4606h(abstractC1957r.mo4389z());
        } while (abstractC1957r.mo4370f() < iMo4370f2);
        m1034J0(iMo4370f2);
    }

    /* JADX INFO: renamed from: q */
    public void m1086q(InterfaceC3483o0 interfaceC3483o0) throws C0354e0, C3499s0 {
        int iMo10620x;
        int iMo10620x2;
        AbstractC3474m abstractC3474m = (AbstractC3474m) this.f1678e;
        if (!(interfaceC3483o0 instanceof AbstractC3442e)) {
            int i11 = this.f1675b & 7;
            if (i11 == 0) {
                do {
                    interfaceC3483o0.add(Boolean.valueOf(abstractC3474m.mo10605i()));
                    if (abstractC3474m.mo10602e()) {
                        return;
                    } else {
                        iMo10620x = abstractC3474m.mo10620x();
                    }
                } while (iMo10620x == this.f1675b);
                this.f1677d = iMo10620x;
                return;
            }
            if (i11 != 2) {
                throw C3499s0.m10733c();
            }
            int iMo10601d = abstractC3474m.mo10601d() + abstractC3474m.mo10621y();
            do {
                interfaceC3483o0.add(Boolean.valueOf(abstractC3474m.mo10605i()));
            } while (abstractC3474m.mo10601d() < iMo10601d);
            m1032I0(iMo10601d);
            return;
        }
        AbstractC3442e abstractC3442e = (AbstractC3442e) interfaceC3483o0;
        int i12 = this.f1675b & 7;
        if (i12 == 0) {
            do {
                abstractC3442e.m10462f(abstractC3474m.mo10605i());
                if (abstractC3474m.mo10602e()) {
                    return;
                } else {
                    iMo10620x2 = abstractC3474m.mo10620x();
                }
            } while (iMo10620x2 == this.f1675b);
            this.f1677d = iMo10620x2;
            return;
        }
        if (i12 != 2) {
            throw C3499s0.m10733c();
        }
        int iMo10601d2 = abstractC3474m.mo10601d() + abstractC3474m.mo10621y();
        do {
            abstractC3442e.m10462f(abstractC3474m.mo10605i());
        } while (abstractC3474m.mo10601d() < iMo10601d2);
        m1032I0(iMo10601d2);
    }

    /* JADX INFO: renamed from: q0 */
    public long m1087q0() throws C2060z6 {
        m1038L0(0);
        return ((AbstractC1957r) this.f1678e).mo4355A();
    }

    /* JADX INFO: renamed from: r */
    public void m1088r(List list) throws C1760a7 {
        int iMo4358D;
        int iMo4358D2;
        AbstractC1957r abstractC1957r = (AbstractC1957r) this.f1678e;
        if (!(list instanceof AbstractC1861j)) {
            int i11 = this.f1675b & 7;
            if (i11 == 0) {
                do {
                    list.add(Boolean.valueOf(abstractC1957r.mo4374k()));
                    if (abstractC1957r.mo4371g()) {
                        return;
                    } else {
                        iMo4358D = abstractC1957r.mo4358D();
                    }
                } while (iMo4358D == this.f1675b);
                this.f1677d = iMo4358D;
                return;
            }
            if (i11 != 2) {
                throw C1760a7.m3914d();
            }
            int iMo4370f = abstractC1957r.mo4370f() + abstractC1957r.mo4359E();
            do {
                list.add(Boolean.valueOf(abstractC1957r.mo4374k()));
            } while (abstractC1957r.mo4370f() < iMo4370f);
            m1034J0(iMo4370f);
            return;
        }
        AbstractC1861j abstractC1861j = (AbstractC1861j) list;
        int i12 = this.f1675b & 7;
        if (i12 == 0) {
            do {
                abstractC1861j.m4154h(abstractC1957r.mo4374k());
                if (abstractC1957r.mo4371g()) {
                    return;
                } else {
                    iMo4358D2 = abstractC1957r.mo4358D();
                }
            } while (iMo4358D2 == this.f1675b);
            this.f1677d = iMo4358D2;
            return;
        }
        if (i12 != 2) {
            throw C1760a7.m3914d();
        }
        int iMo4370f2 = abstractC1957r.mo4370f() + abstractC1957r.mo4359E();
        do {
            abstractC1861j.m4154h(abstractC1957r.mo4374k());
        } while (abstractC1957r.mo4370f() < iMo4370f2);
        m1034J0(iMo4370f2);
    }

    /* JADX INFO: renamed from: r0 */
    public void m1089r0(InterfaceC0345b0 interfaceC0345b0) throws C0354e0, C3499s0 {
        int iMo990u;
        AbstractC0365i abstractC0365i = (AbstractC0365i) this.f1678e;
        int i11 = this.f1675b & 7;
        if (i11 == 0) {
            do {
                ((C0346b1) interfaceC0345b0).add(Long.valueOf(abstractC0365i.mo987r()));
                if (abstractC0365i.mo972c()) {
                    return;
                } else {
                    iMo990u = abstractC0365i.mo990u();
                }
            } while (iMo990u == this.f1675b);
            this.f1677d = iMo990u;
            return;
        }
        if (i11 != 2) {
            throw C0354e0.m919b();
        }
        int iMo971b = abstractC0365i.mo971b() + abstractC0365i.mo991v();
        do {
            ((C0346b1) interfaceC0345b0).add(Long.valueOf(abstractC0365i.mo987r()));
        } while (abstractC0365i.mo971b() < iMo971b);
        m1032I0(iMo971b);
    }

    /* JADX INFO: renamed from: s */
    public C0356f m1090s() throws C0351d0, C3495r0 {
        m1036K0(2);
        return ((AbstractC0365i) this.f1678e).mo976g();
    }

    /* JADX INFO: renamed from: s0 */
    public void m1091s0(InterfaceC3483o0 interfaceC3483o0) throws C0354e0, C3499s0 {
        int iMo10620x;
        int iMo10620x2;
        AbstractC3474m abstractC3474m = (AbstractC3474m) this.f1678e;
        if (!(interfaceC3483o0 instanceof AbstractC3519y0)) {
            int i11 = this.f1675b & 7;
            if (i11 == 0) {
                do {
                    interfaceC3483o0.add(Long.valueOf(abstractC3474m.mo10617u()));
                    if (abstractC3474m.mo10602e()) {
                        return;
                    } else {
                        iMo10620x = abstractC3474m.mo10620x();
                    }
                } while (iMo10620x == this.f1675b);
                this.f1677d = iMo10620x;
                return;
            }
            if (i11 != 2) {
                throw C3499s0.m10733c();
            }
            int iMo10601d = abstractC3474m.mo10601d() + abstractC3474m.mo10621y();
            do {
                interfaceC3483o0.add(Long.valueOf(abstractC3474m.mo10617u()));
            } while (abstractC3474m.mo10601d() < iMo10601d);
            m1032I0(iMo10601d);
            return;
        }
        AbstractC3519y0 abstractC3519y0 = (AbstractC3519y0) interfaceC3483o0;
        int i12 = this.f1675b & 7;
        if (i12 == 0) {
            do {
                abstractC3519y0.m10756f(abstractC3474m.mo10617u());
                if (abstractC3474m.mo10602e()) {
                    return;
                } else {
                    iMo10620x2 = abstractC3474m.mo10620x();
                }
            } while (iMo10620x2 == this.f1675b);
            this.f1677d = iMo10620x2;
            return;
        }
        if (i12 != 2) {
            throw C3499s0.m10733c();
        }
        int iMo10601d2 = abstractC3474m.mo10601d() + abstractC3474m.mo10621y();
        do {
            abstractC3519y0.m10756f(abstractC3474m.mo10617u());
        } while (abstractC3474m.mo10601d() < iMo10601d2);
        m1032I0(iMo10601d2);
    }

    /* JADX INFO: renamed from: t */
    public ByteString m1092t() throws C2060z6 {
        m1038L0(2);
        return ((AbstractC1957r) this.f1678e).mo4375l();
    }

    /* JADX INFO: renamed from: t0 */
    public void m1093t0(List list) throws C1760a7 {
        int iMo4358D;
        int iMo4358D2;
        AbstractC1957r abstractC1957r = (AbstractC1957r) this.f1678e;
        if (!(list instanceof AbstractC1965r7)) {
            int i11 = this.f1675b & 7;
            if (i11 == 0) {
                do {
                    list.add(Long.valueOf(abstractC1957r.mo4355A()));
                    if (abstractC1957r.mo4371g()) {
                        return;
                    } else {
                        iMo4358D = abstractC1957r.mo4358D();
                    }
                } while (iMo4358D == this.f1675b);
                this.f1677d = iMo4358D;
                return;
            }
            if (i11 != 2) {
                throw C1760a7.m3914d();
            }
            int iMo4370f = abstractC1957r.mo4370f() + abstractC1957r.mo4359E();
            do {
                list.add(Long.valueOf(abstractC1957r.mo4355A()));
            } while (abstractC1957r.mo4370f() < iMo4370f);
            m1034J0(iMo4370f);
            return;
        }
        AbstractC1965r7 abstractC1965r7 = (AbstractC1965r7) list;
        int i12 = this.f1675b & 7;
        if (i12 == 0) {
            do {
                abstractC1965r7.m4561h(abstractC1957r.mo4355A());
                if (abstractC1957r.mo4371g()) {
                    return;
                } else {
                    iMo4358D2 = abstractC1957r.mo4358D();
                }
            } while (iMo4358D2 == this.f1675b);
            this.f1677d = iMo4358D2;
            return;
        }
        if (i12 != 2) {
            throw C1760a7.m3914d();
        }
        int iMo4370f2 = abstractC1957r.mo4370f() + abstractC1957r.mo4359E();
        do {
            abstractC1965r7.m4561h(abstractC1957r.mo4355A());
        } while (abstractC1957r.mo4370f() < iMo4370f2);
        m1034J0(iMo4370f2);
    }

    /* JADX INFO: renamed from: u */
    public AbstractC3458i m1094u() throws C0351d0, C3495r0 {
        m1036K0(2);
        return ((AbstractC3474m) this.f1678e).mo10606j();
    }

    /* JADX INFO: renamed from: u0 */
    public String m1095u0() throws C2060z6 {
        m1038L0(2);
        return ((AbstractC1957r) this.f1678e).mo4356B();
    }

    /* JADX INFO: renamed from: v */
    public void m1096v(InterfaceC0345b0 interfaceC0345b0) throws C0351d0 {
        int iMo990u;
        AbstractC0365i abstractC0365i = (AbstractC0365i) this.f1678e;
        if ((this.f1675b & 7) != 2) {
            throw C0354e0.m919b();
        }
        do {
            ((C0346b1) interfaceC0345b0).add(m1090s());
            if (abstractC0365i.mo972c()) {
                return;
            } else {
                iMo990u = abstractC0365i.mo990u();
            }
        } while (iMo990u == this.f1675b);
        this.f1677d = iMo990u;
    }

    /* JADX INFO: renamed from: v0 */
    public void m1097v0(InterfaceC0345b0 interfaceC0345b0, boolean z9) throws C0351d0, C3495r0 {
        String strMo988s;
        int iMo990u;
        AbstractC0365i abstractC0365i = (AbstractC0365i) this.f1678e;
        if ((this.f1675b & 7) != 2) {
            throw C0354e0.m919b();
        }
        do {
            if (z9) {
                m1036K0(2);
                strMo988s = abstractC0365i.mo989t();
            } else {
                m1036K0(2);
                strMo988s = abstractC0365i.mo988s();
            }
            ((C0346b1) interfaceC0345b0).add(strMo988s);
            if (abstractC0365i.mo972c()) {
                return;
            } else {
                iMo990u = abstractC0365i.mo990u();
            }
        } while (iMo990u == this.f1675b);
        this.f1677d = iMo990u;
    }

    /* JADX INFO: renamed from: w */
    public void m1098w(InterfaceC3483o0 interfaceC3483o0) throws C3495r0 {
        int iMo10620x;
        AbstractC3474m abstractC3474m = (AbstractC3474m) this.f1678e;
        if ((this.f1675b & 7) != 2) {
            throw C3499s0.m10733c();
        }
        do {
            interfaceC3483o0.add(m1094u());
            if (abstractC3474m.mo10602e()) {
                return;
            } else {
                iMo10620x = abstractC3474m.mo10620x();
            }
        } while (iMo10620x == this.f1675b);
        this.f1677d = iMo10620x;
    }

    /* JADX INFO: renamed from: w0 */
    public void m1099w0(InterfaceC3483o0 interfaceC3483o0, boolean z9) throws C0351d0, C3495r0 {
        String strMo10618v;
        int iMo10620x;
        AbstractC3474m abstractC3474m = (AbstractC3474m) this.f1678e;
        if ((this.f1675b & 7) != 2) {
            throw C3499s0.m10733c();
        }
        do {
            if (z9) {
                m1036K0(2);
                strMo10618v = abstractC3474m.mo10619w();
            } else {
                m1036K0(2);
                strMo10618v = abstractC3474m.mo10618v();
            }
            interfaceC3483o0.add(strMo10618v);
            if (abstractC3474m.mo10602e()) {
                return;
            } else {
                iMo10620x = abstractC3474m.mo10620x();
            }
        } while (iMo10620x == this.f1675b);
        this.f1677d = iMo10620x;
    }

    /* JADX INFO: renamed from: x */
    public void m1100x(List list) throws C2060z6 {
        int iMo4358D;
        AbstractC1957r abstractC1957r = (AbstractC1957r) this.f1678e;
        if ((this.f1675b & 7) != 2) {
            throw C1760a7.m3914d();
        }
        do {
            list.add(m1092t());
            if (abstractC1957r.mo4371g()) {
                return;
            } else {
                iMo4358D = abstractC1957r.mo4358D();
            }
        } while (iMo4358D == this.f1675b);
        this.f1677d = iMo4358D;
    }

    /* JADX INFO: renamed from: x0 */
    public void m1101x0(List list, boolean z9) throws C2060z6 {
        int iMo4358D;
        int iMo4358D2;
        AbstractC1957r abstractC1957r = (AbstractC1957r) this.f1678e;
        if ((this.f1675b & 7) != 2) {
            throw C1760a7.m3914d();
        }
        if (!(list instanceof InterfaceC1905m7) || z9) {
            do {
                list.add(z9 ? m1103y0() : m1095u0());
                if (abstractC1957r.mo4371g()) {
                    return;
                } else {
                    iMo4358D = abstractC1957r.mo4358D();
                }
            } while (iMo4358D == this.f1675b);
            this.f1677d = iMo4358D;
            return;
        }
        InterfaceC1905m7 interfaceC1905m7 = (InterfaceC1905m7) list;
        do {
            interfaceC1905m7.mo4063g(m1092t());
            if (abstractC1957r.mo4371g()) {
                return;
            } else {
                iMo4358D2 = abstractC1957r.mo4358D();
            }
        } while (iMo4358D2 == this.f1675b);
        this.f1677d = iMo4358D2;
    }

    /* JADX INFO: renamed from: y */
    public double m1102y() throws C2060z6 {
        m1038L0(1);
        return ((AbstractC1957r) this.f1678e).mo4376m();
    }

    /* JADX INFO: renamed from: y0 */
    public String m1103y0() throws C2060z6 {
        m1038L0(2);
        return ((AbstractC1957r) this.f1678e).mo4357C();
    }

    /* JADX INFO: renamed from: z */
    public void m1104z(InterfaceC0345b0 interfaceC0345b0) throws C0354e0 {
        int iMo990u;
        AbstractC0365i abstractC0365i = (AbstractC0365i) this.f1678e;
        int i11 = this.f1675b & 7;
        if (i11 == 1) {
            do {
                ((C0346b1) interfaceC0345b0).add(Double.valueOf(abstractC0365i.mo977h()));
                if (abstractC0365i.mo972c()) {
                    return;
                } else {
                    iMo990u = abstractC0365i.mo990u();
                }
            } while (iMo990u == this.f1675b);
            this.f1677d = iMo990u;
            return;
        }
        if (i11 != 2) {
            throw C0354e0.m919b();
        }
        int iMo991v = abstractC0365i.mo991v();
        if ((iMo991v & 7) != 0) {
            throw new C0354e0("Failed to parse the message.");
        }
        int iMo971b = abstractC0365i.mo971b() + iMo991v;
        do {
            ((C0346b1) interfaceC0345b0).add(Double.valueOf(abstractC0365i.mo977h()));
        } while (abstractC0365i.mo971b() < iMo971b);
    }

    /* JADX INFO: renamed from: z0 */
    public int m1105z0() throws C2060z6 {
        m1038L0(0);
        return ((AbstractC1957r) this.f1678e).mo4359E();
    }

    public C0371k(int i11, int i12, int i13, SecureRandom secureRandom) {
        this.f1674a = 2;
        this.f1675b = i11;
        this.f1676c = i12;
        this.f1677d = i13;
        this.f1678e = secureRandom;
    }

    public C0371k(int i11, C8783q c8783q) {
        this.f1674a = 7;
        if (c8783q == null) {
            throw new NullPointerException("treeDigest == null");
        }
        this.f1678e = c8783q;
        this.f1675b = i11;
        int i12 = 16;
        this.f1676c = 16;
        double d11 = i11 * 8;
        int i13 = 0;
        int i14 = 16;
        int i15 = 0;
        while (true) {
            i14 >>= 1;
            if (i14 == 0) {
                break;
            } else {
                i15++;
            }
        }
        int iCeil = (int) Math.ceil(d11 / ((double) i15));
        int i16 = 15 * iCeil;
        int i17 = 0;
        while (true) {
            i16 >>= 1;
            if (i16 == 0) {
                break;
            } else {
                i17++;
            }
        }
        while (true) {
            i12 >>= 1;
            if (i12 == 0) {
                break;
            } else {
                i13++;
            }
        }
        int iFloor = ((int) Math.floor(i17 / i13)) + 1 + iCeil;
        this.f1677d = iFloor;
        String strM20012b = AbstractC10665f.m20012b(c8783q);
        if (((C10671l) C10671l.f42601b.get(C10671l.m20015a(i11, iFloor, strM20012b))) == null) {
            throw new IllegalArgumentException("cannot find OID for digest algorithm: ".concat(strM20012b));
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0371k(C8783q c8783q) {
        this.f1674a = 7;
        InterfaceC5263v interfaceC5263vM20011a = AbstractC10665f.m20011a(c8783q);
        String strMo11224b = interfaceC5263vM20011a.mo11224b();
        this(strMo11224b.equals("SHAKE128") ? 32 : strMo11224b.equals("SHAKE256") ? 64 : interfaceC5263vM20011a.mo11228i(), c8783q);
    }

    public C0371k(AbstractC0365i abstractC0365i) {
        this.f1674a = 0;
        this.f1677d = 0;
        Charset charset = AbstractC0348c0.f1620a;
        this.f1678e = abstractC0365i;
        abstractC0365i.f1667b = this;
    }

    public C0371k(AbstractC1957r abstractC1957r) {
        this.f1674a = 3;
        this.f1677d = 0;
        AbstractC2048y6.m4760a(abstractC1957r, "input");
        this.f1678e = abstractC1957r;
        abstractC1957r.f8023c = this;
    }

    public C0371k(AbstractC3474m abstractC3474m) {
        this.f1674a = 4;
        this.f1677d = 0;
        byte[] bArr = AbstractC3487p0.f19263a;
        if (abstractC3474m != null) {
            this.f1678e = abstractC3474m;
            abstractC3474m.f19246d = this;
            return;
        }
        throw new NullPointerException("input");
    }

    public C0371k(int i11) {
        this.f1674a = 1;
        this.f1675b = i11;
    }

    public C0371k(C9970d0 c9970d0) {
        this.f1674a = 6;
        this.f1678e = c9970d0;
    }
}
