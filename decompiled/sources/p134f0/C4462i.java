package p134f0;

import kotlin.Unit;
import p106dy.EnumC4052c;
import p131ey.AbstractC4374e1;
import p131ey.C4371d1;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: f0.i */
/* JADX INFO: loaded from: classes.dex */
public final class C4462i {

    /* JADX INFO: renamed from: a */
    public final C4371d1 f21987a = AbstractC4374e1.m11835b(0, 16, EnumC4052c.DROP_OLDEST, 1);

    /* JADX INFO: renamed from: a */
    public final Object m11867a(InterfaceC4461h interfaceC4461h, AbstractC9529c abstractC9529c) throws Throwable {
        Object objMo2071h = this.f21987a.mo2071h(interfaceC4461h, abstractC9529c);
        return objMo2071h == EnumC9174a.COROUTINE_SUSPENDED ? objMo2071h : Unit.f28134a;
    }

    /* JADX INFO: renamed from: b */
    public final void m11868b(InterfaceC4461h interfaceC4461h) {
        this.f21987a.mo4803e(interfaceC4461h);
    }
}
