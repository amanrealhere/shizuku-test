package u30;

import b50.AbstractC1064d;
import c10.AbstractC1333b;
import f00.C4478f0;
import java.io.IOException;
import p410qz.AbstractC8786r;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.C8783q;
import p410qz.InterfaceC8753g;
import p474u9.C10205n6;
import p578y9.AbstractC12503la;
import s20.C9399i;
import s20.C9400j;
import s20.C9403m;
import t30.C9712a;
import t30.C9714c;
import v30.C10673n;
import v30.C10676q;
import v30.C10678s;
import v30.C10681v;

/* JADX INFO: renamed from: u30.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C10020c extends AbstractC10019b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40967a;

    public /* synthetic */ C10020c(int i11) {
        this.f40967a = i11;
    }

    @Override // u30.AbstractC10019b
    /* JADX INFO: renamed from: a */
    public final AbstractC1333b mo19288a(C4478f0 c4478f0) throws IOException {
        C9399i c9399i;
        C9400j c9400j;
        switch (this.f40967a) {
            case 0:
                return new C9714c((C9712a) AbstractC10023f.f41017j0.get(c4478f0.f22022a.f21996a), c4478f0.f22023b.m17955E());
            case 1:
                InterfaceC8753g interfaceC8753g = c4478f0.f22022a.f21997b;
                if (interfaceC8753g instanceof C9399i) {
                    c9399i = (C9399i) interfaceC8753g;
                } else {
                    c9399i = interfaceC8753g != null ? new C9399i(AbstractC8801w.m18046D(interfaceC8753g)) : null;
                }
                if (c9399i != null) {
                    C8783q c8783q = c9399i.f38727c.f21996a;
                    AbstractC8792t abstractC8792tM11896r = c4478f0.m11896r();
                    C9403m c9403m = abstractC8792tM11896r != null ? new C9403m(AbstractC8801w.m18046D(abstractC8792tM11896r)) : null;
                    C10205n6 c10205n6 = new C10205n6(new C10678s(c9399i.f38726b, AbstractC10023f.m19292a(c8783q)));
                    c10205n6.f41258c = AbstractC12503la.m22010b(AbstractC1064d.m2647h(c9403m.f38748a));
                    c10205n6.f41257b = AbstractC12503la.m22010b(AbstractC1064d.m2647h(c9403m.f38749b));
                    return new C10681v(c10205n6);
                }
                byte[] bArrM17955E = c4478f0.f22023b.m17955E();
                AbstractC8786r abstractC8786rM19295d = AbstractC10023f.m19295d(bArrM17955E);
                if (abstractC8786rM19295d != null) {
                    bArrM17955E = abstractC8786rM19295d.f36714a;
                }
                if (bArrM17955E.length < 4) {
                    throw new IOException("XMSS public key data too short");
                }
                C10678s c10678s = (C10678s) C10678s.f42635i.get(Integer.valueOf(AbstractC1064d.m2643d(0, bArrM17955E)));
                if (c10678s == null) {
                    throw new IOException("unknown XMSS public key OID: " + AbstractC1064d.m2643d(0, bArrM17955E));
                }
                try {
                    C10205n6 c10205n7 = new C10205n6(c10678s);
                    c10205n7.f41259d = AbstractC12503la.m22010b(bArrM17955E);
                    return new C10681v(c10205n7);
                } catch (IllegalArgumentException e2) {
                    throw new IOException("malformed XMSS public key: " + e2.getMessage());
                }
            default:
                InterfaceC8753g interfaceC8753g2 = c4478f0.f22022a.f21997b;
                if (interfaceC8753g2 instanceof C9400j) {
                    c9400j = (C9400j) interfaceC8753g2;
                } else {
                    c9400j = interfaceC8753g2 != null ? new C9400j(AbstractC8801w.m18046D(interfaceC8753g2)) : null;
                }
                if (c9400j != null) {
                    C8783q c8783q2 = c9400j.f38731d.f21996a;
                    AbstractC8792t abstractC8792tM11896r2 = c4478f0.m11896r();
                    C9403m c9403m2 = abstractC8792tM11896r2 != null ? new C9403m(AbstractC8801w.m18046D(abstractC8792tM11896r2)) : null;
                    C10205n6 c10205n8 = new C10205n6(new C10673n(c9400j.f38729b, c9400j.f38730c, AbstractC10023f.m19292a(c8783q2)));
                    c10205n8.f41258c = AbstractC12503la.m22010b(AbstractC1064d.m2647h(c9403m2.f38748a));
                    c10205n8.f41257b = AbstractC12503la.m22010b(AbstractC1064d.m2647h(c9403m2.f38749b));
                    return new C10676q(c10205n8);
                }
                byte[] bArrM17955E2 = c4478f0.f22023b.m17955E();
                AbstractC8786r abstractC8786rM19295d2 = AbstractC10023f.m19295d(bArrM17955E2);
                if (abstractC8786rM19295d2 != null) {
                    bArrM17955E2 = abstractC8786rM19295d2.f36714a;
                }
                if (bArrM17955E2.length < 4) {
                    throw new IOException("XMSS^MT public key data too short");
                }
                C10673n c10673n = (C10673n) C10673n.f42607e.get(Integer.valueOf(AbstractC1064d.m2643d(0, bArrM17955E2)));
                if (c10673n == null) {
                    throw new IOException("unknown XMSS^MT public key OID: " + AbstractC1064d.m2643d(0, bArrM17955E2));
                }
                try {
                    C10205n6 c10205n9 = new C10205n6(c10673n);
                    c10205n9.f41259d = AbstractC12503la.m22010b(bArrM17955E2);
                    return new C10676q(c10205n9);
                } catch (IllegalArgumentException e11) {
                    throw new IOException("malformed XMSS^MT public key: " + e11.getMessage());
                }
        }
    }
}
