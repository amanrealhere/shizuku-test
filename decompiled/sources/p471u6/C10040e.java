package p471u6;

import android.app.Activity;
import android.content.Context;
import androidx.window.extensions.WindowExtensionsProvider;
import androidx.window.extensions.layout.WindowLayoutComponent;
import kotlin.jvm.internal.AbstractC6405j;
import p003a2.C0069z0;
import p359ow.C8056e;
import p455t6.AbstractC9753f;
import p455t6.C9752e;
import p578y9.AbstractC12704wd;

/* JADX INFO: renamed from: u6.e */
/* JADX INFO: loaded from: classes.dex */
public final class C10040e {

    /* JADX INFO: renamed from: a */
    public final ClassLoader f41076a;

    /* JADX INFO: renamed from: b */
    public final C9752e f41077b;

    /* JADX INFO: renamed from: c */
    public final C8056e f41078c;

    public C10040e(ClassLoader classLoader, C9752e c9752e) {
        this.f41076a = classLoader;
        this.f41077b = c9752e;
        this.f41078c = new C8056e(12, classLoader);
    }

    /* JADX INFO: renamed from: a */
    public final WindowLayoutComponent m19307a() {
        C8056e c8056e = this.f41078c;
        c8056e.getClass();
        boolean zM19308b = false;
        try {
            AbstractC6405j.m14277e(((ClassLoader) c8056e.f34116b).loadClass("androidx.window.extensions.WindowExtensionsProvider"), "loader.loadClass(WindowE…XTENSIONS_PROVIDER_CLASS)");
            if (AbstractC12704wd.m22214b("WindowExtensionsProvider#getWindowExtensions is not valid", new C0069z0(23, c8056e)) && AbstractC12704wd.m22214b("WindowExtensions#getWindowLayoutComponent is not valid", new C10039d(this, 3)) && AbstractC12704wd.m22214b("FoldingFeature class is not valid", new C10039d(this, 0))) {
                int iM19002a = AbstractC9753f.m19002a();
                if (iM19002a == 1) {
                    zM19308b = m19308b();
                } else if (2 <= iM19002a && iM19002a <= Integer.MAX_VALUE && m19308b()) {
                    if (AbstractC12704wd.m22214b("WindowLayoutComponent#addWindowLayoutInfoListener(" + Context.class.getName() + ", androidx.window.extensions.core.util.function.Consumer) is not valid", new C10039d(this, 2))) {
                        zM19308b = true;
                    }
                }
            }
        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
        }
        if (!zM19308b) {
            return null;
        }
        try {
            return WindowExtensionsProvider.getWindowExtensions().getWindowLayoutComponent();
        } catch (UnsupportedOperationException unused2) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m19308b() {
        return AbstractC12704wd.m22214b("WindowLayoutComponent#addWindowLayoutInfoListener(" + Activity.class.getName() + ", java.util.function.Consumer) is not valid", new C10039d(this, 1));
    }
}
