package rs;

import io.ktor.utils.p222io.jvm.javaio.AbstractC5790m;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6406k;

/* JADX INFO: renamed from: rs.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C9149a extends AbstractC6406k implements Function0 {

    /* JADX INFO: renamed from: b */
    public static final C9149a f38008b = new C9149a(0);

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        try {
            ThreadLocal threadLocal = AbstractC5790m.f26192a;
            return AbstractC5790m.class.getMethod("isParkingAllowed", null);
        } catch (Throwable unused) {
            return null;
        }
    }
}
