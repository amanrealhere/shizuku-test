package p160fy;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p106dy.InterfaceC4053c0;
import p106dy.InterfaceC4077z;
import p131ey.InterfaceC4390k;
import ru.EnumC9174a;

/* JADX INFO: renamed from: fy.y */
/* JADX INFO: loaded from: classes2.dex */
public final class C4935y implements InterfaceC4390k {

    /* JADX INFO: renamed from: a */
    public final InterfaceC4053c0 f23422a;

    public C4935y(InterfaceC4077z interfaceC4077z) {
        this.f23422a = interfaceC4077z;
    }

    @Override // p131ey.InterfaceC4390k
    /* JADX INFO: renamed from: h */
    public final Object mo2071h(Object obj, Continuation continuation) {
        Object objMo11474k = this.f23422a.mo11474k(obj, continuation);
        return objMo11474k == EnumC9174a.COROUTINE_SUSPENDED ? objMo11474k : Unit.f28134a;
    }
}
