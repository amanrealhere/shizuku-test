package p163g0;

import p494v2.EnumC10649j;
import p494v2.InterfaceC10641b;

/* JADX INFO: renamed from: g0.d */
/* JADX INFO: loaded from: classes.dex */
public final class C4949d implements InterfaceC4952e {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f23466a;

    public /* synthetic */ C4949d(int i11) {
        this.f23466a = i11;
    }

    @Override // p163g0.InterfaceC4952e
    /* JADX INFO: renamed from: b */
    public final void mo12385b(InterfaceC10641b interfaceC10641b, int i11, int[] iArr, EnumC10649j enumC10649j, int[] iArr2) {
        switch (this.f23466a) {
            case 0:
                if (enumC10649j != EnumC10649j.Ltr) {
                    AbstractC4961i.m12390b(iArr, iArr2, true);
                } else {
                    AbstractC4961i.m12391c(i11, iArr, iArr2, false);
                }
                break;
            default:
                if (enumC10649j != EnumC10649j.Ltr) {
                    AbstractC4961i.m12391c(i11, iArr, iArr2, true);
                } else {
                    AbstractC4961i.m12390b(iArr, iArr2, false);
                }
                break;
        }
    }

    public final String toString() {
        switch (this.f23466a) {
            case 0:
                return "Arrangement#End";
            default:
                return "Arrangement#Start";
        }
    }
}
