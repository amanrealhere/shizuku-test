package p461tq;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p131ey.InterfaceC4387j;
import p131ey.InterfaceC4390k;
import p302m4.C7154f;
import ru.EnumC9174a;

/* JADX INFO: renamed from: tq.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C9826d implements InterfaceC4387j {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40303a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4387j f40304b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C7154f f40305c;

    public /* synthetic */ C9826d(InterfaceC4387j interfaceC4387j, C7154f c7154f, int i11) {
        this.f40303a = i11;
        this.f40304b = interfaceC4387j;
        this.f40305c = c7154f;
    }

    @Override // p131ey.InterfaceC4387j
    /* JADX INFO: renamed from: c */
    public final Object mo2086c(InterfaceC4390k interfaceC4390k, Continuation continuation) {
        switch (this.f40303a) {
            case 0:
                Object objMo2086c = this.f40304b.mo2086c(new C9823c(interfaceC4390k, this.f40305c, 0), continuation);
                return objMo2086c == EnumC9174a.COROUTINE_SUSPENDED ? objMo2086c : Unit.f28134a;
            case 1:
                Object objMo2086c2 = this.f40304b.mo2086c(new C9823c(interfaceC4390k, this.f40305c, 1), continuation);
                return objMo2086c2 == EnumC9174a.COROUTINE_SUSPENDED ? objMo2086c2 : Unit.f28134a;
            case 2:
                Object objMo2086c3 = this.f40304b.mo2086c(new C9823c(interfaceC4390k, this.f40305c, 2), continuation);
                return objMo2086c3 == EnumC9174a.COROUTINE_SUSPENDED ? objMo2086c3 : Unit.f28134a;
            default:
                Object objMo2086c4 = this.f40304b.mo2086c(new C9823c(interfaceC4390k, this.f40305c, 3), continuation);
                return objMo2086c4 == EnumC9174a.COROUTINE_SUSPENDED ? objMo2086c4 : Unit.f28134a;
        }
    }
}
