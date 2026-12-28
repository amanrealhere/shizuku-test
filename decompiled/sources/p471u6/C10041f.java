package p471u6;

import androidx.window.extensions.layout.WindowLayoutComponent;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6406k;
import p455t6.AbstractC9753f;
import p455t6.C9752e;
import p520w6.C10933a;
import p520w6.C10935c;
import p520w6.C10936d;

/* JADX INFO: renamed from: u6.f */
/* JADX INFO: loaded from: classes.dex */
public final class C10041f extends AbstractC6406k implements Function0 {

    /* JADX INFO: renamed from: b */
    public static final C10041f f41079b = new C10041f(0);

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        WindowLayoutComponent windowLayoutComponentM19307a;
        try {
            ClassLoader loader = InterfaceC10043h.class.getClassLoader();
            C10040e c10040e = loader != null ? new C10040e(loader, new C9752e(loader)) : null;
            if (c10040e == null || (windowLayoutComponentM19307a = c10040e.m19307a()) == null) {
                return null;
            }
            AbstractC6405j.m14277e(loader, "loader");
            C9752e c9752e = new C9752e(loader);
            int iM19002a = AbstractC9753f.m19002a();
            if (iM19002a >= 2) {
                return new C10936d(windowLayoutComponentM19307a);
            }
            return iM19002a == 1 ? new C10935c(windowLayoutComponentM19307a, c9752e) : new C10933a();
        } catch (Throwable unused) {
            C10042g c10042g = C10042g.f41080a;
            return null;
        }
    }
}
