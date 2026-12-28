package p079d0;

import p003a2.InterfaceC0052r;
import p023b0.C0960d;
import p042c2.AbstractC1426f;
import p042c2.InterfaceC1415b2;
import p135f1.AbstractC4518k;

/* JADX INFO: renamed from: d0.e0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3638e0 extends AbstractC4518k implements InterfaceC1415b2 {

    /* JADX INFO: renamed from: V1 */
    public static final C3678w0 f19614V1 = new C3678w0(6);

    /* JADX INFO: renamed from: Z */
    public C0960d f19615Z;

    @Override // p042c2.InterfaceC1415b2
    /* JADX INFO: renamed from: g */
    public final Object mo3081g() {
        return f19614V1;
    }

    /* JADX INFO: renamed from: v0 */
    public final void m10864v0(InterfaceC0052r interfaceC0052r) {
        this.f19615Z.invoke(interfaceC0052r);
        C3638e0 c3638e0 = (C3638e0) AbstractC1426f.m3126k(this);
        if (c3638e0 != null) {
            c3638e0.m10864v0(interfaceC0052r);
        }
    }
}
