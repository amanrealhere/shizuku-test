package p160fy;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import p106dy.EnumC4052c;
import p131ey.InterfaceC4387j;
import p131ey.InterfaceC4390k;
import ru.EnumC9174a;

/* JADX INFO: renamed from: fy.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C4919i extends AbstractC4918h {
    @Override // p160fy.AbstractC4915e
    /* JADX INFO: renamed from: i */
    public final AbstractC4915e mo11814i(CoroutineContext coroutineContext, int i11, EnumC4052c enumC4052c) {
        return new C4919i(i11, enumC4052c, this.f23377d, coroutineContext);
    }

    @Override // p160fy.AbstractC4915e
    /* JADX INFO: renamed from: j */
    public final InterfaceC4387j mo11816j() {
        return this.f23377d;
    }

    @Override // p160fy.AbstractC4918h
    /* JADX INFO: renamed from: l */
    public final Object mo12370l(InterfaceC4390k interfaceC4390k, Continuation continuation) {
        Object objMo2086c = this.f23377d.mo2086c(interfaceC4390k, continuation);
        return objMo2086c == EnumC9174a.COROUTINE_SUSPENDED ? objMo2086c : Unit.f28134a;
    }
}
