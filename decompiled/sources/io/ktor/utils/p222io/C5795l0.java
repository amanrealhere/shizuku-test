package io.ktor.utils.p222io;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.Job;
import p021ay.C0891h1;
import p021ay.C0915p1;
import p021ay.C0940y;
import p021ay.InterfaceC0905m0;
import p021ay.InterfaceC0913p;
import p405qu.InterfaceC8701e;
import p405qu.InterfaceC8702f;
import p534wx.InterfaceC11562j;
import p545x9.AbstractC11960z6;

/* JADX INFO: renamed from: io.ktor.utils.io.l0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C5795l0 implements Job {

    /* JADX INFO: renamed from: a */
    public final C0915p1 f26205a;

    /* JADX INFO: renamed from: b */
    public final C5743c0 f26206b;

    public C5795l0(C0915p1 c0915p1, C5743c0 c5743c0) {
        this.f26205a = c0915p1;
        this.f26206b = c5743c0;
    }

    @Override // kotlin.coroutines.CoroutineContext
    /* JADX INFO: renamed from: F */
    public final CoroutineContext mo2088F(InterfaceC8702f key) {
        AbstractC6405j.m14278f(key, "key");
        return AbstractC11960z6.m21365b(this.f26205a, key);
    }

    @Override // kotlinx.coroutines.Job
    /* JADX INFO: renamed from: J */
    public final InterfaceC0905m0 mo2405J(Function1 function1) {
        return this.f26205a.mo2405J(function1);
    }

    @Override // kotlin.coroutines.CoroutineContext
    /* JADX INFO: renamed from: P */
    public final Object mo2089P(Object obj, Function2 function2) {
        return function2.invoke(obj, this.f26205a);
    }

    @Override // kotlinx.coroutines.Job
    /* JADX INFO: renamed from: T */
    public final boolean mo2411T() {
        return this.f26205a.mo2411T();
    }

    @Override // kotlin.coroutines.CoroutineContext
    /* JADX INFO: renamed from: U */
    public final InterfaceC8701e mo2090U(InterfaceC8702f key) {
        AbstractC6405j.m14278f(key, "key");
        return AbstractC11960z6.m21364a(this.f26205a, key);
    }

    @Override // kotlinx.coroutines.Job
    /* JADX INFO: renamed from: X */
    public final InterfaceC0913p mo2413X(C0891h1 c0891h1) {
        return this.f26205a.mo2413X(c0891h1);
    }

    @Override // kotlinx.coroutines.Job
    /* JADX INFO: renamed from: a */
    public final boolean mo2415a() {
        return this.f26205a.mo2415a();
    }

    @Override // kotlinx.coroutines.Job
    /* JADX INFO: renamed from: e */
    public final void mo2419e(CancellationException cancellationException) {
        this.f26205a.mo2419e(cancellationException);
    }

    @Override // kotlinx.coroutines.Job
    public final InterfaceC11562j getChildren() {
        return this.f26205a.getChildren();
    }

    @Override // p405qu.InterfaceC8701e
    public final InterfaceC8702f getKey() {
        return C0940y.f3999b;
    }

    @Override // kotlinx.coroutines.Job
    public final boolean isCancelled() {
        return this.f26205a.isCancelled();
    }

    @Override // kotlin.coroutines.CoroutineContext
    /* JADX INFO: renamed from: j */
    public final CoroutineContext mo2091j(CoroutineContext context) {
        AbstractC6405j.m14278f(context, "context");
        return AbstractC11960z6.m21366c(context, this.f26205a);
    }

    @Override // kotlinx.coroutines.Job
    /* JADX INFO: renamed from: l */
    public final Object mo2426l(Continuation continuation) {
        return this.f26205a.mo2426l(continuation);
    }

    @Override // kotlinx.coroutines.Job
    /* JADX INFO: renamed from: r */
    public final InterfaceC0905m0 mo2431r(boolean z9, boolean z11, Function1 function1) {
        return this.f26205a.mo2431r(z9, z11, function1);
    }

    @Override // kotlinx.coroutines.Job
    public final boolean start() {
        return this.f26205a.start();
    }

    @Override // kotlinx.coroutines.Job
    /* JADX INFO: renamed from: t */
    public final CancellationException mo2432t() {
        return this.f26205a.mo2432t();
    }

    public final String toString() {
        return "ChannelJob[" + this.f26205a + ']';
    }
}
