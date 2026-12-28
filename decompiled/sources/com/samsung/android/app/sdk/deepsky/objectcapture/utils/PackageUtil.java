package com.samsung.android.app.sdk.deepsky.objectcapture.utils;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.app.sdk.deepsky.objectcapture.logger.LibLogger;
import com.samsung.android.scloud.lib.platform.api.ScpmApiContract;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0002J\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005J\u0016\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/objectcapture/utils/PackageUtil;", "", "<init>", "()V", "TAG", "", "getApplicationInfo", "Landroid/content/pm/ApplicationInfo;", "context", "Landroid/content/Context;", ScpmApiContract.Key.PACKAGE_NAME, "isPackageInstalled", "", "isPackageEnabled", "deepsky-sdk-objectcapture-9.5.9_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class PackageUtil {
    public static final PackageUtil INSTANCE = new PackageUtil();
    private static final String TAG = "PackageUtil";

    private PackageUtil() {
    }

    private final ApplicationInfo getApplicationInfo(Context context, String packageName) {
        try {
            return context.getPackageManager().getApplicationInfo(packageName, 128);
        } catch (PackageManager.NameNotFoundException unused) {
            LibLogger.m5250e(TAG, "getApplicationInfo: " + packageName + " is not installed");
            return null;
        }
    }

    public final boolean isPackageEnabled(Context context, String packageName) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(packageName, "packageName");
        ApplicationInfo applicationInfo = getApplicationInfo(context, packageName);
        boolean z9 = applicationInfo != null ? applicationInfo.enabled : false;
        LibLogger.m5249d(TAG, "isPackageEnabled: " + packageName + ArcCommonLog.TAG_COMMA + z9);
        return z9;
    }

    public final boolean isPackageInstalled(Context context, String packageName) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(packageName, "packageName");
        return getApplicationInfo(context, packageName) != null;
    }
}
