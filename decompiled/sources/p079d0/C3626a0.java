package p079d0;

import kotlinx.coroutines.Job;
import p008a7.C0154r0;
import p021ay.AbstractC0878d0;
import p021ay.C0940y;
import p077ct.C3542c;
import p134f0.C4457d;
import p134f0.C4462i;
import p134f0.InterfaceC4461h;
import p135f1.AbstractC4518k;
import p203hy.C5518c;

/* JADX INFO: renamed from: d0.a0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3626a0 extends AbstractC4518k {

    /* JADX INFO: renamed from: V1 */
    public C4457d f19578V1;

    /* JADX INFO: renamed from: Z */
    public C4462i f19579Z;

    @Override // p135f1.AbstractC4518k
    /* JADX INFO: renamed from: k0 */
    public final boolean mo114k0() {
        return false;
    }

    /* JADX INFO: renamed from: v0 */
    public final void m10860v0(C4462i c4462i, InterfaceC4461h interfaceC4461h) {
        if (!this.f22173Y) {
            c4462i.m11868b(interfaceC4461h);
        } else {
            Job job = (Job) ((C5518c) m11933j0()).f25365b.mo2090U(C0940y.f3999b);
            AbstractC0878d0.m2345C(m11933j0(), null, null, new C0154r0(c4462i, interfaceC4461h, job != null ? job.mo2405J(new C3542c(4, c4462i, interfaceC4461h)) : null, null, 6), 3);
        }
    }
}
