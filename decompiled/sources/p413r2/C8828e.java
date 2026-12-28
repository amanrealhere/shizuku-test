package p413r2;

import android.graphics.Paint;
import android.graphics.Shader;
import android.text.TextPaint;
import kotlin.jvm.internal.AbstractC6405j;
import p003a2.C0069z0;
import p274l1.C6518c;
import p274l1.C6521f;
import p299m1.AbstractC7044d0;
import p299m1.AbstractC7061m;
import p299m1.C7050g0;
import p299m1.C7056j0;
import p333o1.AbstractC7764c;
import p333o1.C7767f;
import p333o1.C7768g;
import p403qr.C8626f1;
import p450t0.C9618a0;
import p450t0.C9629d;
import p467u2.C10007h;
import p578y9.AbstractC12529n0;

/* JADX INFO: renamed from: r2.e */
/* JADX INFO: loaded from: classes.dex */
public final class C8828e extends TextPaint {

    /* JADX INFO: renamed from: a */
    public C8626f1 f36830a;

    /* JADX INFO: renamed from: b */
    public C10007h f36831b;

    /* JADX INFO: renamed from: c */
    public int f36832c;

    /* JADX INFO: renamed from: d */
    public C7050g0 f36833d;

    /* JADX INFO: renamed from: e */
    public AbstractC7044d0 f36834e;

    /* JADX INFO: renamed from: f */
    public C9618a0 f36835f;

    /* JADX INFO: renamed from: g */
    public C6521f f36836g;

    /* JADX INFO: renamed from: h */
    public AbstractC7764c f36837h;

    /* JADX INFO: renamed from: a */
    public final C8626f1 m18071a() {
        C8626f1 c8626f1 = this.f36830a;
        if (c8626f1 != null) {
            return c8626f1;
        }
        C8626f1 c8626f2 = new C8626f1(this);
        this.f36830a = c8626f2;
        return c8626f2;
    }

    /* JADX INFO: renamed from: b */
    public final void m18072b(int i11) {
        if (i11 == this.f36832c) {
            return;
        }
        m18071a().m17735t(i11);
        this.f36832c = i11;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0038  */
    /* JADX WARN: Code duplicated, block: B:21:0x0041  */
    /* JADX WARN: Code duplicated, block: B:23:0x0044  */
    /* JADX INFO: renamed from: c */
    public final void m18073c(AbstractC7044d0 abstractC7044d0, long j11, float f11) {
        if (abstractC7044d0 == null) {
            this.f36835f = null;
            this.f36834e = null;
            this.f36836g = null;
            setShader(null);
            return;
        }
        if (abstractC7044d0 instanceof C7056j0) {
            m18074d(AbstractC12529n0.m22049a(((C7056j0) abstractC7044d0).f30196b, f11));
            return;
        }
        if (abstractC7044d0 instanceof AbstractC7061m) {
            if (AbstractC6405j.m14274b(this.f36834e, abstractC7044d0)) {
                C6521f c6521f = this.f36836g;
                if (!(c6521f == null ? false : C6521f.m14536a(c6521f.f28610a, j11))) {
                    if (j11 != 9205357640488583168L) {
                        this.f36834e = abstractC7044d0;
                        this.f36836g = new C6521f(j11);
                        this.f36835f = C9629d.m18784y(new C0069z0(abstractC7044d0, j11));
                    }
                }
            } else {
                if (j11 != 9205357640488583168L) {
                    this.f36834e = abstractC7044d0;
                    this.f36836g = new C6521f(j11);
                    this.f36835f = C9629d.m18784y(new C0069z0(abstractC7044d0, j11));
                }
            }
            C8626f1 c8626f1M18071a = m18071a();
            C9618a0 c9618a0 = this.f36835f;
            c8626f1M18071a.m17738w(c9618a0 != null ? (Shader) c9618a0.getValue() : null);
            AbstractC8832i.m18078a(this, f11);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m18074d(long j11) {
        if (j11 != 16) {
            setColor(AbstractC7044d0.m15280t(j11));
            this.f36835f = null;
            this.f36834e = null;
            this.f36836g = null;
            setShader(null);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m18075e(AbstractC7764c abstractC7764c) {
        if (abstractC7764c == null || AbstractC6405j.m14274b(this.f36837h, abstractC7764c)) {
            return;
        }
        this.f36837h = abstractC7764c;
        if (abstractC7764c.equals(C7767f.f32519b)) {
            setStyle(Paint.Style.FILL);
            return;
        }
        if (abstractC7764c instanceof C7768g) {
            m18071a().m17741z(1);
            C8626f1 c8626f1M18071a = m18071a();
            C7768g c7768g = (C7768g) abstractC7764c;
            ((Paint) c8626f1M18071a.f36354b).setStrokeWidth(c7768g.f32520b);
            C8626f1 c8626f1M18071a2 = m18071a();
            ((Paint) c8626f1M18071a2.f36354b).setStrokeMiter(c7768g.f32521c);
            m18071a().m17740y(c7768g.f32523e);
            m18071a().m17739x(c7768g.f32522d);
            ((Paint) m18071a().f36354b).setPathEffect(null);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m18076f(C7050g0 c7050g0) {
        if (c7050g0 == null || AbstractC6405j.m14274b(this.f36833d, c7050g0)) {
            return;
        }
        this.f36833d = c7050g0;
        if (c7050g0.equals(C7050g0.f30176d)) {
            clearShadowLayer();
            return;
        }
        C7050g0 c7050g1 = this.f36833d;
        float f11 = c7050g1.f30179c;
        if (f11 == 0.0f) {
            f11 = Float.MIN_VALUE;
        }
        setShadowLayer(f11, C6518c.m14522d(c7050g1.f30178b), C6518c.m14523e(this.f36833d.f30178b), AbstractC7044d0.m15280t(this.f36833d.f30177a));
    }

    /* JADX INFO: renamed from: g */
    public final void m18077g(C10007h c10007h) {
        if (c10007h == null || AbstractC6405j.m14274b(this.f36831b, c10007h)) {
            return;
        }
        this.f36831b = c10007h;
        int i11 = c10007h.f40943a;
        setUnderlineText((i11 | 1) == i11);
        int i12 = this.f36831b.f40943a;
        setStrikeThruText((i12 | 2) == i12);
    }
}
