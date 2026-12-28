package com.samsung.android.app.settings.updatechecker;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.SemSystemProperties;
import android.os.SystemClock;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import com.samsung.android.app.settings.AboutSamsungCaptureActivity;
import com.samsung.android.app.settings.updatechecker.checker.SimOperatorUtils;
import com.samsung.android.app.settings.updatechecker.checker.TestServerUrlChecker;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.lib.episode.EternalContract;
import com.samsung.android.ocr.AbstractC2834b;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import kotlin.jvm.internal.AbstractC6405j;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes.dex */
public class CheckForUpdates {

    /* JADX INFO: renamed from: b */
    public static CheckForUpdates f10097b;

    /* JADX INFO: renamed from: a */
    public String f10098a = null;

    public static class PackageCheckResult {

        /* JADX INFO: renamed from: a */
        public final UpdatePackageInfo f10099a = new UpdatePackageInfo();
    }

    /* JADX WARN: Code duplicated, block: B:59:0x010e  */
    /* JADX WARN: Code duplicated, block: B:60:0x010f  */
    /* JADX WARN: Code duplicated, block: B:63:0x0116 A[Catch: all -> 0x0119, TryCatch #3 {all -> 0x0119, blocks: (B:57:0x00fa, B:61:0x0110, B:63:0x0116, B:67:0x0120, B:69:0x0126, B:73:0x0141, B:75:0x0153, B:77:0x015a, B:81:0x01a2, B:88:0x01e3, B:84:0x01d9, B:72:0x0137, B:66:0x011c), top: B:101:0x00fa }] */
    /* JADX WARN: Code duplicated, block: B:66:0x011c A[Catch: all -> 0x0119, TryCatch #3 {all -> 0x0119, blocks: (B:57:0x00fa, B:61:0x0110, B:63:0x0116, B:67:0x0120, B:69:0x0126, B:73:0x0141, B:75:0x0153, B:77:0x015a, B:81:0x01a2, B:88:0x01e3, B:84:0x01d9, B:72:0x0137, B:66:0x011c), top: B:101:0x00fa }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0134  */
    /* JADX WARN: Code duplicated, block: B:72:0x0137 A[Catch: all -> 0x0119, TRY_ENTER, TryCatch #3 {all -> 0x0119, blocks: (B:57:0x00fa, B:61:0x0110, B:63:0x0116, B:67:0x0120, B:69:0x0126, B:73:0x0141, B:75:0x0153, B:77:0x015a, B:81:0x01a2, B:88:0x01e3, B:84:0x01d9, B:72:0x0137, B:66:0x011c), top: B:101:0x00fa }] */
    /* JADX WARN: Code duplicated, block: B:75:0x0153 A[Catch: all -> 0x0119, TryCatch #3 {all -> 0x0119, blocks: (B:57:0x00fa, B:61:0x0110, B:63:0x0116, B:67:0x0120, B:69:0x0126, B:73:0x0141, B:75:0x0153, B:77:0x015a, B:81:0x01a2, B:88:0x01e3, B:84:0x01d9, B:72:0x0137, B:66:0x011c), top: B:101:0x00fa }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0158  */
    /* JADX WARN: Code duplicated, block: B:79:0x019d  */
    /* JADX WARN: Code duplicated, block: B:80:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:83:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:84:0x01d9 A[Catch: all -> 0x0119, TryCatch #3 {all -> 0x0119, blocks: (B:57:0x00fa, B:61:0x0110, B:63:0x0116, B:67:0x0120, B:69:0x0126, B:73:0x0141, B:75:0x0153, B:77:0x015a, B:81:0x01a2, B:88:0x01e3, B:84:0x01d9, B:72:0x0137, B:66:0x011c), top: B:101:0x00fa }] */
    /* JADX WARN: Code duplicated, block: B:86:0x01de  */
    /* JADX WARN: Code duplicated, block: B:87:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:97:0x0126 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public final PackageCheckResult m5536a(AboutSamsungCaptureActivity aboutSamsungCaptureActivity, String str, String str2) {
        String str3;
        String str4;
        String salesCode;
        PackageInfo packageInfoM6308d;
        String packageName;
        String string;
        PackageInfo packageInfoM6308d2;
        long longVersionCode;
        String str5;
        String str6;
        PackageCheckResult packageCheckResult = new PackageCheckResult();
        String strReplaceFirst = Build.MODEL;
        String str7 = "";
        if (strReplaceFirst.contains("SAMSUNG-")) {
            strReplaceFirst = strReplaceFirst.replaceFirst("SAMSUNG-", "");
        }
        String str8 = strReplaceFirst;
        String str9 = "NONE";
        String str10 = (str2 == null || str2.isEmpty()) ? "NONE" : str2;
        ConnectivityManager connectivityManager = (ConnectivityManager) aboutSamsungCaptureActivity.getSystemService("connectivity");
        NetworkInfo networkInfo = connectivityManager.getNetworkInfo(0);
        NetworkInfo networkInfo2 = connectivityManager.getNetworkInfo(1);
        NetworkInfo networkInfo3 = connectivityManager.getNetworkInfo(7);
        try {
            if (networkInfo2 == null || !networkInfo2.isConnected()) {
                if (networkInfo3 != null && networkInfo3.isConnected()) {
                    Log.m6504d("CheckForUpdates", "BT connected MCC [] MNC []");
                } else {
                    if (networkInfo == null || !networkInfo.isConnected()) {
                        Log.m6502b("CheckForUpdates", "Connection failed");
                        return packageCheckResult;
                    }
                    SimOperatorUtils.f10115a.getClass();
                    TelephonyManager telephonyManager = (TelephonyManager) aboutSamsungCaptureActivity.getSystemService(EternalContract.DEVICE_TYPE_PHONE);
                    String simOperator = telephonyManager != null ? telephonyManager.getSimOperator() : null;
                    if (simOperator == null || simOperator.length() < 3) {
                        simOperator = "";
                    }
                    if (simOperator.length() == 0) {
                        str3 = "";
                    } else {
                        try {
                            String strSubstring = simOperator.substring(0, 3);
                            AbstractC6405j.m14277e(strSubstring, "substring(...)");
                            str3 = strSubstring;
                        } catch (IndexOutOfBoundsException e2) {
                            Log.m6503c("SimOperatorUtils", "IndexOutOfBoundsException : e = " + e2, e2);
                            str3 = "";
                        }
                    }
                    SimOperatorUtils.f10115a.getClass();
                    TelephonyManager telephonyManager2 = (TelephonyManager) aboutSamsungCaptureActivity.getSystemService(EternalContract.DEVICE_TYPE_PHONE);
                    String simOperator2 = telephonyManager2 != null ? telephonyManager2.getSimOperator() : null;
                    if (simOperator2 == null || simOperator2.length() < 3) {
                        simOperator2 = "";
                    }
                    if (simOperator2.length() != 0) {
                        try {
                            String strSubstring2 = simOperator2.substring(3);
                            AbstractC6405j.m14277e(strSubstring2, "substring(...)");
                            str7 = strSubstring2;
                        } catch (IndexOutOfBoundsException e11) {
                            Log.m6503c("SimOperatorUtils", "IndexOutOfBoundsException : e = " + e11, e11);
                        }
                    }
                    Log.m6504d("CheckForUpdates", AbstractC2834b.m8494k("Mobile network connected MCC [", str3, "] MNC [", str7, "]"));
                    str4 = str7;
                    str7 = str3;
                }
                Uri.Builder builderBuildUpon = Uri.parse("https://vas.samsungapps.com/stub/stubUpdateCheck.as").buildUpon();
                salesCode = SemSystemProperties.getSalesCode();
                if (salesCode.isEmpty()) {
                    str9 = salesCode;
                }
                packageInfoM6308d = DeviceUtils.m6308d(aboutSamsungCaptureActivity);
                if (packageInfoM6308d != null) {
                    packageName = packageInfoM6308d.packageName;
                } else {
                    packageName = aboutSamsungCaptureActivity.getPackageName();
                }
                if (!SimOperatorUtils.m5539a(aboutSamsungCaptureActivity)) {
                    try {
                        if (aboutSamsungCaptureActivity.getPackageManager().getPackageInfo("com.samsung.android.deviceidservice", 128) != null) {
                            string = str;
                        } else {
                            string = Settings.Secure.getString(aboutSamsungCaptureActivity.getContentResolver(), "android_id");
                        }
                    } catch (PackageManager.NameNotFoundException unused) {
                    }
                } else {
                    string = Settings.Secure.getString(aboutSamsungCaptureActivity.getContentResolver(), "android_id");
                }
                Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("appId", aboutSamsungCaptureActivity.getPackageName());
                packageInfoM6308d2 = DeviceUtils.m6308d(aboutSamsungCaptureActivity);
                if (packageInfoM6308d2 != null) {
                    longVersionCode = packageInfoM6308d2.getLongVersionCode();
                } else {
                    longVersionCode = 0;
                }
                Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("versionCode", String.valueOf(longVersionCode)).appendQueryParameter("deviceId", str8).appendQueryParameter(com.samsung.android.lvmmanager.utils.DeviceUtils.HEADER_MOBILE_COUNTRY_CODE_KEY, str7).appendQueryParameter("mnc", str4).appendQueryParameter("csc", str9).appendQueryParameter("cc", str10).appendQueryParameter("sdkVer", String.valueOf(Build.VERSION.SDK_INT));
                String str11 = TestServerUrlChecker.f10116a;
                if (new File(TestServerUrlChecker.f10116a).exists()) {
                    str5 = "1";
                } else {
                    str5 = "0";
                }
                Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("pd", str5).appendQueryParameter("oneUiVersion", String.valueOf(SemSystemProperties.getInt("ro.build.version.oneui", 0))).appendQueryParameter("callerId", packageName).appendQueryParameter("systemId", String.valueOf(System.currentTimeMillis() - SystemClock.elapsedRealtime()));
                if (Build.SUPPORTED_64_BIT_ABIS.length > 0) {
                    str6 = "64";
                } else if (Build.SUPPORTED_32_BIT_ABIS.length > 0) {
                    str6 = "32";
                } else {
                    str6 = "EX";
                }
                builderAppendQueryParameter3.appendQueryParameter("abiType", str6).appendQueryParameter("extuk", string);
                Log.m6501a("CheckForUpdates", "requestUrl = " + builderBuildUpon);
                return m5537b(new URL(builderBuildUpon.toString()));
            }
            Log.m6504d("CheckForUpdates", "Wifi connected MCC [] MNC []");
            Uri.Builder builderBuildUpon2 = Uri.parse("https://vas.samsungapps.com/stub/stubUpdateCheck.as").buildUpon();
            salesCode = SemSystemProperties.getSalesCode();
            if (salesCode.isEmpty()) {
                str9 = salesCode;
            }
            packageInfoM6308d = DeviceUtils.m6308d(aboutSamsungCaptureActivity);
            if (packageInfoM6308d != null) {
                packageName = packageInfoM6308d.packageName;
            } else {
                packageName = aboutSamsungCaptureActivity.getPackageName();
            }
            if (!SimOperatorUtils.m5539a(aboutSamsungCaptureActivity)) {
                string = Settings.Secure.getString(aboutSamsungCaptureActivity.getContentResolver(), "android_id");
            } else if (aboutSamsungCaptureActivity.getPackageManager().getPackageInfo("com.samsung.android.deviceidservice", 128) != null) {
                string = str;
            } else {
                string = Settings.Secure.getString(aboutSamsungCaptureActivity.getContentResolver(), "android_id");
            }
            Uri.Builder builderAppendQueryParameter4 = builderBuildUpon2.appendQueryParameter("appId", aboutSamsungCaptureActivity.getPackageName());
            packageInfoM6308d2 = DeviceUtils.m6308d(aboutSamsungCaptureActivity);
            if (packageInfoM6308d2 != null) {
                longVersionCode = packageInfoM6308d2.getLongVersionCode();
            } else {
                longVersionCode = 0;
            }
            Uri.Builder builderAppendQueryParameter5 = builderAppendQueryParameter4.appendQueryParameter("versionCode", String.valueOf(longVersionCode)).appendQueryParameter("deviceId", str8).appendQueryParameter(com.samsung.android.lvmmanager.utils.DeviceUtils.HEADER_MOBILE_COUNTRY_CODE_KEY, str7).appendQueryParameter("mnc", str4).appendQueryParameter("csc", str9).appendQueryParameter("cc", str10).appendQueryParameter("sdkVer", String.valueOf(Build.VERSION.SDK_INT));
            String str12 = TestServerUrlChecker.f10116a;
            if (new File(TestServerUrlChecker.f10116a).exists()) {
                str5 = "1";
            } else {
                str5 = "0";
            }
            Uri.Builder builderAppendQueryParameter6 = builderAppendQueryParameter5.appendQueryParameter("pd", str5).appendQueryParameter("oneUiVersion", String.valueOf(SemSystemProperties.getInt("ro.build.version.oneui", 0))).appendQueryParameter("callerId", packageName).appendQueryParameter("systemId", String.valueOf(System.currentTimeMillis() - SystemClock.elapsedRealtime()));
            if (Build.SUPPORTED_64_BIT_ABIS.length > 0) {
                str6 = "64";
            } else if (Build.SUPPORTED_32_BIT_ABIS.length > 0) {
                str6 = "32";
            } else {
                str6 = "EX";
            }
            builderAppendQueryParameter6.appendQueryParameter("abiType", str6).appendQueryParameter("extuk", string);
            Log.m6501a("CheckForUpdates", "requestUrl = " + builderBuildUpon2);
            return m5537b(new URL(builderBuildUpon2.toString()));
        } catch (Throwable th2) {
            Log.m6502b("CheckForUpdates", " check : e = " + th2);
            return packageCheckResult;
        }
        str4 = "";
    }

    /* JADX INFO: renamed from: b */
    public final PackageCheckResult m5537b(URL url) {
        StringBuilder sb2;
        PackageCheckResult packageCheckResult = new PackageCheckResult();
        InputStream inputStream = null;
        try {
            XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
            URLConnection uRLConnectionOpenConnection = url.openConnection();
            uRLConnectionOpenConnection.setConnectTimeout(10000);
            uRLConnectionOpenConnection.setReadTimeout(5000);
            InputStream inputStream2 = uRLConnectionOpenConnection.getInputStream();
            try {
                xmlPullParserNewPullParser.setInput(inputStream2, null);
                for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.next()) {
                    if (eventType == 2) {
                        m5538c(xmlPullParserNewPullParser, packageCheckResult);
                    }
                }
                "2".equals(this.f10098a);
                if (inputStream2 != null) {
                    try {
                        inputStream2.close();
                        return packageCheckResult;
                    } catch (IOException e2) {
                        e = e2;
                        sb2 = new StringBuilder(" getResult : close : e=");
                        sb2.append(e);
                        String string = sb2.toString();
                        return packageCheckResult;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                inputStream = inputStream2;
                try {
                    Log.m6502b("CheckForUpdates", " getResult : e=" + th);
                    if (inputStream != null) {
                        try {
                        } catch (IOException e11) {
                            e = e11;
                            sb2 = new StringBuilder(" getResult : close : e=");
                            sb2.append(e);
                            String string2 = sb2.toString();
                        }
                    }
                } finally {
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException e12) {
                            Log.m6502b("CheckForUpdates", " getResult : close : e=" + e12);
                        }
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
        return packageCheckResult;
    }

    /* JADX INFO: renamed from: c */
    public final void m5538c(XmlPullParser xmlPullParser, PackageCheckResult packageCheckResult) {
        String name = xmlPullParser.getName();
        try {
            if ("appId".equals(name)) {
                if (xmlPullParser.next() == 4) {
                    Log.m6504d("CheckForUpdates", "appid: " + xmlPullParser.getText());
                    return;
                }
                return;
            }
            if ("resultCode".equals(name)) {
                if (xmlPullParser.next() == 4) {
                    this.f10098a = xmlPullParser.getText();
                    Log.m6504d("CheckForUpdates", "resultCode: " + this.f10098a);
                    return;
                }
                return;
            }
            if ("resultMsg".equals(name)) {
                if (xmlPullParser.next() == 4) {
                    Log.m6504d("CheckForUpdates", "resultMsg: " + xmlPullParser.getText());
                    return;
                }
                return;
            }
            if ("versionName".equals(name)) {
                if (xmlPullParser.next() == 4) {
                    String text = xmlPullParser.getText();
                    packageCheckResult.f10099a.f10114a = text;
                    Log.m6504d("CheckForUpdates", "versionName: " + text);
                    return;
                }
                return;
            }
            if ("productId".equals(name)) {
                if (xmlPullParser.next() == 4) {
                    Log.m6504d("CheckForUpdates", "productId: " + xmlPullParser.getText());
                    return;
                }
                return;
            }
            if ("productName".equals(name) && xmlPullParser.next() == 4) {
                Log.m6501a("CheckForUpdates", "productName = " + xmlPullParser.getText());
            }
        } catch (IOException | XmlPullParserException e2) {
            AbstractC6317a.m14175s(e2, "parseTag : e = ", "CheckForUpdates");
        }
    }
}
