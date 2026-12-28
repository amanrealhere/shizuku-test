package com.samsung.android.sdk.scs.p071ai.asr;

import android.app.Application;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import com.samsung.android.scs.p069ai.sdkcommon.tts.C2848a;
import com.samsung.android.sdk.scs.base.feature.Feature;
import com.samsung.android.sdk.scs.base.utils.Log;
import com.samsung.android.sivs.p073ai.sdkcommon.asr.BTCLocaleInfo;
import com.samsung.android.sivs.p073ai.sdkcommon.asr.LocaleInfo;
import com.samsung.android.sivs.p073ai.sdkcommon.asr.ServerFeature;
import com.samsung.android.sivs.p073ai.sdkcommon.asr.ServerInfo;
import com.samsung.android.sivs.p073ai.sdkcommon.asr.ServerType;
import com.samsung.android.sivs.p073ai.sdkcommon.asr.SpeechRecognitionConst;
import com.samsung.android.sivs.p073ai.sdkcommon.language.LlmServiceConst;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/* JADX INFO: loaded from: classes2.dex */
public class Environment {
    private static final String TAG = "Environment";
    private final int errorCode;
    private final boolean isAvailable;
    private Intent storeLinkIntent;
    private final String targetPackage;
    private static final Function<Context, List<Locale>> sFuncGetLocales = new C2943f(23);
    private static final ExpiringData<List<Locale>> localeDatas = new ExpiringData.Builder("locale", new C2945h(3)).setChecker(new C2943f(25)).build();
    private static final ExpiringData<List<BTCLocaleInfo>> btcLocaleDatas = new ExpiringData.Builder("btc_locale", new C2945h(3)).setChecker(new C2943f(26)).build();
    private static final ExpiringData<List<ServerInfo>> asrServerInfos = new ExpiringData.Builder("asrServerInfo", new C2945h(3)).setChecker(new C2943f(27)).build();
    private static final ExpiringData<String> langpackConfig = new ExpiringData.Builder("langpackConfig", new C2945h(4)).setChecker(new C2943f(28)).build();

    private Environment(boolean z9, int i11, String str) {
        this.isAvailable = z9;
        this.errorCode = i11;
        this.targetPackage = str;
        if (str != null) {
            Intent intent = new Intent();
            this.storeLinkIntent = intent;
            intent.setData(Uri.parse("samsungapps://ProductDetail/" + str));
            this.storeLinkIntent.putExtra("type", "cover");
            this.storeLinkIntent.addFlags(335544352);
        }
    }

    private static Bundle callContentProvider(Context context, String str, String str2, Bundle bundle, String str3) {
        String str4;
        Exception exc;
        Uri uri;
        try {
            Log.m9289d(TAG, "Call cp " + str);
            if (str3 == null) {
                try {
                    uri = Uri.parse(getURI(context));
                } catch (Exception e2) {
                    exc = e2;
                    str4 = str;
                    Log.m9292e(TAG, "Failed to call cp " + str4, exc);
                    return Bundle.EMPTY;
                }
            } else {
                uri = Uri.parse(str3);
            }
            str4 = str;
            try {
                return (Bundle) Optional.ofNullable(context).map(new C2943f(22)).map(new C2940c(uri, str4, str2, bundle, 0)).orElse(Bundle.EMPTY);
            } catch (Exception e11) {
                e = e11;
                exc = e;
                Log.m9292e(TAG, "Failed to call cp " + str4, exc);
                return Bundle.EMPTY;
            }
        } catch (Exception e12) {
            e = e12;
            str4 = str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static LocaleInfo createLocaleInfo(Locale locale) {
        if (locale == null) {
            return null;
        }
        return new LocaleInfo(locale, null, 0);
    }

    @Deprecated
    public static Environment get(Context context, Locale locale, ConnectionType connectionType) {
        if (!isSupportedSpeechRecognition(context)) {
            return new Environment(false, -1, null);
        }
        Bundle bundle = new Bundle();
        bundle.putInt("connection_type", connectionType.getTypeInt());
        bundle.putParcelable("server_type", Repository.settings.getServerType(ServerFeature.DICTATION_LANGUAGE_INFO));
        bundle.putSerializable("locale", locale);
        return new Environment(callContentProvider(context, "check_availability", null, bundle));
    }

    public static List<Locale> getAvailableLocalesForAudioToTranslation(Context context) {
        return (List) ((ArrayList) Optional.ofNullable(callContentProvider(context, SpeechRecognitionConst.Method.GET_AVAILABLE_AUDIO_TO_TRANSLATION_LOCALE_LIST, null, Bundle.EMPTY)).map(new C2943f(11)).orElseGet(new C2945h(3))).stream().map(new C2943f(8)).collect(Collectors.toList());
    }

    private static String getConfigURI(Context context) {
        if (((Integer) Optional.ofNullable(context).map(new C2943f(21)).orElse(-1)).intValue() == 0) {
            return "content://com.samsung.android.intellivoiceservice.common.config.systemlevel";
        }
        Log.m9289d(TAG, "System permission doesn't have granted.");
        return "content://com.samsung.android.intellivoiceservice.common.config";
    }

    public static Context getContext() {
        try {
            return (Application) Class.forName("android.app.ActivityThread").getMethod("currentApplication", null).invoke(null, null);
        } catch (ClassNotFoundException | IllegalAccessException | IllegalArgumentException | NoSuchMethodException | InvocationTargetException unused) {
            return null;
        }
    }

    @Deprecated
    public static ServerInfo getCurrentServerInfo(ServerFeature serverFeature) {
        ServerType serverType = Repository.settings.getServerType(serverFeature);
        if (serverType != null) {
            return getSupportedServerLists(getContext()).stream().filter(new C2942e(1, serverType)).findFirst().orElse(null);
        }
        return null;
    }

    @Deprecated
    public static ServerType getCurrentServerType(ServerFeature serverFeature) {
        return Repository.settings.getServerType(serverFeature);
    }

    public static Uri getDictationTermsOfServiceUrl(Context context) {
        try {
            if (isSupportedSpeechRecognition(context)) {
                return (Uri) Optional.ofNullable(callContentProvider(context, "get_server_asr_tos_url", null, Bundle.EMPTY)).map(new C2943f(19)).map(new C2943f(20)).orElse(null);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return null;
    }

    public static String getLangpackConfigInfo(Context context) {
        try {
            if (isSupportedSpeechRecognition(context)) {
                return langpackConfig.getOrCompute(new C2950m(4, context));
            }
            return null;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String getLangpackConfigInfoFromCP(Context context) {
        try {
            if (Feature.checkFeature(context, "FEATURE_AI_LANGUAGE_PACK_CONFIGURATION_PROVIDER") == 0) {
                return callContentProvider(context, LlmServiceConst.Method.GET_LANGUAGE_PACK_CONFIGURATION, null, null, getConfigURI(context)).getString(LlmServiceConst.Key.LANGUAGE_PACK_CONFIGURATION_JSON);
            }
            Bundle bundle = new Bundle();
            bundle.putParcelable("server_type", Repository.settings.getServerType(ServerFeature.LANGPACK_CONFIG));
            return callContentProvider(context, "get_langpack_config", null, bundle).getString("langpack_config_json");
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    @Deprecated
    public static List<BTCLocaleInfo> getSupportedBTCLocaleInfos(Context context) {
        try {
            if (isSupportedSpeechRecognition(context)) {
                return btcLocaleDatas.getOrCompute(new C2950m(1, context));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return Collections.EMPTY_LIST;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static List<BTCLocaleInfo> getSupportedBTCLocaleInfosFromCP(Context context) {
        try {
            Bundle bundle = new Bundle();
            bundle.putParcelable("server_type", Repository.settings.getServerType(ServerFeature.BTC_LANGUAGES_INFO));
            return (List) Optional.ofNullable(callContentProvider(context, "get_btc_locale_list", null, bundle)).map(new C2943f(1)).map(new C2943f(10)).orElseGet(new C2848a(0));
        } catch (Exception e2) {
            e2.printStackTrace();
            return Collections.EMPTY_LIST;
        }
    }

    @Deprecated
    public static List<LocaleInfo> getSupportedLocaleInfos(Context context, ConnectionType connectionType) {
        try {
            if (isSupportedSpeechRecognition(context)) {
                Bundle bundle = new Bundle();
                bundle.putInt("connection_type", connectionType.getTypeInt());
                bundle.putParcelable("server_type", Repository.settings.getServerType(ServerFeature.DICTATION_LANGUAGE_INFO));
                return (List) Optional.ofNullable(callContentProvider(context, "get_locale_list", null, bundle)).map(new C2943f(15)).map(new C2943f(16)).orElseGet(new C2848a(0));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return Collections.EMPTY_LIST;
    }

    @Deprecated
    public static List<Locale> getSupportedLocales(Context context) {
        try {
            if (isSupportedSpeechRecognition(context)) {
                return localeDatas.getOrCompute(new C2950m(2, context));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return Collections.EMPTY_LIST;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static List<Locale> getSupportedLocalesFromCP(Context context) {
        try {
            List<Locale> list = (List) EnumSet.allOf(ConnectionType.class).parallelStream().map(new C2943f(5)).map(new C2938a(0, context)).map(new C2943f(6)).filter(new C2939b(0)).flatMap(new C2943f(7)).map(new C2943f(8)).distinct().collect(Collectors.toList());
            if (list.size() > 0) {
                return list;
            }
            Log.m9294w(TAG, "Failed to get locale from cp");
        } catch (Exception e2) {
            Log.m9295w(TAG, "Error to get locales from cp ", e2);
        }
        return getSupportedLocalesFromRes(context);
    }

    private static List<Locale> getSupportedLocalesFromRes(Context context) {
        try {
            ResolveInfo resolveInfoResolveService = context.getPackageManager().resolveService(new Intent(SpeechRecognitionConst.SERVICE_BIND_ACTION), 128);
            if (resolveInfoResolveService == null) {
                return Collections.EMPTY_LIST;
            }
            int i11 = resolveInfoResolveService.serviceInfo.metaData.getInt("network_supported_locales");
            int i12 = resolveInfoResolveService.serviceInfo.metaData.getInt("local_supported_locales");
            Resources resourcesForApplication = context.getPackageManager().getResourcesForApplication(resolveInfoResolveService.serviceInfo.packageName);
            List list = (List) Stream.of((Object[]) resourcesForApplication.getStringArray(i11)).map(new C2943f(8)).collect(Collectors.toList());
            List list2 = (List) Stream.of((Object[]) resourcesForApplication.getStringArray(i12)).map(new C2943f(8)).collect(Collectors.toList());
            HashSet hashSet = new HashSet();
            hashSet.addAll(list);
            hashSet.addAll(list2);
            ArrayList arrayList = new ArrayList(hashSet);
            Log.m9293i(TAG, String.valueOf(arrayList));
            return arrayList;
        } catch (PackageManager.NameNotFoundException e2) {
            Log.m9295w(TAG, "Failed to get locales from resources ", e2);
            return Collections.EMPTY_LIST;
        }
    }

    @Deprecated
    public static List<ServerInfo> getSupportedServerInfos(Context context, ServerFeature serverFeature) {
        try {
            if (isSupportedSpeechRecognition(context)) {
                return (List) asrServerInfos.getOrCompute(new C2950m(3, context)).stream().filter(new C2942e(2, serverFeature)).collect(Collectors.toList());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return Collections.EMPTY_LIST;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static List<ServerInfo> getSupportedServerLists(Context context) {
        try {
            return (List) Optional.ofNullable(callContentProvider(context, "get_server_list", null, Bundle.EMPTY)).map(new C2943f(13)).map(new C2943f(14)).orElseGet(new C2848a(0));
        } catch (Exception e2) {
            e2.printStackTrace();
            return Collections.EMPTY_LIST;
        }
    }

    private static String getURI(Context context) {
        if (((Integer) Optional.ofNullable(context).map(new C2943f(3)).orElse(-1)).intValue() == 0) {
            return "content://com.samsung.android.intellivoiceservice.ai.speech2";
        }
        Log.m9289d(TAG, "System permission doesn't have granted.");
        return "content://com.samsung.android.intellivoiceservice.ai.speech";
    }

    public static boolean isBilingualAsrSupported(Context context) {
        return ((Boolean) Optional.ofNullable(callContentProvider(context, SpeechRecognitionConst.Method.CHECK_BILINGUAL_ASR_SUPPORT, null, Bundle.EMPTY)).map(new C2943f(2)).orElse(Boolean.FALSE)).booleanValue();
    }

    public static boolean isExtModeCallSupported(Context context) {
        return ((Boolean) Optional.ofNullable(callContentProvider(context, SpeechRecognitionConst.Method.CHECK_EXT_MODE_CALL_SUPPORT, null, Bundle.EMPTY)).map(new C2943f(18)).orElse(Boolean.FALSE)).booleanValue();
    }

    public static boolean isLidValidPair(Context context, Locale locale, Locale locale2) {
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add(locale.toLanguageTag());
        arrayList.add(locale2.toLanguageTag());
        Bundle bundle = new Bundle();
        bundle.putStringArrayList(SpeechRecognitionConst.Key.LOCALES_TO_CHECK_LID, arrayList);
        return ((Boolean) Optional.ofNullable(callContentProvider(context, SpeechRecognitionConst.Method.CHECK_LID_VALID_PAIR, null, bundle)).map(new C2943f(17)).orElse(Boolean.TRUE)).booleanValue();
    }

    public static boolean isLidValidPairSupported(Context context) {
        return ((Boolean) Optional.ofNullable(callContentProvider(context, SpeechRecognitionConst.Method.CHECK_LID_VALID_PAIR_SUPPORT, null, Bundle.EMPTY)).map(new C2943f(9)).orElse(Boolean.FALSE)).booleanValue();
    }

    public static boolean isSpeakerDiarizationSupportForLanguage(Context context, Locale locale) {
        try {
            if (!isSupportedSpeakerDiarization(context)) {
                return false;
            }
            Bundle bundle = new Bundle();
            bundle.putSerializable("locale", locale);
            return callContentProvider(context, SpeechRecognitionConst.Method.CHECK_SPEAKER_DIARIZATION_LANGUAGE_SUPPORT, null, bundle).getBoolean("is_available");
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    private static boolean isSupportedSpeakerDiarization(Context context) {
        return Feature.checkFeature(context, "FEATURE_SPEAKER_DIARISATION") == 0;
    }

    private static boolean isSupportedSpeechRecognition(Context context) {
        return Feature.checkFeature(context, "FEATURE_SPEECH_RECOGNITION") == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Bundle lambda$callContentProvider$27(Uri uri, String str, String str2, Bundle bundle, ContentResolver contentResolver) {
        return contentResolver.call(uri, str, str2, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ArrayList lambda$getAvailableLocalesForAudioToTranslation$14(Bundle bundle) {
        return bundle.getStringArrayList(SpeechRecognitionConst.Key.GET_AUDIO_TO_TRANSLATION_LOCALE_INFO_LIST);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$getConfigURI$20(Context context) {
        return Integer.valueOf(context.checkSelfPermission(LlmServiceConst.SYSTEM_PERMISSION_QUERY_CONFIG_CP));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getCurrentServerInfo$10(ServerType serverType, ServerInfo serverInfo) {
        return serverInfo.getName().equals(serverType.getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$getDictationTermsOfServiceUrl$13(Bundle bundle) {
        return bundle.getString("server_asr_tos_url");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ArrayList lambda$getSupportedBTCLocaleInfosFromCP$24(Bundle bundle) {
        bundle.setClassLoader(BTCLocaleInfo.class.getClassLoader());
        return bundle.getParcelableArrayList("btc_locale_info_list");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getSupportedBTCLocaleInfosFromCP$25(BTCLocaleInfo bTCLocaleInfo) {
        return bTCLocaleInfo.getDefaultSpeaker() != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$getSupportedBTCLocaleInfosFromCP$26(ArrayList arrayList) {
        return (List) arrayList.stream().filter(new C2939b(3)).filter(new C2939b(4)).distinct().sorted(Comparator.comparing(new C2943f(24))).collect(Collectors.toList());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$getSupportedLocaleInfos$7(Bundle bundle) {
        bundle.setClassLoader(LocaleInfo.class.getClassLoader());
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("locale_info_list");
        if (parcelableArrayList != null && parcelableArrayList.size() > 0) {
            return parcelableArrayList;
        }
        Log.m9294w(TAG, "Failed to get locale info from scs. so generate based on locales.");
        Collection stringArrayList = bundle.getStringArrayList("locale_list");
        if (stringArrayList == null) {
            stringArrayList = Collections.EMPTY_LIST;
        }
        return (List) stringArrayList.stream().map(new C2943f(8)).map(new C2943f(12)).filter(new C2939b(1)).collect(Collectors.toList());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$getSupportedLocaleInfos$8(List list) {
        return (List) list.stream().distinct().sorted(Comparator.comparing(new C2943f(4))).collect(Collectors.toList());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$getSupportedLocales$4(Context context) {
        return sFuncGetLocales.apply(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Bundle lambda$getSupportedLocalesFromCP$21(ConnectionType connectionType) {
        Bundle bundle = new Bundle();
        bundle.putInt("connection_type", connectionType.getTypeInt());
        bundle.putParcelable("server_type", Repository.settings.getServerType(ServerFeature.DICTATION_LANGUAGE_INFO));
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Bundle lambda$getSupportedLocalesFromCP$22(Context context, Bundle bundle) {
        return callContentProvider(context, "get_locale_list", null, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ArrayList lambda$getSupportedLocalesFromCP$23(Bundle bundle) {
        return bundle.getStringArrayList("locale_list");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getSupportedServerInfos$12(ServerFeature serverFeature, ServerInfo serverInfo) {
        return serverInfo.getFeature() == serverFeature;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ArrayList lambda$getSupportedServerLists$28(Bundle bundle) {
        bundle.setClassLoader(ServerInfo.class.getClassLoader());
        return bundle.getParcelableArrayList("result_server_list");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$getSupportedServerLists$29(ArrayList arrayList) {
        return (List) arrayList.stream().filter(new C2939b(2)).distinct().collect(Collectors.toList());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$getURI$19(Context context) {
        return Integer.valueOf(context.checkSelfPermission(SpeechRecognitionConst.SYSTEM_PERMISSION_QUERY_CP));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean lambda$isBilingualAsrSupported$15(Bundle bundle) {
        return Boolean.valueOf(bundle.getBoolean(SpeechRecognitionConst.Key.IS_BILINGUAL_ASR_SUPPORTED));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean lambda$isExtModeCallSupported$16(Bundle bundle) {
        return Boolean.valueOf(bundle.getBoolean(SpeechRecognitionConst.Key.IS_EXT_MODE_CALL_SUPPORTED));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean lambda$isLidValidPair$18(Bundle bundle) {
        return Boolean.valueOf(bundle.getBoolean(SpeechRecognitionConst.Key.IS_LID_VALID_PAIR, true));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean lambda$isLidValidPairSupported$17(Bundle bundle) {
        return Boolean.valueOf(bundle.getBoolean(SpeechRecognitionConst.Key.IS_LID_VALID_PAIR_SUPPORTED));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean lambda$static$0(List list) {
        return Boolean.valueOf(!list.isEmpty());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean lambda$static$1(List list) {
        return Boolean.valueOf(!list.isEmpty());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean lambda$static$2(List list) {
        return Boolean.valueOf(!list.isEmpty());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean lambda$static$3(String str) {
        return Boolean.valueOf(!str.isEmpty());
    }

    @Deprecated
    public static boolean setServerType(ServerFeature serverFeature, ServerType serverType) {
        return Repository.settings.setServerType(serverFeature, serverType);
    }

    @Deprecated
    public int getErrorCode() {
        return this.errorCode;
    }

    @Deprecated
    public Intent getStoreLinkAction() {
        return this.storeLinkIntent;
    }

    @Deprecated
    public String getTargetResourcePackageName() {
        return this.targetPackage;
    }

    @Deprecated
    public boolean isAvailable() {
        return this.isAvailable;
    }

    @Deprecated
    public String toString() {
        return "Availability{isAvailable=" + this.isAvailable + ", errorCode=" + this.errorCode + ", storeLinkIntent=" + this.storeLinkIntent + '}';
    }

    private static Bundle callContentProvider(Context context, String str, String str2, Bundle bundle) {
        return callContentProvider(context, str, str2, bundle, null);
    }

    private Environment(Bundle bundle) {
        this(bundle.getBoolean("is_available"), bundle.getInt("error_code", 0), bundle.getString("resource_package_name"));
    }
}
