package p106dy;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p522w9.AbstractC11056fb;
import ru.EnumC9174a;

/* JADX INFO: renamed from: dy.v */
/* JADX INFO: loaded from: classes2.dex */
public final class C4073v extends C4048a {

    /* JADX INFO: renamed from: e */
    public Continuation f20961e;

    @Override // p106dy.AbstractC4065n, p106dy.InterfaceC4053c0
    /* JADX INFO: renamed from: b */
    public final boolean mo11472b(Throwable th2) {
        boolean zMo11472b = super.mo11472b(th2);
        start();
        return zMo11472b;
    }

    @Override // p106dy.AbstractC4065n, p106dy.InterfaceC4053c0
    /* JADX INFO: renamed from: c */
    public final Object mo11473c(Object obj) {
        start();
        return super.mo11473c(obj);
    }

    @Override // p106dy.AbstractC4065n, p106dy.InterfaceC4053c0
    /* JADX INFO: renamed from: k */
    public final Object mo11474k(Object obj, Continuation continuation) {
        start();
        Object objMo11474k = super.mo11474k(obj, continuation);
        return objMo11474k == EnumC9174a.COROUTINE_SUSPENDED ? objMo11474k : Unit.f28134a;
    }

    @Override // p021ay.C0891h1
    /* JADX INFO: renamed from: k0 */
    public final void mo2425k0() {
        AbstractC11056fb.m20380a(this.f20961e, this);
    }
}
