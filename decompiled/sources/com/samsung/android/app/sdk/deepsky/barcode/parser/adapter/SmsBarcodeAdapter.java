package com.samsung.android.app.sdk.deepsky.barcode.parser.adapter;

import android.content.Context;
import com.samsung.android.app.sdk.deepsky.barcode.R$string;
import com.samsung.android.app.sdk.deepsky.barcode.action.SmsAction;
import com.samsung.android.app.sdk.deepsky.barcode.action.abstraction.Action;
import com.samsung.android.app.sdk.deepsky.barcode.parser.common.ParserUtil;
import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import com.samsung.android.sdk.bixby2.state.StateHandler;
import com.samsung.android.settings.external.DynamicActionBar.DynamicActionBarProvider;
import ee.C4255v;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\rJ\u0015\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/barcode/parser/adapter/SmsBarcodeAdapter;", "Lcom/samsung/android/app/sdk/deepsky/barcode/parser/adapter/BarcodeParsedResult;", "Landroid/content/Context;", "context", "Lee/v;", "smsParsedResult", "<init>", "(Landroid/content/Context;Lee/v;)V", "", TextConst.KEY_PARAM_NUMBER, "getFormattedText", "(Ljava/lang/String;)Ljava/lang/String;", "getNumber", "()Ljava/lang/String;", DynamicActionBarProvider.METHOD_GET_DATA, "getBody", "getBodyTts", "", "Lcom/samsung/android/app/sdk/deepsky/barcode/action/abstraction/Action;", "getActions", "()Ljava/util/List;", "getSnackBarTitle", "Lee/v;", StateHandler.KEY_APP_STATE, "Landroid/content/Context;", "deepsky-sdk-barcode-9.5.3_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class SmsBarcodeAdapter implements BarcodeParsedResult {
    private final Context appContext;
    private final C4255v smsParsedResult;

    public SmsBarcodeAdapter(Context context, C4255v smsParsedResult) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(smsParsedResult, "smsParsedResult");
        this.smsParsedResult = smsParsedResult;
        Context applicationContext = context.getApplicationContext();
        AbstractC6405j.m14277e(applicationContext, "getApplicationContext(...)");
        this.appContext = applicationContext;
    }

    private final String getFormattedText(String number) {
        String str = this.smsParsedResult.f21489e;
        return str != null ? String.format("%s, %s", Arrays.copyOf(new Object[]{number, str}, 2)) : number;
    }

    private final String getNumber() {
        String str = this.smsParsedResult.f21486b[0];
        if (str == null) {
            return "";
        }
        if (str.length() <= 0) {
            str = null;
        }
        return str == null ? "" : str;
    }

    @Override // com.samsung.android.app.sdk.deepsky.barcode.parser.adapter.BarcodeParsedResult
    public List<Action> getActions() {
        return AbstractC7333p.m15771a(new SmsAction(this.appContext, this.smsParsedResult, null, 4, null));
    }

    @Override // com.samsung.android.app.sdk.deepsky.barcode.parser.adapter.BarcodeParsedResult
    public String getBody() {
        return getFormattedText(getNumber());
    }

    @Override // com.samsung.android.app.sdk.deepsky.barcode.parser.adapter.BarcodeParsedResult
    public String getBodyTts() {
        return getFormattedText(ParserUtil.INSTANCE.getTtsOneDigitNumber(getNumber()));
    }

    @Override // com.samsung.android.app.sdk.deepsky.barcode.parser.adapter.BarcodeParsedResult
    public String getSnackBarTitle() {
        Locale locale = Locale.getDefault();
        String string = this.appContext.getString(R$string.barcode_snackbar_format);
        AbstractC6405j.m14277e(string, "getString(...)");
        return String.format(locale, string, Arrays.copyOf(new Object[]{this.appContext.getString(R$string.barcode_snackbar_title_message), getBody()}, 2));
    }

    @Override // com.samsung.android.app.sdk.deepsky.barcode.parser.adapter.BarcodeParsedResult
    public String getTitle() {
        String string = this.appContext.getString(R$string.barcode_title_message_recipient);
        AbstractC6405j.m14277e(string, "getString(...)");
        return string;
    }
}
