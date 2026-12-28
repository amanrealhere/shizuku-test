package com.samsung.android.app.sdk.deepsky.barcode.action;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.samsung.android.app.sdk.deepsky.barcode.R$string;
import com.samsung.android.app.sdk.deepsky.barcode.action.abstraction.Action;
import com.samsung.android.app.sdk.deepsky.barcode.action.common.ActionUtil;
import com.samsung.android.app.sdk.deepsky.barcode.logger.LibLogger;
import com.samsung.android.ocr.AbstractC2834b;
import ee.AbstractC4251r;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p148fe.C4734a;
import p148fe.EnumC4736c;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012¨\u0006\u0014"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/barcode/action/ConnectSmartThingsAction;", "Lcom/samsung/android/app/sdk/deepsky/barcode/action/abstraction/Action;", "Landroid/content/Context;", "context", "Lee/r;", "parsedResult", "<init>", "(Landroid/content/Context;Lee/r;)V", "", "getTitleId", "()I", "", "getActionId", "()Ljava/lang/String;", "Landroid/content/Intent;", "getIntent", "()Landroid/content/Intent;", "Landroid/content/Context;", "Lee/r;", "Companion", "deepsky-sdk-barcode-9.5.3_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class ConnectSmartThingsAction extends Action {
    private final Context context;
    private final AbstractC4251r parsedResult;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConnectSmartThingsAction(Context context, AbstractC4251r parsedResult) {
        super(context);
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(parsedResult, "parsedResult");
        this.context = context;
        this.parsedResult = parsedResult;
    }

    @Override // com.samsung.android.app.sdk.deepsky.barcode.action.abstraction.Action
    public String getActionId() {
        return "ConnectSmartThings";
    }

    @Override // com.samsung.android.app.sdk.deepsky.barcode.action.abstraction.Action
    public Intent getIntent() {
        AbstractC4251r abstractC4251r = this.parsedResult;
        AbstractC6405j.m14276d(abstractC4251r, "null cannot be cast to non-null type com.google.zxing.client.result.iot.IoTParsedResult");
        C4734a c4734a = (C4734a) abstractC4251r;
        String str = c4734a.f23078b;
        EnumC4736c enumC4736c = c4734a.f23079c;
        if (enumC4736c == EnumC4736c.SMART_TAG_QR) {
            ActionUtil actionUtil = ActionUtil.INSTANCE;
            AbstractC6405j.m14275c(str);
            return actionUtil.getLaunchBrowserIntent(str);
        }
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(AbstractC2834b.m8492i("scapp_qronboarding://", str)));
        intent.addFlags(268435456);
        ActionUtil actionUtil2 = ActionUtil.INSTANCE;
        if (actionUtil2.isLauncherActivityAvailable(this.context, intent)) {
            return intent;
        }
        LibLogger.m5208w("ConnectSmartThingsAction", "getConnectSmartThingsIntent : Activity cannot found");
        if (enumC4736c != EnumC4736c.ON_BOARDING_STANDARD_QR) {
            return actionUtil2.getLaunchBrowserIntent("https://qr.samsungiots.com");
        }
        AbstractC6405j.m14275c(str);
        return actionUtil2.getLaunchBrowserIntent(str);
    }

    @Override // com.samsung.android.app.sdk.deepsky.barcode.action.abstraction.Action
    public int getTitleId() {
        return R$string.barcode_dialog_action_add_now;
    }
}
