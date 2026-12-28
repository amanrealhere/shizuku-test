package f00;

import b50.AbstractC1071k;
import p410qz.AbstractC8741c;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.AbstractC8808z;
import p410qz.C8735a;
import p410qz.InterfaceC8753g;
import p545x9.AbstractC11757i7;

/* JADX INFO: renamed from: f00.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C4477f extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public AbstractC8801w f22021a;

    /* JADX INFO: renamed from: r */
    public static C4477f m11893r(Object obj) {
        if (obj instanceof C4477f) {
            return (C4477f) obj;
        }
        if (obj == null) {
            return null;
        }
        AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(obj);
        C4477f c4477f = new C4477f();
        c4477f.f22021a = null;
        if (abstractC8801wM18046D.size() < 1) {
            throw new IllegalArgumentException("sequence may not be empty");
        }
        c4477f.f22021a = abstractC8801wM18046D;
        return c4477f;
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        return this.f22021a;
    }

    /* JADX INFO: renamed from: q */
    public final C4491m[] m11894q() {
        C4491m c4491m;
        AbstractC8801w abstractC8801w = this.f22021a;
        C4491m[] c4491mArr = new C4491m[abstractC8801w.size()];
        for (int i11 = 0; i11 != abstractC8801w.size(); i11++) {
            InterfaceC8753g interfaceC8753gMo18042F = abstractC8801w.mo18042F(i11);
            if (interfaceC8753gMo18042F == null || (interfaceC8753gMo18042F instanceof C4491m)) {
                c4491m = (C4491m) interfaceC8753gMo18042F;
            } else {
                if (!(interfaceC8753gMo18042F instanceof AbstractC8801w)) {
                    throw new IllegalArgumentException("Invalid DistributionPoint: ".concat(interfaceC8753gMo18042F.getClass().getName()));
                }
                AbstractC8801w abstractC8801w2 = (AbstractC8801w) interfaceC8753gMo18042F;
                c4491m = new C4491m();
                for (int i12 = 0; i12 != abstractC8801w2.size(); i12++) {
                    AbstractC8808z abstractC8808zM18056F = AbstractC8808z.m18056F(abstractC8801w2.mo18042F(i12));
                    int i13 = abstractC8808zM18056F.f36750c;
                    if (i13 == 0) {
                        c4491m.f22065a = C4493n.m11911r(abstractC8808zM18056F);
                    } else if (i13 == 1) {
                        AbstractC11757i7.m21070a(abstractC8808zM18056F);
                        C8735a c8735a = AbstractC8741c.f36623b;
                        AbstractC8792t abstractC8792tM18058C = abstractC8808zM18056F.m18058C(false, c8735a);
                        c8735a.m2700J0(abstractC8792tM18058C);
                        c4491m.f22066b = new C4476e0((AbstractC8741c) abstractC8792tM18058C);
                    } else {
                        if (i13 != 2) {
                            throw new IllegalArgumentException("Unknown tag encountered in structure: " + abstractC8808zM18056F.f36750c);
                        }
                        c4491m.f22067c = new C4501t((AbstractC8801w) AbstractC8801w.f36739b.m2707Q0(abstractC8808zM18056F, false));
                    }
                }
            }
            c4491mArr[i11] = c4491m;
        }
        return c4491mArr;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CRLDistPoint:");
        String str = AbstractC1071k.f4808a;
        sb2.append(str);
        C4491m[] c4491mArrM11894q = m11894q();
        for (int i11 = 0; i11 != c4491mArrM11894q.length; i11++) {
            sb2.append("    ");
            sb2.append(c4491mArrM11894q[i11]);
            sb2.append(str);
        }
        return sb2.toString();
    }
}
