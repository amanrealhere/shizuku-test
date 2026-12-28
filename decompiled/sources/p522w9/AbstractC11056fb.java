package p522w9;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p021ay.AbstractC0867a;
import p203hy.AbstractC5516a;
import p545x9.AbstractC11698d8;

/* JADX INFO: renamed from: w9.fb */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11056fb {
    /* JADX INFO: renamed from: a */
    public static final void m20380a(Continuation continuation, AbstractC0867a abstractC0867a) {
        try {
            AbstractC5516a.m13050h(Unit.f28134a, AbstractC11698d8.m20977b(continuation));
        } catch (Throwable th2) {
            abstractC0867a.resumeWith(AbstractC11267qe.m20541a(th2));
            throw th2;
        }
    }
}
