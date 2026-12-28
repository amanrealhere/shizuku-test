package p256k2;

import f10.C4522a;
import java.util.ArrayList;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p004a3.AbstractC0073a;
import p010a9.C0179d;
import p080d1.C3705k;
import p275l2.C6544u;
import p467u2.EnumC10005f;
import p474u9.AbstractC10177l0;
import p494v2.C10648i;
import p522w9.AbstractC11339uc;

/* JADX INFO: renamed from: k2.z */
/* JADX INFO: loaded from: classes.dex */
public final class C6312z {

    /* JADX INFO: renamed from: a */
    public final C6311y f27915a;

    /* JADX INFO: renamed from: b */
    public final C3705k f27916b;

    /* JADX INFO: renamed from: c */
    public final long f27917c;

    /* JADX INFO: renamed from: d */
    public final float f27918d;

    /* JADX INFO: renamed from: e */
    public final float f27919e;

    /* JADX INFO: renamed from: f */
    public final ArrayList f27920f;

    public C6312z(C6311y c6311y, C3705k c3705k, long j11) {
        this.f27915a = c6311y;
        this.f27916b = c3705k;
        this.f27917c = j11;
        ArrayList arrayList = (ArrayList) c3705k.f19839e;
        float fM14581c = 0.0f;
        this.f27918d = arrayList.isEmpty() ? 0.0f : ((C6544u) ((C6296j) arrayList.get(0)).f27794a.f22185d).m14581c(0);
        if (!arrayList.isEmpty()) {
            C6296j c6296j = (C6296j) AbstractC7332o.m15729Q(arrayList);
            C6544u c6544u = (C6544u) c6296j.f27794a.f22185d;
            fM14581c = c6544u.m14581c(c6544u.f28657e - 1) + c6296j.f27799f;
        }
        this.f27919e = fM14581c;
        this.f27920f = (ArrayList) c3705k.f19838d;
    }

    /* JADX INFO: renamed from: a */
    public final int m14140a(int i11) {
        int iM20581a;
        C3705k c3705k = this.f27916b;
        ArrayList arrayList = (ArrayList) c3705k.f19839e;
        if (i11 >= ((C6285c) ((C0179d) c3705k.f19837c).f523b).f27776a.length()) {
            iM20581a = AbstractC7333p.m15778h(arrayList);
        } else {
            iM20581a = i11 < 0 ? 0 : AbstractC11339uc.m20581a(i11, arrayList);
        }
        C6296j c6296j = (C6296j) arrayList.get(iM20581a);
        return ((C6544u) c6296j.f27794a.f22185d).f28656d.getLineForOffset(c6296j.m14132a(i11)) + c6296j.f27797d;
    }

    /* JADX INFO: renamed from: b */
    public final int m14141b(float f11) {
        byte b9;
        ArrayList arrayList = (ArrayList) this.f27916b.f19839e;
        int iM15778h = 0;
        if (f11 > 0.0f) {
            if (f11 < ((C6296j) AbstractC7332o.m15729Q(arrayList)).f27800g) {
                int size = arrayList.size() - 1;
                int i11 = 0;
                while (true) {
                    if (i11 > size) {
                        iM15778h = -(i11 + 1);
                        break;
                    }
                    int i12 = (i11 + size) >>> 1;
                    C6296j c6296j = (C6296j) arrayList.get(i12);
                    if (c6296j.f27799f > f11) {
                        b9 = 1;
                    } else {
                        b9 = c6296j.f27800g <= f11 ? (byte) -1 : (byte) 0;
                    }
                    if (b9 >= 0) {
                        if (b9 <= 0) {
                            iM15778h = i12;
                            break;
                        }
                        size = i12 - 1;
                    } else {
                        i11 = i12 + 1;
                    }
                }
            } else {
                iM15778h = AbstractC7333p.m15778h(arrayList);
            }
        }
        C6296j c6296j2 = (C6296j) arrayList.get(iM15778h);
        int i13 = c6296j2.f27796c;
        int i14 = c6296j2.f27797d;
        if (i13 - c6296j2.f27795b == 0) {
            return i14;
        }
        C4522a c4522a = c6296j2.f27794a;
        float f12 = f11 - c6296j2.f27799f;
        C6544u c6544u = (C6544u) c4522a.f22185d;
        return c6544u.f28656d.getLineForVertical(((int) f12) - c6544u.f28658f) + i14;
    }

    /* JADX INFO: renamed from: c */
    public final int m14142c(int i11) {
        C3705k c3705k = this.f27916b;
        c3705k.m10953h(i11);
        ArrayList arrayList = (ArrayList) c3705k.f19839e;
        C6296j c6296j = (C6296j) arrayList.get(AbstractC11339uc.m20582b(i11, arrayList));
        C4522a c4522a = c6296j.f27794a;
        return ((C6544u) c4522a.f22185d).f28656d.getLineStart(i11 - c6296j.f27797d) + c6296j.f27795b;
    }

    /* JADX INFO: renamed from: d */
    public final float m14143d(int i11) {
        C3705k c3705k = this.f27916b;
        c3705k.m10953h(i11);
        ArrayList arrayList = (ArrayList) c3705k.f19839e;
        C6296j c6296j = (C6296j) arrayList.get(AbstractC11339uc.m20582b(i11, arrayList));
        C4522a c4522a = c6296j.f27794a;
        return ((C6544u) c4522a.f22185d).m14584f(i11 - c6296j.f27797d) + c6296j.f27799f;
    }

    /* JADX INFO: renamed from: e */
    public final EnumC10005f m14144e(int i11) {
        C3705k c3705k = this.f27916b;
        ArrayList arrayList = (ArrayList) c3705k.f19839e;
        C0179d c0179d = (C0179d) c3705k.f19837c;
        if (i11 < 0 || i11 > ((C6285c) c0179d.f523b).f27776a.length()) {
            StringBuilder sbM19444j = AbstractC10177l0.m19444j(i11, "offset(", ") is out of bounds [0, ");
            sbM19444j.append(((C6285c) c0179d.f523b).f27776a.length());
            sbM19444j.append(']');
            throw new IllegalArgumentException(sbM19444j.toString().toString());
        }
        C6296j c6296j = (C6296j) arrayList.get(i11 == ((C6285c) ((C0179d) c3705k.f19837c).f523b).f27776a.length() ? AbstractC7333p.m15778h(arrayList) : AbstractC11339uc.m20581a(i11, arrayList));
        C4522a c4522a = c6296j.f27794a;
        int iM14132a = c6296j.m14132a(i11);
        C6544u c6544u = (C6544u) c4522a.f22185d;
        return c6544u.f28656d.getParagraphDirection(c6544u.f28656d.getLineForOffset(iM14132a)) == 1 ? EnumC10005f.Ltr : EnumC10005f.Rtl;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6312z)) {
            return false;
        }
        C6312z c6312z = (C6312z) obj;
        return AbstractC6405j.m14274b(this.f27915a, c6312z.f27915a) && this.f27916b.equals(c6312z.f27916b) && C10648i.m19975a(this.f27917c, c6312z.f27917c) && this.f27918d == c6312z.f27918d && this.f27919e == c6312z.f27919e && AbstractC6405j.m14274b(this.f27920f, c6312z.f27920f);
    }

    public final int hashCode() {
        return this.f27920f.hashCode() + AbstractC0073a.m149a(this.f27919e, AbstractC0073a.m149a(this.f27918d, AbstractC0073a.m153e((this.f27916b.hashCode() + (this.f27915a.hashCode() * 31)) * 31, this.f27917c, 31), 31), 31);
    }

    public final String toString() {
        return "TextLayoutResult(layoutInput=" + this.f27915a + ", multiParagraph=" + this.f27916b + ", size=" + ((Object) C10648i.m19976b(this.f27917c)) + ", firstBaseline=" + this.f27918d + ", lastBaseline=" + this.f27919e + ", placeholderRects=" + this.f27920f + ')';
    }
}
