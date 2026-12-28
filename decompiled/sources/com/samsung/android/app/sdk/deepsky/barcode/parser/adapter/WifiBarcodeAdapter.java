package com.samsung.android.app.sdk.deepsky.barcode.parser.adapter;

import android.content.Context;
import com.samsung.android.app.sdk.deepsky.barcode.R$string;
import com.samsung.android.app.sdk.deepsky.barcode.action.WifiAction;
import com.samsung.android.app.sdk.deepsky.barcode.action.abstraction.Action;
import com.samsung.android.sdk.bixby2.state.StateHandler;
import com.samsung.android.settings.external.DynamicActionBar.DynamicActionBarProvider;
import ee.C4237e0;
import ee.EnumC4239f0;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\nJ\u0015\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/barcode/parser/adapter/WifiBarcodeAdapter;", "Lcom/samsung/android/app/sdk/deepsky/barcode/parser/adapter/BarcodeParsedResult;", "Landroid/content/Context;", "context", "Lee/e0;", "wifiParsedResult", "<init>", "(Landroid/content/Context;Lee/e0;)V", "", DynamicActionBarProvider.METHOD_GET_DATA, "()Ljava/lang/String;", "getBody", "getBodyTts", "", "Lcom/samsung/android/app/sdk/deepsky/barcode/action/abstraction/Action;", "getActions", "()Ljava/util/List;", "getSnackBarTitle", "Lee/e0;", StateHandler.KEY_APP_STATE, "Landroid/content/Context;", "deepsky-sdk-barcode-9.5.3_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class WifiBarcodeAdapter implements BarcodeParsedResult {
    private final Context appContext;
    private final C4237e0 wifiParsedResult;

    public WifiBarcodeAdapter(Context context, C4237e0 wifiParsedResult) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(wifiParsedResult, "wifiParsedResult");
        this.wifiParsedResult = wifiParsedResult;
        Context applicationContext = context.getApplicationContext();
        AbstractC6405j.m14277e(applicationContext, "getApplicationContext(...)");
        this.appContext = applicationContext;
    }

    @Override // com.samsung.android.app.sdk.deepsky.barcode.parser.adapter.BarcodeParsedResult
    public List<Action> getActions() {
        return AbstractC7333p.m15771a(new WifiAction(this.appContext, this.wifiParsedResult, null, 4, null));
    }

    @Override // com.samsung.android.app.sdk.deepsky.barcode.parser.adapter.BarcodeParsedResult
    public String getBody() {
        C4237e0 c4237e0 = this.wifiParsedResult;
        if (c4237e0.f21423f == EnumC4239f0.WIFI) {
            String str = c4237e0.f21419b;
            AbstractC6405j.m14277e(str, "getSsid(...)");
            return str;
        }
        String str2 = c4237e0.f21424g;
        AbstractC6405j.m14277e(str2, "getRawText(...)");
        return str2;
    }

    @Override // com.samsung.android.app.sdk.deepsky.barcode.parser.adapter.BarcodeParsedResult
    public String getBodyTts() {
        return getBody();
    }

    @Override // com.samsung.android.app.sdk.deepsky.barcode.parser.adapter.BarcodeParsedResult
    public String getSnackBarTitle() {
        Locale locale = Locale.getDefault();
        String string = this.appContext.getString(R$string.barcode_snackbar_format);
        AbstractC6405j.m14277e(string, "getString(...)");
        return String.format(locale, string, Arrays.copyOf(new Object[]{this.appContext.getString(R$string.barcode_snackbar_title_wifi), getBody()}, 2));
    }

    @Override // com.samsung.android.app.sdk.deepsky.barcode.parser.adapter.BarcodeParsedResult
    public String getTitle() {
        String string = this.appContext.getString(R$string.barcode_title_wifi_network);
        AbstractC6405j.m14277e(string, "getString(...)");
        return string;
    }
}
