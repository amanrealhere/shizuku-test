package com.samsung.android.app.sdk.deepsky.barcode.detection;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.fragment.app.C0436e0;
import com.google.common.util.concurrent.ListenableFuture;
import com.samsung.android.app.sdk.deepsky.barcode.logger.LibLogger;
import com.samsung.android.app.sdk.deepsky.barcode.logger.LogUtil;
import com.samsung.android.vexfwk.param.VexFwkBarcodeScanResult;
import com.samsung.android.vexfwk.param.VexFwkBarcodeScannerMode;
import com.samsung.android.vexfwk.param.VexFwkBarcodeScannerUsecase;
import com.samsung.android.vexfwk.sdk.barcode.VexFwkBarcodeScanner;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import mu.C7339v;
import p522w9.AbstractC11346v1;
import p578y9.AbstractC12489ke;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000e¨\u0006\u0010"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/barcode/detection/VexBarcodeEngineAdapter;", "Lcom/samsung/android/app/sdk/deepsky/barcode/detection/BarcodeEngine;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/graphics/Bitmap;", "bitmap", "", "maxCount", "", "Lcom/samsung/android/app/sdk/deepsky/barcode/detection/BarcodeScanResult;", "process", "(Landroid/graphics/Bitmap;I)Ljava/util/List;", "Landroid/content/Context;", "Companion", "deepsky-sdk-barcode-9.5.3_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class VexBarcodeEngineAdapter implements BarcodeEngine {
    private final Context context;

    public VexBarcodeEngineAdapter(Context context) {
        AbstractC6405j.m14278f(context, "context");
        this.context = context;
    }

    @Override // com.samsung.android.app.sdk.deepsky.barcode.detection.BarcodeEngine
    public List<BarcodeScanResult> process(Bitmap bitmap, int maxCount) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        LibLogger.m5205d("VexBarcodeEngineAdapter", "process barcode with " + LogUtil.INSTANCE.logString(bitmap) + ", maxCount=" + maxCount);
        VexFwkBarcodeScanner.Companion companion = VexFwkBarcodeScanner.INSTANCE;
        boolean zIsAvailable = companion.isAvailable();
        List<BarcodeScanResult> list = C7339v.f30921a;
        if (!zIsAvailable) {
            LibLogger.m5208w("VexBarcodeEngineAdapter", "VexFwkBarcodeScanner.isAvailable is false, barcode scan is not supported");
            return list;
        }
        List<VexFwkBarcodeScannerMode> supportedModes = companion.getSupportedModes();
        LibLogger.m5205d("VexBarcodeEngineAdapter", "supportedModes=" + supportedModes);
        if (supportedModes.isEmpty()) {
            LibLogger.m5208w("VexBarcodeEngineAdapter", "no supported barcode scanner mode on this device");
            return list;
        }
        int supportedMaxCount = companion.getSupportedMaxCount();
        LibLogger.m5205d("VexBarcodeEngineAdapter", "supportedMaxCount=" + supportedMaxCount);
        if (supportedMaxCount <= 0) {
            LibLogger.m5208w("VexBarcodeEngineAdapter", "supportedMaxCount is " + supportedMaxCount + ", barcode scan is not supported");
            return list;
        }
        VexFwkBarcodeScanner vexFwkBarcodeScanner = new VexFwkBarcodeScanner(this.context);
        try {
            try {
                VexFwkBarcodeScannerMode vexFwkBarcodeScannerMode = VexFwkBarcodeScannerMode.MULTI;
                if (!supportedModes.contains(vexFwkBarcodeScannerMode)) {
                    vexFwkBarcodeScannerMode = VexFwkBarcodeScannerMode.SINGLE;
                }
                ListenableFuture listenableFutureConfigure = vexFwkBarcodeScanner.configure(vexFwkBarcodeScannerMode, AbstractC11346v1.m20596c(maxCount, 1, supportedMaxCount), VexFwkBarcodeScannerUsecase.QR_DM_AZTEC_PDF417);
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                listenableFutureConfigure.get(10000L, timeUnit);
                VexFwkBarcodeScanner.Result result = (VexFwkBarcodeScanner.Result) vexFwkBarcodeScanner.scan(bitmap).get(10000L, timeUnit);
                if (result instanceof VexFwkBarcodeScanner.Result.Success) {
                    LibLogger.m5207i("VexBarcodeEngineAdapter", "scan success");
                    List<VexFwkBarcodeScanResult> results = ((VexFwkBarcodeScanner.Result.Success) result).getResults();
                    ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(results, 10));
                    for (VexFwkBarcodeScanResult vexFwkBarcodeScanResult : results) {
                        arrayList.add(new BarcodeScanResult(vexFwkBarcodeScanResult.getRawData(), vexFwkBarcodeScanResult.getQrPositionArray()));
                    }
                    list = arrayList;
                } else {
                    if (!(result instanceof VexFwkBarcodeScanner.Result.Error)) {
                        throw new C0436e0(7);
                    }
                    LibLogger.m5208w("VexBarcodeEngineAdapter", "scan failed: " + ((VexFwkBarcodeScanner.Result.Error) result).getResultCode());
                }
                AbstractC12489ke.m21999a(vexFwkBarcodeScanner, null);
                return list;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    AbstractC12489ke.m21999a(vexFwkBarcodeScanner, th2);
                    throw th3;
                }
            }
        } catch (Exception e2) {
            LibLogger.m5206e("VexBarcodeEngineAdapter", "process barcode failed: " + e2);
            AbstractC12489ke.m21999a(vexFwkBarcodeScanner, null);
            return list;
        }
    }
}
