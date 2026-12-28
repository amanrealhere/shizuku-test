package p131ey;

import bt.C1200d;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C6413r;
import ru.EnumC9174a;

/* JADX INFO: renamed from: ey.w */
/* JADX INFO: loaded from: classes2.dex */
public final class C4423w implements InterfaceC4387j {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC4387j f21934a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f21935b;

    public C4423w(C4371d1 c4371d1, int i11) {
        this.f21934a = c4371d1;
        this.f21935b = i11;
    }

    @Override // p131ey.InterfaceC4387j
    /* JADX INFO: renamed from: c */
    public final Object mo2086c(InterfaceC4390k interfaceC4390k, Continuation continuation) {
        Object objMo2086c = this.f21934a.mo2086c(new C1200d(new C6413r(), this.f21935b, interfaceC4390k), continuation);
        return objMo2086c == EnumC9174a.COROUTINE_SUSPENDED ? objMo2086c : Unit.f28134a;
    }
}
