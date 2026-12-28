package com.samsung.android.app.sdk.deepsky.barcode.detection;

import android.graphics.Bitmap;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J'\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\b\u0010\t¨\u0006\nÀ\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/barcode/detection/BarcodeEngine;", "", "Landroid/graphics/Bitmap;", "bitmap", "", "maxCount", "", "Lcom/samsung/android/app/sdk/deepsky/barcode/detection/BarcodeScanResult;", "process", "(Landroid/graphics/Bitmap;I)Ljava/util/List;", "deepsky-sdk-barcode-9.5.3_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public interface BarcodeEngine {
    List<BarcodeScanResult> process(Bitmap bitmap, int maxCount);
}
