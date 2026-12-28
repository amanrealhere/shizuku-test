package p358ov;

import java.util.ServiceLoader;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import p271kx.C6452l;

/* JADX INFO: renamed from: ov.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C8031a implements Function0 {

    /* JADX INFO: renamed from: b */
    public static final C8031a f34001b = new C8031a(0);

    /* JADX INFO: renamed from: c */
    public static final C8031a f34002c = new C8031a(1);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f34003a;

    public /* synthetic */ C8031a(int i11) {
        this.f34003a = i11;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f34003a) {
            case 0:
                C8032b c8032b = C8032b.f34004a;
                ServiceLoader serviceLoaderLoad = ServiceLoader.load(InterfaceC8033c.class, InterfaceC8033c.class.getClassLoader());
                AbstractC6405j.m14275c(serviceLoaderLoad);
                InterfaceC8033c interfaceC8033c = (InterfaceC8033c) AbstractC7332o.m15721I(serviceLoaderLoad);
                if (interfaceC8033c != null) {
                    return interfaceC8033c;
                }
                throw new IllegalStateException("No BuiltInsLoader implementation was found. Please ensure that the META-INF/services/ is not stripped from your application and that the Java virtual machine is not running under a security manager");
            default:
                C8035e c8035e = new C8035e(new C6452l("DefaultBuiltIns"));
                c8035e.m17082c();
                return c8035e;
        }
    }
}
