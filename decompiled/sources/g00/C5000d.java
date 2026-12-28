package g00;

import p410qz.AbstractC8741c;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.C8737a1;
import p410qz.C8768l;
import p410qz.C8778o0;

/* JADX INFO: renamed from: g00.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C5000d extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public AbstractC8741c f23579a;

    /* JADX INFO: renamed from: b */
    public C8768l f23580b;

    public C5000d(byte[] bArr, int i11) {
        if (bArr == null) {
            throw new IllegalArgumentException("'seed' cannot be null");
        }
        this.f23579a = new C8778o0(bArr, 0);
        this.f23580b = C8768l.m17997K(i11);
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        return new C8737a1(this.f23579a, this.f23580b);
    }
}
