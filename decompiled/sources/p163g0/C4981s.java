package p163g0;

import com.google.protobuf.EnumC1814f0;
import java.util.List;
import mu.C7340w;
import p003a2.AbstractC0055s0;
import p003a2.InterfaceC0032h0;
import p003a2.InterfaceC0035i0;
import p003a2.InterfaceC0037j0;
import p003a2.InterfaceC0039k0;
import p003a2.InterfaceC0042m;
import p135f1.C4509b;
import p474u9.AbstractC10109e9;
import p494v2.C10640a;
import p500v9.AbstractC10735g;
import p578y9.AbstractC12324ba;

/* JADX INFO: renamed from: g0.s */
/* JADX INFO: loaded from: classes.dex */
public final class C4981s implements InterfaceC0035i0, InterfaceC4974o0 {

    /* JADX INFO: renamed from: a */
    public final C4509b f23547a;

    public C4981s(C4509b c4509b) {
        C4949d c4949d = AbstractC4961i.f23486a;
        this.f23547a = c4509b;
    }

    @Override // p003a2.InterfaceC0035i0
    /* JADX INFO: renamed from: a */
    public final InterfaceC0037j0 mo56a(InterfaceC0039k0 interfaceC0039k0, List list, long j11) {
        int iM19966i = C10640a.m19966i(j11);
        int iM19967j = C10640a.m19967j(j11);
        int iM19964g = C10640a.m19964g(j11);
        int iM19965h = C10640a.m19965h(j11);
        C4949d c4949d = AbstractC4961i.f23486a;
        return AbstractC10735g.m20067a(this, iM19966i, iM19967j, iM19964g, iM19965h, interfaceC0039k0.mo119T(0), interfaceC0039k0, list, new AbstractC0055s0[list.size()], list.size());
    }

    @Override // p003a2.InterfaceC0035i0
    /* JADX INFO: renamed from: b */
    public final int mo97b(InterfaceC0042m interfaceC0042m, List list, int i11) {
        C4949d c4949d = AbstractC4961i.f23486a;
        int iMo119T = interfaceC0042m.mo119T(0);
        if (list.isEmpty()) {
            return 0;
        }
        int iMin = Math.min((list.size() - 1) * iMo119T, i11);
        int size = list.size();
        int iMax = 0;
        float f11 = 0.0f;
        for (int i12 = 0; i12 < size; i12++) {
            InterfaceC0032h0 interfaceC0032h0 = (InterfaceC0032h0) list.get(i12);
            float fM19351b = AbstractC10109e9.m19351b(AbstractC10109e9.m19350a(interfaceC0032h0));
            if (fM19351b == 0.0f) {
                int iMin2 = Math.min(interfaceC0032h0.mo91d(EnumC1814f0.EDITION_MAX_VALUE), i11 == Integer.MAX_VALUE ? Integer.MAX_VALUE : i11 - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, interfaceC0032h0.mo92w(iMin2));
            } else if (fM19351b > 0.0f) {
                f11 += fM19351b;
            }
        }
        int iRound = f11 == 0.0f ? 0 : i11 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(i11 - iMin, 0) / f11);
        int size2 = list.size();
        for (int i13 = 0; i13 < size2; i13++) {
            InterfaceC0032h0 interfaceC0032h1 = (InterfaceC0032h0) list.get(i13);
            float fM19351b2 = AbstractC10109e9.m19351b(AbstractC10109e9.m19350a(interfaceC0032h1));
            if (fM19351b2 > 0.0f) {
                iMax = Math.max(iMax, interfaceC0032h1.mo92w(iRound != Integer.MAX_VALUE ? Math.round(iRound * fM19351b2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    @Override // p163g0.InterfaceC4974o0
    /* JADX INFO: renamed from: c */
    public final int mo12403c(AbstractC0055s0 abstractC0055s0) {
        return abstractC0055s0.f105b;
    }

    @Override // p003a2.InterfaceC0035i0
    /* JADX INFO: renamed from: d */
    public final int mo98d(InterfaceC0042m interfaceC0042m, List list, int i11) {
        C4949d c4949d = AbstractC4961i.f23486a;
        int iMo119T = interfaceC0042m.mo119T(0);
        if (list.isEmpty()) {
            return 0;
        }
        int iMin = Math.min((list.size() - 1) * iMo119T, i11);
        int size = list.size();
        int iMax = 0;
        float f11 = 0.0f;
        for (int i12 = 0; i12 < size; i12++) {
            InterfaceC0032h0 interfaceC0032h0 = (InterfaceC0032h0) list.get(i12);
            float fM19351b = AbstractC10109e9.m19351b(AbstractC10109e9.m19350a(interfaceC0032h0));
            if (fM19351b == 0.0f) {
                int iMin2 = Math.min(interfaceC0032h0.mo91d(EnumC1814f0.EDITION_MAX_VALUE), i11 == Integer.MAX_VALUE ? Integer.MAX_VALUE : i11 - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, interfaceC0032h0.mo93x(iMin2));
            } else if (fM19351b > 0.0f) {
                f11 += fM19351b;
            }
        }
        int iRound = f11 == 0.0f ? 0 : i11 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(i11 - iMin, 0) / f11);
        int size2 = list.size();
        for (int i13 = 0; i13 < size2; i13++) {
            InterfaceC0032h0 interfaceC0032h1 = (InterfaceC0032h0) list.get(i13);
            float fM19351b2 = AbstractC10109e9.m19351b(AbstractC10109e9.m19350a(interfaceC0032h1));
            if (fM19351b2 > 0.0f) {
                iMax = Math.max(iMax, interfaceC0032h1.mo93x(iRound != Integer.MAX_VALUE ? Math.round(iRound * fM19351b2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    @Override // p163g0.InterfaceC4974o0
    /* JADX INFO: renamed from: e */
    public final long mo12404e(int i11, int i12, int i13, boolean z9) {
        if (!z9) {
            return AbstractC12324ba.m21846a(0, i13, i11, i12);
        }
        int iMin = Math.min(i11, 262142);
        int iMin2 = EnumC1814f0.EDITION_MAX_VALUE;
        int iMin3 = i12 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i12, 262142);
        int iM21848c = AbstractC12324ba.m21848c(iMin3 == Integer.MAX_VALUE ? iMin : iMin3);
        if (i13 != Integer.MAX_VALUE) {
            iMin2 = Math.min(iM21848c, i13);
        }
        return AbstractC12324ba.m21846a(Math.min(iM21848c, 0), iMin2, iMin, iMin3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4981s)) {
            return false;
        }
        C4981s c4981s = (C4981s) obj;
        Object obj2 = AbstractC4961i.f23488c;
        return obj2.equals(obj2) && this.f23547a.equals(c4981s.f23547a);
    }

    @Override // p003a2.InterfaceC0035i0
    /* JADX INFO: renamed from: f */
    public final int mo99f(InterfaceC0042m interfaceC0042m, List list, int i11) {
        C4949d c4949d = AbstractC4961i.f23486a;
        int iMo119T = interfaceC0042m.mo119T(0);
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int iMax = 0;
        int i12 = 0;
        float f11 = 0.0f;
        for (int i13 = 0; i13 < size; i13++) {
            InterfaceC0032h0 interfaceC0032h0 = (InterfaceC0032h0) list.get(i13);
            float fM19351b = AbstractC10109e9.m19351b(AbstractC10109e9.m19350a(interfaceC0032h0));
            int iMo90R = interfaceC0032h0.mo90R(i11);
            if (fM19351b == 0.0f) {
                i12 += iMo90R;
            } else if (fM19351b > 0.0f) {
                f11 += fM19351b;
                iMax = Math.max(iMax, Math.round(iMo90R / fM19351b));
            }
        }
        return ((list.size() - 1) * iMo119T) + Math.round(iMax * f11) + i12;
    }

    @Override // p163g0.InterfaceC4974o0
    /* JADX INFO: renamed from: g */
    public final int mo12405g(AbstractC0055s0 abstractC0055s0) {
        return abstractC0055s0.f104a;
    }

    @Override // p003a2.InterfaceC0035i0
    /* JADX INFO: renamed from: h */
    public final int mo100h(InterfaceC0042m interfaceC0042m, List list, int i11) {
        C4949d c4949d = AbstractC4961i.f23486a;
        int iMo119T = interfaceC0042m.mo119T(0);
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int iMax = 0;
        int i12 = 0;
        float f11 = 0.0f;
        for (int i13 = 0; i13 < size; i13++) {
            InterfaceC0032h0 interfaceC0032h0 = (InterfaceC0032h0) list.get(i13);
            float fM19351b = AbstractC10109e9.m19351b(AbstractC10109e9.m19350a(interfaceC0032h0));
            int iMo91d = interfaceC0032h0.mo91d(i11);
            if (fM19351b == 0.0f) {
                i12 += iMo91d;
            } else if (fM19351b > 0.0f) {
                f11 += fM19351b;
                iMax = Math.max(iMax, Math.round(iMo91d / fM19351b));
            }
        }
        return ((list.size() - 1) * iMo119T) + Math.round(iMax * f11) + i12;
    }

    public final int hashCode() {
        return Float.hashCode(this.f23547a.f22158a) + (AbstractC4961i.f23488c.hashCode() * 31);
    }

    @Override // p163g0.InterfaceC4974o0
    /* JADX INFO: renamed from: i */
    public final InterfaceC0037j0 mo12406i(AbstractC0055s0[] abstractC0055s0Arr, InterfaceC0039k0 interfaceC0039k0, int[] iArr, int i11, int i12) {
        return interfaceC0039k0.mo109U(i12, i11, C7340w.f30922a, new C4979r(abstractC0055s0Arr, this, i12, interfaceC0039k0, iArr));
    }

    @Override // p163g0.InterfaceC4974o0
    /* JADX INFO: renamed from: j */
    public final void mo12407j(int i11, InterfaceC0039k0 interfaceC0039k0, int[] iArr, int[] iArr2) {
        C4949d c4949d = AbstractC4961i.f23486a;
        AbstractC4961i.m12390b(iArr, iArr2, false);
    }

    public final String toString() {
        return "ColumnMeasurePolicy(verticalArrangement=" + AbstractC4961i.f23488c + ", horizontalAlignment=" + this.f23547a + ')';
    }
}
