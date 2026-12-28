package com.samsung.android.app.sdk.deepsky.barcode;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import com.samsung.android.app.sdk.deepsky.barcode.detection.BarcodeEngine;
import com.samsung.android.app.sdk.deepsky.barcode.detection.BarcodeEngineAdapter;
import com.samsung.android.app.sdk.deepsky.barcode.detection.BarcodeScanResult;
import com.samsung.android.app.sdk.deepsky.barcode.detection.VexBarcodeEngineAdapter;
import com.samsung.android.app.sdk.deepsky.barcode.logger.LibLogger;
import com.samsung.android.app.sdk.deepsky.barcode.logger.LogUtil;
import com.samsung.android.app.sdk.deepsky.barcode.parser.BarcodeParser;
import com.samsung.android.app.sdk.deepsky.barcode.parser.BarcodeParserImpl;
import com.samsung.android.app.sdk.deepsky.barcode.parser.LegacyParserAdapter;
import com.samsung.android.app.sdk.deepsky.barcode.parser.adapter.BarcodeParsedResult;
import com.samsung.android.app.sdk.deepsky.barcode.result.ActionUIResource;
import com.samsung.android.app.sdk.deepsky.barcode.result.Barcode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7339v;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 #2\u00020\u0001:\u0001#B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u0018\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006$"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/barcode/BarcodeScannerImpl;", "Lcom/samsung/android/app/sdk/deepsky/barcode/BarcodeScanner;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "qrPositionArray", "Landroid/graphics/Rect;", "getRectFromIntArray", "([I)Landroid/graphics/Rect;", "", "Landroid/graphics/Point;", "getArrayPoint", "([I)[Landroid/graphics/Point;", "", "rawData", "Lcom/samsung/android/app/sdk/deepsky/barcode/result/ActionUIResource;", "getActionUIResource", "(Ljava/lang/String;)Lcom/samsung/android/app/sdk/deepsky/barcode/result/ActionUIResource;", "Landroid/graphics/Bitmap;", "bitmap", "", "Lcom/samsung/android/app/sdk/deepsky/barcode/result/Barcode;", "process", "(Landroid/graphics/Bitmap;)Ljava/util/List;", "", "maxCount", "(Landroid/graphics/Bitmap;I)Ljava/util/List;", "Lcom/samsung/android/app/sdk/deepsky/barcode/detection/BarcodeEngine;", "engine", "Lcom/samsung/android/app/sdk/deepsky/barcode/detection/BarcodeEngine;", "Lcom/samsung/android/app/sdk/deepsky/barcode/parser/BarcodeParser;", "parser", "Lcom/samsung/android/app/sdk/deepsky/barcode/parser/BarcodeParser;", "Companion", "deepsky-sdk-barcode-9.5.3_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class BarcodeScannerImpl implements BarcodeScanner {
    private final BarcodeEngine engine;
    private final BarcodeParser parser;

    public BarcodeScannerImpl(Context context) {
        BarcodeEngine barcodeEngineAdapter;
        AbstractC6405j.m14278f(context, "context");
        if (Rune.INSTANCE.getSUPPORT_VEX()) {
            LibLogger.m5207i("BarcodeScannerImpl", "use VexBarcodeEngineAdapter");
            Context applicationContext = context.getApplicationContext();
            AbstractC6405j.m14277e(applicationContext, "getApplicationContext(...)");
            barcodeEngineAdapter = new VexBarcodeEngineAdapter(applicationContext);
        } else {
            LibLogger.m5207i("BarcodeScannerImpl", "use BarcodeEngineAdapter");
            barcodeEngineAdapter = new BarcodeEngineAdapter();
        }
        this.engine = barcodeEngineAdapter;
        Context applicationContext2 = context.getApplicationContext();
        AbstractC6405j.m14277e(applicationContext2, "getApplicationContext(...)");
        this.parser = new BarcodeParserImpl(new LegacyParserAdapter(applicationContext2));
    }

    private final ActionUIResource getActionUIResource(String rawData) {
        BarcodeParsedResult parsedBarcodeResult = this.parser.getParsedBarcodeResult(rawData);
        return new ActionUIResource(parsedBarcodeResult.getTitle(), parsedBarcodeResult.getBody(), parsedBarcodeResult.getBodyTts(), parsedBarcodeResult.getActions(), parsedBarcodeResult.getSnackBarTitle());
    }

    private final Point[] getArrayPoint(int[] qrPositionArray) {
        Point[] pointArr = {new Point(qrPositionArray[0], qrPositionArray[1]), new Point(qrPositionArray[2], qrPositionArray[3]), new Point(qrPositionArray[4], qrPositionArray[5]), new Point(qrPositionArray[6], qrPositionArray[7])};
        String string = Arrays.toString(pointArr);
        AbstractC6405j.m14277e(string, "toString(...)");
        LibLogger.m5205d("BarcodeScannerImpl", "getArrayPoint array=".concat(string));
        return pointArr;
    }

    private final Rect getRectFromIntArray(int[] qrPositionArray) {
        Rect rect = new Rect(qrPositionArray[0], qrPositionArray[1], qrPositionArray[4], qrPositionArray[5]);
        LibLogger.m5205d("BarcodeScannerImpl", "getRectFromIntArray rect=" + rect);
        return rect;
    }

    @Override // com.samsung.android.app.sdk.deepsky.barcode.BarcodeScanner
    public List<Barcode> process(Bitmap bitmap) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        return process(bitmap, 1);
    }

    @Override // com.samsung.android.app.sdk.deepsky.barcode.BarcodeScanner
    public List<Barcode> process(Bitmap bitmap, int maxCount) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        Bitmap bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, false);
        LogUtil logUtil = LogUtil.INSTANCE;
        AbstractC6405j.m14275c(bitmapCopy);
        LibLogger.m5207i("BarcodeScannerImpl", "process barcode with " + logUtil.logString(bitmapCopy) + ", maxCount=" + maxCount);
        try {
            List<BarcodeScanResult> listProcess = this.engine.process(bitmapCopy, maxCount);
            ArrayList arrayList = new ArrayList();
            for (BarcodeScanResult barcodeScanResult : listProcess) {
                Barcode barcode = barcodeScanResult.getRawData().length() > 0 ? new Barcode(barcodeScanResult.getRawData(), getRectFromIntArray(barcodeScanResult.getQrPositionArray()), getArrayPoint(barcodeScanResult.getQrPositionArray()), getActionUIResource(barcodeScanResult.getRawData())) : null;
                if (barcode != null) {
                    arrayList.add(barcode);
                }
            }
            return arrayList;
        } catch (Exception e2) {
            LibLogger.m5208w("BarcodeScannerImpl", "process barcode failed: " + e2.getMessage());
            return C7339v.f30921a;
        }
    }
}
