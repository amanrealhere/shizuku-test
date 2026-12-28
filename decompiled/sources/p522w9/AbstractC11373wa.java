package p522w9;

import io.ktor.utils.p222io.C5741b0;
import io.ktor.utils.p222io.C5743c0;
import io.ktor.utils.p222io.C5795l0;
import io.ktor.utils.p222io.C5799n0;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.AbstractC6422a;
import kotlinx.coroutines.CoroutineScope;
import p021ay.AbstractC0878d0;
import p021ay.C0915p1;
import p405qu.C8703g;

/* JADX INFO: renamed from: w9.wa */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11373wa {
    /* JADX INFO: renamed from: a */
    public static final C5795l0 m20613a(CoroutineScope coroutineScope, CoroutineContext coroutineContext, C5743c0 c5743c0, boolean z9, Function2 function2) {
        C0915p1 c0915p1M2345C = AbstractC0878d0.m2345C(coroutineScope, coroutineContext, null, new C5799n0(z9, c5743c0, function2, (AbstractC6422a) coroutineScope.mo1514d().mo2090U(AbstractC6422a.f28160b), null), 2);
        c0915p1M2345C.mo2405J(new C5741b0(2, c5743c0));
        return new C5795l0(c0915p1M2345C, c5743c0);
    }

    /* JADX INFO: renamed from: b */
    public static final C5795l0 m20614b(CoroutineScope coroutineScope, CoroutineContext coroutineContext, C5743c0 c5743c0, Function2 function2) {
        AbstractC6405j.m14278f(coroutineContext, "coroutineContext");
        return m20613a(coroutineScope, coroutineContext, c5743c0, false, function2);
    }

    /* JADX INFO: renamed from: c */
    public static final C5795l0 m20615c(CoroutineScope coroutineScope, CoroutineContext coroutineContext, boolean z9, Function2 function2) {
        AbstractC6405j.m14278f(coroutineScope, "<this>");
        AbstractC6405j.m14278f(coroutineContext, "coroutineContext");
        return m20613a(coroutineScope, coroutineContext, new C5743c0(z9), true, function2);
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ C5795l0 m20616d(CoroutineScope coroutineScope, CoroutineContext coroutineContext, Function2 function2, int i11) {
        if ((i11 & 1) != 0) {
            coroutineContext = C8703g.f36530a;
        }
        return m20615c(coroutineScope, coroutineContext, (i11 & 2) == 0, function2);
    }
}
