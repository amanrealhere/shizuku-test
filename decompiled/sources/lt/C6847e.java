package lt;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6406k;

/* JADX INFO: renamed from: lt.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C6847e extends AbstractC6406k implements Function0 {

    /* JADX INFO: renamed from: b */
    public static final C6847e f29810b = new C6847e(0);

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        try {
            return Throwable.class.getMethod("addSuppressed", Throwable.class);
        } catch (Throwable unused) {
            return null;
        }
    }
}
