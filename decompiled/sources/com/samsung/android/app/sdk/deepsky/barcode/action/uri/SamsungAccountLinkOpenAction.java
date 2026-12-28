package com.samsung.android.app.sdk.deepsky.barcode.action.uri;

import android.content.Context;
import android.content.Intent;
import com.samsung.android.app.sdk.deepsky.barcode.R$string;
import com.samsung.android.app.sdk.deepsky.barcode.action.abstraction.Action;
import com.samsung.android.app.sdk.deepsky.barcode.action.common.ActionUtil;
import ee.AbstractC4251r;
import ee.C4257x;
import ee.EnumC4252s;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0012"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/barcode/action/uri/SamsungAccountLinkOpenAction;", "Lcom/samsung/android/app/sdk/deepsky/barcode/action/abstraction/Action;", "Landroid/content/Context;", "context", "Lee/r;", "parsedResult", "<init>", "(Landroid/content/Context;Lee/r;)V", "", "getTitleId", "()I", "", "getActionId", "()Ljava/lang/String;", "Landroid/content/Intent;", "getIntent", "()Landroid/content/Intent;", "Lee/r;", "deepsky-sdk-barcode-9.5.3_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class SamsungAccountLinkOpenAction extends Action {
    private final AbstractC4251r parsedResult;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SamsungAccountLinkOpenAction(Context context, AbstractC4251r parsedResult) {
        super(context);
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(parsedResult, "parsedResult");
        this.parsedResult = parsedResult;
    }

    @Override // com.samsung.android.app.sdk.deepsky.barcode.action.abstraction.Action
    public String getActionId() {
        return "SamsungAccountLinkOpen";
    }

    @Override // com.samsung.android.app.sdk.deepsky.barcode.action.abstraction.Action
    public Intent getIntent() {
        String strMo11723a;
        AbstractC4251r abstractC4251r = this.parsedResult;
        if (abstractC4251r.f21477a == EnumC4252s.URI) {
            AbstractC6405j.m14276d(abstractC4251r, "null cannot be cast to non-null type com.google.zxing.client.result.URIParsedResult");
            strMo11723a = ((C4257x) abstractC4251r).f21492b;
            AbstractC6405j.m14275c(strMo11723a);
        } else {
            strMo11723a = abstractC4251r.mo11723a();
            AbstractC6405j.m14275c(strMo11723a);
        }
        return ActionUtil.INSTANCE.getLaunchBrowserIntent(strMo11723a);
    }

    @Override // com.samsung.android.app.sdk.deepsky.barcode.action.abstraction.Action
    public int getTitleId() {
        return R$string.barcode_dialog_action_sign_it_in_now;
    }
}
