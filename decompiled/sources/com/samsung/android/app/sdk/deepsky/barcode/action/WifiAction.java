package com.samsung.android.app.sdk.deepsky.barcode.action;

import android.content.Context;
import android.content.Intent;
import com.samsung.android.app.sdk.deepsky.barcode.R$string;
import com.samsung.android.app.sdk.deepsky.barcode.action.abstraction.Action;
import com.samsung.android.app.sdk.deepsky.barcode.action.p055di.Injector;
import ee.C4237e0;
import ee.EnumC4239f0;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\f\u001a\u00020\u000b*\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001a¨\u0006\u001c"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/barcode/action/WifiAction;", "Lcom/samsung/android/app/sdk/deepsky/barcode/action/abstraction/Action;", "Landroid/content/Context;", "context", "Lee/e0;", "wifiParsedResult", "Lcom/samsung/android/app/sdk/deepsky/barcode/action/di/Injector;", "injector", "<init>", "(Landroid/content/Context;Lee/e0;Lcom/samsung/android/app/sdk/deepsky/barcode/action/di/Injector;)V", "Landroid/content/Intent;", "", "putExtras", "(Landroid/content/Intent;)V", "", "networkEncryption", "", "getWifiAuthType", "(Ljava/lang/String;)I", "getTitleId", "()I", "getActionId", "()Ljava/lang/String;", "getIntent", "()Landroid/content/Intent;", "Lee/e0;", "Lcom/samsung/android/app/sdk/deepsky/barcode/action/di/Injector;", "Companion", "deepsky-sdk-barcode-9.5.3_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class WifiAction extends Action {
    private final Injector injector;
    private final C4237e0 wifiParsedResult;

    public /* synthetic */ WifiAction(Context context, C4237e0 c4237e0, Injector injector, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, c4237e0, (i11 & 4) != 0 ? new Injector() { // from class: com.samsung.android.app.sdk.deepsky.barcode.action.WifiAction.1
            @Override // com.samsung.android.app.sdk.deepsky.barcode.action.p055di.Injector
            public Intent getIntent() {
                return new Intent();
            }
        } : injector);
    }

    private final int getWifiAuthType(String networkEncryption) {
        switch (networkEncryption.hashCode()) {
            case 68404:
                return !networkEncryption.equals("EAP") ? 0 : 3;
            case 81847:
                return !networkEncryption.equals("SAE") ? 0 : 4;
            case 85826:
                return !networkEncryption.equals("WEP") ? 0 : 1;
            case 86152:
                return !networkEncryption.equals("WPA") ? 0 : 2;
            case 2670762:
                return !networkEncryption.equals("WPA2") ? 0 : 2;
            case 1219499692:
                return !networkEncryption.equals("WAPI_PSK") ? 0 : 5;
            default:
                return 0;
        }
    }

    private final void putExtras(Intent intent) {
        C4237e0 c4237e0 = this.wifiParsedResult;
        if (c4237e0.f21423f == EnumC4239f0.DPP) {
            intent.putExtra("DPP", c4237e0.f21424g);
            return;
        }
        intent.putExtra("SSID", c4237e0.f21419b);
        intent.putExtra("PASSWORD", this.wifiParsedResult.f21421d);
        intent.putExtra("HIDDEN", this.wifiParsedResult.f21422e);
        String upperCase = this.wifiParsedResult.f21420c;
        if (upperCase == null) {
            Locale locale = Locale.getDefault();
            AbstractC6405j.m14277e(locale, "getDefault(...)");
            upperCase = "".toUpperCase(locale);
            AbstractC6405j.m14277e(upperCase, "toUpperCase(...)");
        }
        intent.putExtra("AUTH_TYPE", getWifiAuthType(upperCase));
    }

    @Override // com.samsung.android.app.sdk.deepsky.barcode.action.abstraction.Action
    public String getActionId() {
        return "Wifi";
    }

    @Override // com.samsung.android.app.sdk.deepsky.barcode.action.abstraction.Action
    public Intent getIntent() {
        Intent intent = this.injector.getIntent();
        intent.setAction("android.settings.WIFI_SETTINGS");
        intent.addCategory("android.intent.category.DEFAULT");
        intent.addFlags(268468224);
        putExtras(intent);
        return intent;
    }

    @Override // com.samsung.android.app.sdk.deepsky.barcode.action.abstraction.Action
    public int getTitleId() {
        return R$string.barcode_dialog_action_connect_to_network;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WifiAction(Context context, C4237e0 wifiParsedResult, Injector injector) {
        super(context);
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(wifiParsedResult, "wifiParsedResult");
        AbstractC6405j.m14278f(injector, "injector");
        this.wifiParsedResult = wifiParsedResult;
        this.injector = injector;
    }
}
