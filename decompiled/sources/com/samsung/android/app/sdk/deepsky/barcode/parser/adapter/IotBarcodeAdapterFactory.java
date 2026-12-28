package com.samsung.android.app.sdk.deepsky.barcode.parser.adapter;

import android.content.Context;
import com.samsung.android.sdk.bixby2.state.StateHandler;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p148fe.C4734a;
import p148fe.EnumC4736c;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/barcode/parser/adapter/IotBarcodeAdapterFactory;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lfe/a;", "iotParsedResult", "Lcom/samsung/android/app/sdk/deepsky/barcode/parser/adapter/BarcodeParsedResult;", "create", "(Lfe/a;)Lcom/samsung/android/app/sdk/deepsky/barcode/parser/adapter/BarcodeParsedResult;", StateHandler.KEY_APP_STATE, "Landroid/content/Context;", "Companion", "deepsky-sdk-barcode-9.5.3_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class IotBarcodeAdapterFactory {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static volatile IotBarcodeAdapterFactory instance;
    private final Context appContext;

    @Metadata(m14255d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/barcode/parser/adapter/IotBarcodeAdapterFactory$Companion;", "", "<init>", "()V", "instance", "Lcom/samsung/android/app/sdk/deepsky/barcode/parser/adapter/IotBarcodeAdapterFactory;", "getInstance", "context", "Landroid/content/Context;", "deepsky-sdk-barcode-9.5.3_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final IotBarcodeAdapterFactory getInstance(Context context) {
            IotBarcodeAdapterFactory iotBarcodeAdapterFactory;
            AbstractC6405j.m14278f(context, "context");
            IotBarcodeAdapterFactory iotBarcodeAdapterFactory2 = IotBarcodeAdapterFactory.instance;
            if (iotBarcodeAdapterFactory2 != null) {
                return iotBarcodeAdapterFactory2;
            }
            synchronized (this) {
                iotBarcodeAdapterFactory = IotBarcodeAdapterFactory.instance;
                if (iotBarcodeAdapterFactory == null) {
                    Context applicationContext = context.getApplicationContext();
                    AbstractC6405j.m14277e(applicationContext, "getApplicationContext(...)");
                    iotBarcodeAdapterFactory = new IotBarcodeAdapterFactory(applicationContext, null);
                    IotBarcodeAdapterFactory.instance = iotBarcodeAdapterFactory;
                }
            }
            return iotBarcodeAdapterFactory;
        }

        private Companion() {
        }
    }

    public /* synthetic */ IotBarcodeAdapterFactory(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    public final BarcodeParsedResult create(C4734a iotParsedResult) {
        AbstractC6405j.m14278f(iotParsedResult, "iotParsedResult");
        EnumC4736c enumC4736c = iotParsedResult.f23079c;
        if (enumC4736c == EnumC4736c.APP_LINK_QR) {
            return new SmartThingsLinkBarcodeAdapter(this.appContext, iotParsedResult);
        }
        return enumC4736c == EnumC4736c.MATTER_QR ? new MatterBarcodeAdapter(this.appContext, iotParsedResult) : new SmartThingsDeviceBarcodeAdapter(this.appContext, iotParsedResult);
    }

    private IotBarcodeAdapterFactory(Context context) {
        Context applicationContext = context.getApplicationContext();
        AbstractC6405j.m14277e(applicationContext, "getApplicationContext(...)");
        this.appContext = applicationContext;
    }
}
