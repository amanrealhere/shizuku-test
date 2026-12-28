package com.samsung.android.app.sdk.deepsky.barcode.action.pay;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.samsung.android.app.sdk.deepsky.barcode.R$string;
import com.samsung.android.app.sdk.deepsky.barcode.action.abstraction.Action;
import com.samsung.android.app.sdk.deepsky.barcode.action.common.ActionUtil;
import com.samsung.android.app.sdk.deepsky.barcode.action.p055di.Injector;
import ge.C5131a;
import ge.EnumC5134d;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014¨\u0006\u0016"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/barcode/action/pay/SendToSamsungPayIndiaAction;", "Lcom/samsung/android/app/sdk/deepsky/barcode/action/abstraction/Action;", "Landroid/content/Context;", "context", "Lge/a;", "payParsedResult", "Lcom/samsung/android/app/sdk/deepsky/barcode/action/di/Injector;", "injector", "<init>", "(Landroid/content/Context;Lge/a;Lcom/samsung/android/app/sdk/deepsky/barcode/action/di/Injector;)V", "", "getTitleId", "()I", "", "getActionId", "()Ljava/lang/String;", "Landroid/content/Intent;", "getIntent", "()Landroid/content/Intent;", "Lge/a;", "Lcom/samsung/android/app/sdk/deepsky/barcode/action/di/Injector;", "Companion", "deepsky-sdk-barcode-9.5.3_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class SendToSamsungPayIndiaAction extends Action {
    private final Injector injector;
    private final C5131a payParsedResult;

    public /* synthetic */ SendToSamsungPayIndiaAction(Context context, C5131a c5131a, Injector injector, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, c5131a, (i11 & 4) != 0 ? new Injector() { // from class: com.samsung.android.app.sdk.deepsky.barcode.action.pay.SendToSamsungPayIndiaAction.1
            @Override // com.samsung.android.app.sdk.deepsky.barcode.action.p055di.Injector
            public Intent getIntent() {
                return new Intent();
            }
        } : injector);
    }

    @Override // com.samsung.android.app.sdk.deepsky.barcode.action.abstraction.Action
    public String getActionId() {
        return "SendToSamsungPayIndia";
    }

    @Override // com.samsung.android.app.sdk.deepsky.barcode.action.abstraction.Action
    public Intent getIntent() {
        C5131a c5131a;
        EnumC5134d enumC5134d;
        Intent intent = this.injector.getIntent();
        intent.setAction("android.intent.action.VIEW");
        intent.setData(Uri.parse("samsungpay://cameraqrscan?action=qr_scan&qrData=" + this.payParsedResult.f24061b));
        intent.addFlags(268435456);
        ActionUtil actionUtil = ActionUtil.INSTANCE;
        if (!actionUtil.isLauncherActivityAvailable(getAppContext(), intent) && ((enumC5134d = (c5131a = this.payParsedResult).f24062c) == EnumC5134d.UPI || enumC5134d == EnumC5134d.UPI_PAYTM)) {
            intent.setData(Uri.parse(c5131a.f24061b));
            if (actionUtil.isPackageInstalled(getAppContext(), "com.samsung.android.spay")) {
                intent.setPackage("com.samsung.android.spay");
                return intent;
            }
            if (actionUtil.isPackageInstalled(getAppContext(), "com.samsung.android.spaymini")) {
                intent.setPackage("com.samsung.android.spaymini");
            }
        }
        return intent;
    }

    @Override // com.samsung.android.app.sdk.deepsky.barcode.action.abstraction.Action
    public int getTitleId() {
        return R$string.barcode_dialog_action_open_samsung_pay;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SendToSamsungPayIndiaAction(Context context, C5131a payParsedResult, Injector injector) {
        super(context);
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(payParsedResult, "payParsedResult");
        AbstractC6405j.m14278f(injector, "injector");
        this.payParsedResult = payParsedResult;
        this.injector = injector;
    }
}
