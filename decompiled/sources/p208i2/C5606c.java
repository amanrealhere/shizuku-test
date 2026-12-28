package p208i2;

import kotlin.jvm.functions.Function1;
import p042c2.InterfaceC1485y1;
import p135f1.AbstractC4518k;

/* JADX INFO: renamed from: i2.c */
/* JADX INFO: loaded from: classes.dex */
public final class C5606c extends AbstractC4518k implements InterfaceC1485y1 {

    /* JADX INFO: renamed from: V1 */
    public final boolean f25580V1;

    /* JADX INFO: renamed from: Z */
    public boolean f25581Z;

    /* JADX INFO: renamed from: h2 */
    public Function1 f25582h2;

    public C5606c(boolean z9, boolean z11, Function1 function1) {
        this.f25581Z = z9;
        this.f25580V1 = z11;
        this.f25582h2 = function1;
    }

    @Override // p042c2.InterfaceC1485y1
    /* JADX INFO: renamed from: O */
    public final void mo3084O(C5612i c5612i) {
        this.f25582h2.invoke(c5612i);
    }

    @Override // p042c2.InterfaceC1485y1
    /* JADX INFO: renamed from: b0 */
    public final boolean mo3320b0() {
        return this.f25581Z;
    }

    @Override // p042c2.InterfaceC1485y1
    /* JADX INFO: renamed from: w */
    public final boolean mo3321w() {
        return this.f25580V1;
    }
}
