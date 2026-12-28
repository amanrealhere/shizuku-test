package com.samsung.android.app.sdk.deepsky.barcode.action.text;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.samsung.android.app.sdk.deepsky.barcode.R$string;
import com.samsung.android.app.sdk.deepsky.barcode.action.abstraction.Action;
import com.samsung.android.app.sdk.deepsky.barcode.action.common.ActionUtil;
import com.samsung.android.app.sdk.deepsky.barcode.action.p055di.Injector;
import ee.AbstractC4251r;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0014\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016¨\u0006\u0018"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/barcode/action/text/WebSearchAction;", "Lcom/samsung/android/app/sdk/deepsky/barcode/action/abstraction/Action;", "Landroid/content/Context;", "context", "Lee/r;", "parsedResult", "Lcom/samsung/android/app/sdk/deepsky/barcode/action/di/Injector;", "injector", "<init>", "(Landroid/content/Context;Lee/r;Lcom/samsung/android/app/sdk/deepsky/barcode/action/di/Injector;)V", "Landroid/content/Intent;", "getSearchWebIntentBySamsungInternet", "()Landroid/content/Intent;", "getSearchWebIntentByGoogle", "", "getTitleId", "()I", "", "getActionId", "()Ljava/lang/String;", "getIntent", "Lee/r;", "Lcom/samsung/android/app/sdk/deepsky/barcode/action/di/Injector;", "Companion", "deepsky-sdk-barcode-9.5.3_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class WebSearchAction extends Action {
    private final Injector injector;
    private final AbstractC4251r parsedResult;

    public /* synthetic */ WebSearchAction(Context context, AbstractC4251r abstractC4251r, Injector injector, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, abstractC4251r, (i11 & 4) != 0 ? new Injector() { // from class: com.samsung.android.app.sdk.deepsky.barcode.action.text.WebSearchAction.1
            @Override // com.samsung.android.app.sdk.deepsky.barcode.action.p055di.Injector
            public Intent getIntent() {
                return new Intent();
            }
        } : injector);
    }

    private final Intent getSearchWebIntentByGoogle() {
        Intent intent = this.injector.getIntent();
        intent.setAction("android.intent.action.WEB_SEARCH");
        intent.putExtra("query", this.parsedResult.mo11723a());
        intent.addFlags(268435456);
        return intent;
    }

    private final Intent getSearchWebIntentBySamsungInternet() {
        Intent intent = this.injector.getIntent();
        intent.setAction("android.intent.action.VIEW");
        intent.setData(Uri.parse("samsunginternet://search?keyword=" + this.parsedResult.mo11723a()));
        intent.addFlags(268435456);
        return intent;
    }

    @Override // com.samsung.android.app.sdk.deepsky.barcode.action.abstraction.Action
    public String getActionId() {
        return "WebSearch";
    }

    @Override // com.samsung.android.app.sdk.deepsky.barcode.action.abstraction.Action
    public Intent getIntent() {
        Intent searchWebIntentBySamsungInternet = getSearchWebIntentBySamsungInternet();
        if (!ActionUtil.INSTANCE.isLauncherActivityAvailable(getAppContext(), searchWebIntentBySamsungInternet)) {
            searchWebIntentBySamsungInternet = null;
        }
        return searchWebIntentBySamsungInternet == null ? getSearchWebIntentByGoogle() : searchWebIntentBySamsungInternet;
    }

    @Override // com.samsung.android.app.sdk.deepsky.barcode.action.abstraction.Action
    public int getTitleId() {
        return R$string.barcode_dialog_action_search_web;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebSearchAction(Context context, AbstractC4251r parsedResult, Injector injector) {
        super(context);
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(parsedResult, "parsedResult");
        AbstractC6405j.m14278f(injector, "injector");
        this.parsedResult = parsedResult;
        this.injector = injector;
    }
}
