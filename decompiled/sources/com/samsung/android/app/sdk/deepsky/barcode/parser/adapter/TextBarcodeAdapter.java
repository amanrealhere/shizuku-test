package com.samsung.android.app.sdk.deepsky.barcode.parser.adapter;

import android.content.Context;
import com.samsung.android.app.sdk.deepsky.barcode.R$string;
import com.samsung.android.app.sdk.deepsky.barcode.action.CopyTextAction;
import com.samsung.android.app.sdk.deepsky.barcode.action.ShareTextAction;
import com.samsung.android.app.sdk.deepsky.barcode.action.abstraction.Action;
import com.samsung.android.app.sdk.deepsky.barcode.action.common.ActionUtil;
import com.samsung.android.app.sdk.deepsky.barcode.action.text.ViewTextAction;
import com.samsung.android.app.sdk.deepsky.barcode.action.text.WebSearchAction;
import com.samsung.android.app.sdk.deepsky.barcode.logger.LibLogger;
import com.samsung.android.sdk.bixby2.state.StateHandler;
import com.samsung.android.settings.external.DynamicActionBar.DynamicActionBarProvider;
import ee.AbstractC4251r;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\f\u001a\u00020\u000b*\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\nH\u0002¢\u0006\u0004\b\f\u0010\rJ#\u0010\u000e\u001a\u00020\u000b*\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\nH\u0002¢\u0006\u0004\b\u000e\u0010\rJ#\u0010\u000f\u001a\u00020\u000b*\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\nH\u0002¢\u0006\u0004\b\u000f\u0010\rJ#\u0010\u0010\u001a\u00020\u000b*\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\nH\u0002¢\u0006\u0004\b\u0010\u0010\rJ\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0013J\u0015\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0019\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/barcode/parser/adapter/TextBarcodeAdapter;", "Lcom/samsung/android/app/sdk/deepsky/barcode/parser/adapter/BarcodeParsedResult;", "Landroid/content/Context;", "context", "Lee/r;", "parsedResult", "<init>", "(Landroid/content/Context;Lee/r;)V", "Ljava/util/ArrayList;", "Lcom/samsung/android/app/sdk/deepsky/barcode/action/abstraction/Action;", "Lkotlin/collections/ArrayList;", "", "addViewTextActionIfPossible", "(Ljava/util/ArrayList;)V", "addWebSearchActionIfPossible", "addCopyTextAction", "addShareTextAction", "", DynamicActionBarProvider.METHOD_GET_DATA, "()Ljava/lang/String;", "getBody", "getBodyTts", "", "getActions", "()Ljava/util/List;", "getSnackBarTitle", "Lee/r;", StateHandler.KEY_APP_STATE, "Landroid/content/Context;", "Companion", "deepsky-sdk-barcode-9.5.3_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class TextBarcodeAdapter implements BarcodeParsedResult {
    private final Context appContext;
    private final AbstractC4251r parsedResult;

    public TextBarcodeAdapter(Context context, AbstractC4251r parsedResult) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(parsedResult, "parsedResult");
        this.parsedResult = parsedResult;
        Context applicationContext = context.getApplicationContext();
        AbstractC6405j.m14277e(applicationContext, "getApplicationContext(...)");
        this.appContext = applicationContext;
    }

    private final void addCopyTextAction(ArrayList<Action> arrayList) {
        Context context = this.appContext;
        String strMo11723a = this.parsedResult.mo11723a();
        AbstractC6405j.m14277e(strMo11723a, "getDisplayResult(...)");
        arrayList.add(new CopyTextAction(context, strMo11723a));
    }

    private final void addShareTextAction(ArrayList<Action> arrayList) {
        Context context = this.appContext;
        String strMo11723a = this.parsedResult.mo11723a();
        AbstractC6405j.m14277e(strMo11723a, "getDisplayResult(...)");
        arrayList.add(new ShareTextAction(context, strMo11723a));
    }

    private final void addViewTextActionIfPossible(ArrayList<Action> arrayList) {
        ViewTextAction viewTextAction = new ViewTextAction(this.appContext, this.parsedResult, null, 4, null);
        boolean zIsActionAddible = viewTextAction.isActionAddible();
        if (!zIsActionAddible) {
            LibLogger.m5208w("TextBarcodeAdapter", "ViewTextAction is not supported: Apps not installed");
        }
        if (!zIsActionAddible) {
            viewTextAction = null;
        }
        if (viewTextAction != null) {
            arrayList.add(viewTextAction);
        }
    }

    private final void addWebSearchActionIfPossible(ArrayList<Action> arrayList) {
        WebSearchAction webSearchAction = new WebSearchAction(this.appContext, this.parsedResult, null, 4, null);
        if (!ActionUtil.INSTANCE.isLauncherActivityAvailable(this.appContext, webSearchAction.getIntent())) {
            webSearchAction = null;
        }
        if (webSearchAction != null) {
            arrayList.add(webSearchAction);
        }
    }

    @Override // com.samsung.android.app.sdk.deepsky.barcode.parser.adapter.BarcodeParsedResult
    public List<Action> getActions() {
        ArrayList<Action> arrayList = new ArrayList<>();
        addViewTextActionIfPossible(arrayList);
        addWebSearchActionIfPossible(arrayList);
        addCopyTextAction(arrayList);
        addShareTextAction(arrayList);
        return arrayList;
    }

    @Override // com.samsung.android.app.sdk.deepsky.barcode.parser.adapter.BarcodeParsedResult
    public String getBody() {
        String strMo11723a = this.parsedResult.mo11723a();
        return strMo11723a == null ? "" : strMo11723a;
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
        return String.format(locale, string, Arrays.copyOf(new Object[]{getTitle(), getBody()}, 2));
    }

    @Override // com.samsung.android.app.sdk.deepsky.barcode.parser.adapter.BarcodeParsedResult
    public String getTitle() {
        String string = this.appContext.getString(R$string.barcode_title_note);
        AbstractC6405j.m14277e(string, "getString(...)");
        return string;
    }
}
