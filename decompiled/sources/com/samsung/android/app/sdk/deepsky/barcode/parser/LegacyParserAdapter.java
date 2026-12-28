package com.samsung.android.app.sdk.deepsky.barcode.parser;

import android.content.Context;
import com.samsung.android.app.sdk.deepsky.barcode.parser.adapter.BarcodeParsedResult;
import com.samsung.android.app.sdk.deepsky.barcode.parser.adapter.ParsedResultType;
import com.samsung.android.app.sdk.deepsky.barcode.parser.common.BarcodeFormat;
import com.samsung.android.sdk.bixby2.state.StateHandler;
import ee.AbstractC4251r;
import ee.AbstractC4254u;
import ee.C4249p;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.C0080h;
import p566xx.AbstractC12165o;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0012\u001a\n \u0011*\u0004\u0018\u00010\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/barcode/parser/LegacyParserAdapter;", "Lcom/samsung/android/app/sdk/deepsky/barcode/parser/BarcodeParser;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "rawData", "Lee/r;", "getParsedResultFromZxingParser", "(Ljava/lang/String;)Lee/r;", "parsedResult", "Lcom/samsung/android/app/sdk/deepsky/barcode/parser/adapter/BarcodeParsedResult;", "getBarcodeResult", "(Lee/r;)Lcom/samsung/android/app/sdk/deepsky/barcode/parser/adapter/BarcodeParsedResult;", "getParsedBarcodeResult", "(Ljava/lang/String;)Lcom/samsung/android/app/sdk/deepsky/barcode/parser/adapter/BarcodeParsedResult;", "kotlin.jvm.PlatformType", StateHandler.KEY_APP_STATE, "Landroid/content/Context;", "deepsky-sdk-barcode-9.5.3_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class LegacyParserAdapter implements BarcodeParser {
    private final Context appContext;

    public LegacyParserAdapter(Context context) {
        AbstractC6405j.m14278f(context, "context");
        this.appContext = context.getApplicationContext();
    }

    private final BarcodeParsedResult getBarcodeResult(AbstractC4251r parsedResult) {
        ParsedResultType parsedResultTypeValueOf = ParsedResultType.valueOf(parsedResult.f21477a.name());
        Context appContext = this.appContext;
        AbstractC6405j.m14277e(appContext, "appContext");
        return parsedResultTypeValueOf.getBarcodeResult(appContext, parsedResult);
    }

    private final AbstractC4251r getParsedResultFromZxingParser(String rawData) {
        String strSubstring = rawData.substring(AbstractC12165o.m21646A(rawData, ":", 0, false, 6) + 1);
        AbstractC6405j.m14277e(strSubstring, "substring(...)");
        C0080h c0080h = new C0080h(strSubstring, BarcodeFormat.valueOf((String) AbstractC12165o.m21661P(rawData, new String[]{":"}, 6).get(0)).getZxingBarcodeFormat());
        for (AbstractC4254u abstractC4254u : AbstractC4254u.f21481a) {
            AbstractC4251r abstractC4251rMo11717e = abstractC4254u.mo11717e(c0080h);
            if (abstractC4251rMo11717e != null) {
                return abstractC4251rMo11717e;
            }
        }
        return new C4249p((String) c0080h.f202b, 3);
    }

    @Override // com.samsung.android.app.sdk.deepsky.barcode.parser.BarcodeParser
    public BarcodeParsedResult getParsedBarcodeResult(String rawData) {
        AbstractC6405j.m14278f(rawData, "rawData");
        return getBarcodeResult(getParsedResultFromZxingParser(rawData));
    }
}
