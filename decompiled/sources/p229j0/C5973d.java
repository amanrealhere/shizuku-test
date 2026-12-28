package p229j0;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import p003a2.InterfaceC0052r;
import p021ay.AbstractC0878d0;
import p042c2.AbstractC1426f;
import p042c2.AbstractC1440j1;
import p042c2.C1448m0;
import p042c2.InterfaceC1415b2;
import p042c2.InterfaceC1480x;
import p108e0.C4120j;
import p135f1.AbstractC4518k;
import p274l1.C6519d;
import p321nd.C7539a;
import p522w9.AbstractC11247pd;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: j0.d */
/* JADX INFO: loaded from: classes.dex */
public final class C5973d extends AbstractC4518k implements InterfaceC5970a, InterfaceC1480x, InterfaceC1415b2 {

    /* JADX INFO: renamed from: h2 */
    public static final C7539a f26805h2 = new C7539a(6);

    /* JADX INFO: renamed from: V1 */
    public boolean f26806V1;

    /* JADX INFO: renamed from: Z */
    public C4120j f26807Z;

    /* JADX INFO: renamed from: v0 */
    public static final C6519d m13680v0(C5973d c5973d, AbstractC1440j1 abstractC1440j1, Function0 function0) {
        C6519d c6519d;
        if (c5973d.f22173Y && c5973d.f26806V1) {
            AbstractC1440j1 abstractC1440j1M3136u = AbstractC1426f.m3136u(c5973d);
            if (!abstractC1440j1.mo3073B0().f22173Y) {
                abstractC1440j1 = null;
            }
            if (abstractC1440j1 != null && (c6519d = (C6519d) function0.invoke()) != null) {
                C6519d c6519dMo86f = abstractC1440j1M3136u.mo86f(abstractC1440j1, false);
                return c6519d.m14533e(AbstractC11247pd.m20526a(c6519dMo86f.f28598a, c6519dMo86f.f28599b));
            }
        }
        return null;
    }

    @Override // p042c2.InterfaceC1480x
    /* JADX INFO: renamed from: R */
    public final void mo3086R(InterfaceC0052r interfaceC0052r) {
        this.f26806V1 = true;
    }

    @Override // p042c2.InterfaceC1415b2
    /* JADX INFO: renamed from: g */
    public final Object mo3081g() {
        return f26805h2;
    }

    @Override // p229j0.InterfaceC5970a
    /* JADX INFO: renamed from: h0 */
    public final Object mo13679h0(AbstractC1440j1 abstractC1440j1, Function0 function0, AbstractC9534h abstractC9534h) {
        Object objM2372n = AbstractC0878d0.m2372n(new C5972c(this, abstractC1440j1, function0, new C1448m0(this, abstractC1440j1, function0), null), abstractC9534h);
        return objM2372n == EnumC9174a.COROUTINE_SUSPENDED ? objM2372n : Unit.f28134a;
    }

    @Override // p135f1.AbstractC4518k
    /* JADX INFO: renamed from: k0 */
    public final boolean mo114k0() {
        return false;
    }
}
