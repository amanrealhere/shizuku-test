package com.samsung.android.app.sdk.deepsky.barcode.parser.adapter;

import android.content.Context;
import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import ee.AbstractC4251r;
import ee.C4234d;
import ee.C4237e0;
import ee.C4240g;
import ee.C4241h;
import ee.C4255v;
import ee.C4256w;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p148fe.C4734a;
import p545x9.AbstractC11664aa;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017¨\u0006\u0018"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/barcode/parser/adapter/ParsedResultType;", "", "<init>", "(Ljava/lang/String;I)V", "Landroid/content/Context;", "context", "Lee/r;", "parsedResult", "Lcom/samsung/android/app/sdk/deepsky/barcode/parser/adapter/BarcodeParsedResult;", "getBarcodeResult", "(Landroid/content/Context;Lee/r;)Lcom/samsung/android/app/sdk/deepsky/barcode/parser/adapter/BarcodeParsedResult;", "ADDRESSBOOK", "CALENDAR", TextConst.ENTITY_TYPE_EMAIL_ADDRESS, "URI", "TEL", "SMS", "WIFI", "TEXT", "PAYMENT", "IOT", "GEO", "PRODUCT", "ISBN", "deepsky-sdk-barcode-9.5.3_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public enum ParsedResultType {
    ADDRESSBOOK { // from class: com.samsung.android.app.sdk.deepsky.barcode.parser.adapter.ParsedResultType.ADDRESSBOOK
        @Override // com.samsung.android.app.sdk.deepsky.barcode.parser.adapter.ParsedResultType
        public BarcodeParsedResult getBarcodeResult(Context context, AbstractC4251r parsedResult) {
            AbstractC6405j.m14278f(context, "context");
            AbstractC6405j.m14278f(parsedResult, "parsedResult");
            return new AddressBookAdapter(context, (C4234d) parsedResult);
        }
    },
    CALENDAR { // from class: com.samsung.android.app.sdk.deepsky.barcode.parser.adapter.ParsedResultType.CALENDAR
        @Override // com.samsung.android.app.sdk.deepsky.barcode.parser.adapter.ParsedResultType
        public BarcodeParsedResult getBarcodeResult(Context context, AbstractC4251r parsedResult) {
            AbstractC6405j.m14278f(context, "context");
            AbstractC6405j.m14278f(parsedResult, "parsedResult");
            return new CalendarBarcodeAdapter(context, (C4240g) parsedResult);
        }
    },
    EMAIL_ADDRESS { // from class: com.samsung.android.app.sdk.deepsky.barcode.parser.adapter.ParsedResultType.EMAIL_ADDRESS
        @Override // com.samsung.android.app.sdk.deepsky.barcode.parser.adapter.ParsedResultType
        public BarcodeParsedResult getBarcodeResult(Context context, AbstractC4251r parsedResult) {
            AbstractC6405j.m14278f(context, "context");
            AbstractC6405j.m14278f(parsedResult, "parsedResult");
            return new EmailBarcodeAdapter(context, (C4241h) parsedResult);
        }
    },
    URI { // from class: com.samsung.android.app.sdk.deepsky.barcode.parser.adapter.ParsedResultType.URI
        @Override // com.samsung.android.app.sdk.deepsky.barcode.parser.adapter.ParsedResultType
        public BarcodeParsedResult getBarcodeResult(Context context, AbstractC4251r parsedResult) {
            AbstractC6405j.m14278f(context, "context");
            AbstractC6405j.m14278f(parsedResult, "parsedResult");
            return UriBarcodeAdapterFactory.INSTANCE.getInstance(context).create(parsedResult);
        }
    },
    TEL { // from class: com.samsung.android.app.sdk.deepsky.barcode.parser.adapter.ParsedResultType.TEL
        @Override // com.samsung.android.app.sdk.deepsky.barcode.parser.adapter.ParsedResultType
        public BarcodeParsedResult getBarcodeResult(Context context, AbstractC4251r parsedResult) {
            AbstractC6405j.m14278f(context, "context");
            AbstractC6405j.m14278f(parsedResult, "parsedResult");
            return new PhoneNumberBarcodeAdapter(context, (C4256w) parsedResult);
        }
    },
    SMS { // from class: com.samsung.android.app.sdk.deepsky.barcode.parser.adapter.ParsedResultType.SMS
        @Override // com.samsung.android.app.sdk.deepsky.barcode.parser.adapter.ParsedResultType
        public BarcodeParsedResult getBarcodeResult(Context context, AbstractC4251r parsedResult) {
            AbstractC6405j.m14278f(context, "context");
            AbstractC6405j.m14278f(parsedResult, "parsedResult");
            return new SmsBarcodeAdapter(context, (C4255v) parsedResult);
        }
    },
    WIFI { // from class: com.samsung.android.app.sdk.deepsky.barcode.parser.adapter.ParsedResultType.WIFI
        @Override // com.samsung.android.app.sdk.deepsky.barcode.parser.adapter.ParsedResultType
        public BarcodeParsedResult getBarcodeResult(Context context, AbstractC4251r parsedResult) {
            AbstractC6405j.m14278f(context, "context");
            AbstractC6405j.m14278f(parsedResult, "parsedResult");
            return new WifiBarcodeAdapter(context, (C4237e0) parsedResult);
        }
    },
    TEXT { // from class: com.samsung.android.app.sdk.deepsky.barcode.parser.adapter.ParsedResultType.TEXT
        @Override // com.samsung.android.app.sdk.deepsky.barcode.parser.adapter.ParsedResultType
        public BarcodeParsedResult getBarcodeResult(Context context, AbstractC4251r parsedResult) {
            AbstractC6405j.m14278f(context, "context");
            AbstractC6405j.m14278f(parsedResult, "parsedResult");
            return new TextBarcodeAdapter(context, parsedResult);
        }
    },
    PAYMENT { // from class: com.samsung.android.app.sdk.deepsky.barcode.parser.adapter.ParsedResultType.PAYMENT
        @Override // com.samsung.android.app.sdk.deepsky.barcode.parser.adapter.ParsedResultType
        public BarcodeParsedResult getBarcodeResult(Context context, AbstractC4251r parsedResult) {
            AbstractC6405j.m14278f(context, "context");
            AbstractC6405j.m14278f(parsedResult, "parsedResult");
            return PaymentBarcodeAdapterFactory.INSTANCE.getInstance(context).create(parsedResult);
        }
    },
    IOT { // from class: com.samsung.android.app.sdk.deepsky.barcode.parser.adapter.ParsedResultType.IOT
        @Override // com.samsung.android.app.sdk.deepsky.barcode.parser.adapter.ParsedResultType
        public BarcodeParsedResult getBarcodeResult(Context context, AbstractC4251r parsedResult) {
            AbstractC6405j.m14278f(context, "context");
            AbstractC6405j.m14278f(parsedResult, "parsedResult");
            return IotBarcodeAdapterFactory.INSTANCE.getInstance(context).create((C4734a) parsedResult);
        }
    },
    GEO { // from class: com.samsung.android.app.sdk.deepsky.barcode.parser.adapter.ParsedResultType.GEO
        @Override // com.samsung.android.app.sdk.deepsky.barcode.parser.adapter.ParsedResultType
        public BarcodeParsedResult getBarcodeResult(Context context, AbstractC4251r parsedResult) {
            AbstractC6405j.m14278f(context, "context");
            AbstractC6405j.m14278f(parsedResult, "parsedResult");
            return new MapBarcodeAdapter(context, parsedResult);
        }
    },
    PRODUCT { // from class: com.samsung.android.app.sdk.deepsky.barcode.parser.adapter.ParsedResultType.PRODUCT
        @Override // com.samsung.android.app.sdk.deepsky.barcode.parser.adapter.ParsedResultType
        public BarcodeParsedResult getBarcodeResult(Context context, AbstractC4251r parsedResult) {
            AbstractC6405j.m14278f(context, "context");
            AbstractC6405j.m14278f(parsedResult, "parsedResult");
            return new ProductBarcodeAdapter(context, parsedResult);
        }
    },
    ISBN { // from class: com.samsung.android.app.sdk.deepsky.barcode.parser.adapter.ParsedResultType.ISBN
        @Override // com.samsung.android.app.sdk.deepsky.barcode.parser.adapter.ParsedResultType
        public BarcodeParsedResult getBarcodeResult(Context context, AbstractC4251r parsedResult) {
            AbstractC6405j.m14278f(context, "context");
            AbstractC6405j.m14278f(parsedResult, "parsedResult");
            return new IsbnBarcodeAdapter(context, parsedResult);
        }
    };

    private static final /* synthetic */ EnumEntries $ENTRIES = AbstractC11664aa.m20951a(values());

    /* synthetic */ ParsedResultType(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract BarcodeParsedResult getBarcodeResult(Context context, AbstractC4251r parsedResult);
}
