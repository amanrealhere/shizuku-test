package com.samsung.android.aidrawing.saccount;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.app.AlertDialog;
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
import android.text.TextUtils;
import com.samsung.android.aidrawing.common.flow.FlowFactory;
import com.samsung.android.aidrawing.common.flow.share.FlowEvent;
import com.samsung.android.aidrawing.common.logging.Logger;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.app.smartcapture.baseutil.kotlin.CoroutineSwitcher;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p004a3.AbstractC0073a;
import p021ay.C0915p1;
import p194he.AbstractBinderC5416a;
import p194he.C5418c;
import p194he.InterfaceC5420e;
import p474u9.AbstractC10177l0;
import p554xk.C12033a;
import q00.AbstractC8471a;
import tj.C9808m;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/aidrawing/saccount/SAccountTokenManager;", "", "<init>", "()V", "SACallback", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class SAccountTokenManager {

    /* JADX INFO: renamed from: a */
    public static final SAccountTokenManager f9392a = new SAccountTokenManager();

    /* JADX INFO: renamed from: b */
    public static final LoggerBase f9393b;

    /* JADX INFO: renamed from: c */
    public static String f9394c;

    /* JADX INFO: renamed from: d */
    public static String f9395d;

    /* JADX INFO: renamed from: e */
    public static String f9396e;

    /* JADX INFO: renamed from: f */
    public static String f9397f;

    /* JADX INFO: renamed from: g */
    public static int f9398g;

    /* JADX INFO: renamed from: h */
    public static boolean f9399h;

    /* JADX INFO: renamed from: i */
    public static JSONObject f9400i;

    /* JADX INFO: renamed from: j */
    public static Context f9401j;

    /* JADX INFO: renamed from: k */
    public static SACallback f9402k;

    /* JADX INFO: renamed from: l */
    public static InterfaceC5420e f9403l;

    /* JADX INFO: renamed from: m */
    public static String f9404m;

    /* JADX INFO: renamed from: n */
    public static Function0 f9405n;

    /* JADX INFO: renamed from: o */
    public static Function0 f9406o;

    /* JADX INFO: renamed from: p */
    public static C0915p1 f9407p;

    /* JADX INFO: renamed from: q */
    public static AlertDialog f9408q;

    /* JADX INFO: renamed from: r */
    public static final SAccountTokenManager$connection$1 f9409r;

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/aidrawing/saccount/SAccountTokenManager$SACallback;", "Lhe/a;", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class SACallback extends AbstractBinderC5416a {
        @Override // p194he.InterfaceC5417b
        /* JADX INFO: renamed from: i */
        public final void mo5018i() {
            SAccountTokenManager.f9393b.m4853d("onReceiveClearConsentData", new Object[0]);
        }

        @Override // p194he.InterfaceC5417b
        /* JADX INFO: renamed from: p */
        public final void mo5019p(Bundle bundle, boolean z9) {
            if (bundle == null || !z9) {
                SAccountTokenManager.f9393b.m4853d(AbstractC2834b.m8492i("onReceiveRequiredConsent fail errorCode : ", bundle != null ? bundle.getString("error_code") : null), new Object[0]);
                SAccountTokenManager.f9392a.m5016m(null);
            } else {
                SAccountTokenManager.f9393b.m4853d("onReceiveRequiredConsent success", new Object[0]);
                SAccountTokenManager.f9392a.m5016m(bundle);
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
                SAccountTokenManager.f9393b.m4852c(AbstractC8471a.m17545f(i11, "please check requestId and device setup. requestId : "), new Object[0]);
                SAccountTokenManager.f9392a.getClass();
                SAccountTokenManager.m5007k();
                return;
            }
            if (!z9) {
                AbstractC6405j.m14275c(bundle);
                String string2 = bundle.getString("error_code");
                LoggerBase loggerBase = SAccountTokenManager.f9393b;
                SAccountTokenManager sAccountTokenManager = SAccountTokenManager.f9392a;
                sAccountTokenManager.getClass();
                loggerBase.m4852c("Failed receive AccessToken requestID : " + i11 + " isSuccessAccessToken : " + z9 + " error_code : " + string2 + " requestCount : " + SAccountTokenManager.f9398g, new Object[0]);
                if (AbstractC6405j.m14274b(string2, "SAC_0402")) {
                    SAccountTokenManager.m5007k();
                    CoroutineSwitcher.Chain.m6489e(CoroutineSwitcher.m6487a(CoroutineSwitcher.f13150a).m6492d(new SAccountTokenManager$expireTokenDialog$1(2, null)), null, null, 15);
                    return;
                }
                int i12 = SAccountTokenManager.f9398g + 1;
                SAccountTokenManager.f9398g = i12;
                if (i12 < 3) {
                    SAccountTokenManager.m4997a(sAccountTokenManager, SAccountTokenManager.f9394c);
                    return;
                } else {
                    SAccountTokenManager.m5007k();
                    return;
                }
            }
            if (bundle != null) {
                SAccountTokenManager sAccountTokenManager2 = SAccountTokenManager.f9392a;
                String string3 = bundle.getString("access_token", "");
                AbstractC6405j.m14277e(string3, "getString(...)");
                sAccountTokenManager2.getClass();
                SAccountTokenManager.m5009n(string3);
                String string4 = bundle.getString("region_mcc", "");
                AbstractC6405j.m14277e(string4, "getString(...)");
                SAccountTokenManager.f9396e = string4;
                String string5 = bundle.getString("cc", "");
                AbstractC6405j.m14277e(string5, "getString(...)");
                LoggerBase loggerBase2 = SAccountTokenManager.f9393b;
                Context context = SAccountTokenManager.f9401j;
                SharedPreferences sharedPreferences2 = context != null ? context.getSharedPreferences("ai_drawing", 0) : null;
                if (sharedPreferences2 != null) {
                    sharedPreferences2.edit().putString("sa_child_cc", string5).apply();
                    loggerBase2.m4853d("setCurrentCc cc:".concat(string5), new Object[0]);
                    if (SAccountTokenManager.f9400i.length() == 0) {
                        SAccountTokenManager.m5000d();
                    }
                    loggerBase2.m4853d("getMinorAgeWithCountryCode()", new Object[0]);
                    try {
                        JSONObject jSONObject = SAccountTokenManager.f9400i.getJSONObject("countries");
                        Iterator<String> itKeys = jSONObject.keys();
                        AbstractC6405j.m14277e(itKeys, "keys(...)");
                        while (true) {
                            if (!itKeys.hasNext()) {
                                loggerBase2.m4853d("getMinorAgeWithCountryCode() return default", new Object[0]);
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
                            loggerBase2.m4853d("getMinorAgeWithCountryCode() return default", new Object[0]);
                            string = "14";
                            break;
                        }
                    } catch (Exception e2) {
                        loggerBase2.m4852c(AbstractC10177l0.m19440f(e2, "getMinorAgeWithCountryCode error:"), new Object[0]);
                    }
                    loggerBase2.m4853d(AbstractC0073a.m162n("getLegalAge CC:", string5, " legalAge:", string), new Object[0]);
                    int i13 = Integer.parseInt(string);
                    sharedPreferences2.edit().putInt("sa_child_cc_legal_age", i13).apply();
                    loggerBase2.m4853d("setCurrentCc cc:" + string5 + " legalAge:" + i13, new Object[0]);
                }
                SAccountTokenManager sAccountTokenManager3 = SAccountTokenManager.f9392a;
                String string6 = bundle.getString("api_server_url", "");
                AbstractC6405j.m14277e(string6, "getString(...)");
                sAccountTokenManager3.getClass();
                Context context2 = SAccountTokenManager.f9401j;
                if (context2 != null && (sharedPreferences = context2.getSharedPreferences("ai_drawing", 0)) != null) {
                    sharedPreferences.edit().putString("sa_access_url", string6).apply();
                }
                SAccountTokenManager.f9395d = string6;
                SAccountTokenManager.m5015u(String.valueOf(System.currentTimeMillis()));
                SAccountTokenManager.f9393b.m4853d("Access token and url written", new Object[0]);
                Function0 function0 = SAccountTokenManager.f9406o;
                if (function0 != null) {
                    function0.invoke();
                }
            }
            SAccountTokenManager sAccountTokenManager4 = SAccountTokenManager.f9392a;
            LoggerBase loggerBase3 = SAccountTokenManager.f9393b;
            sAccountTokenManager4.getClass();
            if (SAccountTokenManager.m5003g()) {
                return;
            }
            loggerBase3.m4853d("requestConsentCheck", new Object[0]);
            Context context3 = SAccountTokenManager.f9401j;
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
            bundle2.putString("client_id", "voeocpsgfr");
            bundle2.putString(FeatureConfig.JSON_KEY_APP_VERSION, str);
            bundle2.putString("language", SAccountTokenManager.m5001e());
            bundle2.putString("region", SAccountTokenManager.m5002f());
            bundle2.putString("application_region", SAccountTokenManager.m5002f());
            bundle2.putBoolean("use_cache", false);
            bundle2.putString("access_token", SAccountTokenManager.f9394c);
            try {
                InterfaceC5420e interfaceC5420e = SAccountTokenManager.f9403l;
                if (interfaceC5420e != null) {
                    ((C5418c) interfaceC5420e).m12962x(sAccountTokenManager4.hashCode(), SAccountTokenManager.f9404m, bundle2);
                }
                str2 = null;
            } catch (RemoteException e11) {
                str2 = "Request Consent exception error: " + e11 + " app version : " + str;
            }
            if (str2 != null) {
                loggerBase3.m4853d(str2, new Object[0]);
                sAccountTokenManager4.m5016m(null);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [com.samsung.android.aidrawing.saccount.SAccountTokenManager$connection$1] */
    static {
        Logger.f8663a.getClass();
        f9393b = Logger.Companion.m4849a("SAccountTokenManager");
        f9394c = "";
        f9395d = "";
        f9396e = "";
        f9397f = "";
        f9399h = true;
        f9400i = new JSONObject();
        f9409r = new ServiceConnection() { // from class: com.samsung.android.aidrawing.saccount.SAccountTokenManager$connection$1
            @Override // android.content.ServiceConnection
            public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                CoroutineSwitcher.Chain.m6489e(CoroutineSwitcher.m6487a(CoroutineSwitcher.f13150a).m6490b(new SAccountTokenManager$connection$1$onServiceConnected$1(iBinder, null)), null, null, 15);
            }

            @Override // android.content.ServiceConnection
            public final void onServiceDisconnected(ComponentName componentName) {
                SAccountTokenManager.m5012r();
            }
        };
    }

    private SAccountTokenManager() {
    }

    /* JADX INFO: renamed from: a */
    public static final void m4997a(SAccountTokenManager sAccountTokenManager, String str) {
        Boolean boolValueOf;
        sAccountTokenManager.getClass();
        Account[] accountsByType = AccountManager.get(f9401j).getAccountsByType("com.osp.app.signin");
        AbstractC6405j.m14277e(accountsByType, "getAccountsByType(...)");
        int length = accountsByType.length;
        LoggerBase loggerBase = f9393b;
        if (length == 0) {
            loggerBase.m4853d("requestAccessToken samsungAccount address empty", new Object[0]);
            return;
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putStringArray("additional", new String[]{"api_server_url", "auth_server_url", "cc", "region_mcc"});
            if (str.length() > 0) {
                bundle.putString("expired_access_token", str);
                loggerBase.m4853d("expireToken : " + str.length(), new Object[0]);
            }
            InterfaceC5420e interfaceC5420e = f9403l;
            if (interfaceC5420e != null) {
                boolValueOf = Boolean.valueOf(((C5418c) interfaceC5420e).m12961w(bundle, f9404m));
            } else {
                boolValueOf = null;
            }
            loggerBase.m4853d("requestAccessToken done, regcode:" + f9404m, new Object[0]);
            if (AbstractC6405j.m14274b(boolValueOf, Boolean.TRUE)) {
                loggerBase.m4853d("requestAccessToken success", new Object[0]);
            } else {
                loggerBase.m4853d("requestAccessToken failed", new Object[0]);
            }
        } catch (Exception e2) {
            loggerBase.m4853d(AbstractC10177l0.m19440f(e2, "requestAccessToken exception: "), new Object[0]);
            m5007k();
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m4998b() {
        String string;
        Context context = f9401j;
        SharedPreferences sharedPreferences = context != null ? context.getSharedPreferences("ai_drawing", 0) : null;
        if (f9394c.length() == 0) {
            if (sharedPreferences == null || (string = sharedPreferences.getString("sa_access_token", "")) == null) {
                string = "";
            }
            f9394c = string;
        }
        String string2 = sharedPreferences != null ? sharedPreferences.getString("sa_access_token_refresh_time", "") : null;
        f9393b.m4853d("Get access token. Token length : " + f9394c.length() + " , Synced time : " + string2, new Object[0]);
        return f9394c;
    }

    /* JADX INFO: renamed from: c */
    public static String m4999c() {
        String string;
        if (f9395d.length() == 0) {
            Context context = f9401j;
            SharedPreferences sharedPreferences = context != null ? context.getSharedPreferences("ai_drawing", 0) : null;
            String str = "";
            if (sharedPreferences != null && (string = sharedPreferences.getString("sa_access_url", "")) != null) {
                str = string;
            }
            f9395d = str;
        }
        return f9395d;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00f0  */
    /* JADX INFO: renamed from: d */
    public static void m5000d() throws Throwable {
        InputStream inputStream;
        AssetManager assets;
        LoggerBase loggerBase = f9393b;
        loggerBase.m4853d("getCountryPolicy()", new Object[0]);
        StringBuilder sb2 = new StringBuilder();
        InputStream inputStream2 = null;
        try {
            Context context = f9401j;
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
        f9400i = new JSONObject(sb2.toString());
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
            f9400i = new JSONObject(sb3.toString());
        } catch (Exception e12) {
            loggerBase.m4852c("getCountryPolicy error:" + e12, new Object[0]);
        } finally {
            if (inputStream2 != null) {
                inputStream2.close();
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static String m5001e() throws IOException {
        LoggerBase loggerBase = f9393b;
        try {
            Context context = f9401j;
            return context != null ? context.getResources().getConfiguration().getLocales().get(0).getISO3Language() : "eng";
        } catch (NullPointerException e2) {
            loggerBase.m4852c("getIsoLanguageCode: " + e2, new Object[0]);
            return "eng";
        } catch (MissingResourceException e11) {
            loggerBase.m4852c("getIsoLanguageCode: " + e11, new Object[0]);
            return "eng";
        }
    }

    /* JADX INFO: renamed from: f */
    public static String m5002f() throws Throwable {
        String str;
        if (f9400i.length() == 0) {
            m5000d();
        }
        if (f9396e.length() > 0) {
            String str2 = f9396e;
            LoggerBase loggerBase = f9393b;
            loggerBase.m4853d("getCountryCodeWithRegionMcc()", new Object[0]);
            try {
                JSONObject jSONObject = f9400i.getJSONObject("countries");
                Iterator<String> itKeys = jSONObject.keys();
                AbstractC6405j.m14277e(itKeys, "keys(...)");
                loop0: while (true) {
                    if (!itKeys.hasNext()) {
                        loggerBase.m4853d("getCountryCodeWithRegionMcc() return default", new Object[0]);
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
                            loggerBase.m4853d("getCountryCodeWithRegionMcc() return default", new Object[0]);
                            str = "USA";
                            break;
                        }
                    }
                }
            } catch (Exception e2) {
                loggerBase.m4852c(AbstractC10177l0.m19440f(e2, "getCountryCodeWithRegionMcc error:"), new Object[0]);
            }
            if (str.length() > 0) {
                return str;
            }
        }
        AiFeatureController aiFeatureController = AiFeatureController.f9390a;
        Context context = f9401j;
        aiFeatureController.getClass();
        return AiFeatureController.m4993a(context);
    }

    /* JADX INFO: renamed from: g */
    public static boolean m5003g() {
        String string;
        Context context = f9401j;
        SharedPreferences sharedPreferences = context != null ? context.getSharedPreferences("ai_drawing", 0) : null;
        String str = "";
        if (sharedPreferences != null && (string = sharedPreferences.getString("sa_access_token", "")) != null) {
            str = string;
        }
        f9394c = str;
        if (str.length() != 0) {
            return false;
        }
        f9393b.m4853d("Access token is empty, start service", new Object[0]);
        return true;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m5004h() throws IOException {
        Context context = f9401j;
        Bundle bundleCall = null;
        ContentResolver contentResolver = context != null ? context.getContentResolver() : null;
        if (contentResolver != null) {
            try {
                bundleCall = contentResolver.call(Uri.parse("content://com.samsung.android.samsungaccount.accountmanagerprovider"), "isChildAccount", "voeocpsgfr", (Bundle) null);
            } catch (Exception e2) {
                f9393b.m4850a(e2.toString(), new Object[0]);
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

    /* JADX INFO: renamed from: i */
    public static boolean m5005i() {
        SharedPreferences sharedPreferences;
        Context context = f9401j;
        if (context != null && (sharedPreferences = context.getSharedPreferences("ai_drawing", 0)) != null) {
            String string = sharedPreferences.getString("sa_child_cc", "");
            String str = string != null ? string : "";
            if (!str.equals("KOR") || str.length() == 0) {
                return m5004h();
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m5006j(Context context) {
        LoggerBase loggerBase = f9393b;
        AiFeatureController.f9390a.getClass();
        if (AiFeatureController.m4996d(context)) {
            return true;
        }
        f9401j = context;
        Bundle bundleCall = null;
        try {
            bundleCall = context.getContentResolver().call(Uri.parse("content://com.samsung.android.samsungaccount.accountmanagerprovider"), "getSamsungAccountId", "voeocpsgfr", (Bundle) null);
        } catch (Exception e2) {
            loggerBase.m4853d(e2.toString(), new Object[0]);
        }
        if (bundleCall == null) {
            return false;
        }
        int i11 = bundleCall.getInt("result_code", 1);
        String string = bundleCall.getString("result_message", "");
        if (i11 != 0) {
            loggerBase.m4853d(AbstractC2834b.m8492i("isSamsungAccountLoggedIn fail : ", string), new Object[0]);
        } else if (!TextUtils.isEmpty(string)) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    public static void m5007k() {
        f9393b.m4853d("Reset access token.", new Object[0]);
        m5009n("");
        m5015u("");
    }

    /* JADX INFO: renamed from: l */
    public static void m5008l() {
        SharedPreferences sharedPreferences;
        Context context = f9401j;
        if (context == null || (sharedPreferences = context.getSharedPreferences("ai_drawing", 0)) == null) {
            return;
        }
        sharedPreferences.edit().putString("sa_child_cc", "").apply();
        sharedPreferences.edit().putInt("sa_child_cc_legal_age", 14).apply();
    }

    /* JADX INFO: renamed from: n */
    public static void m5009n(String str) {
        SharedPreferences sharedPreferences;
        Context context = f9401j;
        if (context != null && (sharedPreferences = context.getSharedPreferences("ai_drawing", 0)) != null) {
            sharedPreferences.edit().putString("sa_access_token", str).apply();
        }
        f9394c = str;
        m5015u(String.valueOf(System.currentTimeMillis()));
        f9393b.m4853d(AbstractC8471a.m17547h(System.currentTimeMillis(), "Update token. Current time : "), new Object[0]);
    }

    /* JADX INFO: renamed from: o */
    public static void m5010o() {
        String str;
        Intent intent = new Intent("com.samsung.android.samsungaccount.action.REQUEST_CONSENT_AGREEMENT");
        intent.setPackage("com.osp.app.signin");
        intent.putExtra("client_id", "voeocpsgfr");
        intent.putExtra("type", f9397f);
        intent.putExtra("language", m5001e());
        intent.putExtra("region", m5002f());
        intent.putExtra("application_region", m5002f());
        intent.putExtra("access_token", f9394c);
        Context context = f9401j;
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
        Context context2 = f9401j;
        if (context2 != null) {
            context2.startActivity(intent);
        }
        f9393b.m4853d("Consent is not empty. Finish drawing pad.", new Object[0]);
        FlowFactory.f8474a.getClass();
        FlowFactory.f8476c.f8552d.m4809a(FlowEvent.KillProcess.f8498a, "");
    }

    /* JADX INFO: renamed from: p */
    public static void m5011p(Function0 function0, Function0 function1) {
        Context applicationContext;
        LoggerBase loggerBase = f9393b;
        loggerBase.m4853d("Token update", new Object[0]);
        f9406o = function0;
        f9405n = function1;
        m5012r();
        f9398g = 0;
        if (f9403l == null) {
            loggerBase.m4853d("startSAService.", new Object[0]);
            Intent intent = new Intent("com.msc.action.samsungaccount.REQUEST_SERVICE");
            intent.setComponent(new ComponentName("com.osp.app.signin", "com.msc.sa.service.RequestService"));
            Context context = f9401j;
            if (context == null || (applicationContext = context.getApplicationContext()) == null) {
                return;
            }
            applicationContext.bindService(intent, f9409r, 1);
        }
    }

    /* JADX INFO: renamed from: r */
    public static final void m5012r() {
        Context applicationContext;
        LoggerBase loggerBase = f9393b;
        if (f9403l != null) {
            f9392a.getClass();
            try {
                InterfaceC5420e interfaceC5420e = f9403l;
                if (interfaceC5420e != null) {
                    ((C5418c) interfaceC5420e).m12959H(f9404m);
                }
            } catch (Exception e2) {
                loggerBase.m4851b(e2, AbstractC10177l0.m19440f(e2, "exception on unregisterCallback:"), new Object[0]);
            }
            try {
                Context context = f9401j;
                if (context != null && (applicationContext = context.getApplicationContext()) != null) {
                    applicationContext.unbindService(f9409r);
                }
            } catch (Exception e11) {
                loggerBase.m4851b(e11, AbstractC10177l0.m19440f(e11, "exception on unbindService:"), new Object[0]);
            }
            f9403l = null;
        }
    }

    /* JADX INFO: renamed from: s */
    public static void m5013s() {
        SharedPreferences sharedPreferences;
        Context context = f9401j;
        if (context == null || (sharedPreferences = context.getSharedPreferences("ai_drawing", 0)) == null) {
            return;
        }
        CoroutineSwitcher.Chain.m6489e(CoroutineSwitcher.m6487a(CoroutineSwitcher.f13150a).m6490b(new SAccountTokenManager$updateChildAccountInfo$1(sharedPreferences, null)), null, null, 15);
    }

    /* JADX INFO: renamed from: t */
    public static void m5014t() {
        LoggerBase loggerBase = f9393b;
        loggerBase.m4853d("Access token is expired while generating image. Update token.", new Object[0]);
        C0915p1 c0915p1 = f9407p;
        if (c0915p1 == null || !c0915p1.mo2415a()) {
            f9407p = CoroutineSwitcher.Chain.m6489e(CoroutineSwitcher.m6487a(CoroutineSwitcher.f13150a).m6490b(new SAccountTokenManager$updateExpireTokenWhileGenerating$1(2, null)), new C12033a(5), new C12033a(6), 5);
        } else {
            loggerBase.m4853d("Access token request process is running.", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: u */
    public static void m5015u(String str) {
        Context context;
        SharedPreferences sharedPreferences;
        if (str == null || (context = f9401j) == null || (sharedPreferences = context.getSharedPreferences("ai_drawing", 0)) == null) {
            return;
        }
        sharedPreferences.edit().putString("sa_access_token_refresh_time", str).apply();
    }

    /* JADX INFO: renamed from: m */
    public final synchronized void m5016m(Bundle bundle) {
        if (bundle != null) {
            String string = bundle.getString("consent_list");
            LoggerBase loggerBase = f9393b;
            loggerBase.m4853d("sendConsentCheckResult resultData : " + string, new Object[0]);
            if (!m5003g()) {
                if (TextUtils.isEmpty(string)) {
                    f9399h = false;
                    loggerBase.m4853d("already confirmed", new Object[0]);
                } else {
                    try {
                        JSONArray jSONArray = new JSONArray(string);
                        if (jSONArray.length() > 0) {
                            int length = jSONArray.length();
                            for (int i11 = 0; i11 < length; i11++) {
                                JSONObject jSONObject = jSONArray.getJSONObject(i11);
                                LoggerBase loggerBase2 = f9393b;
                                loggerBase2.m4853d("consentJason : " + jSONObject, new Object[0]);
                                boolean z9 = jSONObject.getBoolean("mandatory");
                                boolean z11 = jSONObject.getBoolean("passed");
                                String string2 = jSONObject.getString("type");
                                if (z9 && z11 && !TextUtils.isEmpty(string2)) {
                                    loggerBase2.m4853d("need confirmed", new Object[0]);
                                    f9399h = true;
                                    AbstractC6405j.m14275c(string2);
                                    f9397f = string2;
                                    m5010o();
                                    break;
                                }
                                f9399h = false;
                            }
                        }
                    } catch (JSONException e2) {
                        throw new RuntimeException(e2);
                    }
                }
            }
        }
        m5012r();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0046  */
    /* JADX INFO: renamed from: q */
    public final void m5017q(Context context) {
        boolean z9;
        SharedPreferences sharedPreferences;
        SharedPreferences sharedPreferences2;
        boolean zM5006j = m5006j(context);
        LoggerBase loggerBase = f9393b;
        if (!zM5006j) {
            loggerBase.m4853d("Samsung account not login", new Object[0]);
            return;
        }
        Context context2 = f9401j;
        if (context2 == null || (sharedPreferences2 = context2.getSharedPreferences("ai_drawing", 0)) == null) {
            z9 = true;
        } else {
            String string = sharedPreferences2.getString("sa_access_token_refresh_time", "");
            long j11 = (string == null || string.length() == 0) ? 0L : Long.parseLong(string);
            loggerBase.m4853d(AbstractC8471a.m17547h(j11, "Last key sync time :"), new Object[0]);
            if (System.currentTimeMillis() - j11 > 21600000) {
                z9 = true;
            } else {
                z9 = false;
            }
        }
        if (m5003g() || f9399h || z9) {
            Context context3 = f9401j;
            if (context3 != null && (sharedPreferences = context3.getSharedPreferences("ai_drawing", 0)) != null) {
                if (m5004h()) {
                    sharedPreferences.edit().putBoolean("sa_is_child_account", true).apply();
                } else if (sharedPreferences.getBoolean("sa_is_child_account", false)) {
                    sharedPreferences.edit().putBoolean("sa_is_child_account", false).apply();
                }
            }
            if (m5005i()) {
                return;
            }
            loggerBase.m4853d("Token update condition match token:" + f9394c.length() + " needConsent:" + f9399h + " needSyncTime:" + z9, new Object[0]);
            m5011p(new C9808m(17), new C9808m(17));
        }
    }
}
