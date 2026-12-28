package p163g0;

import p042c2.InterfaceC1473u1;
import p135f1.AbstractC4518k;

/* JADX INFO: renamed from: g0.j0 */
/* JADX INFO: loaded from: classes.dex */
public final class C4964j0 extends AbstractC4518k implements InterfaceC1473u1 {

    /* JADX INFO: renamed from: V1 */
    public boolean f23494V1;

    /* JADX INFO: renamed from: Z */
    public float f23495Z;

    @Override // p042c2.InterfaceC1473u1
    /* JADX INFO: renamed from: d0 */
    public final Object mo131d0(Object obj) {
        C4976p0 c4976p0 = obj instanceof C4976p0 ? (C4976p0) obj : null;
        if (c4976p0 == null) {
            c4976p0 = new C4976p0();
        }
        c4976p0.f23532a = this.f23495Z;
        c4976p0.f23533b = this.f23494V1;
        return c4976p0;
    }
}
