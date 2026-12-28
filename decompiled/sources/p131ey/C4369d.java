package p131ey;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineScope;
import p106dy.EnumC4052c;
import p106dy.InterfaceC4051b0;
import p106dy.InterfaceC4077z;
import p160fy.AbstractC4915e;
import p160fy.C4935y;
import p405qu.C8703g;
import ru.EnumC9174a;

/* JADX INFO: renamed from: ey.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C4369d extends AbstractC4915e {
    private volatile /* synthetic */ int consumed$volatile;

    /* JADX INFO: renamed from: d */
    public final InterfaceC4051b0 f21767d;

    static {
        AtomicIntegerFieldUpdater.newUpdater(C4369d.class, "consumed$volatile");
    }

    public /* synthetic */ C4369d(InterfaceC4051b0 interfaceC4051b0) {
        this(interfaceC4051b0, C8703g.f36530a, -3, EnumC4052c.SUSPEND);
    }

    @Override // p160fy.AbstractC4915e, p131ey.InterfaceC4387j
    /* JADX INFO: renamed from: c */
    public final Object mo2086c(InterfaceC4390k interfaceC4390k, Continuation continuation) throws Throwable {
        if (this.f23368b == -3) {
            Object objM11845l = AbstractC4374e1.m11845l(interfaceC4390k, this.f21767d, false, continuation);
            if (objM11845l == EnumC9174a.COROUTINE_SUSPENDED) {
                return objM11845l;
            }
        } else {
            Object objMo2086c = super.mo2086c(interfaceC4390k, continuation);
            if (objMo2086c == EnumC9174a.COROUTINE_SUSPENDED) {
                return objMo2086c;
            }
        }
        return Unit.f28134a;
    }

    @Override // p160fy.AbstractC4915e
    /* JADX INFO: renamed from: f */
    public final String mo11815f() {
        return "channel=" + this.f21767d;
    }

    @Override // p160fy.AbstractC4915e
    /* JADX INFO: renamed from: h */
    public final Object mo11813h(InterfaceC4077z interfaceC4077z, Continuation continuation) throws Throwable {
        Object objM11845l = AbstractC4374e1.m11845l(new C4935y(interfaceC4077z), this.f21767d, false, continuation);
        return objM11845l == EnumC9174a.COROUTINE_SUSPENDED ? objM11845l : Unit.f28134a;
    }

    @Override // p160fy.AbstractC4915e
    /* JADX INFO: renamed from: i */
    public final AbstractC4915e mo11814i(CoroutineContext coroutineContext, int i11, EnumC4052c enumC4052c) {
        return new C4369d(this.f21767d, coroutineContext, i11, enumC4052c);
    }

    @Override // p160fy.AbstractC4915e
    /* JADX INFO: renamed from: j */
    public final InterfaceC4387j mo11816j() {
        return new C4369d(this.f21767d);
    }

    @Override // p160fy.AbstractC4915e
    /* JADX INFO: renamed from: k */
    public final InterfaceC4051b0 mo11817k(CoroutineScope coroutineScope) {
        return this.f23368b == -3 ? this.f21767d : super.mo11817k(coroutineScope);
    }

    public C4369d(InterfaceC4051b0 interfaceC4051b0, CoroutineContext coroutineContext, int i11, EnumC4052c enumC4052c) {
        super(coroutineContext, i11, enumC4052c);
        this.f21767d = interfaceC4051b0;
        this.consumed$volatile = 0;
    }
}
