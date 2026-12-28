package com.samsung.android.app.smartcapture.aiassist.setting;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.provider.Settings;
import android.text.TextUtils;
import com.samsung.android.app.smartcapture.baseutil.kotlin.CoroutineSwitcher;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.lvmmanager.utils.DeviceUtils;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.scs.p069ai.sdkcommon.feature.FeatureConfig;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.MissingResourceException;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p004a3.AbstractC0073a;
import p194he.AbstractBinderC5416a;
import p194he.C5418c;
import p194he.InterfaceC5420e;
import p474u9.AbstractC10177l0;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/setting/AiSelectSATokenManager;", "", "<init>", "()V", "SACallback", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class AiSelectSATokenManager {

    /* JADX INFO: renamed from: a */
    public static final AiSelectSATokenManager f12216a = new AiSelectSATokenManager();

    /* JADX INFO: renamed from: b */
    public static final LoggerBase f12217b;

    /* JADX INFO: renamed from: c */
    public static String f12218c;

    /* JADX INFO: renamed from: d */
    public static String f12219d;

    /* JADX INFO: renamed from: e */
    public static String f12220e;

    /* JADX INFO: renamed from: f */
    public static int f12221f;

    /* JADX INFO: renamed from: g */
    public static boolean f12222g;

    /* JADX INFO: renamed from: h */
    public static JSONObject f12223h;

    /* JADX INFO: renamed from: i */
    public static Context f12224i;

    /* JADX INFO: renamed from: j */
    public static SACallback f12225j;

    /* JADX INFO: renamed from: k */
    public static InterfaceC5420e f12226k;

    /* JADX INFO: renamed from: l */
    public static String f12227l;

    /* JADX INFO: renamed from: m */
    public static final AiSelectSATokenManager$connection$1 f12228m;

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/setting/AiSelectSATokenManager$SACallback;", "Lhe/a;", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class SACallback extends AbstractBinderC5416a {
        @Override // p194he.InterfaceC5417b
        /* JADX INFO: renamed from: i */
        public final void mo5018i() {
            AiSelectSATokenManager.f12217b.mo6511c("onReceiveClearConsentData", new Object[0]);
        }

        @Override // p194he.InterfaceC5417b
        /* JADX INFO: renamed from: p */
        public final void mo5019p(Bundle bundle, boolean z9) {
            if (bundle == null || !z9) {
                AiSelectSATokenManager.f12217b.mo6511c(AbstractC2834b.m8492i("onReceiveRequiredConsent fail errorCode : ", bundle != null ? bundle.getString("error_code") : null), new Object[0]);
                AiSelectSATokenManager.f12216a.m6043j(null);
            } else {
                AiSelectSATokenManager.f12217b.mo6511c("onReceiveRequiredConsent success", new Object[0]);
                AiSelectSATokenManager.f12216a.m6043j(bundle);
            }
        }

        @Override // p194he.InterfaceC5417b
        /* JADX INFO: renamed from: t */
        public final void mo5020t(int i11, boolean z9, Bundle bundle) throws Throwable {
            String str;
            String str2;
            SharedPreferences sharedPreferences;
            String string;
            if (i11 != 1) {
                AiSelectSATokenManager.f12217b.mo6510b(AbstractC8471a.m17545f(i11, "please check requestId and device setup. requestId : "), new Object[0]);
                AiSelectSATokenManager.f12216a.getClass();
                AiSelectSATokenManager.m6038i();
                return;
            }
            if (!z9) {
                AbstractC6405j.m14275c(bundle);
                String string2 = bundle.getString("error_code");
                LoggerBase loggerBase = AiSelectSATokenManager.f12217b;
                AiSelectSATokenManager aiSelectSATokenManager = AiSelectSATokenManager.f12216a;
                aiSelectSATokenManager.getClass();
                loggerBase.mo6510b("Failed receive AccessToken requestID : " + i11 + " isSuccessAccessToken : " + z9 + " error_code : " + string2 + " requestCount : " + AiSelectSATokenManager.f12221f, new Object[0]);
                if (AbstractC6405j.m14274b(string2, "SAC_0402")) {
                    AiSelectSATokenManager.m6038i();
                    CoroutineSwitcher.Chain.m6489e(CoroutineSwitcher.m6487a(CoroutineSwitcher.f13150a).m6492d(new AiSelectSATokenManager$expireTokenDialog$1(2, null)), null, null, 15);
                    return;
                }
                int i12 = AiSelectSATokenManager.f12221f + 1;
                AiSelectSATokenManager.f12221f = i12;
                if (i12 < 3) {
                    AiSelectSATokenManager.m6030a(aiSelectSATokenManager, AiSelectSATokenManager.f12218c);
                    return;
                } else {
                    AiSelectSATokenManager.m6038i();
                    return;
                }
            }
            if (bundle != null) {
                AiSelectSATokenManager aiSelectSATokenManager2 = AiSelectSATokenManager.f12216a;
                String string3 = bundle.getString("access_token", "");
                AbstractC6405j.m14277e(string3, "getString(...)");
                aiSelectSATokenManager2.getClass();
                AiSelectSATokenManager.m6039k(string3);
                String string4 = bundle.getString("region_mcc", "");
                AbstractC6405j.m14277e(string4, "getString(...)");
                AiSelectSATokenManager.f12219d = string4;
                String string5 = bundle.getString("cc", "");
                AbstractC6405j.m14277e(string5, "getString(...)");
                LoggerBase loggerBase2 = AiSelectSATokenManager.f12217b;
                Context context = AiSelectSATokenManager.f12224i;
                SharedPreferences sharedPreferences2 = context != null ? context.getSharedPreferences("ai_select", 0) : null;
                if (sharedPreferences2 != null) {
                    sharedPreferences2.edit().putString("pref_sa_child_cc", string5).apply();
                    loggerBase2.mo6511c("setCurrentCc cc:".concat(string5), new Object[0]);
                    if (AiSelectSATokenManager.f12223h.length() == 0) {
                        AiSelectSATokenManager.m6031b();
                    }
                    loggerBase2.mo6511c("getMinorAgeWithCountryCode()", new Object[0]);
                    try {
                        JSONObject jSONObject = AiSelectSATokenManager.f12223h.getJSONObject("countries");
                        Iterator<String> itKeys = jSONObject.keys();
                        AbstractC6405j.m14277e(itKeys, "keys(...)");
                        while (true) {
                            if (!itKeys.hasNext()) {
                                loggerBase2.mo6511c("getMinorAgeWithCountryCode() return default", new Object[0]);
                                string = "14";
                                break;
                            }
                            Object obj = jSONObject.get(itKeys.next());
                            AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type org.json.JSONObject");
                            JSONObject jSONObject2 = (JSONObject) obj;
                            if (jSONObject2.has("alpha-3") && AbstractC6405j.m14274b(jSONObject2.get("alpha-3").toString(), string5)) {
                                Object obj2 = jSONObject2.get("childAccount");
                                AbstractC6405j.m14276d(obj2, "null cannot be cast to non-null type org.json.JSONObject");
                                string = ((JSONObject) obj2).get("minorAge").toString();
                                break;
                            }
                            loggerBase2.mo6511c("getMinorAgeWithCountryCode() return default", new Object[0]);
                            string = "14";
                            break;
                        }
                    } catch (Exception e2) {
                        loggerBase2.mo6510b(AbstractC10177l0.m19440f(e2, "getMinorAgeWithCountryCode error:"), new Object[0]);
                    }
                    loggerBase2.mo6511c(AbstractC0073a.m162n("getLegalAge CC:", string5, " legalAge:", string), new Object[0]);
                    int i13 = Integer.parseInt(string);
                    sharedPreferences2.edit().putInt("pref_sa_child_cc_legal_age", i13).apply();
                    loggerBase2.mo6511c("setCurrentCc cc:" + string5 + " legalAge:" + i13, new Object[0]);
                }
                AiSelectSATokenManager aiSelectSATokenManager3 = AiSelectSATokenManager.f12216a;
                String string6 = bundle.getString("api_server_url", "");
                AbstractC6405j.m14277e(string6, "getString(...)");
                aiSelectSATokenManager3.getClass();
                Context context2 = AiSelectSATokenManager.f12224i;
                if (context2 != null && (sharedPreferences = context2.getSharedPreferences("ai_select", 0)) != null) {
                    sharedPreferences.edit().putString("pref_sa_access_url", string6).apply();
                }
                AiSelectSATokenManager.m6042n(String.valueOf(System.currentTimeMillis()));
                AiSelectSATokenManager.f12217b.mo6511c("Access token and url written", new Object[0]);
                AiSelectSATokenManager aiSelectSATokenManager4 = AiSelectSATokenManager.f12216a;
            }
            AiSelectSATokenManager aiSelectSATokenManager5 = AiSelectSATokenManager.f12216a;
            LoggerBase loggerBase3 = AiSelectSATokenManager.f12217b;
            aiSelectSATokenManager5.getClass();
            if (AiSelectSATokenManager.m6034e()) {
                return;
            }
            loggerBase3.mo6511c("requestConsentCheck", new Object[0]);
            Context context3 = AiSelectSATokenManager.f12224i;
            if (context3 != null) {
                try {
                    str = context3.getPackageManager().getPackageInfo(context3.getPackageName(), 0).versionName;
                } catch (PackageManager.NameNotFoundException unused) {
                    str = null;
                }
            } else {
                str = null;
            }
            Bundle bundle2 = new Bundle();
            bundle2.putString("client_id", "rztysiq7d3");
            bundle2.putString(FeatureConfig.JSON_KEY_APP_VERSION, str);
            bundle2.putString("language", AiSelectSATokenManager.m6032c());
            bundle2.putString("region", AiSelectSATokenManager.m6033d());
            bundle2.putString("application_region", AiSelectSATokenManager.m6033d());
            bundle2.putBoolean("use_cache", false);
            bundle2.putString("access_token", AiSelectSATokenManager.f12218c);
            try {
                InterfaceC5420e interfaceC5420e = AiSelectSATokenManager.f12226k;
                if (interfaceC5420e != null) {
                    ((C5418c) interfaceC5420e).m12962x(aiSelectSATokenManager5.hashCode(), AiSelectSATokenManager.f12227l, bundle2);
                }
                str2 = null;
            } catch (RemoteException e11) {
                str2 = "Request Consent exception error: " + e11 + " app version : " + str;
            }
            if (str2 != null) {
                loggerBase3.mo6511c(str2, new Object[0]);
                aiSelectSATokenManager5.m6043j(null);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [com.samsung.android.app.smartcapture.aiassist.setting.AiSelectSATokenManager$connection$1] */
    static {
        Logger.f13199a.getClass();
        f12217b = Logger.Companion.m6513b("AiSelectSATokenManager");
        f12218c = "";
        f12219d = "";
        f12220e = "";
        f12222g = true;
        f12223h = new JSONObject();
        f12228m = new ServiceConnection() { // from class: com.samsung.android.app.smartcapture.aiassist.setting.AiSelectSATokenManager$connection$1
            @Override // android.content.ServiceConnection
            public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                CoroutineSwitcher.Chain.m6489e(CoroutineSwitcher.m6487a(CoroutineSwitcher.f13150a).m6490b(new AiSelectSATokenManager$connection$1$onServiceConnected$1(iBinder, null)), null, null, 15);
            }

            @Override // android.content.ServiceConnection
            public final void onServiceDisconnected(ComponentName componentName) throws IOException {
                AiSelectSATokenManager.m6041m();
            }
        };
    }

    private AiSelectSATokenManager() {
    }

    /* JADX INFO: renamed from: a */
    public static final void m6030a(AiSelectSATokenManager aiSelectSATokenManager, String str) {
        Boolean boolValueOf;
        aiSelectSATokenManager.getClass();
        Account[] accountsByType = AccountManager.get(f12224i).getAccountsByType("com.osp.app.signin");
        AbstractC6405j.m14277e(accountsByType, "getAccountsByType(...)");
        int length = accountsByType.length;
        LoggerBase loggerBase = f12217b;
        if (length == 0) {
            loggerBase.mo6511c("requestAccessToken samsungAccount address empty", new Object[0]);
            return;
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putStringArray("additional", new String[]{"api_server_url", "auth_server_url", "cc", "region_mcc"});
            if (str.length() > 0) {
                bundle.putString("expired_access_token", str);
                loggerBase.mo6511c("expireToken : " + str.length(), new Object[0]);
            }
            InterfaceC5420e interfaceC5420e = f12226k;
            if (interfaceC5420e != null) {
                boolValueOf = Boolean.valueOf(((C5418c) interfaceC5420e).m12961w(bundle, f12227l));
            } else {
                boolValueOf = null;
            }
            loggerBase.mo6511c("requestAccessToken done, regcode:" + f12227l, new Object[0]);
            if (AbstractC6405j.m14274b(boolValueOf, Boolean.TRUE)) {
                loggerBase.mo6511c("requestAccessToken success", new Object[0]);
            } else {
                loggerBase.mo6511c("requestAccessToken failed", new Object[0]);
            }
        } catch (Exception e2) {
            loggerBase.mo6511c(AbstractC10177l0.m19440f(e2, "requestAccessToken exception: "), new Object[0]);
            m6038i();
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00f0  */
    /* JADX INFO: renamed from: b */
    public static void m6031b() throws Throwable {
        InputStream inputStream;
        AssetManager assets;
        LoggerBase loggerBase = f12217b;
        loggerBase.mo6511c("getCountryPolicy()", new Object[0]);
        StringBuilder sb2 = new StringBuilder();
        InputStream inputStream2 = null;
        try {
            Context context = f12224i;
            InputStream inputStreamOpen = (context == null || (assets = context.getAssets()) == null) ? null : assets.open("samsung_account_policy.xml");
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen));
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    } else {
                        sb2.append(line);
                    }
                }
                if (inputStreamOpen != null) {
                    inputStreamOpen.close();
                }
            } catch (Exception e2) {
                inputStream = inputStreamOpen;
                e = e2;
                try {
                    e.printStackTrace();
                    if (inputStream != null) {
                        inputStream.close();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    inputStream2 = inputStream;
                    if (inputStream2 != null) {
                        inputStream2.close();
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                inputStream2 = inputStreamOpen;
                if (inputStream2 != null) {
                    inputStream2.close();
                }
                throw th;
            }
        } catch (Exception e11) {
            e = e11;
            inputStream = null;
        } catch (Throwable th4) {
            th = th4;
        }
        f12223h = new JSONObject(sb2.toString());
        try {
            URLConnection uRLConnectionOpenConnection = new URL("https://account.samsung.com/policy/v1/countries").openConnection();
            AbstractC6405j.m14276d(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            StringBuilder sb3 = new StringBuilder();
            httpURLConnection.setConnectTimeout(10000);
            httpURLConnection.setRequestMethod("GET");
            httpURLConnection.setDoInput(true);
            if (httpURLConnection.getResponseCode() == 200) {
                inputStream2 = httpURLConnection.getInputStream();
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(inputStream2, Charset.defaultCharset()));
                char[] cArr = new char[SpenSettingSelectionInfo.FIND_TYPE_FORMULA];
                while (true) {
                    int i11 = bufferedReader2.read(cArr);
                    if (i11 == -1) {
                        break;
                    } else {
                        sb3.append(new String(cArr, 0, i11));
                    }
                }
                bufferedReader2.close();
                httpURLConnection.disconnect();
            }
            f12223h = new JSONObject(sb3.toString());
        } catch (Exception e12) {
            loggerBase.mo6510b("getCountryPolicy error:" + e12, new Object[0]);
        } finally {
            if (inputStream2 != null) {
                inputStream2.close();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m6032c() {
        LoggerBase loggerBase = f12217b;
        try {
            Context context = f12224i;
            return context != null ? context.getResources().getConfiguration().getLocales().get(0).getISO3Language() : "eng";
        } catch (NullPointerException e2) {
            loggerBase.mo6510b("getIsoLanguageCode: " + e2, new Object[0]);
            return "eng";
        } catch (MissingResourceException e11) {
            loggerBase.mo6510b("getIsoLanguageCode: " + e11, new Object[0]);
            return "eng";
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m6033d() throws Throwable {
        String str;
        if (f12223h.length() == 0) {
            m6031b();
        }
        if (f12219d.length() > 0) {
            String str2 = f12219d;
            LoggerBase loggerBase = f12217b;
            loggerBase.mo6511c("getCountryCodeWithRegionMcc()", new Object[0]);
            try {
                JSONObject jSONObject = f12223h.getJSONObject("countries");
                Iterator<String> itKeys = jSONObject.keys();
                AbstractC6405j.m14277e(itKeys, "keys(...)");
                loop0: while (true) {
                    if (!itKeys.hasNext()) {
                        loggerBase.mo6511c("getCountryCodeWithRegionMcc() return default", new Object[0]);
                        str = "USA";
                        break;
                    }
                    Object obj = jSONObject.get(itKeys.next());
                    AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type org.json.JSONObject");
                    JSONObject jSONObject2 = (JSONObject) obj;
                    if (jSONObject2.has(DeviceUtils.HEADER_MOBILE_COUNTRY_CODE_KEY)) {
                        Object obj2 = jSONObject2.get(DeviceUtils.HEADER_MOBILE_COUNTRY_CODE_KEY);
                        AbstractC6405j.m14276d(obj2, "null cannot be cast to non-null type org.json.JSONArray");
                        JSONArray jSONArray = (JSONArray) obj2;
                        int length = jSONArray.length();
                        for (int i11 = 0; i11 < length; i11++) {
                            if (AbstractC6405j.m14274b(jSONArray.get(i11), str2)) {
                                Object obj3 = jSONObject2.get("alpha-3");
                                AbstractC6405j.m14276d(obj3, "null cannot be cast to non-null type kotlin.String");
                                str = (String) obj3;
                                break loop0;
                            }
                            loggerBase.mo6511c("getCountryCodeWithRegionMcc() return default", new Object[0]);
                            str = "USA";
                            break;
                        }
                    }
                }
            } catch (Exception e2) {
                loggerBase.mo6510b(AbstractC10177l0.m19440f(e2, "getCountryCodeWithRegionMcc error:"), new Object[0]);
            }
            if (str.length() > 0) {
                return str;
            }
        }
        AiSelectSettingUtils aiSelectSettingUtils = AiSelectSettingUtils.f12230a;
        Context context = f12224i;
        aiSelectSettingUtils.getClass();
        return AiSelectSettingUtils.m6044a(context);
    }

    /* JADX INFO: renamed from: e */
    public static boolean m6034e() {
        String string;
        Context context = f12224i;
        SharedPreferences sharedPreferences = context != null ? context.getSharedPreferences("ai_select", 0) : null;
        String str = "";
        if (sharedPreferences != null && (string = sharedPreferences.getString("pref_sa_access_token", "")) != null) {
            str = string;
        }
        f12218c = str;
        if (str.length() != 0) {
            return false;
        }
        f12217b.mo6511c("Access token is empty, start service", new Object[0]);
        return true;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m6035f() {
        Context context = f12224i;
        Bundle bundleCall = null;
        ContentResolver contentResolver = context != null ? context.getContentResolver() : null;
        if (contentResolver != null) {
            try {
                bundleCall = contentResolver.call(Uri.parse("content://com.samsung.android.samsungaccount.accountmanagerprovider"), "isChildAccount", "rztysiq7d3", (Bundle) null);
            } catch (Exception e2) {
                f12217b.m6514d(e2.toString(), new Object[0]);
            }
        }
        if (bundleCall != null) {
            int i11 = bundleCall.getInt("result_code", 1);
            String string = bundleCall.getString("result_message", "");
            if (i11 == 0) {
                AbstractC6405j.m14275c(string);
                if (string.length() > 0) {
                    return !string.equals("false");
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m6036g() {
        SharedPreferences sharedPreferences;
        Context context = f12224i;
        if (context != null && (sharedPreferences = context.getSharedPreferences("ai_select", 0)) != null) {
            String string = sharedPreferences.getString("pref_sa_child_cc", "");
            String str = string != null ? string : "";
            if (!str.equals("KOR") || str.length() == 0) {
                return m6035f();
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m6037h(Context context) {
        LoggerBase loggerBase = f12217b;
        AiSelectSettingUtils.f12230a.getClass();
        try {
            if (Settings.Secure.getInt(context.getContentResolver(), "shopdemo", 0) == 1) {
                return true;
            }
        } catch (SecurityException e2) {
            AiSelectSettingUtils.f12231b.mo6510b(String.valueOf(e2.getMessage()), new Object[0]);
        }
        f12224i = context;
        Bundle bundleCall = null;
        try {
            bundleCall = context.getContentResolver().call(Uri.parse("content://com.samsung.android.samsungaccount.accountmanagerprovider"), "getSamsungAccountId", "rztysiq7d3", (Bundle) null);
        } catch (Exception e11) {
            loggerBase.mo6511c(e11.toString(), new Object[0]);
        }
        if (bundleCall == null) {
            return false;
        }
        int i11 = bundleCall.getInt("result_code", 1);
        String string = bundleCall.getString("result_message", "");
        if (i11 != 0) {
            loggerBase.mo6511c(AbstractC2834b.m8492i("isSamsungAccountLoggedIn fail : ", string), new Object[0]);
        } else if (!TextUtils.isEmpty(string)) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public static void m6038i() {
        f12217b.mo6511c("Reset access token.", new Object[0]);
        m6039k("");
        m6042n("");
    }

    /* JADX INFO: renamed from: k */
    public static void m6039k(String str) {
        SharedPreferences sharedPreferences;
        Context context = f12224i;
        if (context != null && (sharedPreferences = context.getSharedPreferences("ai_select", 0)) != null) {
            sharedPreferences.edit().putString("pref_sa_access_token", str).apply();
        }
        f12218c = str;
        m6042n(String.valueOf(System.currentTimeMillis()));
        f12217b.mo6511c(AbstractC8471a.m17547h(System.currentTimeMillis(), "Update token. Current time : "), new Object[0]);
    }

    /* JADX INFO: renamed from: l */
    public static void m6040l() {
        String str;
        Intent intent = new Intent("com.samsung.android.samsungaccount.action.REQUEST_CONSENT_AGREEMENT");
        intent.setPackage("com.osp.app.signin");
        intent.putExtra("client_id", "rztysiq7d3");
        intent.putExtra("type", f12220e);
        intent.putExtra("language", m6032c());
        intent.putExtra("region", m6033d());
        intent.putExtra("application_region", m6033d());
        intent.putExtra("access_token", f12218c);
        Context context = f12224i;
        if (context != null) {
            try {
                str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            } catch (PackageManager.NameNotFoundException unused) {
                str = null;
            }
        } else {
            str = null;
        }
        intent.putExtra(FeatureConfig.JSON_KEY_APP_VERSION, str);
        intent.addFlags(268435456);
        Context context2 = f12224i;
        if (context2 != null) {
            context2.startActivity(intent);
        }
    }

    /* JADX INFO: renamed from: m */
    public static final void m6041m() throws IOException {
        Context applicationContext;
        LoggerBase loggerBase = f12217b;
        if (f12226k != null) {
            f12216a.getClass();
            try {
                InterfaceC5420e interfaceC5420e = f12226k;
                if (interfaceC5420e != null) {
                    ((C5418c) interfaceC5420e).m12959H(f12227l);
                }
            } catch (Exception e2) {
                loggerBase.m6515e(e2, AbstractC10177l0.m19440f(e2, "exception on unregisterCallback:"), new Object[0]);
            }
            try {
                Context context = f12224i;
                if (context != null && (applicationContext = context.getApplicationContext()) != null) {
                    applicationContext.unbindService(f12228m);
                }
            } catch (Exception e11) {
                loggerBase.m6515e(e11, AbstractC10177l0.m19440f(e11, "exception on unbindService:"), new Object[0]);
            }
            f12226k = null;
        }
    }

    /* JADX INFO: renamed from: n */
    public static void m6042n(String str) {
        Context context;
        SharedPreferences sharedPreferences;
        if (str == null || (context = f12224i) == null || (sharedPreferences = context.getSharedPreferences("ai_select", 0)) == null) {
            return;
        }
        sharedPreferences.edit().putString("pref_sa_access_token_refresh_time", str).apply();
    }

    /* JADX INFO: renamed from: j */
    public final synchronized void m6043j(Bundle bundle) {
        if (bundle != null) {
            String string = bundle.getString("consent_list");
            LoggerBase loggerBase = f12217b;
            loggerBase.mo6511c("sendConsentCheckResult resultData : " + string, new Object[0]);
            if (!m6034e()) {
                if (TextUtils.isEmpty(string)) {
                    f12222g = false;
                    loggerBase.mo6511c("already confirmed", new Object[0]);
                } else {
                    try {
                        JSONArray jSONArray = new JSONArray(string);
                        if (jSONArray.length() > 0) {
                            int length = jSONArray.length();
                            for (int i11 = 0; i11 < length; i11++) {
                                JSONObject jSONObject = jSONArray.getJSONObject(i11);
                                LoggerBase loggerBase2 = f12217b;
                                loggerBase2.mo6511c("consentJason : " + jSONObject, new Object[0]);
                                boolean z9 = jSONObject.getBoolean("mandatory");
                                boolean z11 = jSONObject.getBoolean("passed");
                                String string2 = jSONObject.getString("type");
                                if (z9 && z11 && !TextUtils.isEmpty(string2)) {
                                    loggerBase2.mo6511c("need confirmed", new Object[0]);
                                    f12222g = true;
                                    AbstractC6405j.m14275c(string2);
                                    f12220e = string2;
                                    m6040l();
                                    break;
                                }
                                f12222g = false;
                            }
                        }
                    } catch (JSONException e2) {
                        throw new RuntimeException(e2);
                    }
                }
            }
        }
        m6041m();
    }
}
