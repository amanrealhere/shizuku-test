package f00;

import java.util.Enumeration;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.AbstractC8808z;
import p410qz.C8735a;
import p410qz.C8737a1;
import p410qz.C8746d1;
import p410qz.C8756h;
import p410qz.C8768l;
import p410qz.InterfaceC8753g;
import p545x9.AbstractC11757i7;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: f00.z */
/* JADX INFO: loaded from: classes2.dex */
public final class C4507z extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public C4502u[] f22141a;

    /* JADX INFO: renamed from: b */
    public C4502u[] f22142b;

    /* JADX INFO: renamed from: q */
    public static C4502u[] m11926q(AbstractC8801w abstractC8801w) {
        C4502u c4502u;
        AbstractC8792t abstractC8792tM18058C;
        if (abstractC8801w.size() < 1) {
            throw new IllegalArgumentException("sequence may not be empty");
        }
        int size = abstractC8801w.size();
        C4502u[] c4502uArr = new C4502u[size];
        for (int i11 = 0; i11 != size; i11++) {
            InterfaceC8753g interfaceC8753gMo18042F = abstractC8801w.mo18042F(i11);
            int i12 = C4502u.f22126d;
            if (interfaceC8753gMo18042F == null) {
                c4502u = null;
            } else if (interfaceC8753gMo18042F instanceof C4502u) {
                c4502u = (C4502u) interfaceC8753gMo18042F;
            } else {
                AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(interfaceC8753gMo18042F);
                C4502u c4502u2 = new C4502u();
                if (abstractC8801wM18046D.size() < 1) {
                    throw new IllegalArgumentException("sequence may not be empty");
                }
                c4502u2.f22127a = C4500s.m11921q(abstractC8801wM18046D.mo18042F(0));
                int size2 = abstractC8801wM18046D.size();
                if (size2 != 1) {
                    if (size2 == 2) {
                        AbstractC8808z abstractC8808zM18056F = AbstractC8808z.m18056F(abstractC8801wM18046D.mo18042F(1));
                        int i13 = abstractC8808zM18056F.f36750c;
                        if (i13 == 0) {
                            C8735a c8735a = C8768l.f36672c;
                            AbstractC11757i7.m21070a(abstractC8808zM18056F);
                            AbstractC8792t abstractC8792tM18058C2 = abstractC8808zM18056F.m18058C(false, c8735a);
                            c8735a.m2700J0(abstractC8792tM18058C2);
                            c4502u2.f22128b = (C8768l) abstractC8792tM18058C2;
                        } else {
                            if (i13 != 1) {
                                throw new IllegalArgumentException("Bad tag number: " + abstractC8808zM18056F.f36750c);
                            }
                            C8735a c8735a2 = C8768l.f36672c;
                            AbstractC11757i7.m21070a(abstractC8808zM18056F);
                            abstractC8792tM18058C = abstractC8808zM18056F.m18058C(false, c8735a2);
                            c8735a2.m2700J0(abstractC8792tM18058C);
                        }
                    } else {
                        if (size2 != 3) {
                            throw new IllegalArgumentException(AbstractC8471a.m17552m(abstractC8801wM18046D, new StringBuilder("Bad sequence size: ")));
                        }
                        AbstractC8808z abstractC8808zM18056F2 = AbstractC8808z.m18056F(abstractC8801wM18046D.mo18042F(1));
                        if (abstractC8808zM18056F2.f36750c != 0) {
                            throw new IllegalArgumentException("Bad tag number for 'minimum': " + abstractC8808zM18056F2.f36750c);
                        }
                        C8735a c8735a3 = C8768l.f36672c;
                        AbstractC11757i7.m21070a(abstractC8808zM18056F2);
                        AbstractC8792t abstractC8792tM18058C3 = abstractC8808zM18056F2.m18058C(false, c8735a3);
                        c8735a3.m2700J0(abstractC8792tM18058C3);
                        c4502u2.f22128b = (C8768l) abstractC8792tM18058C3;
                        AbstractC8808z abstractC8808zM18056F3 = AbstractC8808z.m18056F(abstractC8801wM18046D.mo18042F(2));
                        if (abstractC8808zM18056F3.f36750c != 1) {
                            throw new IllegalArgumentException("Bad tag number for 'maximum': " + abstractC8808zM18056F3.f36750c);
                        }
                        AbstractC11757i7.m21070a(abstractC8808zM18056F3);
                        abstractC8792tM18058C = abstractC8808zM18056F3.m18058C(false, c8735a3);
                        c8735a3.m2700J0(abstractC8792tM18058C);
                    }
                    c4502u2.f22129c = (C8768l) abstractC8792tM18058C;
                }
                c4502u = c4502u2;
            }
            c4502uArr[i11] = c4502u;
        }
        return c4502uArr;
    }

    /* JADX INFO: renamed from: r */
    public static C4507z m11927r(AbstractC8801w abstractC8801w) {
        AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(abstractC8801w);
        C4507z c4507z = new C4507z();
        Enumeration enumerationMo18043G = abstractC8801wM18046D.mo18043G();
        while (enumerationMo18043G.hasMoreElements()) {
            AbstractC8808z abstractC8808zM18056F = AbstractC8808z.m18056F(enumerationMo18043G.nextElement());
            int i11 = abstractC8808zM18056F.f36750c;
            C8735a c8735a = AbstractC8801w.f36739b;
            if (i11 == 0) {
                AbstractC11757i7.m21070a(abstractC8808zM18056F);
                AbstractC8792t abstractC8792tM18058C = abstractC8808zM18056F.m18058C(false, c8735a);
                c8735a.m2700J0(abstractC8792tM18058C);
                c4507z.f22141a = m11926q((AbstractC8801w) abstractC8792tM18058C);
            } else {
                if (i11 != 1) {
                    throw new IllegalArgumentException("Unknown tag encountered: " + abstractC8808zM18056F.f36750c);
                }
                AbstractC11757i7.m21070a(abstractC8808zM18056F);
                AbstractC8792t abstractC8792tM18058C2 = abstractC8808zM18056F.m18058C(false, c8735a);
                c8735a.m2700J0(abstractC8792tM18058C2);
                c4507z.f22142b = m11926q((AbstractC8801w) abstractC8792tM18058C2);
            }
        }
        return c4507z;
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        C8756h c8756h = new C8756h(2);
        C4502u[] c4502uArr = this.f22141a;
        if (c4502uArr != null) {
            c8756h.m17969a(new C8746d1(false, 0, new C8737a1(c4502uArr)));
        }
        C4502u[] c4502uArr2 = this.f22142b;
        if (c4502uArr2 != null) {
            c8756h.m17969a(new C8746d1(false, 1, new C8737a1(c4502uArr2)));
        }
        C8737a1 c8737a1 = new C8737a1(c8756h);
        c8737a1.f36616c = -1;
        return c8737a1;
    }
}
