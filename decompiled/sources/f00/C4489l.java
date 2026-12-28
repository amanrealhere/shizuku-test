package f00;

import b50.AbstractC1064d;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.C8737a1;
import p410qz.C8805x0;

/* JADX INFO: renamed from: f00.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C4489l extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public byte[] f22062a;

    /* JADX INFO: renamed from: b */
    public C4469b f22063b;

    public C4489l(C4469b c4469b, byte[] bArr) {
        this.f22062a = AbstractC1064d.m2647h(bArr);
        this.f22063b = c4469b;
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        C8737a1 c8737a1 = new C8737a1(this.f22063b, new C8805x0(this.f22062a));
        c8737a1.f36616c = -1;
        return c8737a1;
    }
}
