package com.samsung.android.app.sdk.deepsky.textextraction.util.sep;

import android.app.admin.DevicePolicyManager;
import android.content.ComponentName;
import android.content.Context;
import android.os.Process;
import android.os.UserHandle;
import android.os.UserManager;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LibLogger;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\b¨\u0006\u0010"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/util/sep/SemApiCompat;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "isAfwForByod", "(Landroid/content/Context;)Z", "isAfwForCl", "", "id", "Landroid/os/UserHandle;", "getUserHandle", "(I)Landroid/os/UserHandle;", "isAfw", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class SemApiCompat {
    public static final SemApiCompat INSTANCE = new SemApiCompat();

    private SemApiCompat() {
    }

    private final UserHandle getUserHandle(int id2) {
        if (id2 == -1) {
            UserHandle SEM_ALL = UserHandle.SEM_ALL;
            AbstractC6405j.m14277e(SEM_ALL, "SEM_ALL");
            return SEM_ALL;
        }
        if (id2 != 0) {
            UserHandle SEM_CURRENT = UserHandle.SEM_CURRENT;
            AbstractC6405j.m14277e(SEM_CURRENT, "SEM_CURRENT");
            return SEM_CURRENT;
        }
        UserHandle SEM_OWNER = UserHandle.SEM_OWNER;
        AbstractC6405j.m14277e(SEM_OWNER, "SEM_OWNER");
        return SEM_OWNER;
    }

    private final boolean isAfwForByod(Context context) {
        try {
            Object systemService = context.getSystemService("user");
            AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.os.UserManager");
            UserManager userManager = (UserManager) systemService;
            if (userManager.getUserCount() > 1) {
                return !AbstractC6405j.m14274b(getUserHandle(0), Process.myUserHandle()) && userManager.getUserProfiles().size() > 1;
            }
        } catch (SecurityException e2) {
            LibLogger.m5342e("SemApiCompat", "isAfwForByod failed " + e2.getMessage());
        }
        return false;
    }

    private final boolean isAfwForCl(Context context) {
        Object systemService = context.getSystemService("device_policy");
        AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.app.admin.DevicePolicyManager");
        DevicePolicyManager devicePolicyManager = (DevicePolicyManager) systemService;
        List<ComponentName> activeAdmins = devicePolicyManager.getActiveAdmins();
        if (activeAdmins == null || activeAdmins.isEmpty()) {
            return false;
        }
        Iterator<T> it = activeAdmins.iterator();
        while (it.hasNext()) {
            if (devicePolicyManager.isDeviceOwnerApp(((ComponentName) it.next()).getPackageName())) {
                return true;
            }
        }
        return false;
    }

    public final boolean isAfw(Context context) {
        AbstractC6405j.m14278f(context, "context");
        boolean zIsAfwForByod = isAfwForByod(context);
        boolean zIsAfwForCl = isAfwForCl(context);
        LibLogger.m5341d("SemApiCompat", "isAfwForByod(" + zIsAfwForByod + "), isAfwForCl(" + zIsAfwForCl + ")");
        return zIsAfwForByod || zIsAfwForCl;
    }
}
