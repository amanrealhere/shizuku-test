package d00;

import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8804x;
import p410qz.InterfaceC8753g;

/* JADX INFO: renamed from: d00.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C3687c extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public AbstractC8804x f19783a;

    /* JADX INFO: renamed from: r */
    public static C3687c m10910r(InterfaceC8753g interfaceC8753g) {
        if (interfaceC8753g instanceof C3687c) {
            return (C3687c) interfaceC8753g;
        }
        if (interfaceC8753g == null) {
            return null;
        }
        AbstractC8804x abstractC8804xM18051C = AbstractC8804x.m18051C(interfaceC8753g);
        C3687c c3687c = new C3687c();
        c3687c.f19783a = abstractC8804xM18051C;
        return c3687c;
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        return this.f19783a;
    }

    /* JADX INFO: renamed from: q */
    public final C3685a m10911q() {
        InterfaceC8753g[] interfaceC8753gArr = this.f19783a.f36745a;
        if (interfaceC8753gArr.length == 0) {
            return null;
        }
        return C3685a.m10907q(interfaceC8753gArr[0]);
    }

    /* JADX INFO: renamed from: s */
    public final C3685a[] m10912s() {
        AbstractC8804x abstractC8804x = this.f19783a;
        int length = abstractC8804x.f36745a.length;
        C3685a[] c3685aArr = new C3685a[length];
        for (int i11 = 0; i11 != length; i11++) {
            c3685aArr[i11] = C3685a.m10907q(abstractC8804x.f36745a[i11]);
        }
        return c3685aArr;
    }
}
