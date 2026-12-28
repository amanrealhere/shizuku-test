package p430rr;

import p031b8.AbstractC1084g;
import p403qr.InterfaceC8625f0;
import sr.C9498p;

/* JADX INFO: renamed from: rr.p1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9079p1 extends AbstractC1084g {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f37655c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC8625f0 f37656d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9079p1(InterfaceC8625f0 interfaceC8625f0, int i11) {
        super(7);
        this.f37655c = i11;
        this.f37656d = interfaceC8625f0;
    }

    @Override // p031b8.AbstractC1084g
    /* JADX INFO: renamed from: R0 */
    public final void mo2708R0() {
        switch (this.f37655c) {
            case 0:
                C9127w1 c9127w1 = (C9127w1) this.f37656d;
                ((C9115u2) c9127w1.f37898d.f35951b).f37758s.f37849k0.m2710T0(c9127w1, true);
                break;
            case 1:
                ((C9122v2) this.f37656d).m18428a0();
                break;
            default:
                ((C9498p) this.f37656d).f39061j.m592p(true);
                break;
        }
    }

    @Override // p031b8.AbstractC1084g
    /* JADX INFO: renamed from: S0 */
    public final void mo2709S0() {
        switch (this.f37655c) {
            case 0:
                C9127w1 c9127w1 = (C9127w1) this.f37656d;
                ((C9115u2) c9127w1.f37898d.f35951b).f37758s.f37849k0.m2710T0(c9127w1, false);
                break;
            case 1:
                C9122v2 c9122v2 = (C9122v2) this.f37656d;
                if (!c9122v2.f37826P.get()) {
                    c9122v2.m18430d0();
                    break;
                }
                break;
            default:
                ((C9498p) this.f37656d).f39061j.m592p(false);
                break;
        }
    }
}
