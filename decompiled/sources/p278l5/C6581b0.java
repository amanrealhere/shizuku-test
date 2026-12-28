package p278l5;

import androidx.picker.widget.C0581a;
import p315n4.InterfaceC7475f;
import p453t3.EnumC9711a;
import p495v3.AbstractC10659a;
import p545x9.AbstractC11807m9;
import p546xa.AbstractC11977g0;

/* JADX INFO: renamed from: l5.b0 */
/* JADX INFO: loaded from: classes.dex */
public final class C6581b0 implements InterfaceC7475f {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f28754a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f28755b;

    public /* synthetic */ C6581b0(int i11, Object obj) {
        this.f28754a = i11;
        this.f28755b = obj;
    }

    @Override // p315n4.InterfaceC7475f
    /* JADX INFO: renamed from: a */
    public final void mo471a(float f11, boolean z9) {
        switch (this.f28754a) {
            case 0:
                C0581a c0581a = (C0581a) this.f28755b;
                c0581a.f2460X0 = false;
                c0581a.f2427H.forceFinished(true);
                c0581a.m1613Z(true);
                break;
            default:
                AbstractC11977g0 abstractC11977g0 = (AbstractC11977g0) this.f28755b;
                EnumC9711a enumC9711a = EnumC9711a.FLOATING_VISIBILITY;
                if (AbstractC11807m9.m21113a(enumC9711a)) {
                    StringBuilder sb2 = new StringBuilder("[");
                    sb2.append(enumC9711a.m18994b());
                    sb2.append("] ");
                    sb2.append("scaleVI end canceled=" + z9 + " value=" + f11);
                    AbstractC10659a.m20000a(abstractC11977g0, sb2.toString());
                }
                if (!z9) {
                    abstractC11977g0.f45572f = null;
                    if (abstractC11977g0.getStartBackgroundItemAnimationOnAnimEnd$material_release()) {
                        abstractC11977g0.getProjectionView$material_release().m21440H(true);
                        abstractC11977g0.setStartBackgroundItemAnimationOnAnimEnd$material_release(false);
                    }
                    break;
                }
                break;
        }
    }
}
