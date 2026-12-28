package p139f5;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.IBinder;
import android.text.TextUtils;
import java.util.HashSet;
import java.util.List;
import p028b5.AbstractC1013d0;
import p084d5.AbstractC3933g;

/* JADX INFO: renamed from: f5.z0 */
/* JADX INFO: loaded from: classes.dex */
public final class C4619z0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC4617y0 f22775a;

    static {
        HashSet hashSet = AbstractC1013d0.f4326a;
        synchronized (AbstractC1013d0.class) {
            if (AbstractC1013d0.f4326a.add("media3.session")) {
                AbstractC1013d0.f4327b += ", media3.session";
            }
        }
        AbstractC3933g.m11366a(0);
        AbstractC3933g.m11366a(1);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0038  */
    /* JADX WARN: Code duplicated, block: B:18:0x004f  */
    public C4619z0(Context context, ComponentName componentName) {
        int i11;
        int i12;
        int i13;
        PackageManager packageManager = context.getPackageManager();
        try {
            i11 = packageManager.getApplicationInfo(componentName.getPackageName(), 0).uid;
        } catch (PackageManager.NameNotFoundException unused) {
            i11 = -1;
        }
        int i14 = i11;
        if (!m12078a(packageManager, "androidx.media3.session.MediaLibraryService", componentName)) {
            if (m12078a(packageManager, "androidx.media3.session.MediaSessionService", componentName)) {
                i13 = 1;
            } else {
                if (!m12078a(packageManager, "android.media.browse.MediaBrowserService", componentName)) {
                    throw new IllegalArgumentException("Failed to resolve SessionToken for " + componentName + ". Manifest doesn't declare one of either MediaSessionService, MediaLibraryService, MediaBrowserService or MediaBrowserServiceCompat. Use service's full name.");
                }
                i12 = 101;
            }
            if (i12 != 101) {
                this.f22775a = new C4568a1(i14, i12, 0, 0, componentName.getPackageName(), componentName.getClassName(), componentName, null, Bundle.EMPTY, null);
            } else {
                this.f22775a = new C4571b1(i14, componentName);
            }
        }
        i13 = 2;
        i12 = i13;
        if (i12 != 101) {
            this.f22775a = new C4568a1(i14, i12, 0, 0, componentName.getPackageName(), componentName.getClassName(), componentName, null, Bundle.EMPTY, null);
        } else {
            this.f22775a = new C4571b1(i14, componentName);
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m12078a(PackageManager packageManager, String str, ComponentName componentName) {
        ServiceInfo serviceInfo;
        Intent intent = new Intent(str);
        intent.setPackage(componentName.getPackageName());
        List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 128);
        if (listQueryIntentServices != null) {
            for (int i11 = 0; i11 < listQueryIntentServices.size(); i11++) {
                ResolveInfo resolveInfo = listQueryIntentServices.get(i11);
                if (resolveInfo != null && (serviceInfo = resolveInfo.serviceInfo) != null && TextUtils.equals(serviceInfo.name, componentName.getClassName())) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C4619z0) {
            return this.f22775a.equals(((C4619z0) obj).f22775a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f22775a.hashCode();
    }

    public final String toString() {
        return this.f22775a.toString();
    }

    public C4619z0(int i11, int i12, int i13, String str, InterfaceC4584i interfaceC4584i, Bundle bundle, MediaSession.Token token) {
        str.getClass();
        IBinder iBinder = ((C4580g) interfaceC4584i).f22557g;
        bundle.getClass();
        this.f22775a = new C4568a1(i11, 0, i12, i13, str, "", null, iBinder, bundle, token);
    }
}
