package f00;

import b50.AbstractC1071k;
import d00.C3686b;
import d00.C3688d;
import e00.C4163b;
import java.io.IOException;
import p004a3.AbstractC0073a;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8786r;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.AbstractC8808z;
import p410qz.C8735a;
import p410qz.C8746d1;
import p410qz.C8783q;
import p410qz.C8796u0;
import p410qz.InterfaceC8750f;
import p410qz.InterfaceC8753g;
import p545x9.AbstractC11757i7;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: f00.s */
/* JADX INFO: loaded from: classes2.dex */
public final class C4500s extends AbstractC8774n implements InterfaceC8750f {

    /* JADX INFO: renamed from: a */
    public final InterfaceC8753g f22123a;

    /* JADX INFO: renamed from: b */
    public final int f22124b;

    public C4500s(int i11, AbstractC8774n abstractC8774n) {
        this.f22123a = abstractC8774n;
        this.f22124b = i11;
    }

    /* JADX INFO: renamed from: q */
    public static C4500s m11921q(Object obj) {
        AbstractC8808z abstractC8808zM18055D;
        if (obj == null || (obj instanceof C4500s)) {
            return (C4500s) obj;
        }
        if (!(obj instanceof AbstractC8808z)) {
            if (!(obj instanceof byte[])) {
                throw new IllegalArgumentException("unknown object in getInstance: ".concat(obj.getClass().getName()));
            }
            try {
                return m11921q(AbstractC8792t.m18030y((byte[]) obj));
            } catch (IOException unused) {
                throw new IllegalArgumentException("unable to parse encoded general name");
            }
        }
        AbstractC8808z abstractC8808z = (AbstractC8808z) obj;
        int i11 = abstractC8808z.f36750c;
        int i12 = abstractC8808z.f36749b;
        if (i12 == 128) {
            C8735a c8735a = AbstractC8801w.f36739b;
            int i13 = 0;
            switch (i11) {
                case 0:
                case 3:
                    AbstractC8792t abstractC8792tM18058C = abstractC8808z.m18058C(false, c8735a);
                    c8735a.m2700J0(abstractC8792tM18058C);
                    return new C4500s(i11, (AbstractC8801w) abstractC8792tM18058C);
                case 1:
                case 2:
                case 6:
                    C8735a c8735a2 = C8796u0.f36729b;
                    AbstractC8792t abstractC8792tM18058C2 = abstractC8808z.m18058C(false, c8735a2);
                    c8735a2.m2700J0(abstractC8792tM18058C2);
                    return new C4500s(i11, (C8796u0) abstractC8792tM18058C2);
                case 4:
                    C4163b c4163b = C3688d.f19784f;
                    c8735a.getClass();
                    AbstractC8792t abstractC8792tM18058C3 = abstractC8808z.m18058C(true, c8735a);
                    c8735a.m2700J0(abstractC8792tM18058C3);
                    return new C4500s(i11, C3688d.m10913q((AbstractC8801w) abstractC8792tM18058C3));
                case 5:
                    AbstractC8792t abstractC8792tM18058C4 = abstractC8808z.m18058C(false, c8735a);
                    c8735a.m2700J0(abstractC8792tM18058C4);
                    AbstractC8801w abstractC8801w = (AbstractC8801w) abstractC8792tM18058C4;
                    if (abstractC8801w != null) {
                        AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(abstractC8801w);
                        int size = abstractC8801wM18046D.size();
                        if (size < 1 || size > 2) {
                            throw new IllegalArgumentException(AbstractC8471a.m17545f(size, "Bad sequence size: "));
                        }
                        if (size > 0 && (abstractC8808zM18055D = AbstractC8808z.m18055D(abstractC8801wM18046D.mo18042F(0), 0)) != null) {
                            C3686b.m10908q(abstractC8808zM18055D);
                            i13 = 1;
                        }
                        int i14 = i13 + 1;
                        InterfaceC8753g interfaceC8753gMo18042F = abstractC8801wM18046D.mo18042F(i13);
                        if (interfaceC8753gMo18042F == null) {
                            throw new NullPointerException("'obj' cannot be null");
                        }
                        AbstractC8808z abstractC8808zM18056F = AbstractC8808z.m18056F(interfaceC8753gMo18042F);
                        int i15 = abstractC8808zM18056F.f36749b;
                        int i16 = abstractC8808zM18056F.f36750c;
                        if (i15 != 128 || i16 != 1) {
                            throw new IllegalArgumentException(AbstractC0073a.m162n("Expected ", AbstractC11757i7.m21071b(128, 1), " tag but found ", AbstractC11757i7.m21071b(abstractC8808zM18056F.f36749b, i16)));
                        }
                        C3686b.m10908q(abstractC8808zM18056F);
                        if (i14 != size) {
                            throw new IllegalArgumentException("Unexpected elements in sequence");
                        }
                    }
                    return new C4500s(i11, abstractC8801w);
                case 7:
                    C8735a c8735a3 = AbstractC8786r.f36712b;
                    AbstractC8792t abstractC8792tM18058C5 = abstractC8808z.m18058C(false, c8735a3);
                    c8735a3.m2700J0(abstractC8792tM18058C5);
                    return new C4500s(i11, (AbstractC8786r) abstractC8792tM18058C5);
                case 8:
                    C8735a c8735a4 = C8783q.f36698c;
                    AbstractC8792t abstractC8792tM18058C6 = abstractC8808z.m18058C(false, c8735a4);
                    c8735a4.m2700J0(abstractC8792tM18058C6);
                    return new C4500s(i11, (C8783q) abstractC8792tM18058C6);
            }
        }
        throw new IllegalArgumentException("unknown tag: " + AbstractC11757i7.m21071b(i12, i11));
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        int i11 = this.f22124b;
        return new C8746d1(i11 == 4, i11, this.f22123a);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0033  */
    public final String toString() {
        String strM2673a;
        StringBuilder sb2 = new StringBuilder();
        int i11 = this.f22124b;
        sb2.append(i11);
        sb2.append(": ");
        InterfaceC8753g interfaceC8753g = this.f22123a;
        if (i11 == 1 || i11 == 2) {
            strM2673a = AbstractC1071k.m2673a(C8796u0.m18041B(interfaceC8753g).f36730a);
            sb2.append(strM2673a);
        } else if (i11 == 4) {
            C3688d c3688dM10913q = C3688d.m10913q(interfaceC8753g);
            strM2673a = c3688dM10913q.f19787c.mo11567c(c3688dM10913q);
            sb2.append(strM2673a);
        } else if (i11 != 6) {
            sb2.append(interfaceC8753g.toString());
        } else {
            strM2673a = AbstractC1071k.m2673a(C8796u0.m18041B(interfaceC8753g).f36730a);
            sb2.append(strM2673a);
        }
        return sb2.toString();
    }

    public C4500s(C3688d c3688d) {
        this.f22123a = c3688d;
        this.f22124b = 4;
    }
}
