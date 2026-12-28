package p081d2;

import java.util.ArrayList;
import kotlin.jvm.internal.AbstractC6405j;
import p080d1.C3705k;
import p256k2.C6296j;
import p256k2.C6312z;
import p275l2.C6544u;
import p467u2.EnumC10005f;
import p522w9.AbstractC11339uc;

/* JADX INFO: renamed from: d2.d */
/* JADX INFO: loaded from: classes.dex */
public final class C3734d extends AbstractC3726b {

    /* JADX INFO: renamed from: e */
    public static C3734d f19953e;

    /* JADX INFO: renamed from: f */
    public static final EnumC10005f f19954f = EnumC10005f.Rtl;

    /* JADX INFO: renamed from: g */
    public static final EnumC10005f f19955g = EnumC10005f.Ltr;

    /* JADX INFO: renamed from: d */
    public C6312z f19956d;

    @Override // p081d2.AbstractC3726b
    /* JADX INFO: renamed from: j */
    public final int[] mo11019j(int i11) {
        int iM14140a;
        if (m11025p().length() <= 0 || i11 >= m11025p().length()) {
            return null;
        }
        EnumC10005f enumC10005f = f19954f;
        if (i11 < 0) {
            C6312z c6312z = this.f19956d;
            if (c6312z == null) {
                AbstractC6405j.m14283k("layoutResult");
                throw null;
            }
            iM14140a = c6312z.m14140a(0);
        } else {
            C6312z c6312z2 = this.f19956d;
            if (c6312z2 == null) {
                AbstractC6405j.m14283k("layoutResult");
                throw null;
            }
            int iM14140a2 = c6312z2.m14140a(i11);
            iM14140a = m11040z(iM14140a2, enumC10005f) == i11 ? iM14140a2 : iM14140a2 + 1;
        }
        C6312z c6312z3 = this.f19956d;
        if (c6312z3 == null) {
            AbstractC6405j.m14283k("layoutResult");
            throw null;
        }
        if (iM14140a >= c6312z3.f27916b.f19836b) {
            return null;
        }
        return m11024o(m11040z(iM14140a, enumC10005f), m11040z(iM14140a, f19955g) + 1);
    }

    @Override // p081d2.AbstractC3726b
    /* JADX INFO: renamed from: x */
    public final int[] mo11033x(int i11) {
        int iM14140a;
        if (m11025p().length() <= 0 || i11 <= 0) {
            return null;
        }
        int length = m11025p().length();
        EnumC10005f enumC10005f = f19955g;
        if (i11 > length) {
            C6312z c6312z = this.f19956d;
            if (c6312z == null) {
                AbstractC6405j.m14283k("layoutResult");
                throw null;
            }
            iM14140a = c6312z.m14140a(m11025p().length());
        } else {
            C6312z c6312z2 = this.f19956d;
            if (c6312z2 == null) {
                AbstractC6405j.m14283k("layoutResult");
                throw null;
            }
            int iM14140a2 = c6312z2.m14140a(i11);
            iM14140a = m11040z(iM14140a2, enumC10005f) + 1 == i11 ? iM14140a2 : iM14140a2 - 1;
        }
        if (iM14140a < 0) {
            return null;
        }
        return m11024o(m11040z(iM14140a, f19954f), m11040z(iM14140a, enumC10005f) + 1);
    }

    /* JADX INFO: renamed from: z */
    public final int m11040z(int i11, EnumC10005f enumC10005f) {
        C6312z c6312z = this.f19956d;
        if (c6312z == null) {
            AbstractC6405j.m14283k("layoutResult");
            throw null;
        }
        int iM14142c = c6312z.m14142c(i11);
        C6312z c6312z2 = this.f19956d;
        if (c6312z2 == null) {
            AbstractC6405j.m14283k("layoutResult");
            throw null;
        }
        if (enumC10005f != c6312z2.m14144e(iM14142c)) {
            C6312z c6312z3 = this.f19956d;
            if (c6312z3 != null) {
                return c6312z3.m14142c(i11);
            }
            AbstractC6405j.m14283k("layoutResult");
            throw null;
        }
        C6312z c6312z4 = this.f19956d;
        if (c6312z4 == null) {
            AbstractC6405j.m14283k("layoutResult");
            throw null;
        }
        C3705k c3705k = c6312z4.f27916b;
        c3705k.m10953h(i11);
        ArrayList arrayList = (ArrayList) c3705k.f19839e;
        C6296j c6296j = (C6296j) arrayList.get(AbstractC11339uc.m20582b(i11, arrayList));
        return (((C6544u) c6296j.f27794a.f22185d).m14583e(i11 - c6296j.f27797d) + c6296j.f27795b) - 1;
    }
}
