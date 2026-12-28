package p003a2;

import kotlin.jvm.functions.Function1;
import p042c2.InterfaceC1480x;
import p135f1.AbstractC4518k;
import p494v2.C10648i;

/* JADX INFO: renamed from: a2.p0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0049p0 extends AbstractC4518k implements InterfaceC1480x {

    /* JADX INFO: renamed from: V1 */
    public long f97V1;

    /* JADX INFO: renamed from: Z */
    public Function1 f98Z;

    @Override // p042c2.InterfaceC1480x
    /* JADX INFO: renamed from: i */
    public final void mo113i(long j11) {
        if (C10648i.m19975a(this.f97V1, j11)) {
            return;
        }
        this.f98Z.invoke(new C10648i(j11));
        this.f97V1 = j11;
    }

    @Override // p135f1.AbstractC4518k
    /* JADX INFO: renamed from: k0 */
    public final boolean mo114k0() {
        return true;
    }
}
