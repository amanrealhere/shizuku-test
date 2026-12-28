package my;

import ec.C4223b;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function3;
import p021ay.C0901l;
import p021ay.C0904m;
import p021ay.InterfaceC0898k;
import p021ay.InterfaceC0945z1;
import p195hi.C5422b;
import p203hy.AbstractC5532q;

/* JADX INFO: renamed from: my.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C7413a implements InterfaceC0898k, InterfaceC0945z1 {

    /* JADX INFO: renamed from: a */
    public final C0904m f31040a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C7414b f31041b;

    public C7413a(C7414b c7414b, C0904m c0904m) {
        this.f31041b = c7414b;
        this.f31040a = c0904m;
    }

    @Override // p021ay.InterfaceC0898k
    /* JADX INFO: renamed from: a */
    public final boolean mo2440a() {
        return this.f31040a.mo2440a();
    }

    @Override // p021ay.InterfaceC0945z1
    /* JADX INFO: renamed from: b */
    public final void mo2452b(AbstractC5532q abstractC5532q, int i11) {
        this.f31040a.mo2452b(abstractC5532q, i11);
    }

    @Override // kotlin.coroutines.Continuation
    public final CoroutineContext getContext() {
        return this.f31040a.f3958e;
    }

    @Override // p021ay.InterfaceC0898k
    /* JADX INFO: renamed from: q */
    public final C4223b mo2441q(Object obj, Function3 function3) {
        C7414b c7414b = this.f31041b;
        C0901l c0901l = new C0901l(c7414b, this);
        C4223b c4223bM2451E = this.f31040a.m2451E((Unit) obj, c0901l);
        if (c4223bM2451E != null) {
            C7414b.f31042H.set(c7414b, null);
        }
        return c4223bM2451E;
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        this.f31040a.resumeWith(obj);
    }

    @Override // p021ay.InterfaceC0898k
    /* JADX INFO: renamed from: v */
    public final void mo2442v(Object obj, Function3 function3) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C7414b.f31042H;
        C7414b c7414b = this.f31041b;
        atomicReferenceFieldUpdater.set(c7414b, null);
        C5422b c5422b = new C5422b(c7414b, this);
        C0904m c0904m = this.f31040a;
        c0904m.m2449B(Unit.f28134a, c0904m.f3944c, new C0901l(0, c5422b));
    }

    @Override // p021ay.InterfaceC0898k
    /* JADX INFO: renamed from: w */
    public final boolean mo2443w(Throwable th2) {
        return this.f31040a.mo2443w(th2);
    }

    @Override // p021ay.InterfaceC0898k
    /* JADX INFO: renamed from: z */
    public final void mo2444z(Object obj) {
        this.f31040a.mo2444z(obj);
    }
}
