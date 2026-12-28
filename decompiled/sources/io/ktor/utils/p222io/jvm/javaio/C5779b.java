package io.ktor.utils.p222io.jvm.javaio;

import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.Job;
import lu.C6864m;
import p021ay.InterfaceC0905m0;
import p522w9.AbstractC11267qe;
import p545x9.AbstractC11960z6;

/* JADX INFO: renamed from: io.ktor.utils.io.jvm.javaio.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5779b implements Continuation {

    /* JADX INFO: renamed from: a */
    public final CoroutineContext f26160a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC5780c f26161b;

    public C5779b(AbstractC5780c abstractC5780c) {
        CoroutineContext coroutineContextM21366c;
        this.f26161b = abstractC5780c;
        Job job = abstractC5780c.f26163a;
        if (job != null) {
            C5791n c5791n = C5791n.f26193c;
            c5791n.getClass();
            coroutineContextM21366c = AbstractC11960z6.m21366c(job, c5791n);
        } else {
            coroutineContextM21366c = C5791n.f26193c;
        }
        this.f26160a = coroutineContextM21366c;
    }

    @Override // kotlin.coroutines.Continuation
    public final CoroutineContext getContext() {
        return this.f26160a;
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        Object obj2;
        boolean z9;
        Throwable thM14262a;
        Job job;
        Object objM14262a = Result.m14262a(obj);
        if (objM14262a == null) {
            objM14262a = Unit.f28134a;
        }
        AbstractC5780c abstractC5780c = this.f26161b;
        do {
            obj2 = abstractC5780c.state;
            z9 = obj2 instanceof Thread;
            if (!(z9 ? true : obj2 instanceof Continuation ? true : AbstractC6405j.m14274b(obj2, this))) {
                return;
            }
        } while (!AbstractC5780c.f26162f.compareAndSet(abstractC5780c, obj2, objM14262a));
        if (z9) {
            InterfaceC5789l interfaceC5789l = (InterfaceC5789l) AbstractC5790m.f26192a.get();
            if (interfaceC5789l == null) {
                interfaceC5789l = C5783f.f26172b;
            }
            interfaceC5789l.mo13378b(obj2);
        } else if ((obj2 instanceof Continuation) && (thM14262a = Result.m14262a(obj)) != null) {
            ((Continuation) obj2).resumeWith(AbstractC11267qe.m20541a(thM14262a));
        }
        if ((obj instanceof C6864m) && !(Result.m14262a(obj) instanceof CancellationException) && (job = this.f26161b.f26163a) != null) {
            job.mo2419e(null);
        }
        InterfaceC0905m0 interfaceC0905m0 = this.f26161b.f26165c;
        if (interfaceC0905m0 != null) {
            interfaceC0905m0.dispose();
        }
    }
}
