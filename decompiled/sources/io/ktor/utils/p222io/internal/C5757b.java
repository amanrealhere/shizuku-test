package io.ktor.utils.p222io.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.Job;
import p021ay.C0940y;
import p405qu.C8703g;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;

/* JADX INFO: renamed from: io.ktor.utils.io.internal.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5757b implements Continuation {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f26114a = AtomicReferenceFieldUpdater.newUpdater(C5757b.class, Object.class, "state");

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f26115b = AtomicReferenceFieldUpdater.newUpdater(C5757b.class, Object.class, "jobCancellationHandler");
    private volatile /* synthetic */ Object state = null;
    private volatile /* synthetic */ Object jobCancellationHandler = null;

    /* JADX INFO: renamed from: b */
    public static final void m13345b(C5757b c5757b, Job job, Throwable th2) {
        Object obj;
        Continuation continuation;
        do {
            obj = c5757b.state;
            if (!(obj instanceof Continuation)) {
                return;
            }
            continuation = (Continuation) obj;
            if (continuation.getContext().mo2090U(C0940y.f3999b) != job) {
                return;
            }
        } while (!f26114a.compareAndSet(c5757b, obj, null));
        continuation.resumeWith(AbstractC11267qe.m20541a(th2));
    }

    /* JADX INFO: renamed from: c */
    public final void m13346c(Throwable cause) {
        AbstractC6405j.m14278f(cause, "cause");
        resumeWith(AbstractC11267qe.m20541a(cause));
        C5756a c5756a = (C5756a) f26115b.getAndSet(this, null);
        if (c5756a != null) {
            c5756a.m13344a();
        }
    }

    /* JADX INFO: renamed from: d */
    public final Object m13347d(Continuation continuation) {
        Object obj;
        C5756a c5756a;
        while (true) {
            Object obj2 = this.state;
            if (obj2 == null) {
                if (f26114a.compareAndSet(this, null, continuation)) {
                    Job job = (Job) continuation.getContext().mo2090U(C0940y.f3999b);
                    C5756a c5756a2 = (C5756a) this.jobCancellationHandler;
                    if ((c5756a2 != null ? c5756a2.f26111a : null) != job) {
                        if (job == null) {
                            C5756a c5756a3 = (C5756a) f26115b.getAndSet(this, null);
                            if (c5756a3 != null) {
                                c5756a3.m13344a();
                            }
                        } else {
                            C5756a c5756a4 = new C5756a(this, job);
                            do {
                                obj = this.jobCancellationHandler;
                                c5756a = (C5756a) obj;
                                if (c5756a != null && c5756a.f26111a == job) {
                                    c5756a4.m13344a();
                                }
                            } while (!f26115b.compareAndSet(this, obj, c5756a4));
                            if (c5756a != null) {
                                c5756a.m13344a();
                            }
                        }
                    }
                    return EnumC9174a.COROUTINE_SUSPENDED;
                }
            } else if (f26114a.compareAndSet(this, obj2, null)) {
                if (obj2 instanceof Throwable) {
                    throw ((Throwable) obj2);
                }
                return obj2;
            }
        }
    }

    @Override // kotlin.coroutines.Continuation
    public final CoroutineContext getContext() {
        CoroutineContext context;
        Object obj = this.state;
        Continuation continuation = obj instanceof Continuation ? (Continuation) obj : null;
        return (continuation == null || (context = continuation.getContext()) == null) ? C8703g.f36530a : context;
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        Object obj2;
        Object objM14262a;
        do {
            obj2 = this.state;
            if (obj2 == null) {
                objM14262a = Result.m14262a(obj);
                if (objM14262a == null) {
                    AbstractC11267qe.m20542b(obj);
                    objM14262a = obj;
                }
            } else if (!(obj2 instanceof Continuation)) {
                return;
            } else {
                objM14262a = null;
            }
        } while (!f26114a.compareAndSet(this, obj2, objM14262a));
        if (obj2 instanceof Continuation) {
            ((Continuation) obj2).resumeWith(obj);
        }
    }
}
