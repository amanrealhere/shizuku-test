package p461tq;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p131ey.InterfaceC4387j;
import p131ey.InterfaceC4390k;
import ru.EnumC9174a;

/* JADX INFO: renamed from: tq.q0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9857q0 implements InterfaceC4387j {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40420a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4387j f40421b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C9847l0 f40422c;

    public /* synthetic */ C9857q0(InterfaceC4387j interfaceC4387j, C9847l0 c9847l0, int i11) {
        this.f40420a = i11;
        this.f40421b = interfaceC4387j;
        this.f40422c = c9847l0;
    }

    @Override // p131ey.InterfaceC4387j
    /* JADX INFO: renamed from: c */
    public final Object mo2086c(InterfaceC4390k interfaceC4390k, Continuation continuation) {
        switch (this.f40420a) {
            case 0:
                Object objMo2086c = this.f40421b.mo2086c(new C9855p0(interfaceC4390k, this.f40422c, 0), continuation);
                return objMo2086c == EnumC9174a.COROUTINE_SUSPENDED ? objMo2086c : Unit.f28134a;
            default:
                Object objMo2086c2 = this.f40421b.mo2086c(new C9855p0(interfaceC4390k, this.f40422c, 1), continuation);
                return objMo2086c2 == EnumC9174a.COROUTINE_SUSPENDED ? objMo2086c2 : Unit.f28134a;
        }
    }
}
