package com.samsung.android.app.sdk.deepsky.barcode.parser.adapter;

import android.content.Context;
import android.content.res.Resources;
import android.telephony.TelephonyManager;
import com.samsung.android.app.sdk.deepsky.barcode.R$string;
import com.samsung.android.app.sdk.deepsky.barcode.action.ConnectSmartThingsAction;
import com.samsung.android.app.sdk.deepsky.barcode.action.abstraction.Action;
import com.samsung.android.lib.episode.EternalContract;
import com.samsung.android.sdk.bixby2.state.StateHandler;
import com.samsung.android.settings.external.DynamicActionBar.DynamicActionBarProvider;
import ee.AbstractC4251r;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ\u0015\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/barcode/parser/adapter/SmartThingsDeviceBarcodeAdapter;", "Lcom/samsung/android/app/sdk/deepsky/barcode/parser/adapter/BarcodeParsedResult;", "Landroid/content/Context;", "context", "Lee/r;", "parsedResult", "<init>", "(Landroid/content/Context;Lee/r;)V", "", "getAppName", "(Landroid/content/Context;)Ljava/lang/String;", "", "isSmartThingsInChina", "(Landroid/content/Context;)Z", DynamicActionBarProvider.METHOD_GET_DATA, "()Ljava/lang/String;", "getBody", "getBodyTts", "", "Lcom/samsung/android/app/sdk/deepsky/barcode/action/abstraction/Action;", "getActions", "()Ljava/util/List;", "getSnackBarTitle", "Lee/r;", StateHandler.KEY_APP_STATE, "Landroid/content/Context;", "deepsky-sdk-barcode-9.5.3_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class SmartThingsDeviceBarcodeAdapter implements BarcodeParsedResult {
    private final Context appContext;
    private final AbstractC4251r parsedResult;

    public SmartThingsDeviceBarcodeAdapter(Context context, AbstractC4251r parsedResult) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(parsedResult, "parsedResult");
        this.parsedResult = parsedResult;
        Context applicationContext = context.getApplicationContext();
        AbstractC6405j.m14277e(applicationContext, "getApplicationContext(...)");
        this.appContext = applicationContext;
    }

    private final String getAppName(Context context) {
        if (isSmartThingsInChina(context)) {
            String string = context.getString(R$string.barcode_samsung_connect);
            AbstractC6405j.m14277e(string, "getString(...)");
            return string;
        }
        String string2 = context.getString(R$string.barcode_smartthings);
        AbstractC6405j.m14277e(string2, "getString(...)");
        return string2;
    }

    private final boolean isSmartThingsInChina(Context context) {
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService(EternalContract.DEVICE_TYPE_PHONE);
        String country = "";
        if (telephonyManager != null) {
            String simCountryIso = telephonyManager.getSimCountryIso();
            if (simCountryIso == null || "".equals(simCountryIso)) {
                String networkCountryIso = telephonyManager.getNetworkCountryIso();
                country = (networkCountryIso == null || "".equals(networkCountryIso)) ? Resources.getSystem().getConfiguration().getLocales().get(0).getCountry() : networkCountryIso;
            } else {
                country = simCountryIso;
            }
        }
        AbstractC6405j.m14275c(country);
        Locale locale = Locale.getDefault();
        AbstractC6405j.m14277e(locale, "getDefault(...)");
        String upperCase = country.toUpperCase(locale);
        AbstractC6405j.m14277e(upperCase, "toUpperCase(...)");
        return "CN".equals(upperCase);
    }

    @Override // com.samsung.android.app.sdk.deepsky.barcode.parser.adapter.BarcodeParsedResult
    public List<Action> getActions() {
        return AbstractC7333p.m15771a(new ConnectSmartThingsAction(this.appContext, this.parsedResult));
    }

    @Override // com.samsung.android.app.sdk.deepsky.barcode.parser.adapter.BarcodeParsedResult
    public String getBody() {
        Context context = this.appContext;
        String string = context.getString(R$string.barcode_title_smarthings_device, getAppName(context));
        AbstractC6405j.m14277e(string, "getString(...)");
        return string;
    }

    @Override // com.samsung.android.app.sdk.deepsky.barcode.parser.adapter.BarcodeParsedResult
    public String getBodyTts() {
        return getBody();
    }

    @Override // com.samsung.android.app.sdk.deepsky.barcode.parser.adapter.BarcodeParsedResult
    public String getSnackBarTitle() {
        Context context = this.appContext;
        String string = context.getString(R$string.barcode_snackbar_smarthings_link, getAppName(context));
        AbstractC6405j.m14277e(string, "getString(...)");
        return string;
    }

    @Override // com.samsung.android.app.sdk.deepsky.barcode.parser.adapter.BarcodeParsedResult
    public String getTitle() {
        Context context = this.appContext;
        String string = context.getString(R$string.barcode_title_smarthings_link, getAppName(context));
        AbstractC6405j.m14277e(string, "getString(...)");
        return string;
    }
}
