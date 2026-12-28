package p542x6;

import android.text.TextUtils;
import androidx.fragment.app.AbstractActivityC0464l0;
import androidx.window.sidecar.SidecarInterface;
import androidx.window.sidecar.SidecarProvider;
import p455t6.C9758k;
import p545x9.AbstractC11855q9;

/* JADX INFO: renamed from: x6.h */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11624h {
    /* JADX INFO: renamed from: a */
    public static SidecarInterface m20925a(AbstractActivityC0464l0 abstractActivityC0464l0) {
        return SidecarProvider.getSidecarImpl(abstractActivityC0464l0.getApplicationContext());
    }

    /* JADX INFO: renamed from: b */
    public static C9758k m20926b() {
        try {
            String apiVersion = SidecarProvider.getApiVersion();
            if (TextUtils.isEmpty(apiVersion)) {
                return null;
            }
            C9758k c9758k = C9758k.f40125f;
            return AbstractC11855q9.m21188a(apiVersion);
        } catch (NoClassDefFoundError | UnsupportedOperationException unused) {
            return null;
        }
    }
}
