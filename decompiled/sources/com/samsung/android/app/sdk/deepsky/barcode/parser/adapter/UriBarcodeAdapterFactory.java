package com.samsung.android.app.sdk.deepsky.barcode.parser.adapter;

import android.content.Context;
import com.samsung.android.p064ia.support.C2740a;
import com.samsung.android.sdk.bixby2.state.StateHandler;
import ee.AbstractC4251r;
import java.util.ArrayList;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import mu.AbstractC7333p;
import p187h7.C5351t;
import p566xx.AbstractC12172v;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\nJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\nJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\nJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\nJ\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\nJ\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\nJ\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\nJ\u0015\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/barcode/parser/adapter/UriBarcodeAdapterFactory;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "displayResult", "", "isEsimUri", "(Ljava/lang/String;)Z", "isFacebookUri", "isInstagramUri", "isPlayStoreUri", "isGalaxyStoreUri", "isQuickShareUri", "isSamsungAccountUri", "isSamsungCmcUri", "isSamsungHealthUri", "isSamsungPassUri", "Lee/r;", "parsedResult", "Lcom/samsung/android/app/sdk/deepsky/barcode/parser/adapter/BarcodeParsedResult;", "create", "(Lee/r;)Lcom/samsung/android/app/sdk/deepsky/barcode/parser/adapter/BarcodeParsedResult;", StateHandler.KEY_APP_STATE, "Landroid/content/Context;", "Companion", "deepsky-sdk-barcode-9.5.3_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class UriBarcodeAdapterFactory {
    private static volatile UriBarcodeAdapterFactory instance;
    private final Context appContext;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final ArrayList<String> PLAY_STORE_URL_PREFIXES = AbstractC7333p.m15771a("https://play.google.com/store/apps/details?id=", "http://play.google.com/store/apps/details?id=", "https://play.google.com/store/search?q=", "http://play.google.com/store/search?q=", "market://details?id=", "market://search?q=");
    private static final ArrayList<String> GALAXY_STORE_URL_PREFIXES = AbstractC7333p.m15771a("samsungapps://", "https://apps.samsung.com/appquery/", "http://apps.samsung.com/appquery/");
    private static final ArrayList<String> QUICK_SHARE_URLS = AbstractC7333p.m15771a("https://linksharing.samsungcloud.com");
    private static final ArrayList<String> SAMSUNG_ACCOUNT_URLS = AbstractC7333p.m15771a("https://signin.samsung.com/key/", "https://signins.samsungospdev.com/key/", "https://signine.samsungosp.com/key/");

    @Metadata(m14255d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0015R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001e\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u00050\tj\b\u0012\u0004\u0012\u00020\u0005`\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\u00050\tj\b\u0012\u0004\u0012\u00020\u0005`\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001e\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u00050\tj\b\u0012\u0004\u0012\u00020\u0005`\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u00050\tj\b\u0012\u0004\u0012\u00020\u0005`\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/barcode/parser/adapter/UriBarcodeAdapterFactory$Companion;", "", "<init>", "()V", "ESIM_QR_CODE_PREFIX", "", "FACEBOOK_QR_PATTERN", "INSTAGRAM_QR_PATTERN", "PLAY_STORE_URL_PREFIXES", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "GALAXY_STORE_URL_PREFIXES", "SAMSUNG_CMC_PREFIX", "SAMSUNG_HEALTH_PREFIX", "SAMSUNG_PASS_DEEP_LINK_PREFIX", "QUICK_SHARE_URLS", "SAMSUNG_ACCOUNT_URLS", "instance", "Lcom/samsung/android/app/sdk/deepsky/barcode/parser/adapter/UriBarcodeAdapterFactory;", "getInstance", "context", "Landroid/content/Context;", "deepsky-sdk-barcode-9.5.3_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final UriBarcodeAdapterFactory getInstance(Context context) {
            UriBarcodeAdapterFactory uriBarcodeAdapterFactory;
            AbstractC6405j.m14278f(context, "context");
            UriBarcodeAdapterFactory uriBarcodeAdapterFactory2 = UriBarcodeAdapterFactory.instance;
            if (uriBarcodeAdapterFactory2 != null) {
                return uriBarcodeAdapterFactory2;
            }
            synchronized (this) {
                uriBarcodeAdapterFactory = UriBarcodeAdapterFactory.instance;
                if (uriBarcodeAdapterFactory == null) {
                    Context applicationContext = context.getApplicationContext();
                    AbstractC6405j.m14277e(applicationContext, "getApplicationContext(...)");
                    uriBarcodeAdapterFactory = new UriBarcodeAdapterFactory(applicationContext, null);
                    UriBarcodeAdapterFactory.instance = uriBarcodeAdapterFactory;
                }
            }
            return uriBarcodeAdapterFactory;
        }

        private Companion() {
        }
    }

    public /* synthetic */ UriBarcodeAdapterFactory(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    private final boolean isEsimUri(String displayResult) {
        return AbstractC12172v.m21694o(displayResult, "LPA:", false);
    }

    private final boolean isFacebookUri(String displayResult) {
        Pattern patternCompile = Pattern.compile("((http(s)?)://)?(www[.])?(facebook.com)/.*");
        AbstractC6405j.m14277e(patternCompile, "compile(...)");
        AbstractC6405j.m14278f(displayResult, "input");
        return patternCompile.matcher(displayResult).matches();
    }

    private final boolean isGalaxyStoreUri(String displayResult) {
        return GALAXY_STORE_URL_PREFIXES.stream().anyMatch(new C2740a(16, new C5351t(displayResult, 10)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isGalaxyStoreUri$lambda$2(String str, String str2) {
        AbstractC6405j.m14275c(str2);
        return AbstractC12172v.m21694o(str, str2, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isGalaxyStoreUri$lambda$3(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    private final boolean isInstagramUri(String displayResult) {
        Pattern patternCompile = Pattern.compile("((http(s)?)://)?(www[.])?(facebook.com)/.*");
        AbstractC6405j.m14277e(patternCompile, "compile(...)");
        AbstractC6405j.m14278f(displayResult, "input");
        return patternCompile.matcher(displayResult).matches();
    }

    private final boolean isPlayStoreUri(String displayResult) {
        return PLAY_STORE_URL_PREFIXES.stream().anyMatch(new C2740a(17, new C5351t(displayResult, 11)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isPlayStoreUri$lambda$0(String str, String str2) {
        AbstractC6405j.m14275c(str2);
        return AbstractC12172v.m21694o(str, str2, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isPlayStoreUri$lambda$1(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    private final boolean isQuickShareUri(String displayResult) {
        return QUICK_SHARE_URLS.stream().anyMatch(new C2740a(14, new C5351t(displayResult, 8)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isQuickShareUri$lambda$4(String str, String str2) {
        AbstractC6405j.m14275c(str2);
        return AbstractC12172v.m21694o(str, str2, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isQuickShareUri$lambda$5(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    private final boolean isSamsungAccountUri(String displayResult) {
        return SAMSUNG_ACCOUNT_URLS.stream().anyMatch(new C2740a(15, new C5351t(displayResult, 9)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isSamsungAccountUri$lambda$6(String str, String str2) {
        AbstractC6405j.m14275c(str2);
        return AbstractC12172v.m21694o(str, str2, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isSamsungAccountUri$lambda$7(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    private final boolean isSamsungCmcUri(String displayResult) {
        return AbstractC12172v.m21694o(displayResult, "cmc://setting?", false);
    }

    private final boolean isSamsungHealthUri(String displayResult) {
        return AbstractC12172v.m21694o(displayResult, "https://shealth.samsung.com/deepLink?sc_id=", false);
    }

    private final boolean isSamsungPassUri(String displayResult) {
        return AbstractC12172v.m21694o(displayResult, "samsungpass://launch?action=main&verify=", false);
    }

    public final BarcodeParsedResult create(AbstractC4251r parsedResult) {
        AbstractC6405j.m14278f(parsedResult, "parsedResult");
        String strMo11723a = parsedResult.mo11723a();
        AbstractC6405j.m14277e(strMo11723a, "getDisplayResult(...)");
        if (isEsimUri(strMo11723a)) {
            return new EsimBarcodeAdapter(this.appContext, parsedResult);
        }
        String strMo11723a2 = parsedResult.mo11723a();
        AbstractC6405j.m14277e(strMo11723a2, "getDisplayResult(...)");
        if (isFacebookUri(strMo11723a2)) {
            return new FacebookBarcodeAdapter(this.appContext, parsedResult);
        }
        String strMo11723a3 = parsedResult.mo11723a();
        AbstractC6405j.m14277e(strMo11723a3, "getDisplayResult(...)");
        if (isInstagramUri(strMo11723a3)) {
            return new InstagramBarcodeAdapter(this.appContext, parsedResult);
        }
        String strMo11723a4 = parsedResult.mo11723a();
        AbstractC6405j.m14277e(strMo11723a4, "getDisplayResult(...)");
        if (isPlayStoreUri(strMo11723a4)) {
            return new PlayStoreBarcodeAdapter(this.appContext, parsedResult);
        }
        String strMo11723a5 = parsedResult.mo11723a();
        AbstractC6405j.m14277e(strMo11723a5, "getDisplayResult(...)");
        if (isGalaxyStoreUri(strMo11723a5)) {
            return new GalaxyStoreBarcodeAdapter(this.appContext, parsedResult);
        }
        String strMo11723a6 = parsedResult.mo11723a();
        AbstractC6405j.m14277e(strMo11723a6, "getDisplayResult(...)");
        if (isQuickShareUri(strMo11723a6)) {
            return new QuickShareBarcodeAdapter(this.appContext, parsedResult);
        }
        String strMo11723a7 = parsedResult.mo11723a();
        AbstractC6405j.m14277e(strMo11723a7, "getDisplayResult(...)");
        if (isSamsungAccountUri(strMo11723a7)) {
            return new SamsungAccountBarcodeAdapter(this.appContext, parsedResult);
        }
        String strMo11723a8 = parsedResult.mo11723a();
        AbstractC6405j.m14277e(strMo11723a8, "getDisplayResult(...)");
        if (isSamsungCmcUri(strMo11723a8)) {
            return new SamsungCmcBarcodeAdapter(this.appContext, parsedResult);
        }
        String strMo11723a9 = parsedResult.mo11723a();
        AbstractC6405j.m14277e(strMo11723a9, "getDisplayResult(...)");
        if (isSamsungHealthUri(strMo11723a9)) {
            return new SamsungHealthBarcodeAdapter(this.appContext, parsedResult);
        }
        String strMo11723a10 = parsedResult.mo11723a();
        AbstractC6405j.m14277e(strMo11723a10, "getDisplayResult(...)");
        return isSamsungPassUri(strMo11723a10) ? new SamsungPassBarcodeAdapter(this.appContext, parsedResult) : new UrlBarcodeAdapter(this.appContext, parsedResult);
    }

    private UriBarcodeAdapterFactory(Context context) {
        Context applicationContext = context.getApplicationContext();
        AbstractC6405j.m14277e(applicationContext, "getApplicationContext(...)");
        this.appContext = applicationContext;
    }
}
