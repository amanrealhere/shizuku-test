package p471u6;

import androidx.fragment.app.AbstractActivityC0464l0;
import cy.C3583d;
import p021ay.AbstractC0899k0;
import p021ay.C0940y;
import p106dy.EnumC4052c;
import p131ey.C4366c;
import p131ey.InterfaceC4387j;
import p160fy.AbstractC4913c;
import p203hy.AbstractC5528m;
import p252jy.C6237f;
import p305m7.C7224m;
import p405qu.C8703g;
import p497v6.InterfaceC10686a;

/* JADX INFO: renamed from: u6.b */
/* JADX INFO: loaded from: classes.dex */
public final class C10037b implements InterfaceC10043h {

    /* JADX INFO: renamed from: d */
    public static final C10037b f41063d;

    /* JADX INFO: renamed from: e */
    public static final C10037b f41064e;

    /* JADX INFO: renamed from: f */
    public static final C10037b f41065f;

    /* JADX INFO: renamed from: g */
    public static final C10037b f41066g;

    /* JADX INFO: renamed from: h */
    public static final C10037b f41067h;

    /* JADX INFO: renamed from: i */
    public static final C10037b f41068i;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f41069b;

    /* JADX INFO: renamed from: c */
    public final Object f41070c;

    static {
        int i11 = 0;
        f41063d = new C10037b("VERTICAL", i11);
        f41064e = new C10037b("HORIZONTAL", i11);
        int i12 = 1;
        f41065f = new C10037b("FLAT", i12);
        f41066g = new C10037b("HALF_OPENED", i12);
        int i13 = 2;
        f41067h = new C10037b("FOLD", i13);
        f41068i = new C10037b("HINGE", i13);
    }

    public /* synthetic */ C10037b(String str, int i11) {
        this.f41069b = i11;
        this.f41070c = str;
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC4387j m19306a(AbstractActivityC0464l0 abstractActivityC0464l0) {
        C7224m c7224m = new C7224m(this, abstractActivityC0464l0, null, 8);
        EnumC4052c enumC4052c = EnumC4052c.SUSPEND;
        C8703g c8703g = C8703g.f36530a;
        C4366c c4366c = new C4366c(c7224m, c8703g, -2, enumC4052c);
        C6237f c6237f = AbstractC0899k0.f3948a;
        C3583d c3583d = AbstractC5528m.f25392a;
        if (c3583d.mo2090U(C0940y.f3999b) == null) {
            return c3583d.equals(c8703g) ? c4366c : AbstractC4913c.m12368b(c4366c, c3583d, 0, null, 6);
        }
        throw new IllegalArgumentException(("Flow context cannot contain job in it. Had " + c3583d).toString());
    }

    public String toString() {
        switch (this.f41069b) {
            case 0:
                return (String) this.f41070c;
            case 1:
                return (String) this.f41070c;
            case 2:
                return (String) this.f41070c;
            default:
                return super.toString();
        }
    }

    public C10037b(InterfaceC10686a interfaceC10686a) {
        this.f41069b = 3;
        int i11 = C10046k.f41087a;
        this.f41070c = interfaceC10686a;
    }
}
