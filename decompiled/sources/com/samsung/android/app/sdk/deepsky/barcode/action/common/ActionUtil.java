package com.samsung.android.app.sdk.deepsky.barcode.action.common;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.SemSystemProperties;
import com.samsung.android.app.sdk.deepsky.barcode.logger.LibLogger;
import com.samsung.android.scloud.lib.platform.api.ScpmApiContract;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.AbstractC6405j;
import p522w9.AbstractC11267qe;
import p566xx.AbstractC12172v;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0010\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/barcode/action/common/ActionUtil;", "", "<init>", "()V", "", "uri", "getLowerCaseProtocolUri", "(Ljava/lang/String;)Ljava/lang/String;", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "", "isLauncherActivityAvailable", "(Landroid/content/Context;Landroid/content/Intent;)Z", ScpmApiContract.Key.PACKAGE_NAME, "isPackageInstalled", "(Landroid/content/Context;Ljava/lang/String;)Z", "isSamsungPayIndiaSupported", "(Landroid/content/Context;)Z", "isSamsungPayIndonesiaSupported", "uriString", "getLaunchBrowserIntent", "(Ljava/lang/String;)Landroid/content/Intent;", "deepsky-sdk-barcode-9.5.3_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class ActionUtil {
    public static final ActionUtil INSTANCE = new ActionUtil();

    private ActionUtil() {
    }

    private final String getLowerCaseProtocolUri(String uri) {
        Locale locale = Locale.getDefault();
        AbstractC6405j.m14277e(locale, "getDefault(...)");
        String lowerCase = uri.toLowerCase(locale);
        AbstractC6405j.m14277e(lowerCase, "toLowerCase(...)");
        if (AbstractC12172v.m21694o(lowerCase, "http:", false)) {
            String strSubstring = uri.substring(5);
            AbstractC6405j.m14277e(strSubstring, "substring(...)");
            return "http:".concat(strSubstring);
        }
        Locale locale2 = Locale.getDefault();
        AbstractC6405j.m14277e(locale2, "getDefault(...)");
        String lowerCase2 = uri.toLowerCase(locale2);
        AbstractC6405j.m14277e(lowerCase2, "toLowerCase(...)");
        if (!AbstractC12172v.m21694o(lowerCase2, "https:", false)) {
            return uri;
        }
        String strSubstring2 = uri.substring(6);
        AbstractC6405j.m14277e(strSubstring2, "substring(...)");
        return "https:".concat(strSubstring2);
    }

    public final Intent getLaunchBrowserIntent(String uriString) {
        AbstractC6405j.m14278f(uriString, "uriString");
        String lowerCaseProtocolUri = getLowerCaseProtocolUri(uriString);
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.addFlags(268435456);
        intent.setData(Uri.parse(lowerCaseProtocolUri));
        return intent;
    }

    public final boolean isLauncherActivityAvailable(Context context, Intent intent) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(intent, "intent");
        List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 0);
        AbstractC6405j.m14277e(listQueryIntentActivities, "queryIntentActivities(...)");
        return !listQueryIntentActivities.isEmpty();
    }

    public final boolean isPackageInstalled(Context context, String packageName) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(packageName, "packageName");
        try {
            context.getPackageManager().getPackageInfo(packageName, 1);
            return true;
        } catch (Throwable th2) {
            if (Result.m14262a(AbstractC11267qe.m20541a(th2)) == null) {
                return false;
            }
            LibLogger.m5207i("ActionUtil", packageName.concat(" is not installed"));
            return false;
        }
    }

    public final boolean isSamsungPayIndiaSupported(Context context) {
        AbstractC6405j.m14278f(context, "context");
        if ("IN".equals(SemSystemProperties.getCountryIso())) {
            return isPackageInstalled(context, "com.samsung.android.spay") || isPackageInstalled(context, "com.samsung.android.spaymini");
        }
        return false;
    }

    public final boolean isSamsungPayIndonesiaSupported(Context context) {
        AbstractC6405j.m14278f(context, "context");
        return isPackageInstalled(context, "com.samsung.android.rajaampat");
    }
}
