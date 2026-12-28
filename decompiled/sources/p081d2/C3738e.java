package p081d2;

import java.util.ArrayList;
import kotlin.jvm.internal.AbstractC6405j;
import p080d1.C3705k;
import p208i2.C5616m;
import p256k2.C6296j;
import p256k2.C6312z;
import p275l2.C6544u;
import p467u2.EnumC10005f;
import p522w9.AbstractC11339uc;

/* JADX INFO: renamed from: d2.e */
/* JADX INFO: loaded from: classes.dex */
public final class C3738e extends AbstractC3726b {

    /* JADX INFO: renamed from: f */
    public static C3738e f19961f;

    /* JADX INFO: renamed from: g */
    public static final EnumC10005f f19962g = EnumC10005f.Rtl;

    /* JADX INFO: renamed from: h */
    public static final EnumC10005f f19963h = EnumC10005f.Ltr;

    /* JADX INFO: renamed from: d */
    public C6312z f19964d;

    /* JADX INFO: renamed from: e */
    public C5616m f19965e;

    @Override // p081d2.AbstractC3726b
    /* JADX INFO: renamed from: j */
    public final int[] mo11019j(int i11) {
        int iM14141b;
        if (m11025p().length() <= 0 || i11 >= m11025p().length()) {
            return null;
        }
        try {
            C5616m c5616m = this.f19965e;
            if (c5616m == null) {
                AbstractC6405j.m14283k("node");
                throw null;
            }
            int iRound = Math.round(c5616m.m13129e().m14530b());
            if (i11 <= 0) {
                i11 = 0;
            }
            C6312z c6312z = this.f19964d;
            if (c6312z == null) {
                AbstractC6405j.m14283k("layoutResult");
                throw null;
            }
            int iM14140a = c6312z.m14140a(i11);
            C6312z c6312z2 = this.f19964d;
            if (c6312z2 == null) {
                AbstractC6405j.m14283k("layoutResult");
                throw null;
            }
            float fM14143d = c6312z2.m14143d(iM14140a) + iRound;
            C6312z c6312z3 = this.f19964d;
            if (c6312z3 == null) {
                AbstractC6405j.m14283k("layoutResult");
                throw null;
            }
            if (c6312z3 == null) {
                AbstractC6405j.m14283k("layoutResult");
                throw null;
            }
            if (fM14143d < c6312z3.m14143d(c6312z3.f27916b.f19836b - 1)) {
                C6312z c6312z4 = this.f19964d;
                if (c6312z4 == null) {
                    AbstractC6405j.m14283k("layoutResult");
                    throw null;
                }
                iM14141b = c6312z4.m14141b(fM14143d);
            } else {
                C6312z c6312z5 = this.f19964d;
                if (c6312z5 == null) {
                    AbstractC6405j.m14283k("layoutResult");
                    throw null;
                }
                iM14141b = c6312z5.f27916b.f19836b;
            }
            return m11024o(i11, m11041z(iM14141b - 1, f19963h) + 1);
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    @Override // p081d2.AbstractC3726b
    /* JADX INFO: renamed from: x */
    public final int[] mo11033x(int i11) {
        int iM14141b;
        if (m11025p().length() <= 0 || i11 <= 0) {
            return null;
        }
        try {
            C5616m c5616m = this.f19965e;
            if (c5616m == null) {
                AbstractC6405j.m14283k("node");
                throw null;
            }
            int iRound = Math.round(c5616m.m13129e().m14530b());
            int length = m11025p().length();
            if (length <= i11) {
                i11 = length;
            }
            C6312z c6312z = this.f19964d;
            if (c6312z == null) {
                AbstractC6405j.m14283k("layoutResult");
                throw null;
            }
            int iM14140a = c6312z.m14140a(i11);
            C6312z c6312z2 = this.f19964d;
            if (c6312z2 == null) {
                AbstractC6405j.m14283k("layoutResult");
                throw null;
            }
            float fM14143d = c6312z2.m14143d(iM14140a) - iRound;
            if (fM14143d > 0.0f) {
                C6312z c6312z3 = this.f19964d;
                if (c6312z3 == null) {
                    AbstractC6405j.m14283k("layoutResult");
                    throw null;
                }
                iM14141b = c6312z3.m14141b(fM14143d);
            } else {
                iM14141b = 0;
            }
            if (i11 == m11025p().length() && iM14141b < iM14140a) {
                iM14141b++;
            }
            return m11024o(m11041z(iM14141b, f19962g), i11);
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: z */
    public final int m11041z(int i11, EnumC10005f enumC10005f) {
        C6312z c6312z = this.f19964d;
        if (c6312z == null) {
            AbstractC6405j.m14283k("layoutResult");
            throw null;
        }
        int iM14142c = c6312z.m14142c(i11);
        C6312z c6312z2 = this.f19964d;
        if (c6312z2 == null) {
            AbstractC6405j.m14283k("layoutResult");
            throw null;
        }
        if (enumC10005f != c6312z2.m14144e(iM14142c)) {
            C6312z c6312z3 = this.f19964d;
            if (c6312z3 != null) {
                return c6312z3.m14142c(i11);
            }
            AbstractC6405j.m14283k("layoutResult");
            throw null;
        }
        C6312z c6312z4 = this.f19964d;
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
