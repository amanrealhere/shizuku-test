package p620zs;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6406k;
import p566xx.AbstractC12165o;

/* JADX INFO: renamed from: zs.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C13181b extends AbstractC6406k implements Function0 {

    /* JADX INFO: renamed from: b */
    public static final C13181b f48422b = new C13181b(0);

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        C13180a c13180a = C13180a.f48419c;
        String property = System.getProperty("java.version");
        AbstractC6405j.m14277e(property, "getProperty(\"java.version\")");
        try {
            List listM21660O = AbstractC12165o.m21660O(property, new char[]{'-', '_'});
            return listM21660O.size() == 2 ? new C13180a((String) listM21660O.get(0), Integer.parseInt((String) listM21660O.get(1))) : new C13180a(property, -1);
        } catch (Throwable unused) {
            return C13180a.f48419c;
        }
    }
}
