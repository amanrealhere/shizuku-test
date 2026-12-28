package p333o1;

import android.graphics.Paint;
import android.graphics.Shader;
import androidx.fragment.app.C0436e0;
import kotlin.jvm.internal.AbstractC6405j;
import p274l1.C6518c;
import p274l1.C6521f;
import p299m1.AbstractC7044d0;
import p299m1.C7047f;
import p299m1.C7057k;
import p299m1.C7064p;
import p299m1.InterfaceC7042c0;
import p299m1.InterfaceC7062n;
import p306m8.C7238b;
import p403qr.C8626f1;
import p494v2.EnumC10649j;

/* JADX INFO: renamed from: o1.b */
/* JADX INFO: loaded from: classes.dex */
public final class C7763b implements InterfaceC7765d {

    /* JADX INFO: renamed from: a */
    public final C7762a f32514a;

    /* JADX INFO: renamed from: b */
    public final C7238b f32515b;

    /* JADX INFO: renamed from: c */
    public C8626f1 f32516c;

    /* JADX INFO: renamed from: d */
    public C8626f1 f32517d;

    public C7763b() {
        EnumC10649j enumC10649j = EnumC10649j.Ltr;
        C7766e c7766e = new C7766e();
        C7762a c7762a = new C7762a();
        c7762a.f32510a = AbstractC7764c.f32518a;
        c7762a.f32511b = enumC10649j;
        c7762a.f32512c = c7766e;
        c7762a.f32513d = 0L;
        this.f32514a = c7762a;
        this.f32515b = new C7238b(this);
    }

    /* JADX INFO: renamed from: a */
    public static C8626f1 m16444a(C7763b c7763b, long j11, AbstractC7764c abstractC7764c, int i11) {
        C8626f1 c8626f1M16446e = c7763b.m16446e(abstractC7764c);
        Paint paint = (Paint) c8626f1M16446e.f36354b;
        if (!C7064p.m15307c(AbstractC7044d0.m15263b(paint.getColor()), j11)) {
            c8626f1M16446e.m17736u(j11);
        }
        if (((Shader) c8626f1M16446e.f36355c) != null) {
            c8626f1M16446e.m17738w(null);
        }
        if (!AbstractC6405j.m14274b((C7057k) c8626f1M16446e.f36356d, null)) {
            c8626f1M16446e.m17737v(null);
        }
        if (c8626f1M16446e.f36353a != i11) {
            c8626f1M16446e.m17735t(i11);
        }
        if (paint.isFilterBitmap()) {
            return c8626f1M16446e;
        }
        paint.setFilterBitmap(true);
        return c8626f1M16446e;
    }

    @Override // p333o1.InterfaceC7765d
    /* JADX INFO: renamed from: C */
    public final void mo3199C(InterfaceC7042c0 interfaceC7042c0, AbstractC7044d0 abstractC7044d0, float f11, AbstractC7764c abstractC7764c, int i11) {
        this.f32514a.f32512c.mo15247e(interfaceC7042c0, m16445d(abstractC7044d0, abstractC7764c, f11, null, i11, 1));
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: J */
    public final float mo117J() {
        return this.f32514a.f32510a.mo117J();
    }

    @Override // p333o1.InterfaceC7765d
    /* JADX INFO: renamed from: K */
    public final void mo3200K(InterfaceC7042c0 interfaceC7042c0, long j11, AbstractC7764c abstractC7764c) {
        this.f32514a.f32512c.mo15247e(interfaceC7042c0, m16444a(this, j11, abstractC7764c, 3));
    }

    @Override // p333o1.InterfaceC7765d
    /* JADX INFO: renamed from: Q */
    public final C7238b mo3201Q() {
        return this.f32515b;
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: b */
    public final float mo122b() {
        return this.f32514a.f32510a.mo122b();
    }

    /* JADX INFO: renamed from: d */
    public final C8626f1 m16445d(AbstractC7044d0 abstractC7044d0, AbstractC7764c abstractC7764c, float f11, C7057k c7057k, int i11, int i12) {
        C8626f1 c8626f1M16446e = m16446e(abstractC7764c);
        Paint paint = (Paint) c8626f1M16446e.f36354b;
        if (abstractC7044d0 != null) {
            abstractC7044d0.mo15284i(f11, mo3204c(), c8626f1M16446e);
        } else {
            if (((Shader) c8626f1M16446e.f36355c) != null) {
                c8626f1M16446e.m17738w(null);
            }
            long jM15263b = AbstractC7044d0.m15263b(paint.getColor());
            long j11 = C7064p.f30205b;
            if (!C7064p.m15307c(jM15263b, j11)) {
                c8626f1M16446e.m17736u(j11);
            }
            if (paint.getAlpha() / 255.0f != f11) {
                c8626f1M16446e.m17734s(f11);
            }
        }
        if (!AbstractC6405j.m14274b((C7057k) c8626f1M16446e.f36356d, c7057k)) {
            c8626f1M16446e.m17737v(c7057k);
        }
        if (c8626f1M16446e.f36353a != i11) {
            c8626f1M16446e.m17735t(i11);
        }
        if (paint.isFilterBitmap() == i12) {
            return c8626f1M16446e;
        }
        paint.setFilterBitmap(true ^ (i12 == 0));
        return c8626f1M16446e;
    }

    /* JADX INFO: renamed from: e */
    public final C8626f1 m16446e(AbstractC7764c abstractC7764c) {
        if (AbstractC6405j.m14274b(abstractC7764c, C7767f.f32519b)) {
            C8626f1 c8626f1 = this.f32516c;
            if (c8626f1 != null) {
                return c8626f1;
            }
            C8626f1 c8626f1M15266e = AbstractC7044d0.m15266e();
            c8626f1M15266e.m17741z(0);
            this.f32516c = c8626f1M15266e;
            return c8626f1M15266e;
        }
        if (!(abstractC7764c instanceof C7768g)) {
            throw new C0436e0(7);
        }
        C8626f1 c8626f1M15266e2 = this.f32517d;
        if (c8626f1M15266e2 == null) {
            c8626f1M15266e2 = AbstractC7044d0.m15266e();
            c8626f1M15266e2.m17741z(1);
            this.f32517d = c8626f1M15266e2;
        }
        Paint paint = (Paint) c8626f1M15266e2.f36354b;
        float strokeWidth = paint.getStrokeWidth();
        C7768g c7768g = (C7768g) abstractC7764c;
        float f11 = c7768g.f32520b;
        if (strokeWidth != f11) {
            paint.setStrokeWidth(f11);
        }
        int iM17731p = c8626f1M15266e2.m17731p();
        int i11 = c7768g.f32522d;
        if (iM17731p != i11) {
            c8626f1M15266e2.m17739x(i11);
        }
        float strokeMiter = paint.getStrokeMiter();
        float f12 = c7768g.f32521c;
        if (strokeMiter != f12) {
            paint.setStrokeMiter(f12);
        }
        int iM17732q = c8626f1M15266e2.m17732q();
        int i12 = c7768g.f32523e;
        if (iM17732q == i12) {
            return c8626f1M15266e2;
        }
        c8626f1M15266e2.m17740y(i12);
        return c8626f1M15266e2;
    }

    @Override // p333o1.InterfaceC7765d
    /* JADX INFO: renamed from: k */
    public final void mo3206k(long j11, float f11, long j12, AbstractC7764c abstractC7764c) {
        this.f32514a.f32512c.mo15249g(f11, j12, m16444a(this, j11, abstractC7764c, 3));
    }

    @Override // p333o1.InterfaceC7765d
    /* JADX INFO: renamed from: m */
    public final void mo3207m(C7047f c7047f, long j11, long j12, long j13, float f11, C7057k c7057k, int i11) {
        this.f32514a.f32512c.mo15243a(c7047f, j11, j12, j13, m16445d(null, C7767f.f32519b, f11, c7057k, 3, i11));
    }

    @Override // p333o1.InterfaceC7765d
    /* JADX INFO: renamed from: s */
    public final void mo3208s(long j11, long j12, long j13, AbstractC7764c abstractC7764c, int i11) {
        this.f32514a.f32512c.mo15251i(C6518c.m14522d(j12), C6518c.m14523e(j12), C6521f.m14539d(j13) + C6518c.m14522d(j12), C6521f.m14537b(j13) + C6518c.m14523e(j12), m16444a(this, j11, abstractC7764c, i11));
    }

    @Override // p333o1.InterfaceC7765d
    /* JADX INFO: renamed from: u */
    public final void mo3209u(long j11, long j12, long j13, float f11) {
        InterfaceC7062n interfaceC7062n = this.f32514a.f32512c;
        C8626f1 c8626f1M15266e = this.f32517d;
        if (c8626f1M15266e == null) {
            c8626f1M15266e = AbstractC7044d0.m15266e();
            c8626f1M15266e.m17741z(1);
            this.f32517d = c8626f1M15266e;
        }
        Paint paint = (Paint) c8626f1M15266e.f36354b;
        if (!C7064p.m15307c(AbstractC7044d0.m15263b(paint.getColor()), j11)) {
            c8626f1M15266e.m17736u(j11);
        }
        if (((Shader) c8626f1M15266e.f36355c) != null) {
            c8626f1M15266e.m17738w(null);
        }
        if (!AbstractC6405j.m14274b((C7057k) c8626f1M15266e.f36356d, null)) {
            c8626f1M15266e.m17737v(null);
        }
        if (c8626f1M15266e.f36353a != 3) {
            c8626f1M15266e.m17735t(3);
        }
        if (paint.getStrokeWidth() != f11) {
            paint.setStrokeWidth(f11);
        }
        if (paint.getStrokeMiter() != 4.0f) {
            paint.setStrokeMiter(4.0f);
        }
        if (c8626f1M15266e.m17731p() != 0) {
            c8626f1M15266e.m17739x(0);
        }
        if (c8626f1M15266e.m17732q() != 0) {
            c8626f1M15266e.m17740y(0);
        }
        if (!paint.isFilterBitmap()) {
            paint.setFilterBitmap(true);
        }
        interfaceC7062n.mo15252j(j12, j13, c8626f1M15266e);
    }
}
