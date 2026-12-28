package p576y7;

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.List;
import p088d9.C3977g;
import p143f9.C4679l;
import p214i8.C5662a;
import p498v7.AbstractC10693d;
import p498v7.EnumC10687a;

/* JADX INFO: renamed from: y7.e */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12280e {

    /* JADX INFO: renamed from: c */
    public final InterfaceC12277b f46543c;

    /* JADX INFO: renamed from: e */
    public C4679l f46545e;

    /* JADX INFO: renamed from: a */
    public final ArrayList f46541a = new ArrayList(1);

    /* JADX INFO: renamed from: b */
    public boolean f46542b = false;

    /* JADX INFO: renamed from: d */
    public float f46544d = 0.0f;

    /* JADX INFO: renamed from: f */
    public Object f46546f = null;

    /* JADX INFO: renamed from: g */
    public float f46547g = -1.0f;

    /* JADX INFO: renamed from: h */
    public float f46548h = -1.0f;

    public AbstractC12280e(List list) {
        InterfaceC12277b c12279d;
        if (list.isEmpty()) {
            c12279d = new C3977g(21);
        } else {
            c12279d = list.size() == 1 ? new C12279d(list) : new C12278c(list);
        }
        this.f46543c = c12279d;
    }

    /* JADX INFO: renamed from: a */
    public final void m21809a(InterfaceC12276a interfaceC12276a) {
        this.f46541a.add(interfaceC12276a);
    }

    /* JADX INFO: renamed from: b */
    public final C5662a m21810b() {
        EnumC10687a enumC10687a = AbstractC10693d.f42680a;
        return this.f46543c.mo11421b();
    }

    /* JADX INFO: renamed from: c */
    public float mo21811c() {
        if (this.f46548h == -1.0f) {
            this.f46548h = this.f46543c.mo11424f();
        }
        return this.f46548h;
    }

    /* JADX INFO: renamed from: d */
    public final float m21812d() {
        C5662a c5662aM21810b = m21810b();
        if (c5662aM21810b == null || c5662aM21810b.m13188c()) {
            return 0.0f;
        }
        return c5662aM21810b.f25772d.getInterpolation(m21813e());
    }

    /* JADX INFO: renamed from: e */
    public final float m21813e() {
        if (this.f46542b) {
            return 0.0f;
        }
        C5662a c5662aM21810b = m21810b();
        if (c5662aM21810b.m13188c()) {
            return 0.0f;
        }
        return (this.f46544d - c5662aM21810b.m13187b()) / (c5662aM21810b.m13186a() - c5662aM21810b.m13187b());
    }

    /* JADX INFO: renamed from: f */
    public Object mo21814f() {
        float fM21813e = m21813e();
        if (this.f46545e == null && this.f46543c.mo11420a(fM21813e)) {
            return this.f46546f;
        }
        C5662a c5662aM21810b = m21810b();
        Interpolator interpolator = c5662aM21810b.f25773e;
        Interpolator interpolator2 = c5662aM21810b.f25774f;
        Object objMo21815g = (interpolator == null || interpolator2 == null) ? mo21815g(c5662aM21810b, m21812d()) : mo21816h(c5662aM21810b, fM21813e, interpolator.getInterpolation(fM21813e), interpolator2.getInterpolation(fM21813e));
        this.f46546f = objMo21815g;
        return objMo21815g;
    }

    /* JADX INFO: renamed from: g */
    public abstract Object mo21815g(C5662a c5662a, float f11);

    /* JADX INFO: renamed from: h */
    public Object mo21816h(C5662a c5662a, float f11, float f12, float f13) {
        throw new UnsupportedOperationException("This animation does not support split dimensions!");
    }

    /* JADX INFO: renamed from: i */
    public void mo21817i() {
        EnumC10687a enumC10687a = AbstractC10693d.f42680a;
        int i11 = 0;
        while (true) {
            ArrayList arrayList = this.f46541a;
            if (i11 >= arrayList.size()) {
                EnumC10687a enumC10687a2 = AbstractC10693d.f42680a;
                return;
            } else {
                ((InterfaceC12276a) arrayList.get(i11)).mo11382a();
                i11++;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public void mo21818j(float f11) {
        EnumC10687a enumC10687a = AbstractC10693d.f42680a;
        InterfaceC12277b interfaceC12277b = this.f46543c;
        if (interfaceC12277b.isEmpty()) {
            return;
        }
        if (this.f46547g == -1.0f) {
            this.f46547g = interfaceC12277b.mo11425g();
        }
        float f12 = this.f46547g;
        if (f11 < f12) {
            if (f12 == -1.0f) {
                this.f46547g = interfaceC12277b.mo11425g();
            }
            f11 = this.f46547g;
        } else if (f11 > mo21811c()) {
            f11 = mo21811c();
        }
        if (f11 == this.f46544d) {
            return;
        }
        this.f46544d = f11;
        if (interfaceC12277b.mo11423d(f11)) {
            mo21817i();
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m21819k(C4679l c4679l) {
        C4679l c4679l2 = this.f46545e;
        if (c4679l2 != null) {
            c4679l2.getClass();
        }
        this.f46545e = c4679l;
    }
}
