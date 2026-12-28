package p163g0;

import com.google.protobuf.EnumC1814f0;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7340w;
import p003a2.AbstractC0055s0;
import p003a2.InterfaceC0032h0;
import p003a2.InterfaceC0035i0;
import p003a2.InterfaceC0037j0;
import p003a2.InterfaceC0039k0;
import p003a2.InterfaceC0042m;
import p135f1.C4510c;
import p474u9.AbstractC10109e9;
import p494v2.C10640a;
import p500v9.AbstractC10735g;
import p578y9.AbstractC12324ba;

/* JADX INFO: renamed from: g0.s0 */
/* JADX INFO: loaded from: classes.dex */
public final class C4982s0 implements InterfaceC0035i0, InterfaceC4974o0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC4952e f23548a;

    /* JADX INFO: renamed from: b */
    public final C4510c f23549b;

    public C4982s0(InterfaceC4952e interfaceC4952e, C4510c c4510c) {
        this.f23548a = interfaceC4952e;
        this.f23549b = c4510c;
    }

    @Override // p003a2.InterfaceC0035i0
    /* JADX INFO: renamed from: a */
    public final InterfaceC0037j0 mo56a(InterfaceC0039k0 interfaceC0039k0, List list, long j11) {
        return AbstractC10735g.m20067a(this, C10640a.m19967j(j11), C10640a.m19966i(j11), C10640a.m19965h(j11), C10640a.m19964g(j11), interfaceC0039k0.mo119T(this.f23548a.mo12384a()), interfaceC0039k0, list, new AbstractC0055s0[list.size()], list.size());
    }

    @Override // p003a2.InterfaceC0035i0
    /* JADX INFO: renamed from: b */
    public final int mo97b(InterfaceC0042m interfaceC0042m, List list, int i11) {
        int iMo119T = interfaceC0042m.mo119T(this.f23548a.mo12384a());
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
            int iMo92w = interfaceC0032h0.mo92w(i11);
            if (fM19351b == 0.0f) {
                i12 += iMo92w;
            } else if (fM19351b > 0.0f) {
                f11 += fM19351b;
                iMax = Math.max(iMax, Math.round(iMo92w / fM19351b));
            }
        }
        return ((list.size() - 1) * iMo119T) + Math.round(iMax * f11) + i12;
    }

    @Override // p163g0.InterfaceC4974o0
    /* JADX INFO: renamed from: c */
    public final int mo12403c(AbstractC0055s0 abstractC0055s0) {
        return abstractC0055s0.f104a;
    }

    @Override // p003a2.InterfaceC0035i0
    /* JADX INFO: renamed from: d */
    public final int mo98d(InterfaceC0042m interfaceC0042m, List list, int i11) {
        int iMo119T = interfaceC0042m.mo119T(this.f23548a.mo12384a());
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
            int iMo93x = interfaceC0032h0.mo93x(i11);
            if (fM19351b == 0.0f) {
                i12 += iMo93x;
            } else if (fM19351b > 0.0f) {
                f11 += fM19351b;
                iMax = Math.max(iMax, Math.round(iMo93x / fM19351b));
            }
        }
        return ((list.size() - 1) * iMo119T) + Math.round(iMax * f11) + i12;
    }

    @Override // p163g0.InterfaceC4974o0
    /* JADX INFO: renamed from: e */
    public final long mo12404e(int i11, int i12, int i13, boolean z9) {
        if (!z9) {
            return AbstractC12324ba.m21846a(i11, i12, 0, i13);
        }
        int iMin = Math.min(i11, 262142);
        int iMin2 = EnumC1814f0.EDITION_MAX_VALUE;
        int iMin3 = i12 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i12, 262142);
        int iM21848c = AbstractC12324ba.m21848c(iMin3 == Integer.MAX_VALUE ? iMin : iMin3);
        if (i13 != Integer.MAX_VALUE) {
            iMin2 = Math.min(iM21848c, i13);
        }
        return AbstractC12324ba.m21846a(iMin, iMin3, Math.min(iM21848c, 0), iMin2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4982s0)) {
            return false;
        }
        C4982s0 c4982s0 = (C4982s0) obj;
        return AbstractC6405j.m14274b(this.f23548a, c4982s0.f23548a) && this.f23549b.equals(c4982s0.f23549b);
    }

    @Override // p003a2.InterfaceC0035i0
    /* JADX INFO: renamed from: f */
    public final int mo99f(InterfaceC0042m interfaceC0042m, List list, int i11) {
        int iMo119T = interfaceC0042m.mo119T(this.f23548a.mo12384a());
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
                int iMin2 = Math.min(interfaceC0032h0.mo93x(EnumC1814f0.EDITION_MAX_VALUE), i11 == Integer.MAX_VALUE ? Integer.MAX_VALUE : i11 - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, interfaceC0032h0.mo90R(iMin2));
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
                iMax = Math.max(iMax, interfaceC0032h1.mo90R(iRound != Integer.MAX_VALUE ? Math.round(iRound * fM19351b2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    @Override // p163g0.InterfaceC4974o0
    /* JADX INFO: renamed from: g */
    public final int mo12405g(AbstractC0055s0 abstractC0055s0) {
        return abstractC0055s0.f105b;
    }

    @Override // p003a2.InterfaceC0035i0
    /* JADX INFO: renamed from: h */
    public final int mo100h(InterfaceC0042m interfaceC0042m, List list, int i11) {
        int iMo119T = interfaceC0042m.mo119T(this.f23548a.mo12384a());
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
                int iMin2 = Math.min(interfaceC0032h0.mo93x(EnumC1814f0.EDITION_MAX_VALUE), i11 == Integer.MAX_VALUE ? Integer.MAX_VALUE : i11 - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, interfaceC0032h0.mo91d(iMin2));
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
                iMax = Math.max(iMax, interfaceC0032h1.mo91d(iRound != Integer.MAX_VALUE ? Math.round(iRound * fM19351b2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    public final int hashCode() {
        return Float.hashCode(this.f23549b.f22159a) + (this.f23548a.hashCode() * 31);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p163g0.InterfaceC4974o0
    /* JADX INFO: renamed from: i */
    public final InterfaceC0037j0 mo12406i(AbstractC0055s0[] abstractC0055s0Arr, InterfaceC0039k0 interfaceC0039k0, int[] iArr, int i11, int i12) {
        return interfaceC0039k0.mo109U(i11, i12, C7340w.f30922a, new C4980r0(abstractC0055s0Arr, this, i12, iArr, 0));
    }

    @Override // p163g0.InterfaceC4974o0
    /* JADX INFO: renamed from: j */
    public final void mo12407j(int i11, InterfaceC0039k0 interfaceC0039k0, int[] iArr, int[] iArr2) {
        this.f23548a.mo12385b(interfaceC0039k0, i11, iArr, interfaceC0039k0.getLayoutDirection(), iArr2);
    }

    public final String toString() {
        return "RowMeasurePolicy(horizontalArrangement=" + this.f23548a + ", verticalAlignment=" + this.f23549b + ')';
    }
}
