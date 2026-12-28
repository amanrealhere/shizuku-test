package com.samsung.android.app.sdk.deepsky.barcode.parser.adapter;

import android.content.Context;
import com.samsung.android.app.sdk.deepsky.barcode.R$string;
import com.samsung.android.app.sdk.deepsky.barcode.action.CopyTextAction;
import com.samsung.android.app.sdk.deepsky.barcode.action.ShareTextAction;
import com.samsung.android.app.sdk.deepsky.barcode.action.abstraction.Action;
import com.samsung.android.app.sdk.deepsky.barcode.action.common.ActionUtil;
import com.samsung.android.app.sdk.deepsky.barcode.action.uri.LinkOpenAction;
import com.samsung.android.app.sdk.deepsky.barcode.parser.common.ParserUtil;
import com.samsung.android.sdk.bixby2.state.StateHandler;
import com.samsung.android.settings.external.DynamicActionBar.DynamicActionBarProvider;
import ee.AbstractC4251r;
import ee.C4257x;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\f\u001a\u00020\u000b*\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\nH\u0002¢\u0006\u0004\b\f\u0010\rJ#\u0010\u000e\u001a\u00020\u000b*\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\nH\u0002¢\u0006\u0004\b\u000e\u0010\rJ#\u0010\u000f\u001a\u00020\u000b*\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\nH\u0002¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0012J\u0015\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0018\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/barcode/parser/adapter/UrlBarcodeAdapter;", "Lcom/samsung/android/app/sdk/deepsky/barcode/parser/adapter/BarcodeParsedResult;", "Landroid/content/Context;", "context", "Lee/r;", "parsedResult", "<init>", "(Landroid/content/Context;Lee/r;)V", "Ljava/util/ArrayList;", "Lcom/samsung/android/app/sdk/deepsky/barcode/action/abstraction/Action;", "Lkotlin/collections/ArrayList;", "", "addUriOpenActionIfPossible", "(Ljava/util/ArrayList;)V", "addUriCopyAction", "addUriShareAction", "", DynamicActionBarProvider.METHOD_GET_DATA, "()Ljava/lang/String;", "getBody", "getBodyTts", "", "getActions", "()Ljava/util/List;", "getSnackBarTitle", "Lee/r;", StateHandler.KEY_APP_STATE, "Landroid/content/Context;", "deepsky-sdk-barcode-9.5.3_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class UrlBarcodeAdapter implements BarcodeParsedResult {
    private final Context appContext;
    private final AbstractC4251r parsedResult;

    public UrlBarcodeAdapter(Context context, AbstractC4251r parsedResult) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(parsedResult, "parsedResult");
        this.parsedResult = parsedResult;
        Context applicationContext = context.getApplicationContext();
        AbstractC6405j.m14277e(applicationContext, "getApplicationContext(...)");
        this.appContext = applicationContext;
    }

    private final void addUriCopyAction(ArrayList<Action> arrayList) {
        Context context = this.appContext;
        String strMo11723a = this.parsedResult.mo11723a();
        AbstractC6405j.m14277e(strMo11723a, "getDisplayResult(...)");
        arrayList.add(new CopyTextAction(context, strMo11723a));
    }

    private final void addUriOpenActionIfPossible(ArrayList<Action> arrayList) {
        LinkOpenAction linkOpenAction = new LinkOpenAction(this.appContext, this.parsedResult);
        if (!ActionUtil.INSTANCE.isLauncherActivityAvailable(this.appContext, linkOpenAction.getIntent())) {
            linkOpenAction = null;
        }
        if (linkOpenAction != null) {
            arrayList.add(linkOpenAction);
        }
    }

    private final void addUriShareAction(ArrayList<Action> arrayList) {
        Context context = this.appContext;
        String strMo11723a = this.parsedResult.mo11723a();
        AbstractC6405j.m14277e(strMo11723a, "getDisplayResult(...)");
        arrayList.add(new ShareTextAction(context, strMo11723a));
    }

    @Override // com.samsung.android.app.sdk.deepsky.barcode.parser.adapter.BarcodeParsedResult
    public List<Action> getActions() {
        ArrayList<Action> arrayList = new ArrayList<>();
        addUriOpenActionIfPossible(arrayList);
        addUriCopyAction(arrayList);
        addUriShareAction(arrayList);
        return arrayList;
    }

    @Override // com.samsung.android.app.sdk.deepsky.barcode.parser.adapter.BarcodeParsedResult
    public String getBody() {
        String strMo11723a;
        String str;
        AbstractC4251r abstractC4251r = this.parsedResult;
        if (abstractC4251r instanceof C4257x) {
            strMo11723a = ((C4257x) abstractC4251r).f21492b;
            str = "getURI(...)";
        } else {
            strMo11723a = abstractC4251r.mo11723a();
            str = "getDisplayResult(...)";
        }
        AbstractC6405j.m14277e(strMo11723a, str);
        return strMo11723a;
    }

    @Override // com.samsung.android.app.sdk.deepsky.barcode.parser.adapter.BarcodeParsedResult
    public String getBodyTts() {
        return getBody();
    }

    @Override // com.samsung.android.app.sdk.deepsky.barcode.parser.adapter.BarcodeParsedResult
    public String getSnackBarTitle() {
        return ParserUtil.INSTANCE.getUrlHostString(getBody());
    }

    @Override // com.samsung.android.app.sdk.deepsky.barcode.parser.adapter.BarcodeParsedResult
    public String getTitle() {
        String string = this.appContext.getString(R$string.barcode_dialog_title_url);
        AbstractC6405j.m14277e(string, "getString(...)");
        return string;
    }
}
