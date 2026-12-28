package p333o1;

import p042c2.C1439j0;
import p274l1.AbstractC6516a;
import p274l1.C6518c;
import p274l1.C6521f;
import p299m1.AbstractC7044d0;
import p299m1.C7047f;
import p299m1.C7057k;
import p299m1.InterfaceC7042c0;
import p306m8.C7238b;
import p494v2.InterfaceC10641b;
import p522w9.AbstractC11304sd;

/* JADX INFO: renamed from: o1.d */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC7765d extends InterfaceC10641b {
    /* JADX INFO: renamed from: A */
    static /* synthetic */ void m16447A(InterfaceC7765d interfaceC7765d, long j11, float f11, long j12, AbstractC7764c abstractC7764c, int i11) {
        if ((i11 & 4) != 0) {
            j12 = interfaceC7765d.mo3202V();
        }
        long j13 = j12;
        if ((i11 & 16) != 0) {
            abstractC7764c = C7767f.f32519b;
        }
        interfaceC7765d.mo3206k(j11, f11, j13, abstractC7764c);
    }

    /* JADX INFO: renamed from: F */
    static long m16448F(long j11, long j12) {
        return AbstractC11304sd.m20561a(C6521f.m14539d(j11) - C6518c.m14522d(j12), C6521f.m14537b(j11) - C6518c.m14523e(j12));
    }

    /* JADX INFO: renamed from: L */
    static /* synthetic */ void m16449L(InterfaceC7765d interfaceC7765d, InterfaceC7042c0 interfaceC7042c0, AbstractC7044d0 abstractC7044d0, float f11, C7768g c7768g, int i11) {
        if ((i11 & 4) != 0) {
            f11 = 1.0f;
        }
        float f12 = f11;
        AbstractC7764c abstractC7764c = c7768g;
        if ((i11 & 8) != 0) {
            abstractC7764c = C7767f.f32519b;
        }
        interfaceC7765d.mo3199C(interfaceC7042c0, abstractC7044d0, f12, abstractC7764c, (i11 & 32) != 0 ? 3 : 0);
    }

    /* JADX INFO: renamed from: e0 */
    static void m16450e0(C1439j0 c1439j0, AbstractC7044d0 abstractC7044d0, long j11, long j12, long j13, AbstractC7764c abstractC7764c, int i11) {
        long j14 = (i11 & 2) != 0 ? 0L : j11;
        long jM16448F = (i11 & 4) != 0 ? m16448F(c1439j0.f5805a.mo3204c(), j14) : j12;
        AbstractC7764c abstractC7764c2 = (i11 & 32) != 0 ? C7767f.f32519b : abstractC7764c;
        C7763b c7763b = c1439j0.f5805a;
        c7763b.f32514a.f32512c.mo15253k(C6518c.m14522d(j14), C6518c.m14523e(j14), C6521f.m14539d(jM16448F) + C6518c.m14522d(j14), C6521f.m14537b(jM16448F) + C6518c.m14523e(j14), AbstractC6516a.m14514b(j13), AbstractC6516a.m14515c(j13), c7763b.m16445d(abstractC7044d0, abstractC7764c2, 1.0f, null, 3, 1));
    }

    /* JADX INFO: renamed from: p */
    static /* synthetic */ void m16451p(InterfaceC7765d interfaceC7765d, long j11, long j12, int i11) {
        if ((i11 & 4) != 0) {
            j12 = m16448F(interfaceC7765d.mo3204c(), 0L);
        }
        interfaceC7765d.mo3208s(j11, 0L, j12, C7767f.f32519b, (i11 & 64) != 0 ? 3 : 0);
    }

    /* JADX INFO: renamed from: t */
    static void m16452t(InterfaceC7765d interfaceC7765d, C7047f c7047f, long j11, long j12, float f11, C7057k c7057k, int i11, int i12) {
        interfaceC7765d.mo3207m(c7047f, 0L, j11, (i12 & 16) != 0 ? j11 : j12, (i12 & 32) != 0 ? 1.0f : f11, c7057k, (i12 & 512) != 0 ? 1 : i11);
    }

    /* JADX INFO: renamed from: C */
    void mo3199C(InterfaceC7042c0 interfaceC7042c0, AbstractC7044d0 abstractC7044d0, float f11, AbstractC7764c abstractC7764c, int i11);

    /* JADX INFO: renamed from: K */
    void mo3200K(InterfaceC7042c0 interfaceC7042c0, long j11, AbstractC7764c abstractC7764c);

    /* JADX INFO: renamed from: Q */
    C7238b mo3201Q();

    /* JADX INFO: renamed from: V */
    default long mo3202V() {
        return AbstractC11304sd.m20562b(mo3201Q().m15570w());
    }

    /* JADX INFO: renamed from: c */
    default long mo3204c() {
        return mo3201Q().m15570w();
    }

    /* JADX INFO: renamed from: k */
    void mo3206k(long j11, float f11, long j12, AbstractC7764c abstractC7764c);

    /* JADX INFO: renamed from: m */
    void mo3207m(C7047f c7047f, long j11, long j12, long j13, float f11, C7057k c7057k, int i11);

    /* JADX INFO: renamed from: s */
    void mo3208s(long j11, long j12, long j13, AbstractC7764c abstractC7764c, int i11);

    /* JADX INFO: renamed from: u */
    void mo3209u(long j11, long j12, long j13, float f11);
}
