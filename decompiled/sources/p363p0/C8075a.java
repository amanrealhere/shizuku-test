package p363p0;

import android.view.ViewGroup;
import g10.C5020e;
import java.util.LinkedHashMap;
import p003a2.C0069z0;
import p042c2.C1439j0;
import p079d0.InterfaceC3658m0;
import p104dv.AbstractC4040a;
import p180h0.C5211k;
import p271kx.C6455o;
import p299m1.AbstractC7041c;
import p299m1.C7064p;
import p299m1.InterfaceC7062n;
import p333o1.C7763b;
import p450t0.C9619a1;
import p450t0.C9629d;
import p450t0.C9664o0;
import p450t0.InterfaceC9656l1;
import p450t0.InterfaceC9679t0;

/* JADX INFO: renamed from: p0.a */
/* JADX INFO: loaded from: classes.dex */
public final class C8075a implements InterfaceC9656l1, InterfaceC8087m, InterfaceC3658m0 {

    /* JADX INFO: renamed from: H */
    public C8086l f34143H;

    /* JADX INFO: renamed from: L */
    public final C9619a1 f34144L;

    /* JADX INFO: renamed from: M */
    public final C9619a1 f34145M;

    /* JADX INFO: renamed from: Q */
    public long f34146Q;

    /* JADX INFO: renamed from: X */
    public int f34147X;

    /* JADX INFO: renamed from: Y */
    public final C0069z0 f34148Y;

    /* JADX INFO: renamed from: a */
    public final boolean f34149a;

    /* JADX INFO: renamed from: b */
    public final C5020e f34150b;

    /* JADX INFO: renamed from: c */
    public final boolean f34151c;

    /* JADX INFO: renamed from: d */
    public final float f34152d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC9679t0 f34153e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC9679t0 f34154f;

    /* JADX INFO: renamed from: s */
    public final ViewGroup f34155s;

    public C8075a(boolean z9, float f11, InterfaceC9679t0 interfaceC9679t0, InterfaceC9679t0 interfaceC9679t1, ViewGroup viewGroup) {
        this.f34149a = z9;
        this.f34150b = new C5020e(z9, new C5211k(interfaceC9679t1, 2));
        this.f34151c = z9;
        this.f34152d = f11;
        this.f34153e = interfaceC9679t0;
        this.f34154f = interfaceC9679t1;
        this.f34155s = viewGroup;
        C9664o0 c9664o0 = C9664o0.f39924f;
        this.f34144L = C9629d.m18748F(null, c9664o0);
        this.f34145M = C9629d.m18748F(Boolean.TRUE, c9664o0);
        this.f34146Q = 0L;
        this.f34147X = -1;
        this.f34148Y = new C0069z0(17, this);
    }

    @Override // p450t0.InterfaceC9656l1
    /* JADX INFO: renamed from: b */
    public final void mo3034b() {
        C8086l c8086l = this.f34143H;
        if (c8086l != null) {
            mo17163x();
            C6455o c6455o = c8086l.f34192d;
            C8088n c8088n = (C8088n) ((LinkedHashMap) c6455o.f28242b).get(this);
            if (c8088n != null) {
                c8088n.m17174c();
                LinkedHashMap linkedHashMap = (LinkedHashMap) c6455o.f28242b;
                C8088n c8088n2 = (C8088n) linkedHashMap.get(this);
                if (c8088n2 != null) {
                }
                linkedHashMap.remove(this);
                c8086l.f34191c.add(c8088n);
            }
        }
    }

    @Override // p450t0.InterfaceC9656l1
    /* JADX INFO: renamed from: c */
    public final void mo3035c() {
        C8086l c8086l = this.f34143H;
        if (c8086l != null) {
            mo17163x();
            C6455o c6455o = c8086l.f34192d;
            C8088n c8088n = (C8088n) ((LinkedHashMap) c6455o.f28242b).get(this);
            if (c8088n != null) {
                c8088n.m17174c();
                LinkedHashMap linkedHashMap = (LinkedHashMap) c6455o.f28242b;
                C8088n c8088n2 = (C8088n) linkedHashMap.get(this);
                if (c8088n2 != null) {
                }
                linkedHashMap.remove(this);
                c8086l.f34191c.add(c8088n);
            }
        }
    }

    @Override // p450t0.InterfaceC9656l1
    /* JADX INFO: renamed from: d */
    public final void mo3036d() {
    }

    @Override // p079d0.InterfaceC3658m0
    /* JADX INFO: renamed from: f */
    public final void mo10888f(C1439j0 c1439j0) {
        C7763b c7763b = c1439j0.f5805a;
        this.f34146Q = c7763b.mo3204c();
        float f11 = this.f34152d;
        this.f34147X = Float.isNaN(f11) ? AbstractC4040a.m11465b(AbstractC8085k.m17170a(c1439j0, this.f34151c, c7763b.mo3204c())) : c7763b.mo119T(f11);
        long j11 = ((C7064p) this.f34153e.getValue()).f30212a;
        float f12 = ((C8080f) this.f34154f.getValue()).f34166d;
        c1439j0.m3203a();
        this.f34150b.m12456m(c1439j0, Float.isNaN(f11) ? AbstractC8085k.m17170a(c1439j0, this.f34149a, c7763b.mo3204c()) : c1439j0.mo118N(f11), j11);
        InterfaceC7062n interfaceC7062nM15564q = c7763b.f32515b.m15564q();
        ((Boolean) this.f34145M.getValue()).booleanValue();
        C8088n c8088n = (C8088n) this.f34144L.getValue();
        if (c8088n != null) {
            c8088n.m17176e(c7763b.mo3204c(), j11, f12);
            c8088n.draw(AbstractC7041c.m15258a(interfaceC7062nM15564q));
        }
    }

    @Override // p363p0.InterfaceC8087m
    /* JADX INFO: renamed from: x */
    public final void mo17163x() {
        this.f34144L.setValue(null);
    }
}
