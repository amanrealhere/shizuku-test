package com.samsung.android.app.sdk.deepsky.barcode.detection;

import android.graphics.Bitmap;
import com.samsung.android.app.sdk.deepsky.barcode.logger.LibLogger;
import com.samsung.android.app.sdk.deepsky.barcode.logger.LogUtil;
import com.samsung.android.qrengine.QRBarcodeDecoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7339v;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/barcode/detection/BarcodeEngineAdapter;", "Lcom/samsung/android/app/sdk/deepsky/barcode/detection/BarcodeEngine;", "<init>", "()V", "Landroid/graphics/Bitmap;", "bitmap", "", "isDecodeAvailable", "(Landroid/graphics/Bitmap;)Z", "", "Lcom/samsung/android/app/sdk/deepsky/barcode/detection/BarcodeScanResult;", "getBarcodeScanResult", "(Landroid/graphics/Bitmap;)Ljava/util/List;", "Lcom/samsung/android/qrengine/QRBarcodeDecoder;", "createQRBarcodeDecoder", "(Landroid/graphics/Bitmap;)Lcom/samsung/android/qrengine/QRBarcodeDecoder;", "", "maxCount", "process", "(Landroid/graphics/Bitmap;I)Ljava/util/List;", "Companion", "deepsky-sdk-barcode-9.5.3_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class BarcodeEngineAdapter implements BarcodeEngine {
    private final QRBarcodeDecoder createQRBarcodeDecoder(Bitmap bitmap) {
        QRBarcodeDecoder qRBarcodeDecoder = new QRBarcodeDecoder(QRBarcodeDecoder.ImageCaptureMode.StillPhoto, QRBarcodeDecoder.RecognitionTarget.Barcode_QR_DMC);
        qRBarcodeDecoder.setROI(new int[]{0, 0, bitmap.getWidth(), bitmap.getHeight()});
        qRBarcodeDecoder.setThreadingMode(QRBarcodeDecoder.ThreadingMode.SINGLE_THREAD_MODE);
        qRBarcodeDecoder.setImageSize(bitmap.getWidth(), bitmap.getHeight());
        return qRBarcodeDecoder;
    }

    private final List<BarcodeScanResult> getBarcodeScanResult(Bitmap bitmap) {
        ArrayList arrayList = new ArrayList();
        QRBarcodeDecoder qRBarcodeDecoderCreateQRBarcodeDecoder = createQRBarcodeDecoder(bitmap);
        int iProcess = qRBarcodeDecoderCreateQRBarcodeDecoder.process(bitmap);
        LibLogger.m5205d("BarcodeEngineAdapter", "process: result=" + iProcess + ", getRecognizedObjectCount()=" + qRBarcodeDecoderCreateQRBarcodeDecoder.getRecognizedObjectCount());
        if (iProcess > 0) {
            int recognizedObjectCount = qRBarcodeDecoderCreateQRBarcodeDecoder.getRecognizedObjectCount();
            for (int i11 = 0; i11 < recognizedObjectCount; i11++) {
                BarcodeScanResult barcodeScanResult = new BarcodeScanResult(String.format(Locale.UK, "%s:%s", Arrays.copyOf(new Object[]{qRBarcodeDecoderCreateQRBarcodeDecoder.getRecognizedObjectType(i11), qRBarcodeDecoderCreateQRBarcodeDecoder.getRecognizedObjectText(i11)}, 2)), new int[8]);
                qRBarcodeDecoderCreateQRBarcodeDecoder.getRecognizedObjectPoint(i11, barcodeScanResult.getQrPositionArray());
                arrayList.add(barcodeScanResult);
            }
        }
        qRBarcodeDecoderCreateQRBarcodeDecoder.release();
        return arrayList;
    }

    private final boolean isDecodeAvailable(Bitmap bitmap) {
        boolean z9 = bitmap.getWidth() >= 100 && bitmap.getHeight() >= 100;
        if (z9) {
            LibLogger.m5205d("BarcodeEngineAdapter", "isDecodeAvailable true");
            return z9;
        }
        LibLogger.m5206e("BarcodeEngineAdapter", "isDecodeAvailable false: " + LogUtil.INSTANCE.logString(bitmap) + " is too small!");
        return z9;
    }

    @Override // com.samsung.android.app.sdk.deepsky.barcode.detection.BarcodeEngine
    public List<BarcodeScanResult> process(Bitmap bitmap, int maxCount) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        if (!isDecodeAvailable(bitmap)) {
            return C7339v.f30921a;
        }
        LibLogger.m5205d("BarcodeEngineAdapter", "process barcode with " + LogUtil.INSTANCE.logString(bitmap));
        return getBarcodeScanResult(bitmap);
    }
}
