package com.samsung.android.app.sdk.deepsky.barcode.parser.adapter;

import android.content.Context;
import com.samsung.android.app.sdk.deepsky.barcode.action.common.ActionUtil;
import com.samsung.android.sdk.bixby2.state.StateHandler;
import ee.AbstractC4251r;
import ee.AbstractC4254u;
import ee.C4257x;
import ge.C5131a;
import ge.EnumC5133c;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\nJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/barcode/parser/adapter/PaymentBarcodeAdapterFactory;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lee/r;", "parsedResult", "", "isSamsungPayIndiaType", "(Lee/r;)Z", "isSamsungPayIndonesiaType", "isPixType", "isUriType", "Lcom/samsung/android/app/sdk/deepsky/barcode/parser/adapter/BarcodeParsedResult;", "create", "(Lee/r;)Lcom/samsung/android/app/sdk/deepsky/barcode/parser/adapter/BarcodeParsedResult;", StateHandler.KEY_APP_STATE, "Landroid/content/Context;", "Companion", "deepsky-sdk-barcode-9.5.3_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class PaymentBarcodeAdapterFactory {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static volatile PaymentBarcodeAdapterFactory instance;
    private final Context appContext;

    @Metadata(m14255d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/barcode/parser/adapter/PaymentBarcodeAdapterFactory$Companion;", "", "<init>", "()V", "instance", "Lcom/samsung/android/app/sdk/deepsky/barcode/parser/adapter/PaymentBarcodeAdapterFactory;", "getInstance", "context", "Landroid/content/Context;", "deepsky-sdk-barcode-9.5.3_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final PaymentBarcodeAdapterFactory getInstance(Context context) {
            PaymentBarcodeAdapterFactory paymentBarcodeAdapterFactory;
            AbstractC6405j.m14278f(context, "context");
            PaymentBarcodeAdapterFactory paymentBarcodeAdapterFactory2 = PaymentBarcodeAdapterFactory.instance;
            if (paymentBarcodeAdapterFactory2 != null) {
                return paymentBarcodeAdapterFactory2;
            }
            synchronized (this) {
                paymentBarcodeAdapterFactory = PaymentBarcodeAdapterFactory.instance;
                if (paymentBarcodeAdapterFactory == null) {
                    Context applicationContext = context.getApplicationContext();
                    AbstractC6405j.m14277e(applicationContext, "getApplicationContext(...)");
                    paymentBarcodeAdapterFactory = new PaymentBarcodeAdapterFactory(applicationContext, null);
                    PaymentBarcodeAdapterFactory.instance = paymentBarcodeAdapterFactory;
                }
            }
            return paymentBarcodeAdapterFactory;
        }

        private Companion() {
        }
    }

    public /* synthetic */ PaymentBarcodeAdapterFactory(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    private final boolean isPixType(AbstractC4251r parsedResult) {
        AbstractC6405j.m14276d(parsedResult, "null cannot be cast to non-null type com.google.zxing.client.result.pay.PayParsedResult");
        return ((C5131a) parsedResult).m12602d() == EnumC5133c.PIX;
    }

    private final boolean isSamsungPayIndiaType(AbstractC4251r parsedResult) {
        AbstractC6405j.m14276d(parsedResult, "null cannot be cast to non-null type com.google.zxing.client.result.pay.PayParsedResult");
        return ((C5131a) parsedResult).m12602d() == EnumC5133c.SAMSUNG_PAY_INDIA;
    }

    private final boolean isSamsungPayIndonesiaType(AbstractC4251r parsedResult) {
        AbstractC6405j.m14276d(parsedResult, "null cannot be cast to non-null type com.google.zxing.client.result.pay.PayParsedResult");
        return ((C5131a) parsedResult).m12602d() == EnumC5133c.SAMSUNG_PAY_INDONESIA;
    }

    private final boolean isUriType(AbstractC4251r parsedResult) {
        AbstractC6405j.m14276d(parsedResult, "null cannot be cast to non-null type com.google.zxing.client.result.pay.PayParsedResult");
        C5131a c5131a = (C5131a) parsedResult;
        for (AbstractC4254u abstractC4254u : C5131a.f24060e) {
            if (abstractC4254u.mo11717e(c5131a.f24063d) != null) {
                return true;
            }
        }
        return false;
    }

    public final BarcodeParsedResult create(AbstractC4251r parsedResult) {
        AbstractC6405j.m14278f(parsedResult, "parsedResult");
        if (isSamsungPayIndiaType(parsedResult) && ActionUtil.INSTANCE.isSamsungPayIndiaSupported(this.appContext)) {
            return new SamsungPayBarcodeAdapter(this.appContext, (C5131a) parsedResult);
        }
        if (isSamsungPayIndonesiaType(parsedResult) && ActionUtil.INSTANCE.isSamsungPayIndonesiaSupported(this.appContext)) {
            return new SamsungPayBarcodeAdapter(this.appContext, (C5131a) parsedResult);
        }
        if (isPixType(parsedResult)) {
            return new PixBarcodeAdapter(this.appContext, parsedResult);
        }
        return isUriType(parsedResult) ? new UrlBarcodeAdapter(this.appContext, (C4257x) parsedResult) : new TextBarcodeAdapter(this.appContext, parsedResult);
    }

    private PaymentBarcodeAdapterFactory(Context context) {
        Context applicationContext = context.getApplicationContext();
        AbstractC6405j.m14277e(applicationContext, "getApplicationContext(...)");
        this.appContext = applicationContext;
    }
}
