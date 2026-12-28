package com.samsung.android.sdk.routines.p070v3.util;

import android.app.AppOpsManager;
import android.app.NotificationManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.net.Uri;
import android.os.Environment;
import android.os.Process;
import android.provider.Settings;
import com.samsung.android.sdk.routines.p070v3.internal.Log;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class RoutinePermissionChecker {

    public enum CheckResult {
        GRANTED,
        PLUGIN_PERMISSION_DENIED,
        CALLER_PERMISSION_DENIED,
        REQUIRED_PERMISSIONS_UNAVAILABLE
    }

    public static final class PermissionCheckResult {
        public final CheckResult checkResult;
        public final String deniedPermission;

        public PermissionCheckResult(CheckResult checkResult, String deniedPermission) {
            this.checkResult = checkResult;
            this.deniedPermission = deniedPermission;
        }
    }

    /* JADX INFO: renamed from: a */
    public static ArrayList m8688a(Context context) {
        List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(new Intent("android.service.notification.NotificationListenerService").setPackage(context.getPackageName()), 0);
        ArrayList arrayList = new ArrayList();
        if (listQueryIntentServices != null) {
            for (ResolveInfo resolveInfo : listQueryIntentServices) {
                if (resolveInfo.serviceInfo != null) {
                    ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                    arrayList.add(new ComponentName(serviceInfo.packageName, serviceInfo.name));
                }
            }
        }
        return arrayList;
    }

    public static CheckResult checkPermissions(Context context, List<String> permissions) {
        return checkPermissionsWithDetails(context, permissions).checkResult;
    }

    public static PermissionCheckResult checkPermissionsWithDetails(Context context, List<String> permissions) {
        for (String str : permissions) {
            if (str == null) {
                Log.m8647w("RoutinePermissionChecker", "The current Plugin does not hold a required permission");
                return new PermissionCheckResult(CheckResult.PLUGIN_PERMISSION_DENIED, null);
            }
            if (!isGranted(context, str)) {
                Log.m8647w("RoutinePermissionChecker", "The current Plugin does not hold a required permission");
                return new PermissionCheckResult(CheckResult.PLUGIN_PERMISSION_DENIED, str);
            }
        }
        return new PermissionCheckResult(CheckResult.GRANTED, null);
    }

    public static boolean hasNotificationListener(Context context) {
        return !m8688a(context).isEmpty();
    }

    public static boolean isGranted(Context context, String permission) {
        permission.getClass();
        switch (permission) {
            case "android.permission.WRITE_SETTINGS":
                return Settings.System.canWrite(context);
            case "android.permission.MANAGE_EXTERNAL_STORAGE":
                return Environment.isExternalStorageManager();
            case "android.permission.ACCESS_NOTIFICATION_POLICY":
                NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
                return notificationManager != null && notificationManager.isNotificationPolicyAccessGranted();
            case "android.permission.SYSTEM_ALERT_WINDOW":
                return Settings.canDrawOverlays(context);
            case "android.permission.PACKAGE_USAGE_STATS":
                AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService(AppOpsManager.class);
                if (appOpsManager == null) {
                    return false;
                }
                int iCheckOpNoThrow = appOpsManager.checkOpNoThrow("android:get_usage_stats", Process.myUid(), context.getPackageName());
                if (iCheckOpNoThrow == 3) {
                    return context.checkPermission(permission, Process.myPid(), Process.myUid()) == 0;
                }
                return iCheckOpNoThrow == 0;
            case "android.permission.BIND_NOTIFICATION_LISTENER_SERVICE":
                NotificationManager notificationManager2 = (NotificationManager) context.getSystemService(NotificationManager.class);
                if (notificationManager2 == null) {
                    return false;
                }
                ArrayList arrayListM8688a = m8688a(context);
                int size = arrayListM8688a.size();
                int i11 = 0;
                while (i11 < size) {
                    Object obj = arrayListM8688a.get(i11);
                    i11++;
                    if (notificationManager2.isNotificationListenerAccessGranted((ComponentName) obj)) {
                        return true;
                    }
                }
                return false;
            default:
                return context.checkPermission(permission, Process.myPid(), Process.myUid()) == 0;
        }
    }

    public static boolean isSpecialAccess(String permission) {
        permission.getClass();
        switch (permission) {
            case "android.permission.WRITE_SETTINGS":
            case "android.permission.MANAGE_EXTERNAL_STORAGE":
            case "android.permission.ACCESS_NOTIFICATION_POLICY":
            case "android.permission.SYSTEM_ALERT_WINDOW":
            case "android.permission.PACKAGE_USAGE_STATS":
            case "android.permission.BIND_NOTIFICATION_LISTENER_SERVICE":
                return true;
            default:
                return false;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static Intent specialAccessSettingsIntent(Context context, String permission) {
        String str;
        permission.getClass();
        byte b9 = -1;
        switch (permission.hashCode()) {
            case -2078357533:
                if (permission.equals("android.permission.WRITE_SETTINGS")) {
                    b9 = 0;
                }
                break;
            case -1813079487:
                if (permission.equals("android.permission.MANAGE_EXTERNAL_STORAGE")) {
                    b9 = 1;
                }
                break;
            case -1783097621:
                if (permission.equals("android.permission.ACCESS_NOTIFICATION_POLICY")) {
                    b9 = 2;
                }
                break;
            case -1561629405:
                if (permission.equals("android.permission.SYSTEM_ALERT_WINDOW")) {
                    b9 = 3;
                }
                break;
            case -162862488:
                if (permission.equals("android.permission.PACKAGE_USAGE_STATS")) {
                    b9 = 4;
                }
                break;
            case -121723492:
                if (permission.equals("android.permission.BIND_NOTIFICATION_LISTENER_SERVICE")) {
                    b9 = 5;
                }
                break;
        }
        switch (b9) {
            case 0:
                str = "android.settings.action.MANAGE_WRITE_SETTINGS";
                break;
            case 1:
                str = "android.settings.MANAGE_APP_ALL_FILES_ACCESS_PERMISSION";
                break;
            case 2:
                return new Intent("android.settings.NOTIFICATION_POLICY_ACCESS_SETTINGS");
            case 3:
                str = "android.settings.action.MANAGE_OVERLAY_PERMISSION";
                break;
            case 4:
                str = "android.settings.USAGE_ACCESS_SETTINGS";
                break;
            case 5:
                ArrayList arrayListM8688a = m8688a(context);
                ComponentName componentName = arrayListM8688a.isEmpty() ? null : (ComponentName) arrayListM8688a.get(0);
                return componentName == null ? new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS") : new Intent("android.settings.NOTIFICATION_LISTENER_DETAIL_SETTINGS").putExtra("android.provider.extra.NOTIFICATION_LISTENER_COMPONENT_NAME", componentName.flattenToString());
            default:
                return null;
        }
        return new Intent(str, Uri.fromParts("package", context.getPackageName(), null));
    }
}
