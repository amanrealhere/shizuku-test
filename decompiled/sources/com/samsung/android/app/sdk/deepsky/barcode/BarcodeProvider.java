package com.samsung.android.app.sdk.deepsky.barcode;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/barcode/BarcodeProvider;", "", "<init>", "()V", "getBarcodeScanner", "Lcom/samsung/android/app/sdk/deepsky/barcode/BarcodeScanner;", "context", "Landroid/content/Context;", "deepsky-sdk-barcode-9.5.3_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class BarcodeProvider {
    public static final BarcodeProvider INSTANCE = new BarcodeProvider();

    private BarcodeProvider() {
    }

    public static final BarcodeScanner getBarcodeScanner(Context context) {
        AbstractC6405j.m14278f(context, "context");
        Context applicationContext = context.getApplicationContext();
        AbstractC6405j.m14277e(applicationContext, "getApplicationContext(...)");
        return new BarcodeScannerImpl(applicationContext);
    }
}
