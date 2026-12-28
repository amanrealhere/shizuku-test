package p131ey;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C6415t;
import p160fy.AbstractC4913c;
import ru.EnumC9174a;

/* JADX INFO: renamed from: ey.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C4381h implements InterfaceC4387j {

    /* JADX INFO: renamed from: a */
    public final InterfaceC4387j f21801a;

    public C4381h(InterfaceC4387j interfaceC4387j) {
        this.f21801a = interfaceC4387j;
    }

    @Override // p131ey.InterfaceC4387j
    /* JADX INFO: renamed from: c */
    public final Object mo2086c(InterfaceC4390k interfaceC4390k, Continuation continuation) {
        C6415t c6415t = new C6415t();
        c6415t.f28155a = AbstractC4913c.f23364b;
        Object objMo2086c = this.f21801a.mo2086c(new C4378g(this, c6415t, interfaceC4390k), continuation);
        return objMo2086c == EnumC9174a.COROUTINE_SUSPENDED ? objMo2086c : Unit.f28134a;
    }
}
