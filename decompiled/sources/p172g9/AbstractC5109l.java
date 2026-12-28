package p172g9;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Log;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import java.util.Locale;
import p088d9.AbstractC3976f;
import p340o9.C7836b;
import p522w9.AbstractC11192mf;
import p600z.C12938f0;

/* JADX INFO: renamed from: g9.l */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5109l {

    /* JADX INFO: renamed from: a */
    public static final C12938f0 f24014a = new C12938f0(0);

    /* JADX INFO: renamed from: b */
    public static Locale f24015b;

    /* JADX INFO: renamed from: a */
    public static String m12581a(Context context) {
        String packageName = context.getPackageName();
        try {
            Context context2 = C7836b.m16567a(context).f32606a;
            return context2.getPackageManager().getApplicationLabel(context2.getPackageManager().getApplicationInfo(packageName, 0)).toString();
        } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
            String str = context.getApplicationInfo().name;
            return TextUtils.isEmpty(str) ? packageName : str;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m12582b(Context context, int i11) {
        Resources resources = context.getResources();
        String strM12581a = m12581a(context);
        if (i11 == 1) {
            return resources.getString(R.string.common_google_play_services_install_text, strM12581a);
        }
        if (i11 == 2) {
            return AbstractC11192mf.m20491a(context) ? resources.getString(R.string.common_google_play_services_wear_update_text) : resources.getString(R.string.common_google_play_services_update_text, strM12581a);
        }
        if (i11 == 3) {
            return resources.getString(R.string.common_google_play_services_enable_text, strM12581a);
        }
        if (i11 == 5) {
            return m12584d(context, "common_google_play_services_invalid_account_text", strM12581a);
        }
        if (i11 == 7) {
            return m12584d(context, "common_google_play_services_network_error_text", strM12581a);
        }
        if (i11 == 9) {
            return resources.getString(R.string.common_google_play_services_unsupported_text, strM12581a);
        }
        if (i11 == 20) {
            return m12584d(context, "common_google_play_services_restricted_profile_text", strM12581a);
        }
        switch (i11) {
            case 16:
                return m12584d(context, "common_google_play_services_api_unavailable_text", strM12581a);
            case 17:
                return m12584d(context, "common_google_play_services_sign_in_failed_text", strM12581a);
            case 18:
                return resources.getString(R.string.common_google_play_services_updating_text, strM12581a);
            default:
                return resources.getString(R.string.common_google_play_services_unknown_issue, strM12581a);
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m12583c(Context context, int i11) {
        Resources resources = context.getResources();
        switch (i11) {
            case 1:
                return resources.getString(R.string.common_google_play_services_install_title);
            case 2:
                return resources.getString(R.string.common_google_play_services_update_title);
            case 3:
                return resources.getString(R.string.common_google_play_services_enable_title);
            case 4:
            case 6:
            case 18:
                return null;
            case 5:
                Log.e("GoogleApiAvailability", "An invalid account was specified when connecting. Please provide a valid account.");
                return m12585e(context, "common_google_play_services_invalid_account_title");
            case 7:
                Log.e("GoogleApiAvailability", "Network error occurred. Please retry request later.");
                return m12585e(context, "common_google_play_services_network_error_title");
            case 8:
                Log.e("GoogleApiAvailability", "Internal error occurred. Please see logs for detailed information");
                return null;
            case 9:
                Log.e("GoogleApiAvailability", "Google Play services is invalid. Cannot recover.");
                return null;
            case 10:
                Log.e("GoogleApiAvailability", "Developer error occurred. Please see logs for detailed information");
                return null;
            case 11:
                Log.e("GoogleApiAvailability", "The application is not licensed to the user.");
                return null;
            case 12:
            case 13:
            case 14:
            case 15:
            case 19:
            default:
                Log.e("GoogleApiAvailability", "Unexpected error code " + i11);
                return null;
            case 16:
                Log.e("GoogleApiAvailability", "One of the API components you attempted to connect to is not available.");
                return null;
            case 17:
                Log.e("GoogleApiAvailability", "The specified account could not be signed in.");
                return m12585e(context, "common_google_play_services_sign_in_failed_title");
            case 20:
                Log.e("GoogleApiAvailability", "The current user profile is restricted and could not use authenticated features.");
                return m12585e(context, "common_google_play_services_restricted_profile_title");
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m12584d(Context context, String str, String str2) {
        Resources resources = context.getResources();
        String strM12585e = m12585e(context, str);
        if (strM12585e == null) {
            strM12585e = resources.getString(R.string.common_google_play_services_unknown_issue);
        }
        return String.format(resources.getConfiguration().locale, strM12585e, str2);
    }

    /* JADX INFO: renamed from: e */
    public static String m12585e(Context context, String str) {
        Resources resourcesForApplication;
        C12938f0 c12938f0 = f24014a;
        synchronized (c12938f0) {
            try {
                Locale locale = context.getResources().getConfiguration().getLocales().get(0);
                if (!locale.equals(f24015b)) {
                    c12938f0.clear();
                    f24015b = locale;
                }
                String str2 = (String) c12938f0.get(str);
                if (str2 != null) {
                    return str2;
                }
                int i11 = AbstractC3976f.f20696c;
                try {
                    resourcesForApplication = context.getPackageManager().getResourcesForApplication("com.google.android.gms");
                } catch (PackageManager.NameNotFoundException unused) {
                    resourcesForApplication = null;
                }
                if (resourcesForApplication != null) {
                    int identifier = resourcesForApplication.getIdentifier(str, TextConst.KEY_PARAM_STRING, "com.google.android.gms");
                    if (identifier == 0) {
                        Log.w("GoogleApiAvailability", "Missing resource: ".concat(str));
                    } else {
                        String string = resourcesForApplication.getString(identifier);
                        if (!TextUtils.isEmpty(string)) {
                            f24014a.put(str, string);
                            return string;
                        }
                        Log.w("GoogleApiAvailability", "Got empty resource: ".concat(str));
                    }
                }
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
