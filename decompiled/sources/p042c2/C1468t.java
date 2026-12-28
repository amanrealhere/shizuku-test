package p042c2;

import kotlin.jvm.internal.AbstractC6405j;
import p003a2.AbstractC0055s0;
import p003a2.C0040l;
import p003a2.InterfaceC0035i0;
import p004a3.C0080h;
import p492v0.C10629d;

/* JADX INFO: renamed from: c2.t */
/* JADX INFO: loaded from: classes.dex */
public final class C1468t extends AbstractC1478w0 {
    @Override // p003a2.InterfaceC0032h0
    /* JADX INFO: renamed from: R */
    public final int mo90R(int i11) {
        C0080h c0080hM3183s = this.f5963X.f5812X.m3183s();
        InterfaceC0035i0 interfaceC0035i0M257A = c0080hM3183s.m257A();
        C1433h0 c1433h0 = (C1433h0) c0080hM3183s.f202b;
        return interfaceC0035i0M257A.mo99f((AbstractC1440j1) c1433h0.f5763p2.f387d, c1433h0.m3177m(), i11);
    }

    @Override // p003a2.InterfaceC0032h0
    /* JADX INFO: renamed from: d */
    public final int mo91d(int i11) {
        C0080h c0080hM3183s = this.f5963X.f5812X.m3183s();
        InterfaceC0035i0 interfaceC0035i0M257A = c0080hM3183s.m257A();
        C1433h0 c1433h0 = (C1433h0) c0080hM3183s.f202b;
        return interfaceC0035i0M257A.mo100h((AbstractC1440j1) c1433h0.f5763p2.f387d, c1433h0.m3177m(), i11);
    }

    @Override // p042c2.AbstractC1475v0
    /* JADX INFO: renamed from: d0 */
    public final int mo3076d0(C0040l c0040l) {
        C1454o0 c1454o0 = this.f5963X.f5812X.f5764q2.f5927s;
        AbstractC6405j.m14275c(c1454o0);
        C1436i0 c1436i0 = c1454o0.f5854i2;
        if (!c1454o0.f5846M) {
            C1466s0 c1466s0 = c1454o0.f5861p2;
            if (c1466s0.f5911c == EnumC1421d0.LookaheadMeasuring) {
                c1436i0.f5791f = true;
                if (c1436i0.f5787b) {
                    c1466s0.f5916h = true;
                    c1466s0.f5917i = true;
                }
            } else {
                c1436i0.f5792g = true;
            }
        }
        C1468t c1468t = c1454o0.mo3070g().f5945B2;
        if (c1468t != null) {
            c1468t.f5949H = true;
        }
        c1454o0.mo3066H();
        C1468t c1468t2 = c1454o0.mo3070g().f5945B2;
        if (c1468t2 != null) {
            c1468t2.f5949H = false;
        }
        Integer num = (Integer) c1436i0.f5794i.get(c0040l);
        int iIntValue = num != null ? num.intValue() : Integer.MIN_VALUE;
        this.f5967i2.put(c0040l, Integer.valueOf(iIntValue));
        return iIntValue;
    }

    @Override // p042c2.AbstractC1478w0
    /* JADX INFO: renamed from: q0 */
    public final void mo3303q0() {
        C1454o0 c1454o0 = this.f5963X.f5812X.f5764q2.f5927s;
        AbstractC6405j.m14275c(c1454o0);
        c1454o0.m3272i0();
    }

    @Override // p003a2.InterfaceC0032h0
    /* JADX INFO: renamed from: w */
    public final int mo92w(int i11) {
        C0080h c0080hM3183s = this.f5963X.f5812X.m3183s();
        InterfaceC0035i0 interfaceC0035i0M257A = c0080hM3183s.m257A();
        C1433h0 c1433h0 = (C1433h0) c0080hM3183s.f202b;
        return interfaceC0035i0M257A.mo97b((AbstractC1440j1) c1433h0.f5763p2.f387d, c1433h0.m3177m(), i11);
    }

    @Override // p003a2.InterfaceC0032h0
    /* JADX INFO: renamed from: x */
    public final int mo93x(int i11) {
        C0080h c0080hM3183s = this.f5963X.f5812X.m3183s();
        InterfaceC0035i0 interfaceC0035i0M257A = c0080hM3183s.m257A();
        C1433h0 c1433h0 = (C1433h0) c0080hM3183s.f202b;
        return interfaceC0035i0M257A.mo98d((AbstractC1440j1) c1433h0.f5763p2.f387d, c1433h0.m3177m(), i11);
    }

    @Override // p003a2.InterfaceC0032h0
    /* JADX INFO: renamed from: z */
    public final AbstractC0055s0 mo94z(long j11) {
        m135c0(j11);
        AbstractC1440j1 abstractC1440j1 = this.f5963X;
        C10629d c10629dM3187w = abstractC1440j1.f5812X.m3187w();
        int i11 = c10629dM3187w.f42457c;
        if (i11 > 0) {
            Object[] objArr = c10629dM3187w.f42455a;
            int i12 = 0;
            do {
                C1454o0 c1454o0 = ((C1433h0) objArr[i12]).f5764q2.f5927s;
                AbstractC6405j.m14275c(c1454o0);
                c1454o0.f5845L = EnumC1427f0.NotUsed;
                i12++;
            } while (i12 < i11);
        }
        C1433h0 c1433h0 = abstractC1440j1.f5812X;
        AbstractC1478w0.m3315p0(this, c1433h0.f5745V1.mo56a(this, c1433h0.m3177m(), j11));
        return this;
    }
}
