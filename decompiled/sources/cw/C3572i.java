package cw;

import java.util.List;
import java.util.ServiceLoader;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;

/* JADX INFO: renamed from: cw.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C3572i implements Function0 {

    /* JADX INFO: renamed from: a */
    public static final C3572i f19401a = new C3572i();

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        C3573j c3573j = C3573j.f19402a;
        ServiceLoader serviceLoaderLoad = ServiceLoader.load(InterfaceC3574k.class, InterfaceC3574k.class.getClassLoader());
        AbstractC6405j.m14277e(serviceLoaderLoad, "load(...)");
        List listM15762v0 = AbstractC7332o.m15762v0(serviceLoaderLoad);
        if (listM15762v0.isEmpty()) {
            throw new IllegalStateException("No MetadataExtensions instances found in the classpath. Please ensure that the META-INF/services/ is not stripped from your application and that the Java virtual machine is not running under a security manager");
        }
        return listM15762v0;
    }
}
