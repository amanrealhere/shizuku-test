package p461tq;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p131ey.InterfaceC4387j;
import p131ey.InterfaceC4390k;
import ru.EnumC9174a;

/* JADX INFO: renamed from: tq.u */
/* JADX INFO: loaded from: classes2.dex */
public final class C9864u implements InterfaceC4387j {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40448a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4387j f40449b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f40450c;

    public /* synthetic */ C9864u(InterfaceC4387j interfaceC4387j, String str, int i11) {
        this.f40448a = i11;
        this.f40449b = interfaceC4387j;
        this.f40450c = str;
    }

    @Override // p131ey.InterfaceC4387j
    /* JADX INFO: renamed from: c */
    public final Object mo2086c(InterfaceC4390k interfaceC4390k, Continuation continuation) {
        switch (this.f40448a) {
            case 0:
                Object objMo2086c = this.f40449b.mo2086c(new C9862t(interfaceC4390k, this.f40450c, 0), continuation);
                return objMo2086c == EnumC9174a.COROUTINE_SUSPENDED ? objMo2086c : Unit.f28134a;
            default:
                Object objMo2086c2 = this.f40449b.mo2086c(new C9862t(interfaceC4390k, this.f40450c, 1), continuation);
                return objMo2086c2 == EnumC9174a.COROUTINE_SUSPENDED ? objMo2086c2 : Unit.f28134a;
        }
    }
}
