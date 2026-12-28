package sz;

import b50.C1061a;
import java.util.Iterator;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.C8737a1;
import p410qz.InterfaceC8753g;

/* JADX INFO: renamed from: sz.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C9595g extends AbstractC8774n implements Iterable {

    /* JADX INFO: renamed from: a */
    public final InterfaceC8753g[] f39648a;

    public C9595g(AbstractC8801w abstractC8801w) {
        this.f39648a = new InterfaceC8753g[abstractC8801w.size()];
        int i11 = 0;
        while (true) {
            InterfaceC8753g[] interfaceC8753gArr = this.f39648a;
            if (i11 == interfaceC8753gArr.length) {
                return;
            }
            InterfaceC8753g interfaceC8753gMo18042F = abstractC8801w.mo18042F(i11);
            interfaceC8753gArr[i11] = interfaceC8753gMo18042F instanceof C9594f ? (C9594f) interfaceC8753gMo18042F : interfaceC8753gMo18042F != null ? new C9594f(AbstractC8801w.m18046D(interfaceC8753gMo18042F)) : null;
            i11++;
        }
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        return new C8737a1(this.f39648a);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C1061a(this.f39648a);
    }

    public C9595g(C9594f[] c9594fArr) {
        InterfaceC8753g[] interfaceC8753gArr = new InterfaceC8753g[c9594fArr.length];
        this.f39648a = interfaceC8753gArr;
        System.arraycopy(c9594fArr, 0, interfaceC8753gArr, 0, c9594fArr.length);
    }
}
