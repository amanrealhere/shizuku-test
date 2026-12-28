package f00;

import p410qz.AbstractC8741c;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;

/* JADX INFO: renamed from: f00.x */
/* JADX INFO: loaded from: classes2.dex */
public final class C4505x extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public AbstractC8741c f22140a;

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        return this.f22140a;
    }

    public final String toString() {
        StringBuilder sb2;
        int i11;
        byte[] bArrM17954C = this.f22140a.m17954C();
        if (bArrM17954C.length == 1) {
            sb2 = new StringBuilder("KeyUsage: 0x");
            i11 = bArrM17954C[0] & 255;
        } else {
            sb2 = new StringBuilder("KeyUsage: 0x");
            i11 = (bArrM17954C[0] & 255) | ((bArrM17954C[1] & 255) << 8);
        }
        sb2.append(Integer.toHexString(i11));
        return sb2.toString();
    }
}
