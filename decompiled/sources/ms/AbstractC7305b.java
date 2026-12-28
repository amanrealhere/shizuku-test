package ms;

import io.ktor.utils.p222io.InterfaceC5745d0;
import io.ktor.utils.p222io.InterfaceC5753h0;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AbstractC6405j;
import p021ay.C0932v0;
import p500v9.C10736h;
import p522w9.AbstractC11373wa;

/* JADX INFO: renamed from: ms.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7305b {

    /* JADX INFO: renamed from: a */
    public static final C10736h f30882a = new C10736h(12);

    /* JADX INFO: renamed from: b */
    public static final C10736h f30883b = new C10736h(12);

    /* JADX INFO: renamed from: c */
    public static final C10736h f30884c = new C10736h(12);

    /* JADX INFO: renamed from: d */
    public static final C10736h f30885d = new C10736h(12);

    /* JADX INFO: renamed from: e */
    public static final C10736h f30886e = new C10736h(12);

    /* JADX INFO: renamed from: a */
    public static final InterfaceC5745d0 m15620a(InterfaceC5753h0 interfaceC5753h0, CoroutineContext context, Long l11, Function3 function3) {
        AbstractC6405j.m14278f(interfaceC5753h0, "<this>");
        AbstractC6405j.m14278f(context, "context");
        return AbstractC11373wa.m20615c(C0932v0.f3988a, context, true, new C7304a(l11, interfaceC5753h0, function3, null)).f26206b;
    }

    /* JADX INFO: renamed from: b */
    public static final Throwable m15621b(Throwable th2) {
        AbstractC6405j.m14278f(th2, "<this>");
        Throwable cause = th2;
        while (cause instanceof CancellationException) {
            CancellationException cancellationException = (CancellationException) cause;
            if (!cause.equals(cancellationException.getCause())) {
                cause = cancellationException.getCause();
            }
        }
        return cause == null ? th2 : cause;
    }
}
