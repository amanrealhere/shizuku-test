package p088d9;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageInstaller;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.GooglePlayServicesIncorrectManifestValueException;
import com.google.android.gms.common.GooglePlayServicesMissingManifestValueException;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.util.Iterator;
import p004a3.AbstractC0073a;
import p172g9.AbstractC5116s;
import p257k3.AbstractC6317a;
import p336o4.C7804k;
import p340o9.C7836b;
import p522w9.AbstractC11192mf;

/* JADX INFO: renamed from: d9.e */
/* JADX INFO: loaded from: classes.dex */
public class C3975e {

    /* JADX INFO: renamed from: a */
    public static final int f20692a;

    /* JADX INFO: renamed from: b */
    public static final C3975e f20693b;

    static {
        int i11 = AbstractC3976f.f20696c;
        f20692a = 12451000;
        f20693b = new C3975e();
    }

    /* JADX INFO: renamed from: a */
    public static int m11411a(Context context) {
        int i11 = AbstractC3976f.f20696c;
        try {
            return context.getPackageManager().getPackageInfo("com.google.android.gms", 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            Log.w("GooglePlayServicesUtil", "Google Play services is missing.");
            return 0;
        }
    }

    /* JADX INFO: renamed from: b */
    public Intent m11412b(Context context, int i11, String str) {
        if (i11 != 1 && i11 != 2) {
            if (i11 != 3) {
                return null;
            }
            Uri uriFromParts = Uri.fromParts("package", "com.google.android.gms", null);
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(uriFromParts);
            return intent;
        }
        if (context != null && AbstractC11192mf.m20491a(context)) {
            Intent intent2 = new Intent("com.google.android.clockwork.home.UPDATE_ANDROID_WEAR_ACTION");
            intent2.setPackage("com.google.android.wearable.app");
            return intent2;
        }
        StringBuilder sb2 = new StringBuilder("gcore_");
        sb2.append(f20692a);
        sb2.append("-");
        if (!TextUtils.isEmpty(str)) {
            sb2.append(str);
        }
        sb2.append("-");
        if (context != null) {
            sb2.append(context.getPackageName());
        }
        sb2.append("-");
        if (context != null) {
            try {
                C7804k c7804kM16567a = C7836b.m16567a(context);
                sb2.append(c7804kM16567a.f32606a.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode);
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        String string = sb2.toString();
        Intent intent3 = new Intent("android.intent.action.VIEW");
        Uri.Builder builderAppendQueryParameter = Uri.parse("market://details").buildUpon().appendQueryParameter("id", "com.google.android.gms");
        if (!TextUtils.isEmpty(string)) {
            builderAppendQueryParameter.appendQueryParameter("pcampaignid", string);
        }
        intent3.setData(builderAppendQueryParameter.build());
        intent3.setPackage("com.android.vending");
        intent3.addFlags(SpenSettingSelectionInfo.FIND_TYPE_PLOT);
        return intent3;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0183  */
    /* JADX WARN: Code duplicated, block: B:103:0x0188  */
    /* JADX WARN: Code duplicated, block: B:105:0x018c  */
    /* JADX WARN: Code duplicated, block: B:106:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:115:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:116:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:146:0x01a8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:92:0x015a  */
    /* JADX WARN: Code duplicated, block: B:97:0x017c  */
    /* JADX WARN: Code duplicated, block: B:99:0x0181  */
    /* JADX WARN: Instruction removed from duplicated block: B:97:0x017c, please report this as an issue */
    /* JADX INFO: renamed from: c */
    public int m11413c(Context context, int i11) {
        boolean z9;
        PackageInfo packageInfo;
        int i12;
        int i13;
        ApplicationInfo applicationInfo;
        int i14 = AbstractC3976f.f20696c;
        try {
            context.getResources().getString(R.string.common_google_play_services_unknown_issue);
        } catch (Throwable unused) {
            Log.e("GooglePlayServicesUtil", "The Google Play services resources were not found. Check your project configuration to ensure that the resources are included.");
        }
        boolean z11 = true;
        if (!"com.google.android.gms".equals(context.getPackageName()) && !AbstractC3976f.f20695b.get()) {
            synchronized (AbstractC5116s.f24035a) {
                try {
                    if (!AbstractC5116s.f24036b) {
                        AbstractC5116s.f24036b = true;
                        try {
                            Bundle bundle = C7836b.m16567a(context).f32606a.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
                            if (bundle != null) {
                                bundle.getString("com.google.app.id");
                                AbstractC5116s.f24037c = bundle.getInt("com.google.android.gms.version");
                            }
                        } catch (PackageManager.NameNotFoundException e2) {
                            Log.wtf("MetadataValueReader", "This should never happen.", e2);
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            int i15 = AbstractC5116s.f24037c;
            if (i15 == 0) {
                throw new GooglePlayServicesMissingManifestValueException();
            }
            if (i15 != 12451000) {
                throw new GooglePlayServicesIncorrectManifestValueException(AbstractC6317a.m14167k("The meta-data tag in your app's AndroidManifest.xml does not have the right value.  Expected ", " but found ", ".  You must have the following declaration within the <application> element:     <meta-data android:name=\"com.google.android.gms.version\" android:value=\"@integer/google_play_services_version\" />", f20692a, i15));
            }
        }
        int i16 = 0;
        if (AbstractC11192mf.m20491a(context)) {
            z9 = false;
        } else {
            if (AbstractC11192mf.f44024c == null) {
                AbstractC11192mf.f44024c = Boolean.valueOf(context.getPackageManager().hasSystemFeature("android.hardware.type.iot") || context.getPackageManager().hasSystemFeature("android.hardware.type.embedded"));
            }
            if (AbstractC11192mf.f44024c.booleanValue()) {
                z9 = false;
            } else {
                z9 = true;
            }
        }
        if (i11 < 0) {
            throw new IllegalArgumentException();
        }
        String packageName = context.getPackageName();
        PackageManager packageManager = context.getPackageManager();
        int i17 = 9;
        if (z9) {
            try {
                packageInfo = packageManager.getPackageInfo("com.android.vending", 8256);
            } catch (PackageManager.NameNotFoundException unused2) {
                Log.w("GooglePlayServicesUtil", String.valueOf(packageName).concat(" requires the Google Play Store, but it is missing."));
            }
        } else {
            packageInfo = null;
        }
        try {
            PackageInfo packageInfo2 = packageManager.getPackageInfo("com.google.android.gms", 64);
            synchronized (C3977g.class) {
                if (C3977g.f20697b == null) {
                    BinderC3980j binderC3980j = AbstractC3984n.f20713a;
                    synchronized (AbstractC3984n.class) {
                        if (AbstractC3984n.f20715c == null) {
                            AbstractC3984n.f20715c = context.getApplicationContext();
                        } else {
                            Log.w("GoogleCertificates", "GoogleCertificates has been initialized already");
                        }
                    }
                    C3977g c3977g = new C3977g(i16);
                    context.getApplicationContext();
                    C3977g.f20697b = c3977g;
                }
            }
            if (!C3977g.m11419n(packageInfo2)) {
                Log.w("GooglePlayServicesUtil", String.valueOf(packageName).concat(" requires Google Play services, but their signature is invalid."));
            } else if (z9) {
                AbstractC5116s.m12595e(packageInfo);
                if (!C3977g.m11419n(packageInfo)) {
                    Log.w("GooglePlayServicesUtil", String.valueOf(packageName).concat(" requires Google Play Store, but its signature is invalid."));
                } else if (z9 || packageInfo == null || packageInfo.signatures[0].equals(packageInfo2.signatures[0])) {
                    i12 = packageInfo2.versionCode;
                    if (i12 == -1) {
                        i13 = -1;
                    } else {
                        i13 = i12 / 1000;
                    }
                    if (i13 < (i11 != -1 ? i11 / 1000 : -1)) {
                        StringBuilder sbM171w = AbstractC0073a.m171w("Google Play services out of date for ", i11, packageName, ".  Requires ", " but found ");
                        sbM171w.append(i12);
                        Log.w("GooglePlayServicesUtil", sbM171w.toString());
                        i17 = 2;
                    } else {
                        applicationInfo = packageInfo2.applicationInfo;
                        if (applicationInfo == null) {
                            try {
                                applicationInfo = packageManager.getApplicationInfo("com.google.android.gms", 0);
                            } catch (PackageManager.NameNotFoundException e11) {
                                Log.wtf("GooglePlayServicesUtil", String.valueOf(packageName).concat(" requires Google Play services, but they're missing when getting application info."), e11);
                                i17 = 1;
                            }
                        }
                        if (applicationInfo.enabled) {
                            i17 = 0;
                        } else {
                            i17 = 3;
                        }
                    }
                } else {
                    Log.w("GooglePlayServicesUtil", String.valueOf(packageName).concat(" requires Google Play Store, but its signature doesn't match that of Google Play services."));
                }
            } else if (z9) {
                i12 = packageInfo2.versionCode;
                if (i12 == -1) {
                    i13 = -1;
                } else {
                    i13 = i12 / 1000;
                }
                if (i13 < (i11 != -1 ? i11 / 1000 : -1)) {
                    StringBuilder sbM171w2 = AbstractC0073a.m171w("Google Play services out of date for ", i11, packageName, ".  Requires ", " but found ");
                    sbM171w2.append(i12);
                    Log.w("GooglePlayServicesUtil", sbM171w2.toString());
                    i17 = 2;
                } else {
                    applicationInfo = packageInfo2.applicationInfo;
                    if (applicationInfo == null) {
                        applicationInfo = packageManager.getApplicationInfo("com.google.android.gms", 0);
                    }
                    if (applicationInfo.enabled) {
                        i17 = 3;
                    } else {
                        i17 = 0;
                    }
                }
            } else {
                i12 = packageInfo2.versionCode;
                if (i12 == -1) {
                    i13 = -1;
                } else {
                    i13 = i12 / 1000;
                }
                if (i13 < (i11 != -1 ? i11 / 1000 : -1)) {
                    StringBuilder sbM171w3 = AbstractC0073a.m171w("Google Play services out of date for ", i11, packageName, ".  Requires ", " but found ");
                    sbM171w3.append(i12);
                    Log.w("GooglePlayServicesUtil", sbM171w3.toString());
                    i17 = 2;
                } else {
                    applicationInfo = packageInfo2.applicationInfo;
                    if (applicationInfo == null) {
                        applicationInfo = packageManager.getApplicationInfo("com.google.android.gms", 0);
                    }
                    if (applicationInfo.enabled) {
                        i17 = 3;
                    } else {
                        i17 = 0;
                    }
                }
            }
        } catch (PackageManager.NameNotFoundException unused3) {
            Log.w("GooglePlayServicesUtil", String.valueOf(packageName).concat(" requires Google Play services, but they are missing."));
        }
        if (i17 != 18) {
            if (i17 == 1) {
                try {
                    Iterator<PackageInstaller.SessionInfo> it = context.getPackageManager().getPackageInstaller().getAllSessions().iterator();
                    while (it.hasNext()) {
                        if ("com.google.android.gms".equals(it.next().getAppPackageName())) {
                        }
                    }
                    z11 = context.getPackageManager().getApplicationInfo("com.google.android.gms", SpenSettingSelectionInfo.FIND_TYPE_PAINTING).enabled;
                } catch (PackageManager.NameNotFoundException | Exception unused4) {
                    z11 = false;
                }
            } else {
                z11 = false;
            }
        }
        if (z11) {
            return 18;
        }
        return i17;
    }
}
