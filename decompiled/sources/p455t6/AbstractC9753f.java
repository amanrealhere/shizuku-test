package p455t6;

import android.util.Log;
import androidx.window.extensions.WindowExtensionsProvider;
import kotlin.jvm.internal.AbstractC6416u;

/* JADX INFO: renamed from: t6.f */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9753f {

    /* JADX INFO: renamed from: a */
    public static final String f40116a = AbstractC6416u.f28156a.mo14287b(AbstractC9753f.class).mo14268k();

    /* JADX INFO: renamed from: a */
    public static int m19002a() {
        String str = f40116a;
        try {
            return WindowExtensionsProvider.getWindowExtensions().getVendorApiLevel();
        } catch (NoClassDefFoundError unused) {
            if (AbstractC9750c.f40111a != EnumC9757j.LOG) {
                return 0;
            }
            Log.d(str, "Embedding extension version not found");
            return 0;
        } catch (UnsupportedOperationException unused2) {
            if (AbstractC9750c.f40111a != EnumC9757j.LOG) {
                return 0;
            }
            Log.d(str, "Stub Extension");
            return 0;
        }
    }
}
