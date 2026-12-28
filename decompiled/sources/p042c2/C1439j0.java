package p042c2;

import kotlin.jvm.internal.AbstractC6405j;
import p081d2.C3790r;
import p135f1.AbstractC4518k;
import p299m1.AbstractC7044d0;
import p299m1.C7047f;
import p299m1.C7057k;
import p299m1.InterfaceC7042c0;
import p299m1.InterfaceC7062n;
import p306m8.C7238b;
import p333o1.AbstractC7764c;
import p333o1.C7762a;
import p333o1.C7763b;
import p333o1.InterfaceC7765d;
import p364p1.C8100b;
import p492v0.C10629d;
import p494v2.EnumC10649j;
import p494v2.InterfaceC10641b;
import p578y9.AbstractC12396fa;

/* JADX INFO: renamed from: c2.j0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1439j0 implements InterfaceC7765d {

    /* JADX INFO: renamed from: a */
    public final C7763b f5805a = new C7763b();

    /* JADX INFO: renamed from: b */
    public InterfaceC1453o f5806b;

    @Override // p333o1.InterfaceC7765d
    /* JADX INFO: renamed from: C */
    public final void mo3199C(InterfaceC7042c0 interfaceC7042c0, AbstractC7044d0 abstractC7044d0, float f11, AbstractC7764c abstractC7764c, int i11) {
        this.f5805a.mo3199C(interfaceC7042c0, abstractC7044d0, f11, abstractC7764c, i11);
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: D */
    public final float mo115D(int i11) {
        return this.f5805a.mo115D(i11);
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: E */
    public final float mo116E(float f11) {
        return f11 / this.f5805a.mo122b();
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: J */
    public final float mo117J() {
        return this.f5805a.mo117J();
    }

    @Override // p333o1.InterfaceC7765d
    /* JADX INFO: renamed from: K */
    public final void mo3200K(InterfaceC7042c0 interfaceC7042c0, long j11, AbstractC7764c abstractC7764c) {
        this.f5805a.mo3200K(interfaceC7042c0, j11, abstractC7764c);
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: N */
    public final float mo118N(float f11) {
        return this.f5805a.mo122b() * f11;
    }

    @Override // p333o1.InterfaceC7765d
    /* JADX INFO: renamed from: Q */
    public final C7238b mo3201Q() {
        return this.f5805a.f32515b;
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: T */
    public final int mo119T(float f11) {
        return this.f5805a.mo119T(f11);
    }

    @Override // p333o1.InterfaceC7765d
    /* JADX INFO: renamed from: V */
    public final long mo3202V() {
        return this.f5805a.mo3202V();
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: X */
    public final long mo120X(long j11) {
        return this.f5805a.mo120X(j11);
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: Z */
    public final float mo121Z(long j11) {
        return this.f5805a.mo121Z(j11);
    }

    /* JADX INFO: renamed from: a */
    public final void m3203a() {
        C7763b c7763b = this.f5805a;
        InterfaceC7062n interfaceC7062nM15564q = c7763b.f32515b.m15564q();
        InterfaceC1447m interfaceC1447m = this.f5806b;
        AbstractC6405j.m14275c(interfaceC1447m);
        AbstractC4518k abstractC4518k = (AbstractC4518k) interfaceC1447m;
        AbstractC4518k abstractC4518kM3121f = abstractC4518k.f22174a.f22179f;
        if (abstractC4518kM3121f != null && (abstractC4518kM3121f.f22177d & 4) != 0) {
            while (true) {
                if (abstractC4518kM3121f != null) {
                    int i11 = abstractC4518kM3121f.f22176c;
                    if ((i11 & 2) == 0) {
                        if ((i11 & 4) != 0) {
                            break;
                        } else {
                            abstractC4518kM3121f = abstractC4518kM3121f.f22179f;
                        }
                    }
                }
                abstractC4518kM3121f = null;
                break;
            }
        } else {
            abstractC4518kM3121f = null;
            break;
        }
        if (abstractC4518kM3121f == null) {
            AbstractC1440j1 abstractC1440j1M3135t = AbstractC1426f.m3135t(interfaceC1447m, 4);
            if (abstractC1440j1M3135t.mo3073B0() == abstractC4518k.f22174a) {
                abstractC1440j1M3135t = abstractC1440j1M3135t.f5813Y;
                AbstractC6405j.m14275c(abstractC1440j1M3135t);
            }
            abstractC1440j1M3135t.mo3074O0(interfaceC7062nM15564q, (C8100b) c7763b.f32515b.f30698c);
            return;
        }
        C10629d c10629d = null;
        while (abstractC4518kM3121f != null) {
            if (abstractC4518kM3121f instanceof InterfaceC1453o) {
                InterfaceC1453o interfaceC1453o = (InterfaceC1453o) abstractC4518kM3121f;
                C8100b c8100b = (C8100b) c7763b.f32515b.f30698c;
                AbstractC1440j1 abstractC1440j1M3135t2 = AbstractC1426f.m3135t(interfaceC1453o, 4);
                long jM21910b = AbstractC12396fa.m21910b(abstractC1440j1M3135t2.f106c);
                C1433h0 c1433h0 = abstractC1440j1M3135t2.f5812X;
                c1433h0.getClass();
                ((C3790r) AbstractC1442k0.m3248a(c1433h0)).getSharedDrawScope().m3205d(interfaceC7062nM15564q, jM21910b, abstractC1440j1M3135t2, interfaceC1453o, c8100b);
            } else if ((abstractC4518kM3121f.f22176c & 4) != 0 && (abstractC4518kM3121f instanceof AbstractC1450n)) {
                int i12 = 0;
                for (AbstractC4518k abstractC4518k2 = ((AbstractC1450n) abstractC4518kM3121f).f5839V1; abstractC4518k2 != null; abstractC4518k2 = abstractC4518k2.f22179f) {
                    if ((abstractC4518k2.f22176c & 4) != 0) {
                        i12++;
                        if (i12 == 1) {
                            abstractC4518kM3121f = abstractC4518k2;
                        } else {
                            if (c10629d == null) {
                                c10629d = new C10629d(new AbstractC4518k[16]);
                            }
                            if (abstractC4518kM3121f != null) {
                                c10629d.m19930b(abstractC4518kM3121f);
                                abstractC4518kM3121f = null;
                            }
                            c10629d.m19930b(abstractC4518k2);
                        }
                    }
                }
                if (i12 == 1) {
                }
            }
            abstractC4518kM3121f = AbstractC1426f.m3121f(c10629d);
        }
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: b */
    public final float mo122b() {
        return this.f5805a.mo122b();
    }

    @Override // p333o1.InterfaceC7765d
    /* JADX INFO: renamed from: c */
    public final long mo3204c() {
        return this.f5805a.mo3204c();
    }

    /* JADX INFO: renamed from: d */
    public final void m3205d(InterfaceC7062n interfaceC7062n, long j11, AbstractC1440j1 abstractC1440j1, InterfaceC1453o interfaceC1453o, C8100b c8100b) {
        InterfaceC1453o interfaceC1453o2 = this.f5806b;
        this.f5806b = interfaceC1453o;
        EnumC10649j enumC10649j = abstractC1440j1.f5812X.f5757j2;
        C7763b c7763b = this.f5805a;
        C7238b c7238b = c7763b.f32515b;
        C7762a c7762a = ((C7763b) c7238b.f30699d).f32514a;
        InterfaceC10641b interfaceC10641b = c7762a.f32510a;
        EnumC10649j enumC10649j2 = c7762a.f32511b;
        InterfaceC7062n interfaceC7062nM15564q = c7238b.m15564q();
        C7238b c7238b2 = c7763b.f32515b;
        long jM15570w = c7238b2.m15570w();
        C8100b c8100b2 = (C8100b) c7238b2.f30698c;
        c7238b2.m15548I(abstractC1440j1);
        c7238b2.m15549J(enumC10649j);
        c7238b2.m15547H(interfaceC7062n);
        c7238b2.m15550K(j11);
        c7238b2.f30698c = c8100b;
        interfaceC7062n.save();
        try {
            interfaceC1453o.mo3088a(this);
            interfaceC7062n.mo15256n();
            c7238b2.m15548I(interfaceC10641b);
            c7238b2.m15549J(enumC10649j2);
            c7238b2.m15547H(interfaceC7062nM15564q);
            c7238b2.m15550K(jM15570w);
            c7238b2.f30698c = c8100b2;
            this.f5806b = interfaceC1453o2;
        } catch (Throwable th2) {
            interfaceC7062n.mo15256n();
            c7238b2.m15548I(interfaceC10641b);
            c7238b2.m15549J(enumC10649j2);
            c7238b2.m15547H(interfaceC7062nM15564q);
            c7238b2.m15550K(jM15570w);
            c7238b2.f30698c = c8100b2;
            throw th2;
        }
    }

    public final EnumC10649j getLayoutDirection() {
        return this.f5805a.f32514a.f32511b;
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: j */
    public final long mo123j(float f11) {
        return this.f5805a.mo123j(f11);
    }

    @Override // p333o1.InterfaceC7765d
    /* JADX INFO: renamed from: k */
    public final void mo3206k(long j11, float f11, long j12, AbstractC7764c abstractC7764c) {
        this.f5805a.mo3206k(j11, f11, j12, abstractC7764c);
    }

    @Override // p333o1.InterfaceC7765d
    /* JADX INFO: renamed from: m */
    public final void mo3207m(C7047f c7047f, long j11, long j12, long j13, float f11, C7057k c7057k, int i11) {
        this.f5805a.mo3207m(c7047f, j11, j12, j13, f11, c7057k, i11);
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: o */
    public final float mo124o(long j11) {
        return this.f5805a.mo124o(j11);
    }

    @Override // p333o1.InterfaceC7765d
    /* JADX INFO: renamed from: s */
    public final void mo3208s(long j11, long j12, long j13, AbstractC7764c abstractC7764c, int i11) {
        this.f5805a.mo3208s(j11, j12, j13, abstractC7764c, i11);
    }

    @Override // p333o1.InterfaceC7765d
    /* JADX INFO: renamed from: u */
    public final void mo3209u(long j11, long j12, long j13, float f11) {
        this.f5805a.mo3209u(j11, j12, j13, f11);
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: y */
    public final long mo125y(float f11) {
        return this.f5805a.mo125y(f11);
    }
}
