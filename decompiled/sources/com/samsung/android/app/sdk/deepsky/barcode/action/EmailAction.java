package com.samsung.android.app.sdk.deepsky.barcode.action;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.samsung.android.app.sdk.deepsky.barcode.R$string;
import com.samsung.android.app.sdk.deepsky.barcode.action.abstraction.Action;
import com.samsung.android.app.sdk.deepsky.barcode.action.p055di.Injector;
import ee.C4241h;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014¨\u0006\u0016"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/barcode/action/EmailAction;", "Lcom/samsung/android/app/sdk/deepsky/barcode/action/abstraction/Action;", "Landroid/content/Context;", "context", "Lee/h;", "emailAddressParsedResult", "Lcom/samsung/android/app/sdk/deepsky/barcode/action/di/Injector;", "injector", "<init>", "(Landroid/content/Context;Lee/h;Lcom/samsung/android/app/sdk/deepsky/barcode/action/di/Injector;)V", "", "getTitleId", "()I", "", "getActionId", "()Ljava/lang/String;", "Landroid/content/Intent;", "getIntent", "()Landroid/content/Intent;", "Lee/h;", "Lcom/samsung/android/app/sdk/deepsky/barcode/action/di/Injector;", "Companion", "deepsky-sdk-barcode-9.5.3_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class EmailAction extends Action {
    private final C4241h emailAddressParsedResult;
    private final Injector injector;

    public /* synthetic */ EmailAction(Context context, C4241h c4241h, Injector injector, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, c4241h, (i11 & 4) != 0 ? new Injector() { // from class: com.samsung.android.app.sdk.deepsky.barcode.action.EmailAction.1
            @Override // com.samsung.android.app.sdk.deepsky.barcode.action.p055di.Injector
            public Intent getIntent() {
                return new Intent();
            }
        } : injector);
    }

    @Override // com.samsung.android.app.sdk.deepsky.barcode.action.abstraction.Action
    public String getActionId() {
        return "Email";
    }

    @Override // com.samsung.android.app.sdk.deepsky.barcode.action.abstraction.Action
    public Intent getIntent() {
        Intent intent = this.injector.getIntent();
        intent.setAction("android.intent.action.SENDTO");
        intent.setData(Uri.parse("mailto:"));
        intent.addFlags(268435456);
        String[] strArr = this.emailAddressParsedResult.f21438b;
        if (strArr != null) {
            if (strArr.length == 0) {
                strArr = null;
            }
            if (strArr != null) {
                intent.putExtra("android.intent.extra.EMAIL", strArr);
            }
        }
        String[] strArr2 = this.emailAddressParsedResult.f21439c;
        if (strArr2 != null) {
            if (strArr2.length == 0) {
                strArr2 = null;
            }
            if (strArr2 != null) {
                intent.putExtra("android.intent.extra.CC", strArr2);
            }
        }
        String[] strArr3 = this.emailAddressParsedResult.f21440d;
        if (strArr3 != null) {
            String[] strArr4 = strArr3.length == 0 ? null : strArr3;
            if (strArr4 != null) {
                intent.putExtra("android.intent.extra.BCC", strArr4);
            }
        }
        intent.putExtra("android.intent.extra.SUBJECT", this.emailAddressParsedResult.f21441e);
        intent.putExtra("android.intent.extra.TEXT", this.emailAddressParsedResult.f21442f);
        return intent;
    }

    @Override // com.samsung.android.app.sdk.deepsky.barcode.action.abstraction.Action
    public int getTitleId() {
        return R$string.barcode_dialog_action_send_email;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmailAction(Context context, C4241h emailAddressParsedResult, Injector injector) {
        super(context);
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(emailAddressParsedResult, "emailAddressParsedResult");
        AbstractC6405j.m14278f(injector, "injector");
        this.emailAddressParsedResult = emailAddressParsedResult;
        this.injector = injector;
    }
}
