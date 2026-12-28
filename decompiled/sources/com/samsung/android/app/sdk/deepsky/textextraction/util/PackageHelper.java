package com.samsung.android.app.sdk.deepsky.textextraction.util;

import android.content.Context;
import android.content.pm.PackageManager;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LibLogger;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/util/PackageHelper;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "targetPackage", "", "isPackageExists", "(Landroid/content/Context;Ljava/lang/String;)Z", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class PackageHelper {
    public static final PackageHelper INSTANCE = new PackageHelper();

    private PackageHelper() {
    }

    public final boolean isPackageExists(Context context, String targetPackage) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(targetPackage, "targetPackage");
        try {
            PackageManager packageManager = context.getPackageManager();
            return (packageManager == null || packageManager.getPackageInfo(targetPackage, 128) == null) ? false : true;
        } catch (PackageManager.NameNotFoundException unused) {
            LibLogger.m5342e("PackageHelper", targetPackage.concat(" does not exist"));
            return false;
        }
    }
}
