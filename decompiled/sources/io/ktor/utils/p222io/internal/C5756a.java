package io.ktor.utils.p222io.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.Job;
import p021ay.InterfaceC0905m0;

/* JADX INFO: renamed from: io.ktor.utils.io.internal.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5756a implements Function1 {

    /* JADX INFO: renamed from: a */
    public final Job f26111a;

    /* JADX INFO: renamed from: b */
    public InterfaceC0905m0 f26112b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C5757b f26113c;

    public C5756a(C5757b c5757b, Job job) {
        this.f26113c = c5757b;
        this.f26111a = job;
        InterfaceC0905m0 interfaceC0905m0Mo2431r = job.mo2431r(true, true, this);
        if (job.mo2415a()) {
            this.f26112b = interfaceC0905m0Mo2431r;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m13344a() {
        InterfaceC0905m0 interfaceC0905m0 = this.f26112b;
        if (interfaceC0905m0 != null) {
            this.f26112b = null;
            interfaceC0905m0.dispose();
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Throwable th2 = (Throwable) obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C5757b.f26115b;
        C5757b c5757b = this.f26113c;
        atomicReferenceFieldUpdater.compareAndSet(c5757b, this, null);
        m13344a();
        if (th2 != null) {
            C5757b.m13345b(c5757b, this.f26111a, th2);
        }
        return Unit.f28134a;
    }
}
