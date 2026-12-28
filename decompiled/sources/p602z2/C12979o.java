package p602z2;

import androidx.room.C0656l;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.C6425d;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p021ay.C0884f0;
import p203hy.C5518c;
import p405qu.C8703g;
import p405qu.C8704h;
import p545x9.AbstractC11698d8;
import ru.C9175b;
import ru.C9176c;
import ru.EnumC9174a;

/* JADX INFO: renamed from: z2.o */
/* JADX INFO: loaded from: classes.dex */
public final class C12979o {

    /* JADX INFO: renamed from: a */
    public static final C5518c f47982a = new C5518c();

    /* JADX INFO: renamed from: b */
    public static final C6425d f47983b = AbstractC0899k0.f3949b;

    /* JADX INFO: renamed from: a */
    public static C12978n m22517a(CoroutineContext coroutineContext, boolean z9, Function2 function2) {
        C0884f0 c0884f0M2364f = AbstractC0878d0.m2364f(f47982a, coroutineContext, z9 ? CoroutineStart.UNDISPATCHED : CoroutineStart.DEFAULT, function2);
        C12978n c12978n = new C12978n(c0884f0M2364f);
        C0656l c0656l = new C0656l(1, c0884f0M2364f, Deferred.class, "await", "await(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, 21);
        C8703g c8703g = C8703g.f36530a;
        C6425d c6425d = f47983b;
        new C8704h(AbstractC11698d8.m20977b(c6425d == c8703g ? new C9175b(c12978n, c0656l) : new C9176c(c12978n, c6425d, c0656l)), EnumC9174a.COROUTINE_SUSPENDED).resumeWith(Unit.f28134a);
        return c12978n;
    }
}
