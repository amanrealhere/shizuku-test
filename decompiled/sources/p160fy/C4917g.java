package p160fy;

import androidx.lifecycle.C0548l0;
import androidx.room.C0643g1;
import androidx.room.C0668p;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import my.AbstractC7421i;
import my.C7420h;
import p021ay.AbstractC0878d0;
import p021ay.C0940y;
import p106dy.C4076y;
import p106dy.EnumC4052c;
import p106dy.InterfaceC4051b0;
import p106dy.InterfaceC4077z;
import p474u9.AbstractC10326z6;
import ru.EnumC9174a;

/* JADX INFO: renamed from: fy.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C4917g extends AbstractC4915e {

    /* JADX INFO: renamed from: d */
    public final C0668p f23375d;

    /* JADX INFO: renamed from: e */
    public final int f23376e;

    public C4917g(C0668p c0668p, int i11, CoroutineContext coroutineContext, int i12, EnumC4052c enumC4052c) {
        super(coroutineContext, i12, enumC4052c);
        this.f23375d = c0668p;
        this.f23376e = i11;
    }

    @Override // p160fy.AbstractC4915e
    /* JADX INFO: renamed from: f */
    public final String mo11815f() {
        return "concurrency=" + this.f23376e;
    }

    @Override // p160fy.AbstractC4915e
    /* JADX INFO: renamed from: h */
    public final Object mo11813h(InterfaceC4077z interfaceC4077z, Continuation continuation) {
        int i11 = AbstractC7421i.f31053a;
        Object objMo2086c = this.f23375d.mo2086c(new C0643g1((Job) continuation.getContext().mo2090U(C0940y.f3999b), new C7420h(this.f23376e), interfaceC4077z, new C4935y(interfaceC4077z), 3), continuation);
        return objMo2086c == EnumC9174a.COROUTINE_SUSPENDED ? objMo2086c : Unit.f28134a;
    }

    @Override // p160fy.AbstractC4915e
    /* JADX INFO: renamed from: i */
    public final AbstractC4915e mo11814i(CoroutineContext coroutineContext, int i11, EnumC4052c enumC4052c) {
        return new C4917g(this.f23375d, this.f23376e, coroutineContext, i11, enumC4052c);
    }

    @Override // p160fy.AbstractC4915e
    /* JADX INFO: renamed from: k */
    public final InterfaceC4051b0 mo11817k(CoroutineScope coroutineScope) {
        Function2 c0548l0 = new C0548l0(this, (Continuation) null, 17);
        EnumC4052c enumC4052c = EnumC4052c.SUSPEND;
        CoroutineStart coroutineStart = CoroutineStart.DEFAULT;
        C4076y c4076y = new C4076y(AbstractC0878d0.m2346D(coroutineScope, this.f23367a), AbstractC10326z6.m19579a(this.f23368b, 4, enumC4052c), true, true);
        c4076y.m2331s0(coroutineStart, c4076y, c0548l0);
        return c4076y;
    }
}
